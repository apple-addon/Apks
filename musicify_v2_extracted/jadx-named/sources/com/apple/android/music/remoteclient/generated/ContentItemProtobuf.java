package com.apple.android.music.remoteclient.generated;

import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17977b;
import com.google.protobuf.AbstractC17979c;
import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.AbstractC17991i;
import com.google.protobuf.AbstractC17995k;
import com.google.protobuf.C17934C0;
import com.google.protobuf.C17949K;
import com.google.protobuf.C17950K0;
import com.google.protobuf.C17951L;
import com.google.protobuf.C17954M0;
import com.google.protobuf.C17959P;
import com.google.protobuf.C18007q;
import com.google.protobuf.C18021x;
import com.google.protobuf.C18026z0;
import com.google.protobuf.InterfaceC17961Q;
import com.google.protobuf.InterfaceC17982d0;
import com.google.protobuf.InterfaceC18012s0;
import com.google.protobuf.InterfaceC18020w0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p155H4.C1894b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class ContentItemProtobuf extends AbstractC17945I implements ContentItemProtobufOrBuilder {
    public static final int ANCESTORIDENTIFIER_FIELD_NUMBER = 10;
    public static final int ARTWORKDATAHEIGHT_FIELD_NUMBER = 14;
    public static final int ARTWORKDATAWIDTH_FIELD_NUMBER = 13;
    public static final int ARTWORKDATA_FIELD_NUMBER = 3;
    public static final int ASSOCIATEDPARTICIPANTIDENTIFIER_FIELD_NUMBER = 15;
    public static final int AVAILABLEARTWORKFORMATS_FIELD_NUMBER = 16;
    public static final int AVAILABLELANGUAGEOPTIONS_FIELD_NUMBER = 5;
    public static final int AVAILABLEREMOTEARTWORKFORMATS_FIELD_NUMBER = 17;
    public static final int CURRENTLANGUAGEOPTIONS_FIELD_NUMBER = 6;
    public static final int DATAARTWORKS_FIELD_NUMBER = 18;
    public static final int IDENTIFIER_FIELD_NUMBER = 1;
    public static final int INFO_FIELD_NUMBER = 4;
    public static final int LYRICS_FIELD_NUMBER = 7;
    public static final int METADATA_FIELD_NUMBER = 2;
    public static final int PARENTIDENTIFIER_FIELD_NUMBER = 9;
    public static final int QUEUEIDENTIFIER_FIELD_NUMBER = 11;
    public static final int REMOTEARTWORKS_FIELD_NUMBER = 19;
    public static final int REQUESTIDENTIFIER_FIELD_NUMBER = 12;
    public static final int SECTIONS_FIELD_NUMBER = 8;
    private static final long serialVersionUID = 0;
    private volatile Object ancestorIdentifier_;
    private int artworkDataHeight_;
    private int artworkDataWidth_;
    private AbstractC17989h artworkData_;
    private volatile Object associatedParticipantIdentifier_;
    private InterfaceC17961Q availableArtworkFormats_;
    private List<LanguageOptionGroupProtobuf> availableLanguageOptions_;
    private InterfaceC17961Q availableRemoteArtworkFormats_;
    private int bitField0_;
    private List<LanguageOptionProtobuf> currentLanguageOptions_;
    private List<DataArtworkProtobuf> dataArtworks_;
    private volatile Object identifier_;
    private volatile Object info_;
    private LyricsItemProtobuf lyrics_;
    private byte memoizedIsInitialized;
    private ContentItemMetadataProtobuf metadata_;
    private volatile Object parentIdentifier_;
    private volatile Object queueIdentifier_;
    private List<RemoteArtworkProtobuf> remoteArtworks_;
    private volatile Object requestIdentifier_;
    private List<ContentItemProtobuf> sections_;
    private static final ContentItemProtobuf DEFAULT_INSTANCE = new ContentItemProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<ContentItemProtobuf> PARSER = new AbstractC17979c<ContentItemProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.ContentItemProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public ContentItemProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = ContentItemProtobuf.newBuilder();
            try {
                builderNewBuilder.mergeFrom(abstractC17991i, c18021x);
                return builderNewBuilder.buildPartial();
            } catch (C17950K0 e10) {
                C17951L c17951lM23282a = e10.m23282a();
                c17951lM23282a.f57255a = builderNewBuilder.buildPartial();
                throw c17951lM23282a;
            } catch (C17951L e11) {
                e11.f57255a = builderNewBuilder.buildPartial();
                throw e11;
            } catch (IOException e12) {
                C17951L c17951l = new C17951L(e12);
                c17951l.f57255a = builderNewBuilder.buildPartial();
                throw c17951l;
            }
        }
    };

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends AbstractC17945I.b<Builder> implements ContentItemProtobufOrBuilder {
        private Object ancestorIdentifier_;
        private int artworkDataHeight_;
        private int artworkDataWidth_;
        private AbstractC17989h artworkData_;
        private Object associatedParticipantIdentifier_;
        private InterfaceC17961Q availableArtworkFormats_;
        private C18026z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> availableLanguageOptionsBuilder_;
        private List<LanguageOptionGroupProtobuf> availableLanguageOptions_;
        private InterfaceC17961Q availableRemoteArtworkFormats_;
        private int bitField0_;
        private C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> currentLanguageOptionsBuilder_;
        private List<LanguageOptionProtobuf> currentLanguageOptions_;
        private C18026z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> dataArtworksBuilder_;
        private List<DataArtworkProtobuf> dataArtworks_;
        private Object identifier_;
        private Object info_;
        private C17934C0<LyricsItemProtobuf, LyricsItemProtobuf.Builder, LyricsItemProtobufOrBuilder> lyricsBuilder_;
        private LyricsItemProtobuf lyrics_;
        private C17934C0<ContentItemMetadataProtobuf, ContentItemMetadataProtobuf.Builder, ContentItemMetadataProtobufOrBuilder> metadataBuilder_;
        private ContentItemMetadataProtobuf metadata_;
        private Object parentIdentifier_;
        private Object queueIdentifier_;
        private C18026z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> remoteArtworksBuilder_;
        private List<RemoteArtworkProtobuf> remoteArtworks_;
        private Object requestIdentifier_;
        private C18026z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> sectionsBuilder_;
        private List<ContentItemProtobuf> sections_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(ContentItemProtobuf contentItemProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                contentItemProtobuf.identifier_ = this.identifier_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                C17934C0<ContentItemMetadataProtobuf, ContentItemMetadataProtobuf.Builder, ContentItemMetadataProtobufOrBuilder> c17934c0 = this.metadataBuilder_;
                contentItemProtobuf.metadata_ = c17934c0 == null ? this.metadata_ : (ContentItemMetadataProtobuf) c17934c0.m23146b();
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                contentItemProtobuf.artworkData_ = this.artworkData_;
                i10 |= 4;
            }
            if ((i11 & 8) != 0) {
                contentItemProtobuf.info_ = this.info_;
                i10 |= 8;
            }
            if ((i11 & 64) != 0) {
                C17934C0<LyricsItemProtobuf, LyricsItemProtobuf.Builder, LyricsItemProtobufOrBuilder> c17934c1 = this.lyricsBuilder_;
                contentItemProtobuf.lyrics_ = c17934c1 == null ? this.lyrics_ : (LyricsItemProtobuf) c17934c1.m23146b();
                i10 |= 16;
            }
            if ((i11 & 256) != 0) {
                contentItemProtobuf.parentIdentifier_ = this.parentIdentifier_;
                i10 |= 32;
            }
            if ((i11 & 512) != 0) {
                contentItemProtobuf.ancestorIdentifier_ = this.ancestorIdentifier_;
                i10 |= 64;
            }
            if ((i11 & 1024) != 0) {
                contentItemProtobuf.queueIdentifier_ = this.queueIdentifier_;
                i10 |= 128;
            }
            if ((i11 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                contentItemProtobuf.requestIdentifier_ = this.requestIdentifier_;
                i10 |= 256;
            }
            if ((i11 & 4096) != 0) {
                contentItemProtobuf.artworkDataWidth_ = this.artworkDataWidth_;
                i10 |= 512;
            }
            if ((i11 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
                contentItemProtobuf.artworkDataHeight_ = this.artworkDataHeight_;
                i10 |= 1024;
            }
            if ((i11 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                contentItemProtobuf.associatedParticipantIdentifier_ = this.associatedParticipantIdentifier_;
                i10 |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            }
            contentItemProtobuf.bitField0_ |= i10;
        }

        private void buildPartialRepeatedFields(ContentItemProtobuf contentItemProtobuf) {
            C18026z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> c18026z0 = this.availableLanguageOptionsBuilder_;
            if (c18026z0 == null) {
                if ((this.bitField0_ & 16) != 0) {
                    this.availableLanguageOptions_ = Collections.unmodifiableList(this.availableLanguageOptions_);
                    this.bitField0_ &= -17;
                }
                contentItemProtobuf.availableLanguageOptions_ = this.availableLanguageOptions_;
            } else {
                contentItemProtobuf.availableLanguageOptions_ = c18026z0.m23998g();
            }
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z1 = this.currentLanguageOptionsBuilder_;
            if (c18026z1 == null) {
                if ((this.bitField0_ & 32) != 0) {
                    this.currentLanguageOptions_ = Collections.unmodifiableList(this.currentLanguageOptions_);
                    this.bitField0_ &= -33;
                }
                contentItemProtobuf.currentLanguageOptions_ = this.currentLanguageOptions_;
            } else {
                contentItemProtobuf.currentLanguageOptions_ = c18026z1.m23998g();
            }
            C18026z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> c18026z2 = this.sectionsBuilder_;
            if (c18026z2 == null) {
                if ((this.bitField0_ & 128) != 0) {
                    this.sections_ = Collections.unmodifiableList(this.sections_);
                    this.bitField0_ &= -129;
                }
                contentItemProtobuf.sections_ = this.sections_;
            } else {
                contentItemProtobuf.sections_ = c18026z2.m23998g();
            }
            if ((this.bitField0_ & 32768) != 0) {
                this.availableArtworkFormats_ = this.availableArtworkFormats_.mo23338o();
                this.bitField0_ &= -32769;
            }
            contentItemProtobuf.availableArtworkFormats_ = this.availableArtworkFormats_;
            if ((this.bitField0_ & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                this.availableRemoteArtworkFormats_ = this.availableRemoteArtworkFormats_.mo23338o();
                this.bitField0_ &= -65537;
            }
            contentItemProtobuf.availableRemoteArtworkFormats_ = this.availableRemoteArtworkFormats_;
            C18026z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> c18026z3 = this.dataArtworksBuilder_;
            if (c18026z3 == null) {
                if ((this.bitField0_ & 131072) != 0) {
                    this.dataArtworks_ = Collections.unmodifiableList(this.dataArtworks_);
                    this.bitField0_ &= -131073;
                }
                contentItemProtobuf.dataArtworks_ = this.dataArtworks_;
            } else {
                contentItemProtobuf.dataArtworks_ = c18026z3.m23998g();
            }
            C18026z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> c18026z4 = this.remoteArtworksBuilder_;
            if (c18026z4 != null) {
                contentItemProtobuf.remoteArtworks_ = c18026z4.m23998g();
                return;
            }
            if ((this.bitField0_ & 262144) != 0) {
                this.remoteArtworks_ = Collections.unmodifiableList(this.remoteArtworks_);
                this.bitField0_ &= -262145;
            }
            contentItemProtobuf.remoteArtworks_ = this.remoteArtworks_;
        }

        private void ensureAvailableArtworkFormatsIsMutable() {
            if ((this.bitField0_ & 32768) == 0) {
                this.availableArtworkFormats_ = new C17959P(this.availableArtworkFormats_);
                this.bitField0_ |= 32768;
            }
        }

        private void ensureAvailableLanguageOptionsIsMutable() {
            if ((this.bitField0_ & 16) == 0) {
                this.availableLanguageOptions_ = new ArrayList(this.availableLanguageOptions_);
                this.bitField0_ |= 16;
            }
        }

        private void ensureAvailableRemoteArtworkFormatsIsMutable() {
            if ((this.bitField0_ & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) == 0) {
                this.availableRemoteArtworkFormats_ = new C17959P(this.availableRemoteArtworkFormats_);
                this.bitField0_ |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
        }

        private void ensureCurrentLanguageOptionsIsMutable() {
            if ((this.bitField0_ & 32) == 0) {
                this.currentLanguageOptions_ = new ArrayList(this.currentLanguageOptions_);
                this.bitField0_ |= 32;
            }
        }

        private void ensureDataArtworksIsMutable() {
            if ((this.bitField0_ & 131072) == 0) {
                this.dataArtworks_ = new ArrayList(this.dataArtworks_);
                this.bitField0_ |= 131072;
            }
        }

        private void ensureRemoteArtworksIsMutable() {
            if ((this.bitField0_ & 262144) == 0) {
                this.remoteArtworks_ = new ArrayList(this.remoteArtworks_);
                this.bitField0_ |= 262144;
            }
        }

        private void ensureSectionsIsMutable() {
            if ((this.bitField0_ & 128) == 0) {
                this.sections_ = new ArrayList(this.sections_);
                this.bitField0_ |= 128;
            }
        }

        private C18026z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> getAvailableLanguageOptionsFieldBuilder() {
            if (this.availableLanguageOptionsBuilder_ == null) {
                this.availableLanguageOptionsBuilder_ = new C18026z0<>(this.availableLanguageOptions_, (this.bitField0_ & 16) != 0, getParentForChildren(), isClean());
                this.availableLanguageOptions_ = null;
            }
            return this.availableLanguageOptionsBuilder_;
        }

        private C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> getCurrentLanguageOptionsFieldBuilder() {
            if (this.currentLanguageOptionsBuilder_ == null) {
                this.currentLanguageOptionsBuilder_ = new C18026z0<>(this.currentLanguageOptions_, (this.bitField0_ & 32) != 0, getParentForChildren(), isClean());
                this.currentLanguageOptions_ = null;
            }
            return this.currentLanguageOptionsBuilder_;
        }

        private C18026z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> getDataArtworksFieldBuilder() {
            if (this.dataArtworksBuilder_ == null) {
                this.dataArtworksBuilder_ = new C18026z0<>(this.dataArtworks_, (this.bitField0_ & 131072) != 0, getParentForChildren(), isClean());
                this.dataArtworks_ = null;
            }
            return this.dataArtworksBuilder_;
        }

        public static final C18007q.b getDescriptor() {
            return MRContentItemProto.internal_static_ContentItemProtobuf_descriptor;
        }

        private C17934C0<LyricsItemProtobuf, LyricsItemProtobuf.Builder, LyricsItemProtobufOrBuilder> getLyricsFieldBuilder() {
            if (this.lyricsBuilder_ == null) {
                this.lyricsBuilder_ = new C17934C0<>(getLyrics(), getParentForChildren(), isClean());
                this.lyrics_ = null;
            }
            return this.lyricsBuilder_;
        }

        private C17934C0<ContentItemMetadataProtobuf, ContentItemMetadataProtobuf.Builder, ContentItemMetadataProtobufOrBuilder> getMetadataFieldBuilder() {
            if (this.metadataBuilder_ == null) {
                this.metadataBuilder_ = new C17934C0<>(getMetadata(), getParentForChildren(), isClean());
                this.metadata_ = null;
            }
            return this.metadataBuilder_;
        }

        private C18026z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> getRemoteArtworksFieldBuilder() {
            if (this.remoteArtworksBuilder_ == null) {
                this.remoteArtworksBuilder_ = new C18026z0<>(this.remoteArtworks_, (this.bitField0_ & 262144) != 0, getParentForChildren(), isClean());
                this.remoteArtworks_ = null;
            }
            return this.remoteArtworksBuilder_;
        }

        private C18026z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> getSectionsFieldBuilder() {
            if (this.sectionsBuilder_ == null) {
                this.sectionsBuilder_ = new C18026z0<>(this.sections_, (this.bitField0_ & 128) != 0, getParentForChildren(), isClean());
                this.sections_ = null;
            }
            return this.sectionsBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (AbstractC17945I.alwaysUseFieldBuilders) {
                getMetadataFieldBuilder();
                getAvailableLanguageOptionsFieldBuilder();
                getCurrentLanguageOptionsFieldBuilder();
                getLyricsFieldBuilder();
                getSectionsFieldBuilder();
                getDataArtworksFieldBuilder();
                getRemoteArtworksFieldBuilder();
            }
        }

        public Builder addAllAvailableArtworkFormats(Iterable<String> iterable) {
            ensureAvailableArtworkFormatsIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.availableArtworkFormats_);
            onChanged();
            return this;
        }

        public Builder addAllAvailableLanguageOptions(Iterable<? extends LanguageOptionGroupProtobuf> iterable) {
            C18026z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> c18026z0 = this.availableLanguageOptionsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23993b(iterable);
                return this;
            }
            ensureAvailableLanguageOptionsIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.availableLanguageOptions_);
            onChanged();
            return this;
        }

        public Builder addAllAvailableRemoteArtworkFormats(Iterable<String> iterable) {
            ensureAvailableRemoteArtworkFormatsIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.availableRemoteArtworkFormats_);
            onChanged();
            return this;
        }

        public Builder addAllCurrentLanguageOptions(Iterable<? extends LanguageOptionProtobuf> iterable) {
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z0 = this.currentLanguageOptionsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23993b(iterable);
                return this;
            }
            ensureCurrentLanguageOptionsIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.currentLanguageOptions_);
            onChanged();
            return this;
        }

        public Builder addAllDataArtworks(Iterable<? extends DataArtworkProtobuf> iterable) {
            C18026z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> c18026z0 = this.dataArtworksBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23993b(iterable);
                return this;
            }
            ensureDataArtworksIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.dataArtworks_);
            onChanged();
            return this;
        }

        public Builder addAllRemoteArtworks(Iterable<? extends RemoteArtworkProtobuf> iterable) {
            C18026z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> c18026z0 = this.remoteArtworksBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23993b(iterable);
                return this;
            }
            ensureRemoteArtworksIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.remoteArtworks_);
            onChanged();
            return this;
        }

        public Builder addAllSections(Iterable<? extends ContentItemProtobuf> iterable) {
            C18026z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> c18026z0 = this.sectionsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23993b(iterable);
                return this;
            }
            ensureSectionsIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.sections_);
            onChanged();
            return this;
        }

        public Builder addAvailableArtworkFormats(String str) {
            str.getClass();
            ensureAvailableArtworkFormatsIsMutable();
            this.availableArtworkFormats_.add(str);
            onChanged();
            return this;
        }

        public Builder addAvailableArtworkFormatsBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            ensureAvailableArtworkFormatsIsMutable();
            this.availableArtworkFormats_.mo23336G(abstractC17989h);
            onChanged();
            return this;
        }

        public Builder addAvailableLanguageOptions(LanguageOptionGroupProtobuf languageOptionGroupProtobuf) {
            C18026z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> c18026z0 = this.availableLanguageOptionsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23997f(languageOptionGroupProtobuf);
                return this;
            }
            languageOptionGroupProtobuf.getClass();
            ensureAvailableLanguageOptionsIsMutable();
            this.availableLanguageOptions_.add(languageOptionGroupProtobuf);
            onChanged();
            return this;
        }

        public LanguageOptionGroupProtobuf.Builder addAvailableLanguageOptionsBuilder() {
            return (LanguageOptionGroupProtobuf.Builder) getAvailableLanguageOptionsFieldBuilder().m23995d(LanguageOptionGroupProtobuf.getDefaultInstance());
        }

        public Builder addAvailableRemoteArtworkFormats(String str) {
            str.getClass();
            ensureAvailableRemoteArtworkFormatsIsMutable();
            this.availableRemoteArtworkFormats_.add(str);
            onChanged();
            return this;
        }

        public Builder addAvailableRemoteArtworkFormatsBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            ensureAvailableRemoteArtworkFormatsIsMutable();
            this.availableRemoteArtworkFormats_.mo23336G(abstractC17989h);
            onChanged();
            return this;
        }

        public Builder addCurrentLanguageOptions(LanguageOptionProtobuf languageOptionProtobuf) {
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z0 = this.currentLanguageOptionsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23997f(languageOptionProtobuf);
                return this;
            }
            languageOptionProtobuf.getClass();
            ensureCurrentLanguageOptionsIsMutable();
            this.currentLanguageOptions_.add(languageOptionProtobuf);
            onChanged();
            return this;
        }

        public LanguageOptionProtobuf.Builder addCurrentLanguageOptionsBuilder() {
            return (LanguageOptionProtobuf.Builder) getCurrentLanguageOptionsFieldBuilder().m23995d(LanguageOptionProtobuf.getDefaultInstance());
        }

        public Builder addDataArtworks(DataArtworkProtobuf dataArtworkProtobuf) {
            C18026z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> c18026z0 = this.dataArtworksBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23997f(dataArtworkProtobuf);
                return this;
            }
            dataArtworkProtobuf.getClass();
            ensureDataArtworksIsMutable();
            this.dataArtworks_.add(dataArtworkProtobuf);
            onChanged();
            return this;
        }

        public DataArtworkProtobuf.Builder addDataArtworksBuilder() {
            return (DataArtworkProtobuf.Builder) getDataArtworksFieldBuilder().m23995d(DataArtworkProtobuf.getDefaultInstance());
        }

        public Builder addRemoteArtworks(RemoteArtworkProtobuf remoteArtworkProtobuf) {
            C18026z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> c18026z0 = this.remoteArtworksBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23997f(remoteArtworkProtobuf);
                return this;
            }
            remoteArtworkProtobuf.getClass();
            ensureRemoteArtworksIsMutable();
            this.remoteArtworks_.add(remoteArtworkProtobuf);
            onChanged();
            return this;
        }

        public RemoteArtworkProtobuf.Builder addRemoteArtworksBuilder() {
            return (RemoteArtworkProtobuf.Builder) getRemoteArtworksFieldBuilder().m23995d(RemoteArtworkProtobuf.getDefaultInstance());
        }

        public Builder addSections(ContentItemProtobuf contentItemProtobuf) {
            C18026z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> c18026z0 = this.sectionsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23997f(contentItemProtobuf);
                return this;
            }
            contentItemProtobuf.getClass();
            ensureSectionsIsMutable();
            this.sections_.add(contentItemProtobuf);
            onChanged();
            return this;
        }

        public Builder addSectionsBuilder() {
            return (Builder) getSectionsFieldBuilder().m23995d(ContentItemProtobuf.getDefaultInstance());
        }

        public Builder clearAncestorIdentifier() {
            this.ancestorIdentifier_ = ContentItemProtobuf.getDefaultInstance().getAncestorIdentifier();
            this.bitField0_ &= -513;
            onChanged();
            return this;
        }

        public Builder clearArtworkData() {
            this.bitField0_ &= -5;
            this.artworkData_ = ContentItemProtobuf.getDefaultInstance().getArtworkData();
            onChanged();
            return this;
        }

        public Builder clearArtworkDataHeight() {
            this.bitField0_ &= -8193;
            this.artworkDataHeight_ = 0;
            onChanged();
            return this;
        }

        public Builder clearArtworkDataWidth() {
            this.bitField0_ &= -4097;
            this.artworkDataWidth_ = 0;
            onChanged();
            return this;
        }

        public Builder clearAssociatedParticipantIdentifier() {
            this.associatedParticipantIdentifier_ = ContentItemProtobuf.getDefaultInstance().getAssociatedParticipantIdentifier();
            this.bitField0_ &= -16385;
            onChanged();
            return this;
        }

        public Builder clearAvailableArtworkFormats() {
            this.availableArtworkFormats_ = C17959P.f57279c;
            this.bitField0_ &= -32769;
            onChanged();
            return this;
        }

        public Builder clearAvailableLanguageOptions() {
            C18026z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> c18026z0 = this.availableLanguageOptionsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23999h();
                return this;
            }
            this.availableLanguageOptions_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -17;
            onChanged();
            return this;
        }

        public Builder clearAvailableRemoteArtworkFormats() {
            this.availableRemoteArtworkFormats_ = C17959P.f57279c;
            this.bitField0_ &= -65537;
            onChanged();
            return this;
        }

        public Builder clearCurrentLanguageOptions() {
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z0 = this.currentLanguageOptionsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23999h();
                return this;
            }
            this.currentLanguageOptions_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -33;
            onChanged();
            return this;
        }

        public Builder clearDataArtworks() {
            C18026z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> c18026z0 = this.dataArtworksBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23999h();
                return this;
            }
            this.dataArtworks_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -131073;
            onChanged();
            return this;
        }

        public Builder clearIdentifier() {
            this.identifier_ = ContentItemProtobuf.getDefaultInstance().getIdentifier();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearInfo() {
            this.info_ = ContentItemProtobuf.getDefaultInstance().getInfo();
            this.bitField0_ &= -9;
            onChanged();
            return this;
        }

        public Builder clearLyrics() {
            this.bitField0_ &= -65;
            this.lyrics_ = null;
            C17934C0<LyricsItemProtobuf, LyricsItemProtobuf.Builder, LyricsItemProtobufOrBuilder> c17934c0 = this.lyricsBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.lyricsBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearMetadata() {
            this.bitField0_ &= -3;
            this.metadata_ = null;
            C17934C0<ContentItemMetadataProtobuf, ContentItemMetadataProtobuf.Builder, ContentItemMetadataProtobufOrBuilder> c17934c0 = this.metadataBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.metadataBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearParentIdentifier() {
            this.parentIdentifier_ = ContentItemProtobuf.getDefaultInstance().getParentIdentifier();
            this.bitField0_ &= -257;
            onChanged();
            return this;
        }

        public Builder clearQueueIdentifier() {
            this.queueIdentifier_ = ContentItemProtobuf.getDefaultInstance().getQueueIdentifier();
            this.bitField0_ &= -1025;
            onChanged();
            return this;
        }

        public Builder clearRemoteArtworks() {
            C18026z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> c18026z0 = this.remoteArtworksBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23999h();
                return this;
            }
            this.remoteArtworks_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -262145;
            onChanged();
            return this;
        }

        public Builder clearRequestIdentifier() {
            this.requestIdentifier_ = ContentItemProtobuf.getDefaultInstance().getRequestIdentifier();
            this.bitField0_ &= -2049;
            onChanged();
            return this;
        }

        public Builder clearSections() {
            C18026z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> c18026z0 = this.sectionsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23999h();
                return this;
            }
            this.sections_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -129;
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public String getAncestorIdentifier() {
            Object obj = this.ancestorIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.ancestorIdentifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public AbstractC17989h getAncestorIdentifierBytes() {
            Object obj = this.ancestorIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.ancestorIdentifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public AbstractC17989h getArtworkData() {
            return this.artworkData_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public int getArtworkDataHeight() {
            return this.artworkDataHeight_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public int getArtworkDataWidth() {
            return this.artworkDataWidth_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public String getAssociatedParticipantIdentifier() {
            Object obj = this.associatedParticipantIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.associatedParticipantIdentifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public AbstractC17989h getAssociatedParticipantIdentifierBytes() {
            Object obj = this.associatedParticipantIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.associatedParticipantIdentifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public String getAvailableArtworkFormats(int i10) {
            return this.availableArtworkFormats_.get(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public AbstractC17989h getAvailableArtworkFormatsBytes(int i10) {
            return this.availableArtworkFormats_.mo23339t(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public int getAvailableArtworkFormatsCount() {
            return this.availableArtworkFormats_.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public LanguageOptionGroupProtobuf getAvailableLanguageOptions(int i10) {
            C18026z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> c18026z0 = this.availableLanguageOptionsBuilder_;
            return c18026z0 == null ? this.availableLanguageOptions_.get(i10) : (LanguageOptionGroupProtobuf) c18026z0.m24004m(i10, false);
        }

        public LanguageOptionGroupProtobuf.Builder getAvailableLanguageOptionsBuilder(int i10) {
            return (LanguageOptionGroupProtobuf.Builder) getAvailableLanguageOptionsFieldBuilder().m24002k(i10);
        }

        public List<LanguageOptionGroupProtobuf.Builder> getAvailableLanguageOptionsBuilderList() {
            return getAvailableLanguageOptionsFieldBuilder().m24003l();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public int getAvailableLanguageOptionsCount() {
            C18026z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> c18026z0 = this.availableLanguageOptionsBuilder_;
            return c18026z0 == null ? this.availableLanguageOptions_.size() : c18026z0.f57985b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public List<LanguageOptionGroupProtobuf> getAvailableLanguageOptionsList() {
            C18026z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> c18026z0 = this.availableLanguageOptionsBuilder_;
            return c18026z0 == null ? Collections.unmodifiableList(this.availableLanguageOptions_) : c18026z0.m24005n();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public LanguageOptionGroupProtobufOrBuilder getAvailableLanguageOptionsOrBuilder(int i10) {
            C18026z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> c18026z0 = this.availableLanguageOptionsBuilder_;
            return c18026z0 == null ? this.availableLanguageOptions_.get(i10) : (LanguageOptionGroupProtobufOrBuilder) c18026z0.m24006o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public List<? extends LanguageOptionGroupProtobufOrBuilder> getAvailableLanguageOptionsOrBuilderList() {
            C18026z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> c18026z0 = this.availableLanguageOptionsBuilder_;
            return c18026z0 != null ? c18026z0.m24007p() : Collections.unmodifiableList(this.availableLanguageOptions_);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public String getAvailableRemoteArtworkFormats(int i10) {
            return this.availableRemoteArtworkFormats_.get(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public AbstractC17989h getAvailableRemoteArtworkFormatsBytes(int i10) {
            return this.availableRemoteArtworkFormats_.mo23339t(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public int getAvailableRemoteArtworkFormatsCount() {
            return this.availableRemoteArtworkFormats_.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public LanguageOptionProtobuf getCurrentLanguageOptions(int i10) {
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z0 = this.currentLanguageOptionsBuilder_;
            return c18026z0 == null ? this.currentLanguageOptions_.get(i10) : (LanguageOptionProtobuf) c18026z0.m24004m(i10, false);
        }

        public LanguageOptionProtobuf.Builder getCurrentLanguageOptionsBuilder(int i10) {
            return (LanguageOptionProtobuf.Builder) getCurrentLanguageOptionsFieldBuilder().m24002k(i10);
        }

        public List<LanguageOptionProtobuf.Builder> getCurrentLanguageOptionsBuilderList() {
            return getCurrentLanguageOptionsFieldBuilder().m24003l();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public int getCurrentLanguageOptionsCount() {
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z0 = this.currentLanguageOptionsBuilder_;
            return c18026z0 == null ? this.currentLanguageOptions_.size() : c18026z0.f57985b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public List<LanguageOptionProtobuf> getCurrentLanguageOptionsList() {
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z0 = this.currentLanguageOptionsBuilder_;
            return c18026z0 == null ? Collections.unmodifiableList(this.currentLanguageOptions_) : c18026z0.m24005n();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public LanguageOptionProtobufOrBuilder getCurrentLanguageOptionsOrBuilder(int i10) {
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z0 = this.currentLanguageOptionsBuilder_;
            return c18026z0 == null ? this.currentLanguageOptions_.get(i10) : (LanguageOptionProtobufOrBuilder) c18026z0.m24006o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public List<? extends LanguageOptionProtobufOrBuilder> getCurrentLanguageOptionsOrBuilderList() {
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z0 = this.currentLanguageOptionsBuilder_;
            return c18026z0 != null ? c18026z0.m24007p() : Collections.unmodifiableList(this.currentLanguageOptions_);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public DataArtworkProtobuf getDataArtworks(int i10) {
            C18026z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> c18026z0 = this.dataArtworksBuilder_;
            return c18026z0 == null ? this.dataArtworks_.get(i10) : (DataArtworkProtobuf) c18026z0.m24004m(i10, false);
        }

        public DataArtworkProtobuf.Builder getDataArtworksBuilder(int i10) {
            return (DataArtworkProtobuf.Builder) getDataArtworksFieldBuilder().m24002k(i10);
        }

        public List<DataArtworkProtobuf.Builder> getDataArtworksBuilderList() {
            return getDataArtworksFieldBuilder().m24003l();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public int getDataArtworksCount() {
            C18026z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> c18026z0 = this.dataArtworksBuilder_;
            return c18026z0 == null ? this.dataArtworks_.size() : c18026z0.f57985b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public List<DataArtworkProtobuf> getDataArtworksList() {
            C18026z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> c18026z0 = this.dataArtworksBuilder_;
            return c18026z0 == null ? Collections.unmodifiableList(this.dataArtworks_) : c18026z0.m24005n();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public DataArtworkProtobufOrBuilder getDataArtworksOrBuilder(int i10) {
            C18026z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> c18026z0 = this.dataArtworksBuilder_;
            return c18026z0 == null ? this.dataArtworks_.get(i10) : (DataArtworkProtobufOrBuilder) c18026z0.m24006o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public List<? extends DataArtworkProtobufOrBuilder> getDataArtworksOrBuilderList() {
            C18026z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> c18026z0 = this.dataArtworksBuilder_;
            return c18026z0 != null ? c18026z0.m24007p() : Collections.unmodifiableList(this.dataArtworks_);
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRContentItemProto.internal_static_ContentItemProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public String getIdentifier() {
            Object obj = this.identifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.identifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public AbstractC17989h getIdentifierBytes() {
            Object obj = this.identifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.identifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public String getInfo() {
            Object obj = this.info_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.info_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public AbstractC17989h getInfoBytes() {
            Object obj = this.info_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.info_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public LyricsItemProtobuf getLyrics() {
            C17934C0<LyricsItemProtobuf, LyricsItemProtobuf.Builder, LyricsItemProtobufOrBuilder> c17934c0 = this.lyricsBuilder_;
            if (c17934c0 != null) {
                return (LyricsItemProtobuf) c17934c0.m23149e();
            }
            LyricsItemProtobuf lyricsItemProtobuf = this.lyrics_;
            return lyricsItemProtobuf == null ? LyricsItemProtobuf.getDefaultInstance() : lyricsItemProtobuf;
        }

        public LyricsItemProtobuf.Builder getLyricsBuilder() {
            this.bitField0_ |= 64;
            onChanged();
            return (LyricsItemProtobuf.Builder) getLyricsFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public LyricsItemProtobufOrBuilder getLyricsOrBuilder() {
            C17934C0<LyricsItemProtobuf, LyricsItemProtobuf.Builder, LyricsItemProtobufOrBuilder> c17934c0 = this.lyricsBuilder_;
            if (c17934c0 != null) {
                return (LyricsItemProtobufOrBuilder) c17934c0.m23150f();
            }
            LyricsItemProtobuf lyricsItemProtobuf = this.lyrics_;
            return lyricsItemProtobuf == null ? LyricsItemProtobuf.getDefaultInstance() : lyricsItemProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public ContentItemMetadataProtobuf getMetadata() {
            C17934C0<ContentItemMetadataProtobuf, ContentItemMetadataProtobuf.Builder, ContentItemMetadataProtobufOrBuilder> c17934c0 = this.metadataBuilder_;
            if (c17934c0 != null) {
                return (ContentItemMetadataProtobuf) c17934c0.m23149e();
            }
            ContentItemMetadataProtobuf contentItemMetadataProtobuf = this.metadata_;
            return contentItemMetadataProtobuf == null ? ContentItemMetadataProtobuf.getDefaultInstance() : contentItemMetadataProtobuf;
        }

        public ContentItemMetadataProtobuf.Builder getMetadataBuilder() {
            this.bitField0_ |= 2;
            onChanged();
            return (ContentItemMetadataProtobuf.Builder) getMetadataFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public ContentItemMetadataProtobufOrBuilder getMetadataOrBuilder() {
            C17934C0<ContentItemMetadataProtobuf, ContentItemMetadataProtobuf.Builder, ContentItemMetadataProtobufOrBuilder> c17934c0 = this.metadataBuilder_;
            if (c17934c0 != null) {
                return (ContentItemMetadataProtobufOrBuilder) c17934c0.m23150f();
            }
            ContentItemMetadataProtobuf contentItemMetadataProtobuf = this.metadata_;
            return contentItemMetadataProtobuf == null ? ContentItemMetadataProtobuf.getDefaultInstance() : contentItemMetadataProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public String getParentIdentifier() {
            Object obj = this.parentIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.parentIdentifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public AbstractC17989h getParentIdentifierBytes() {
            Object obj = this.parentIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.parentIdentifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public String getQueueIdentifier() {
            Object obj = this.queueIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.queueIdentifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public AbstractC17989h getQueueIdentifierBytes() {
            Object obj = this.queueIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.queueIdentifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public RemoteArtworkProtobuf getRemoteArtworks(int i10) {
            C18026z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> c18026z0 = this.remoteArtworksBuilder_;
            return c18026z0 == null ? this.remoteArtworks_.get(i10) : (RemoteArtworkProtobuf) c18026z0.m24004m(i10, false);
        }

        public RemoteArtworkProtobuf.Builder getRemoteArtworksBuilder(int i10) {
            return (RemoteArtworkProtobuf.Builder) getRemoteArtworksFieldBuilder().m24002k(i10);
        }

        public List<RemoteArtworkProtobuf.Builder> getRemoteArtworksBuilderList() {
            return getRemoteArtworksFieldBuilder().m24003l();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public int getRemoteArtworksCount() {
            C18026z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> c18026z0 = this.remoteArtworksBuilder_;
            return c18026z0 == null ? this.remoteArtworks_.size() : c18026z0.f57985b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public List<RemoteArtworkProtobuf> getRemoteArtworksList() {
            C18026z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> c18026z0 = this.remoteArtworksBuilder_;
            return c18026z0 == null ? Collections.unmodifiableList(this.remoteArtworks_) : c18026z0.m24005n();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public RemoteArtworkProtobufOrBuilder getRemoteArtworksOrBuilder(int i10) {
            C18026z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> c18026z0 = this.remoteArtworksBuilder_;
            return c18026z0 == null ? this.remoteArtworks_.get(i10) : (RemoteArtworkProtobufOrBuilder) c18026z0.m24006o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public List<? extends RemoteArtworkProtobufOrBuilder> getRemoteArtworksOrBuilderList() {
            C18026z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> c18026z0 = this.remoteArtworksBuilder_;
            return c18026z0 != null ? c18026z0.m24007p() : Collections.unmodifiableList(this.remoteArtworks_);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public String getRequestIdentifier() {
            Object obj = this.requestIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.requestIdentifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public AbstractC17989h getRequestIdentifierBytes() {
            Object obj = this.requestIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.requestIdentifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public ContentItemProtobuf getSections(int i10) {
            C18026z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> c18026z0 = this.sectionsBuilder_;
            return c18026z0 == null ? this.sections_.get(i10) : (ContentItemProtobuf) c18026z0.m24004m(i10, false);
        }

        public Builder getSectionsBuilder(int i10) {
            return (Builder) getSectionsFieldBuilder().m24002k(i10);
        }

        public List<Builder> getSectionsBuilderList() {
            return getSectionsFieldBuilder().m24003l();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public int getSectionsCount() {
            C18026z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> c18026z0 = this.sectionsBuilder_;
            return c18026z0 == null ? this.sections_.size() : c18026z0.f57985b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public List<ContentItemProtobuf> getSectionsList() {
            C18026z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> c18026z0 = this.sectionsBuilder_;
            return c18026z0 == null ? Collections.unmodifiableList(this.sections_) : c18026z0.m24005n();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public ContentItemProtobufOrBuilder getSectionsOrBuilder(int i10) {
            C18026z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> c18026z0 = this.sectionsBuilder_;
            return c18026z0 == null ? this.sections_.get(i10) : (ContentItemProtobufOrBuilder) c18026z0.m24006o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public List<? extends ContentItemProtobufOrBuilder> getSectionsOrBuilderList() {
            C18026z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> c18026z0 = this.sectionsBuilder_;
            return c18026z0 != null ? c18026z0.m24007p() : Collections.unmodifiableList(this.sections_);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public boolean hasAncestorIdentifier() {
            return (this.bitField0_ & 512) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public boolean hasArtworkData() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public boolean hasArtworkDataHeight() {
            return (this.bitField0_ & C16311C.ROLE_FLAG_EASY_TO_READ) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public boolean hasArtworkDataWidth() {
            return (this.bitField0_ & 4096) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public boolean hasAssociatedParticipantIdentifier() {
            return (this.bitField0_ & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public boolean hasIdentifier() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public boolean hasInfo() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public boolean hasLyrics() {
            return (this.bitField0_ & 64) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public boolean hasMetadata() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public boolean hasParentIdentifier() {
            return (this.bitField0_ & 256) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public boolean hasQueueIdentifier() {
            return (this.bitField0_ & 1024) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public boolean hasRequestIdentifier() {
            return (this.bitField0_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRContentItemProto.internal_static_ContentItemProtobuf_fieldAccessorTable;
            fVar.m23256c(ContentItemProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeLyrics(LyricsItemProtobuf lyricsItemProtobuf) {
            LyricsItemProtobuf lyricsItemProtobuf2;
            C17934C0<LyricsItemProtobuf, LyricsItemProtobuf.Builder, LyricsItemProtobufOrBuilder> c17934c0 = this.lyricsBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(lyricsItemProtobuf);
            } else if ((this.bitField0_ & 64) == 0 || (lyricsItemProtobuf2 = this.lyrics_) == null || lyricsItemProtobuf2 == LyricsItemProtobuf.getDefaultInstance()) {
                this.lyrics_ = lyricsItemProtobuf;
            } else {
                getLyricsBuilder().mergeFrom(lyricsItemProtobuf);
            }
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder mergeMetadata(ContentItemMetadataProtobuf contentItemMetadataProtobuf) {
            ContentItemMetadataProtobuf contentItemMetadataProtobuf2;
            C17934C0<ContentItemMetadataProtobuf, ContentItemMetadataProtobuf.Builder, ContentItemMetadataProtobufOrBuilder> c17934c0 = this.metadataBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(contentItemMetadataProtobuf);
            } else if ((this.bitField0_ & 2) == 0 || (contentItemMetadataProtobuf2 = this.metadata_) == null || contentItemMetadataProtobuf2 == ContentItemMetadataProtobuf.getDefaultInstance()) {
                this.metadata_ = contentItemMetadataProtobuf;
            } else {
                getMetadataBuilder().mergeFrom(contentItemMetadataProtobuf);
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder removeAvailableLanguageOptions(int i10) {
            C18026z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> c18026z0 = this.availableLanguageOptionsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24010s(i10);
                return this;
            }
            ensureAvailableLanguageOptionsIsMutable();
            this.availableLanguageOptions_.remove(i10);
            onChanged();
            return this;
        }

        public Builder removeCurrentLanguageOptions(int i10) {
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z0 = this.currentLanguageOptionsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24010s(i10);
                return this;
            }
            ensureCurrentLanguageOptionsIsMutable();
            this.currentLanguageOptions_.remove(i10);
            onChanged();
            return this;
        }

        public Builder removeDataArtworks(int i10) {
            C18026z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> c18026z0 = this.dataArtworksBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24010s(i10);
                return this;
            }
            ensureDataArtworksIsMutable();
            this.dataArtworks_.remove(i10);
            onChanged();
            return this;
        }

        public Builder removeRemoteArtworks(int i10) {
            C18026z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> c18026z0 = this.remoteArtworksBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24010s(i10);
                return this;
            }
            ensureRemoteArtworksIsMutable();
            this.remoteArtworks_.remove(i10);
            onChanged();
            return this;
        }

        public Builder removeSections(int i10) {
            C18026z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> c18026z0 = this.sectionsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24010s(i10);
                return this;
            }
            ensureSectionsIsMutable();
            this.sections_.remove(i10);
            onChanged();
            return this;
        }

        public Builder setAncestorIdentifier(String str) {
            str.getClass();
            this.ancestorIdentifier_ = str;
            this.bitField0_ |= 512;
            onChanged();
            return this;
        }

        public Builder setAncestorIdentifierBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.ancestorIdentifier_ = abstractC17989h;
            this.bitField0_ |= 512;
            onChanged();
            return this;
        }

        public Builder setArtworkData(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.artworkData_ = abstractC17989h;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setArtworkDataHeight(int i10) {
            this.artworkDataHeight_ = i10;
            this.bitField0_ |= C16311C.ROLE_FLAG_EASY_TO_READ;
            onChanged();
            return this;
        }

        public Builder setArtworkDataWidth(int i10) {
            this.artworkDataWidth_ = i10;
            this.bitField0_ |= 4096;
            onChanged();
            return this;
        }

        public Builder setAssociatedParticipantIdentifier(String str) {
            str.getClass();
            this.associatedParticipantIdentifier_ = str;
            this.bitField0_ |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            onChanged();
            return this;
        }

        public Builder setAssociatedParticipantIdentifierBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.associatedParticipantIdentifier_ = abstractC17989h;
            this.bitField0_ |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            onChanged();
            return this;
        }

        public Builder setAvailableArtworkFormats(int i10, String str) {
            str.getClass();
            ensureAvailableArtworkFormatsIsMutable();
            this.availableArtworkFormats_.set(i10, str);
            onChanged();
            return this;
        }

        public Builder setAvailableLanguageOptions(int i10, LanguageOptionGroupProtobuf languageOptionGroupProtobuf) {
            C18026z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> c18026z0 = this.availableLanguageOptionsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24011t(i10, languageOptionGroupProtobuf);
                return this;
            }
            languageOptionGroupProtobuf.getClass();
            ensureAvailableLanguageOptionsIsMutable();
            this.availableLanguageOptions_.set(i10, languageOptionGroupProtobuf);
            onChanged();
            return this;
        }

        public Builder setAvailableRemoteArtworkFormats(int i10, String str) {
            str.getClass();
            ensureAvailableRemoteArtworkFormatsIsMutable();
            this.availableRemoteArtworkFormats_.set(i10, str);
            onChanged();
            return this;
        }

        public Builder setCurrentLanguageOptions(int i10, LanguageOptionProtobuf languageOptionProtobuf) {
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z0 = this.currentLanguageOptionsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24011t(i10, languageOptionProtobuf);
                return this;
            }
            languageOptionProtobuf.getClass();
            ensureCurrentLanguageOptionsIsMutable();
            this.currentLanguageOptions_.set(i10, languageOptionProtobuf);
            onChanged();
            return this;
        }

        public Builder setDataArtworks(int i10, DataArtworkProtobuf dataArtworkProtobuf) {
            C18026z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> c18026z0 = this.dataArtworksBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24011t(i10, dataArtworkProtobuf);
                return this;
            }
            dataArtworkProtobuf.getClass();
            ensureDataArtworksIsMutable();
            this.dataArtworks_.set(i10, dataArtworkProtobuf);
            onChanged();
            return this;
        }

        public Builder setIdentifier(String str) {
            str.getClass();
            this.identifier_ = str;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setIdentifierBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.identifier_ = abstractC17989h;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setInfo(String str) {
            str.getClass();
            this.info_ = str;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setInfoBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.info_ = abstractC17989h;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setLyrics(LyricsItemProtobuf lyricsItemProtobuf) {
            C17934C0<LyricsItemProtobuf, LyricsItemProtobuf.Builder, LyricsItemProtobufOrBuilder> c17934c0 = this.lyricsBuilder_;
            if (c17934c0 == null) {
                lyricsItemProtobuf.getClass();
                this.lyrics_ = lyricsItemProtobuf;
            } else {
                c17934c0.m23153i(lyricsItemProtobuf);
            }
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setMetadata(ContentItemMetadataProtobuf contentItemMetadataProtobuf) {
            C17934C0<ContentItemMetadataProtobuf, ContentItemMetadataProtobuf.Builder, ContentItemMetadataProtobufOrBuilder> c17934c0 = this.metadataBuilder_;
            if (c17934c0 == null) {
                contentItemMetadataProtobuf.getClass();
                this.metadata_ = contentItemMetadataProtobuf;
            } else {
                c17934c0.m23153i(contentItemMetadataProtobuf);
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setParentIdentifier(String str) {
            str.getClass();
            this.parentIdentifier_ = str;
            this.bitField0_ |= 256;
            onChanged();
            return this;
        }

        public Builder setParentIdentifierBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.parentIdentifier_ = abstractC17989h;
            this.bitField0_ |= 256;
            onChanged();
            return this;
        }

        public Builder setQueueIdentifier(String str) {
            str.getClass();
            this.queueIdentifier_ = str;
            this.bitField0_ |= 1024;
            onChanged();
            return this;
        }

        public Builder setQueueIdentifierBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.queueIdentifier_ = abstractC17989h;
            this.bitField0_ |= 1024;
            onChanged();
            return this;
        }

        public Builder setRemoteArtworks(int i10, RemoteArtworkProtobuf remoteArtworkProtobuf) {
            C18026z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> c18026z0 = this.remoteArtworksBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24011t(i10, remoteArtworkProtobuf);
                return this;
            }
            remoteArtworkProtobuf.getClass();
            ensureRemoteArtworksIsMutable();
            this.remoteArtworks_.set(i10, remoteArtworkProtobuf);
            onChanged();
            return this;
        }

        public Builder setRequestIdentifier(String str) {
            str.getClass();
            this.requestIdentifier_ = str;
            this.bitField0_ |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            onChanged();
            return this;
        }

        public Builder setRequestIdentifierBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.requestIdentifier_ = abstractC17989h;
            this.bitField0_ |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            onChanged();
            return this;
        }

        public Builder setSections(int i10, ContentItemProtobuf contentItemProtobuf) {
            C18026z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> c18026z0 = this.sectionsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24011t(i10, contentItemProtobuf);
                return this;
            }
            contentItemProtobuf.getClass();
            ensureSectionsIsMutable();
            this.sections_.set(i10, contentItemProtobuf);
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public InterfaceC18020w0 getAvailableArtworkFormatsList() {
            return this.availableArtworkFormats_.mo23338o();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public InterfaceC18020w0 getAvailableRemoteArtworkFormatsList() {
            return this.availableRemoteArtworkFormats_.mo23338o();
        }

        private Builder() {
            this.identifier_ = "";
            this.artworkData_ = AbstractC17989h.f57332b;
            this.info_ = "";
            List list = Collections.EMPTY_LIST;
            this.availableLanguageOptions_ = list;
            this.currentLanguageOptions_ = list;
            this.sections_ = list;
            this.parentIdentifier_ = "";
            this.ancestorIdentifier_ = "";
            this.queueIdentifier_ = "";
            this.requestIdentifier_ = "";
            this.associatedParticipantIdentifier_ = "";
            C17959P c17959p = C17959P.f57279c;
            this.availableArtworkFormats_ = c17959p;
            this.availableRemoteArtworkFormats_ = c17959p;
            this.dataArtworks_ = list;
            this.remoteArtworks_ = list;
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public ContentItemProtobuf build() {
            ContentItemProtobuf contentItemProtobufBuildPartial = buildPartial();
            if (contentItemProtobufBuildPartial.isInitialized()) {
                return contentItemProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) contentItemProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public ContentItemProtobuf buildPartial() {
            ContentItemProtobuf contentItemProtobuf = new ContentItemProtobuf(this);
            buildPartialRepeatedFields(contentItemProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(contentItemProtobuf);
            }
            onBuilt();
            return contentItemProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public ContentItemProtobuf getDefaultInstanceForType() {
            return ContentItemProtobuf.getDefaultInstance();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder setField(C18007q.g gVar, Object obj) {
            return (Builder) super.setField(gVar, obj);
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public Builder mo32336setRepeatedField(C18007q.g gVar, int i10, Object obj) {
            return (Builder) super.mo32336setRepeatedField(gVar, i10, obj);
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public final Builder setUnknownFields(C17954M0 c17954m0) {
            return (Builder) super.setUnknownFields(c17954m0);
        }

        public LanguageOptionGroupProtobuf.Builder addAvailableLanguageOptionsBuilder(int i10) {
            return (LanguageOptionGroupProtobuf.Builder) getAvailableLanguageOptionsFieldBuilder().m23994c(i10, LanguageOptionGroupProtobuf.getDefaultInstance());
        }

        public LanguageOptionProtobuf.Builder addCurrentLanguageOptionsBuilder(int i10) {
            return (LanguageOptionProtobuf.Builder) getCurrentLanguageOptionsFieldBuilder().m23994c(i10, LanguageOptionProtobuf.getDefaultInstance());
        }

        public DataArtworkProtobuf.Builder addDataArtworksBuilder(int i10) {
            return (DataArtworkProtobuf.Builder) getDataArtworksFieldBuilder().m23994c(i10, DataArtworkProtobuf.getDefaultInstance());
        }

        public RemoteArtworkProtobuf.Builder addRemoteArtworksBuilder(int i10) {
            return (RemoteArtworkProtobuf.Builder) getRemoteArtworksFieldBuilder().m23994c(i10, RemoteArtworkProtobuf.getDefaultInstance());
        }

        public Builder addSectionsBuilder(int i10) {
            return (Builder) getSectionsFieldBuilder().m23994c(i10, ContentItemProtobuf.getDefaultInstance());
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: clearOneof */
        public Builder mo32333clearOneof(C18007q.k kVar) {
            return (Builder) super.mo32333clearOneof(kVar);
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public final Builder mo32335mergeUnknownFields(C17954M0 c17954m0) {
            return (Builder) super.mo32335mergeUnknownFields(c17954m0);
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: clear */
        public Builder mo32332clear() {
            super.mo32332clear();
            this.bitField0_ = 0;
            this.identifier_ = "";
            this.metadata_ = null;
            C17934C0<ContentItemMetadataProtobuf, ContentItemMetadataProtobuf.Builder, ContentItemMetadataProtobufOrBuilder> c17934c0 = this.metadataBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.metadataBuilder_ = null;
            }
            this.artworkData_ = AbstractC17989h.f57332b;
            this.info_ = "";
            C18026z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> c18026z0 = this.availableLanguageOptionsBuilder_;
            if (c18026z0 == null) {
                this.availableLanguageOptions_ = Collections.EMPTY_LIST;
            } else {
                this.availableLanguageOptions_ = null;
                c18026z0.m23999h();
            }
            this.bitField0_ &= -17;
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z1 = this.currentLanguageOptionsBuilder_;
            if (c18026z1 == null) {
                this.currentLanguageOptions_ = Collections.EMPTY_LIST;
            } else {
                this.currentLanguageOptions_ = null;
                c18026z1.m23999h();
            }
            this.bitField0_ &= -33;
            this.lyrics_ = null;
            C17934C0<LyricsItemProtobuf, LyricsItemProtobuf.Builder, LyricsItemProtobufOrBuilder> c17934c1 = this.lyricsBuilder_;
            if (c17934c1 != null) {
                c17934c1.f57109a = null;
                this.lyricsBuilder_ = null;
            }
            C18026z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> c18026z2 = this.sectionsBuilder_;
            if (c18026z2 == null) {
                this.sections_ = Collections.EMPTY_LIST;
            } else {
                this.sections_ = null;
                c18026z2.m23999h();
            }
            int i10 = this.bitField0_;
            this.bitField0_ = i10 & (-129);
            this.parentIdentifier_ = "";
            this.ancestorIdentifier_ = "";
            this.queueIdentifier_ = "";
            this.requestIdentifier_ = "";
            this.artworkDataWidth_ = 0;
            this.artworkDataHeight_ = 0;
            this.associatedParticipantIdentifier_ = "";
            C17959P c17959p = C17959P.f57279c;
            this.availableArtworkFormats_ = c17959p;
            this.availableRemoteArtworkFormats_ = c17959p;
            this.bitField0_ = (-98433) & i10;
            C18026z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> c18026z3 = this.dataArtworksBuilder_;
            if (c18026z3 == null) {
                this.dataArtworks_ = Collections.EMPTY_LIST;
            } else {
                this.dataArtworks_ = null;
                c18026z3.m23999h();
            }
            this.bitField0_ &= -131073;
            C18026z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> c18026z4 = this.remoteArtworksBuilder_;
            if (c18026z4 == null) {
                this.remoteArtworks_ = Collections.EMPTY_LIST;
            } else {
                this.remoteArtworks_ = null;
                c18026z4.m23999h();
            }
            this.bitField0_ &= -262145;
            return this;
        }

        public Builder addAvailableLanguageOptions(int i10, LanguageOptionGroupProtobuf languageOptionGroupProtobuf) {
            C18026z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> c18026z0 = this.availableLanguageOptionsBuilder_;
            if (c18026z0 == null) {
                languageOptionGroupProtobuf.getClass();
                ensureAvailableLanguageOptionsIsMutable();
                this.availableLanguageOptions_.add(i10, languageOptionGroupProtobuf);
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, languageOptionGroupProtobuf);
            return this;
        }

        public Builder addCurrentLanguageOptions(int i10, LanguageOptionProtobuf languageOptionProtobuf) {
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z0 = this.currentLanguageOptionsBuilder_;
            if (c18026z0 == null) {
                languageOptionProtobuf.getClass();
                ensureCurrentLanguageOptionsIsMutable();
                this.currentLanguageOptions_.add(i10, languageOptionProtobuf);
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, languageOptionProtobuf);
            return this;
        }

        public Builder addDataArtworks(int i10, DataArtworkProtobuf dataArtworkProtobuf) {
            C18026z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> c18026z0 = this.dataArtworksBuilder_;
            if (c18026z0 == null) {
                dataArtworkProtobuf.getClass();
                ensureDataArtworksIsMutable();
                this.dataArtworks_.add(i10, dataArtworkProtobuf);
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, dataArtworkProtobuf);
            return this;
        }

        public Builder addRemoteArtworks(int i10, RemoteArtworkProtobuf remoteArtworkProtobuf) {
            C18026z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> c18026z0 = this.remoteArtworksBuilder_;
            if (c18026z0 == null) {
                remoteArtworkProtobuf.getClass();
                ensureRemoteArtworksIsMutable();
                this.remoteArtworks_.add(i10, remoteArtworkProtobuf);
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, remoteArtworkProtobuf);
            return this;
        }

        public Builder addSections(int i10, ContentItemProtobuf contentItemProtobuf) {
            C18026z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> c18026z0 = this.sectionsBuilder_;
            if (c18026z0 == null) {
                contentItemProtobuf.getClass();
                ensureSectionsIsMutable();
                this.sections_.add(i10, contentItemProtobuf);
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, contentItemProtobuf);
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof ContentItemProtobuf) {
                return mergeFrom((ContentItemProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setAvailableLanguageOptions(int i10, LanguageOptionGroupProtobuf.Builder builder) {
            C18026z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> c18026z0 = this.availableLanguageOptionsBuilder_;
            if (c18026z0 == null) {
                ensureAvailableLanguageOptionsIsMutable();
                this.availableLanguageOptions_.set(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m24011t(i10, builder.build());
            return this;
        }

        public Builder setCurrentLanguageOptions(int i10, LanguageOptionProtobuf.Builder builder) {
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z0 = this.currentLanguageOptionsBuilder_;
            if (c18026z0 == null) {
                ensureCurrentLanguageOptionsIsMutable();
                this.currentLanguageOptions_.set(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m24011t(i10, builder.build());
            return this;
        }

        public Builder setDataArtworks(int i10, DataArtworkProtobuf.Builder builder) {
            C18026z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> c18026z0 = this.dataArtworksBuilder_;
            if (c18026z0 == null) {
                ensureDataArtworksIsMutable();
                this.dataArtworks_.set(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m24011t(i10, builder.build());
            return this;
        }

        public Builder setLyrics(LyricsItemProtobuf.Builder builder) {
            C17934C0<LyricsItemProtobuf, LyricsItemProtobuf.Builder, LyricsItemProtobufOrBuilder> c17934c0 = this.lyricsBuilder_;
            if (c17934c0 == null) {
                this.lyrics_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setMetadata(ContentItemMetadataProtobuf.Builder builder) {
            C17934C0<ContentItemMetadataProtobuf, ContentItemMetadataProtobuf.Builder, ContentItemMetadataProtobufOrBuilder> c17934c0 = this.metadataBuilder_;
            if (c17934c0 == null) {
                this.metadata_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setRemoteArtworks(int i10, RemoteArtworkProtobuf.Builder builder) {
            C18026z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> c18026z0 = this.remoteArtworksBuilder_;
            if (c18026z0 == null) {
                ensureRemoteArtworksIsMutable();
                this.remoteArtworks_.set(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m24011t(i10, builder.build());
            return this;
        }

        public Builder setSections(int i10, Builder builder) {
            C18026z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> c18026z0 = this.sectionsBuilder_;
            if (c18026z0 == null) {
                ensureSectionsIsMutable();
                this.sections_.set(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m24011t(i10, builder.build());
            return this;
        }

        public Builder mergeFrom(ContentItemProtobuf contentItemProtobuf) {
            if (contentItemProtobuf == ContentItemProtobuf.getDefaultInstance()) {
                return this;
            }
            if (contentItemProtobuf.hasIdentifier()) {
                this.identifier_ = contentItemProtobuf.identifier_;
                this.bitField0_ |= 1;
                onChanged();
            }
            if (contentItemProtobuf.hasMetadata()) {
                mergeMetadata(contentItemProtobuf.getMetadata());
            }
            if (contentItemProtobuf.hasArtworkData()) {
                setArtworkData(contentItemProtobuf.getArtworkData());
            }
            if (contentItemProtobuf.hasInfo()) {
                this.info_ = contentItemProtobuf.info_;
                this.bitField0_ |= 8;
                onChanged();
            }
            if (this.availableLanguageOptionsBuilder_ == null) {
                if (!contentItemProtobuf.availableLanguageOptions_.isEmpty()) {
                    if (this.availableLanguageOptions_.isEmpty()) {
                        this.availableLanguageOptions_ = contentItemProtobuf.availableLanguageOptions_;
                        this.bitField0_ &= -17;
                    } else {
                        ensureAvailableLanguageOptionsIsMutable();
                        this.availableLanguageOptions_.addAll(contentItemProtobuf.availableLanguageOptions_);
                    }
                    onChanged();
                }
            } else if (!contentItemProtobuf.availableLanguageOptions_.isEmpty()) {
                if (!this.availableLanguageOptionsBuilder_.f57985b.isEmpty()) {
                    this.availableLanguageOptionsBuilder_.m23993b(contentItemProtobuf.availableLanguageOptions_);
                } else {
                    this.availableLanguageOptionsBuilder_.f57984a = null;
                    this.availableLanguageOptionsBuilder_ = null;
                    this.availableLanguageOptions_ = contentItemProtobuf.availableLanguageOptions_;
                    this.bitField0_ &= -17;
                    this.availableLanguageOptionsBuilder_ = AbstractC17945I.alwaysUseFieldBuilders ? getAvailableLanguageOptionsFieldBuilder() : null;
                }
            }
            if (this.currentLanguageOptionsBuilder_ == null) {
                if (!contentItemProtobuf.currentLanguageOptions_.isEmpty()) {
                    if (this.currentLanguageOptions_.isEmpty()) {
                        this.currentLanguageOptions_ = contentItemProtobuf.currentLanguageOptions_;
                        this.bitField0_ &= -33;
                    } else {
                        ensureCurrentLanguageOptionsIsMutable();
                        this.currentLanguageOptions_.addAll(contentItemProtobuf.currentLanguageOptions_);
                    }
                    onChanged();
                }
            } else if (!contentItemProtobuf.currentLanguageOptions_.isEmpty()) {
                if (!this.currentLanguageOptionsBuilder_.f57985b.isEmpty()) {
                    this.currentLanguageOptionsBuilder_.m23993b(contentItemProtobuf.currentLanguageOptions_);
                } else {
                    this.currentLanguageOptionsBuilder_.f57984a = null;
                    this.currentLanguageOptionsBuilder_ = null;
                    this.currentLanguageOptions_ = contentItemProtobuf.currentLanguageOptions_;
                    this.bitField0_ &= -33;
                    this.currentLanguageOptionsBuilder_ = AbstractC17945I.alwaysUseFieldBuilders ? getCurrentLanguageOptionsFieldBuilder() : null;
                }
            }
            if (contentItemProtobuf.hasLyrics()) {
                mergeLyrics(contentItemProtobuf.getLyrics());
            }
            if (this.sectionsBuilder_ == null) {
                if (!contentItemProtobuf.sections_.isEmpty()) {
                    if (this.sections_.isEmpty()) {
                        this.sections_ = contentItemProtobuf.sections_;
                        this.bitField0_ &= -129;
                    } else {
                        ensureSectionsIsMutable();
                        this.sections_.addAll(contentItemProtobuf.sections_);
                    }
                    onChanged();
                }
            } else if (!contentItemProtobuf.sections_.isEmpty()) {
                if (!this.sectionsBuilder_.f57985b.isEmpty()) {
                    this.sectionsBuilder_.m23993b(contentItemProtobuf.sections_);
                } else {
                    this.sectionsBuilder_.f57984a = null;
                    this.sectionsBuilder_ = null;
                    this.sections_ = contentItemProtobuf.sections_;
                    this.bitField0_ &= -129;
                    this.sectionsBuilder_ = AbstractC17945I.alwaysUseFieldBuilders ? getSectionsFieldBuilder() : null;
                }
            }
            if (contentItemProtobuf.hasParentIdentifier()) {
                this.parentIdentifier_ = contentItemProtobuf.parentIdentifier_;
                this.bitField0_ |= 256;
                onChanged();
            }
            if (contentItemProtobuf.hasAncestorIdentifier()) {
                this.ancestorIdentifier_ = contentItemProtobuf.ancestorIdentifier_;
                this.bitField0_ |= 512;
                onChanged();
            }
            if (contentItemProtobuf.hasQueueIdentifier()) {
                this.queueIdentifier_ = contentItemProtobuf.queueIdentifier_;
                this.bitField0_ |= 1024;
                onChanged();
            }
            if (contentItemProtobuf.hasRequestIdentifier()) {
                this.requestIdentifier_ = contentItemProtobuf.requestIdentifier_;
                this.bitField0_ |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                onChanged();
            }
            if (contentItemProtobuf.hasArtworkDataWidth()) {
                setArtworkDataWidth(contentItemProtobuf.getArtworkDataWidth());
            }
            if (contentItemProtobuf.hasArtworkDataHeight()) {
                setArtworkDataHeight(contentItemProtobuf.getArtworkDataHeight());
            }
            if (contentItemProtobuf.hasAssociatedParticipantIdentifier()) {
                this.associatedParticipantIdentifier_ = contentItemProtobuf.associatedParticipantIdentifier_;
                this.bitField0_ |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                onChanged();
            }
            if (!contentItemProtobuf.availableArtworkFormats_.isEmpty()) {
                if (this.availableArtworkFormats_.isEmpty()) {
                    this.availableArtworkFormats_ = contentItemProtobuf.availableArtworkFormats_;
                    this.bitField0_ &= -32769;
                } else {
                    ensureAvailableArtworkFormatsIsMutable();
                    this.availableArtworkFormats_.addAll(contentItemProtobuf.availableArtworkFormats_);
                }
                onChanged();
            }
            if (!contentItemProtobuf.availableRemoteArtworkFormats_.isEmpty()) {
                if (this.availableRemoteArtworkFormats_.isEmpty()) {
                    this.availableRemoteArtworkFormats_ = contentItemProtobuf.availableRemoteArtworkFormats_;
                    this.bitField0_ &= -65537;
                } else {
                    ensureAvailableRemoteArtworkFormatsIsMutable();
                    this.availableRemoteArtworkFormats_.addAll(contentItemProtobuf.availableRemoteArtworkFormats_);
                }
                onChanged();
            }
            if (this.dataArtworksBuilder_ == null) {
                if (!contentItemProtobuf.dataArtworks_.isEmpty()) {
                    if (this.dataArtworks_.isEmpty()) {
                        this.dataArtworks_ = contentItemProtobuf.dataArtworks_;
                        this.bitField0_ &= -131073;
                    } else {
                        ensureDataArtworksIsMutable();
                        this.dataArtworks_.addAll(contentItemProtobuf.dataArtworks_);
                    }
                    onChanged();
                }
            } else if (!contentItemProtobuf.dataArtworks_.isEmpty()) {
                if (!this.dataArtworksBuilder_.f57985b.isEmpty()) {
                    this.dataArtworksBuilder_.m23993b(contentItemProtobuf.dataArtworks_);
                } else {
                    this.dataArtworksBuilder_.f57984a = null;
                    this.dataArtworksBuilder_ = null;
                    this.dataArtworks_ = contentItemProtobuf.dataArtworks_;
                    this.bitField0_ &= -131073;
                    this.dataArtworksBuilder_ = AbstractC17945I.alwaysUseFieldBuilders ? getDataArtworksFieldBuilder() : null;
                }
            }
            if (this.remoteArtworksBuilder_ == null) {
                if (!contentItemProtobuf.remoteArtworks_.isEmpty()) {
                    if (this.remoteArtworks_.isEmpty()) {
                        this.remoteArtworks_ = contentItemProtobuf.remoteArtworks_;
                        this.bitField0_ &= -262145;
                    } else {
                        ensureRemoteArtworksIsMutable();
                        this.remoteArtworks_.addAll(contentItemProtobuf.remoteArtworks_);
                    }
                    onChanged();
                }
            } else if (!contentItemProtobuf.remoteArtworks_.isEmpty()) {
                if (!this.remoteArtworksBuilder_.f57985b.isEmpty()) {
                    this.remoteArtworksBuilder_.m23993b(contentItemProtobuf.remoteArtworks_);
                } else {
                    this.remoteArtworksBuilder_.f57984a = null;
                    this.remoteArtworksBuilder_ = null;
                    this.remoteArtworks_ = contentItemProtobuf.remoteArtworks_;
                    this.bitField0_ &= -262145;
                    this.remoteArtworksBuilder_ = AbstractC17945I.alwaysUseFieldBuilders ? getRemoteArtworksFieldBuilder() : null;
                }
            }
            mo32335mergeUnknownFields(contentItemProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addAvailableLanguageOptions(LanguageOptionGroupProtobuf.Builder builder) {
            C18026z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> c18026z0 = this.availableLanguageOptionsBuilder_;
            if (c18026z0 == null) {
                ensureAvailableLanguageOptionsIsMutable();
                this.availableLanguageOptions_.add(builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23997f(builder.build());
            return this;
        }

        public Builder addCurrentLanguageOptions(LanguageOptionProtobuf.Builder builder) {
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z0 = this.currentLanguageOptionsBuilder_;
            if (c18026z0 == null) {
                ensureCurrentLanguageOptionsIsMutable();
                this.currentLanguageOptions_.add(builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23997f(builder.build());
            return this;
        }

        public Builder addDataArtworks(DataArtworkProtobuf.Builder builder) {
            C18026z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> c18026z0 = this.dataArtworksBuilder_;
            if (c18026z0 == null) {
                ensureDataArtworksIsMutable();
                this.dataArtworks_.add(builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23997f(builder.build());
            return this;
        }

        public Builder addRemoteArtworks(RemoteArtworkProtobuf.Builder builder) {
            C18026z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> c18026z0 = this.remoteArtworksBuilder_;
            if (c18026z0 == null) {
                ensureRemoteArtworksIsMutable();
                this.remoteArtworks_.add(builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23997f(builder.build());
            return this;
        }

        public Builder addSections(Builder builder) {
            C18026z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> c18026z0 = this.sectionsBuilder_;
            if (c18026z0 == null) {
                ensureSectionsIsMutable();
                this.sections_.add(builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23997f(builder.build());
            return this;
        }

        public Builder addAvailableLanguageOptions(int i10, LanguageOptionGroupProtobuf.Builder builder) {
            C18026z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> c18026z0 = this.availableLanguageOptionsBuilder_;
            if (c18026z0 == null) {
                ensureAvailableLanguageOptionsIsMutable();
                this.availableLanguageOptions_.add(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, builder.build());
            return this;
        }

        public Builder addCurrentLanguageOptions(int i10, LanguageOptionProtobuf.Builder builder) {
            C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z0 = this.currentLanguageOptionsBuilder_;
            if (c18026z0 == null) {
                ensureCurrentLanguageOptionsIsMutable();
                this.currentLanguageOptions_.add(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, builder.build());
            return this;
        }

        public Builder addDataArtworks(int i10, DataArtworkProtobuf.Builder builder) {
            C18026z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> c18026z0 = this.dataArtworksBuilder_;
            if (c18026z0 == null) {
                ensureDataArtworksIsMutable();
                this.dataArtworks_.add(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, builder.build());
            return this;
        }

        public Builder addRemoteArtworks(int i10, RemoteArtworkProtobuf.Builder builder) {
            C18026z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> c18026z0 = this.remoteArtworksBuilder_;
            if (c18026z0 == null) {
                ensureRemoteArtworksIsMutable();
                this.remoteArtworks_.add(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, builder.build());
            return this;
        }

        public Builder addSections(int i10, Builder builder) {
            C18026z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> c18026z0 = this.sectionsBuilder_;
            if (c18026z0 == null) {
                ensureSectionsIsMutable();
                this.sections_.add(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, builder.build());
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.identifier_ = "";
            this.artworkData_ = AbstractC17989h.f57332b;
            this.info_ = "";
            List list = Collections.EMPTY_LIST;
            this.availableLanguageOptions_ = list;
            this.currentLanguageOptions_ = list;
            this.sections_ = list;
            this.parentIdentifier_ = "";
            this.ancestorIdentifier_ = "";
            this.queueIdentifier_ = "";
            this.requestIdentifier_ = "";
            this.associatedParticipantIdentifier_ = "";
            C17959P c17959p = C17959P.f57279c;
            this.availableArtworkFormats_ = c17959p;
            this.availableRemoteArtworkFormats_ = c17959p;
            this.dataArtworks_ = list;
            this.remoteArtworks_ = list;
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a, com.google.protobuf.InterfaceC17988g0.a
        public Builder mergeFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
            c18021x.getClass();
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iMo23461F = abstractC17991i.mo23461F();
                        switch (iMo23461F) {
                            case 0:
                                break;
                            case 10:
                                this.identifier_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 1;
                                continue;
                            case 18:
                                abstractC17991i.mo23483w(getMetadataFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 2;
                                continue;
                            case 26:
                                this.artworkData_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 4;
                                continue;
                            case 34:
                                this.info_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 8;
                                continue;
                            case 42:
                                LanguageOptionGroupProtobuf languageOptionGroupProtobuf = (LanguageOptionGroupProtobuf) abstractC17991i.mo23482v(LanguageOptionGroupProtobuf.PARSER, c18021x);
                                C18026z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> c18026z0 = this.availableLanguageOptionsBuilder_;
                                if (c18026z0 == null) {
                                    ensureAvailableLanguageOptionsIsMutable();
                                    this.availableLanguageOptions_.add(languageOptionGroupProtobuf);
                                } else {
                                    c18026z0.m23997f(languageOptionGroupProtobuf);
                                    continue;
                                }
                                break;
                            case 50:
                                LanguageOptionProtobuf languageOptionProtobuf = (LanguageOptionProtobuf) abstractC17991i.mo23482v(LanguageOptionProtobuf.PARSER, c18021x);
                                C18026z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> c18026z1 = this.currentLanguageOptionsBuilder_;
                                if (c18026z1 == null) {
                                    ensureCurrentLanguageOptionsIsMutable();
                                    this.currentLanguageOptions_.add(languageOptionProtobuf);
                                } else {
                                    c18026z1.m23997f(languageOptionProtobuf);
                                    continue;
                                }
                                break;
                            case 58:
                                abstractC17991i.mo23483w(getLyricsFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 64;
                                continue;
                            case 66:
                                ContentItemProtobuf contentItemProtobuf = (ContentItemProtobuf) abstractC17991i.mo23482v(ContentItemProtobuf.PARSER, c18021x);
                                C18026z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> c18026z2 = this.sectionsBuilder_;
                                if (c18026z2 == null) {
                                    ensureSectionsIsMutable();
                                    this.sections_.add(contentItemProtobuf);
                                } else {
                                    c18026z2.m23997f(contentItemProtobuf);
                                    continue;
                                }
                                break;
                            case 74:
                                this.parentIdentifier_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 256;
                                continue;
                            case 82:
                                this.ancestorIdentifier_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 512;
                                continue;
                            case 90:
                                this.queueIdentifier_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 1024;
                                continue;
                            case 98:
                                this.requestIdentifier_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                                continue;
                            case 104:
                                this.artworkDataWidth_ = abstractC17991i.mo23480t();
                                this.bitField0_ |= 4096;
                                continue;
                            case 112:
                                this.artworkDataHeight_ = abstractC17991i.mo23480t();
                                this.bitField0_ |= C16311C.ROLE_FLAG_EASY_TO_READ;
                                continue;
                            case 122:
                                this.associatedParticipantIdentifier_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                                continue;
                            case 130:
                                AbstractC17989h.h hVarMo23473m = abstractC17991i.mo23473m();
                                ensureAvailableArtworkFormatsIsMutable();
                                this.availableArtworkFormats_.mo23336G(hVarMo23473m);
                                continue;
                            case 138:
                                AbstractC17989h.h hVarMo23473m2 = abstractC17991i.mo23473m();
                                ensureAvailableRemoteArtworkFormatsIsMutable();
                                this.availableRemoteArtworkFormats_.mo23336G(hVarMo23473m2);
                                continue;
                            case C13449BR.footnote /* 146 */:
                                DataArtworkProtobuf dataArtworkProtobuf = (DataArtworkProtobuf) abstractC17991i.mo23482v(DataArtworkProtobuf.PARSER, c18021x);
                                C18026z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> c18026z3 = this.dataArtworksBuilder_;
                                if (c18026z3 == null) {
                                    ensureDataArtworksIsMutable();
                                    this.dataArtworks_.add(dataArtworkProtobuf);
                                } else {
                                    c18026z3.m23997f(dataArtworkProtobuf);
                                    continue;
                                }
                                break;
                            case C13449BR.hasArtistLink /* 154 */:
                                RemoteArtworkProtobuf remoteArtworkProtobuf = (RemoteArtworkProtobuf) abstractC17991i.mo23482v(RemoteArtworkProtobuf.PARSER, c18021x);
                                C18026z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> c18026z4 = this.remoteArtworksBuilder_;
                                if (c18026z4 == null) {
                                    ensureRemoteArtworksIsMutable();
                                    this.remoteArtworks_.add(remoteArtworkProtobuf);
                                } else {
                                    c18026z4.m23997f(remoteArtworkProtobuf);
                                    continue;
                                }
                                break;
                            default:
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                    break;
                                }
                                break;
                        }
                        z10 = true;
                    } catch (C17951L e10) {
                        throw e10.m23291i();
                    }
                } catch (Throwable th2) {
                    onChanged();
                    throw th2;
                }
            }
            onChanged();
            return this;
        }
    }

    public /* synthetic */ ContentItemProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static ContentItemProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRContentItemProto.internal_static_ContentItemProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static ContentItemProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ContentItemProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ContentItemProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<ContentItemProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ContentItemProtobuf)) {
            return super.equals(obj);
        }
        ContentItemProtobuf contentItemProtobuf = (ContentItemProtobuf) obj;
        if (hasIdentifier() != contentItemProtobuf.hasIdentifier()) {
            return false;
        }
        if ((hasIdentifier() && !getIdentifier().equals(contentItemProtobuf.getIdentifier())) || hasMetadata() != contentItemProtobuf.hasMetadata()) {
            return false;
        }
        if ((hasMetadata() && !getMetadata().equals(contentItemProtobuf.getMetadata())) || hasArtworkData() != contentItemProtobuf.hasArtworkData()) {
            return false;
        }
        if ((hasArtworkData() && !getArtworkData().equals(contentItemProtobuf.getArtworkData())) || hasInfo() != contentItemProtobuf.hasInfo()) {
            return false;
        }
        if ((hasInfo() && !getInfo().equals(contentItemProtobuf.getInfo())) || !getAvailableLanguageOptionsList().equals(contentItemProtobuf.getAvailableLanguageOptionsList()) || !getCurrentLanguageOptionsList().equals(contentItemProtobuf.getCurrentLanguageOptionsList()) || hasLyrics() != contentItemProtobuf.hasLyrics()) {
            return false;
        }
        if ((hasLyrics() && !getLyrics().equals(contentItemProtobuf.getLyrics())) || !getSectionsList().equals(contentItemProtobuf.getSectionsList()) || hasParentIdentifier() != contentItemProtobuf.hasParentIdentifier()) {
            return false;
        }
        if ((hasParentIdentifier() && !getParentIdentifier().equals(contentItemProtobuf.getParentIdentifier())) || hasAncestorIdentifier() != contentItemProtobuf.hasAncestorIdentifier()) {
            return false;
        }
        if ((hasAncestorIdentifier() && !getAncestorIdentifier().equals(contentItemProtobuf.getAncestorIdentifier())) || hasQueueIdentifier() != contentItemProtobuf.hasQueueIdentifier()) {
            return false;
        }
        if ((hasQueueIdentifier() && !getQueueIdentifier().equals(contentItemProtobuf.getQueueIdentifier())) || hasRequestIdentifier() != contentItemProtobuf.hasRequestIdentifier()) {
            return false;
        }
        if ((hasRequestIdentifier() && !getRequestIdentifier().equals(contentItemProtobuf.getRequestIdentifier())) || hasArtworkDataWidth() != contentItemProtobuf.hasArtworkDataWidth()) {
            return false;
        }
        if ((hasArtworkDataWidth() && getArtworkDataWidth() != contentItemProtobuf.getArtworkDataWidth()) || hasArtworkDataHeight() != contentItemProtobuf.hasArtworkDataHeight()) {
            return false;
        }
        if ((!hasArtworkDataHeight() || getArtworkDataHeight() == contentItemProtobuf.getArtworkDataHeight()) && hasAssociatedParticipantIdentifier() == contentItemProtobuf.hasAssociatedParticipantIdentifier()) {
            return (!hasAssociatedParticipantIdentifier() || getAssociatedParticipantIdentifier().equals(contentItemProtobuf.getAssociatedParticipantIdentifier())) && getAvailableArtworkFormatsList().equals(contentItemProtobuf.getAvailableArtworkFormatsList()) && getAvailableRemoteArtworkFormatsList().equals(contentItemProtobuf.getAvailableRemoteArtworkFormatsList()) && getDataArtworksList().equals(contentItemProtobuf.getDataArtworksList()) && getRemoteArtworksList().equals(contentItemProtobuf.getRemoteArtworksList()) && getUnknownFields().equals(contentItemProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public String getAncestorIdentifier() {
        Object obj = this.ancestorIdentifier_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.ancestorIdentifier_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public AbstractC17989h getAncestorIdentifierBytes() {
        Object obj = this.ancestorIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.ancestorIdentifier_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public AbstractC17989h getArtworkData() {
        return this.artworkData_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public int getArtworkDataHeight() {
        return this.artworkDataHeight_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public int getArtworkDataWidth() {
        return this.artworkDataWidth_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public String getAssociatedParticipantIdentifier() {
        Object obj = this.associatedParticipantIdentifier_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.associatedParticipantIdentifier_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public AbstractC17989h getAssociatedParticipantIdentifierBytes() {
        Object obj = this.associatedParticipantIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.associatedParticipantIdentifier_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public String getAvailableArtworkFormats(int i10) {
        return this.availableArtworkFormats_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public AbstractC17989h getAvailableArtworkFormatsBytes(int i10) {
        return this.availableArtworkFormats_.mo23339t(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public int getAvailableArtworkFormatsCount() {
        return this.availableArtworkFormats_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public LanguageOptionGroupProtobuf getAvailableLanguageOptions(int i10) {
        return this.availableLanguageOptions_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public int getAvailableLanguageOptionsCount() {
        return this.availableLanguageOptions_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public List<LanguageOptionGroupProtobuf> getAvailableLanguageOptionsList() {
        return this.availableLanguageOptions_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public LanguageOptionGroupProtobufOrBuilder getAvailableLanguageOptionsOrBuilder(int i10) {
        return this.availableLanguageOptions_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public List<? extends LanguageOptionGroupProtobufOrBuilder> getAvailableLanguageOptionsOrBuilderList() {
        return this.availableLanguageOptions_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public String getAvailableRemoteArtworkFormats(int i10) {
        return this.availableRemoteArtworkFormats_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public AbstractC17989h getAvailableRemoteArtworkFormatsBytes(int i10) {
        return this.availableRemoteArtworkFormats_.mo23339t(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public int getAvailableRemoteArtworkFormatsCount() {
        return this.availableRemoteArtworkFormats_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public LanguageOptionProtobuf getCurrentLanguageOptions(int i10) {
        return this.currentLanguageOptions_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public int getCurrentLanguageOptionsCount() {
        return this.currentLanguageOptions_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public List<LanguageOptionProtobuf> getCurrentLanguageOptionsList() {
        return this.currentLanguageOptions_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public LanguageOptionProtobufOrBuilder getCurrentLanguageOptionsOrBuilder(int i10) {
        return this.currentLanguageOptions_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public List<? extends LanguageOptionProtobufOrBuilder> getCurrentLanguageOptionsOrBuilderList() {
        return this.currentLanguageOptions_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public DataArtworkProtobuf getDataArtworks(int i10) {
        return this.dataArtworks_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public int getDataArtworksCount() {
        return this.dataArtworks_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public List<DataArtworkProtobuf> getDataArtworksList() {
        return this.dataArtworks_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public DataArtworkProtobufOrBuilder getDataArtworksOrBuilder(int i10) {
        return this.dataArtworks_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public List<? extends DataArtworkProtobufOrBuilder> getDataArtworksOrBuilderList() {
        return this.dataArtworks_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public String getIdentifier() {
        Object obj = this.identifier_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.identifier_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public AbstractC17989h getIdentifierBytes() {
        Object obj = this.identifier_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.identifier_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public String getInfo() {
        Object obj = this.info_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.info_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public AbstractC17989h getInfoBytes() {
        Object obj = this.info_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.info_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public LyricsItemProtobuf getLyrics() {
        LyricsItemProtobuf lyricsItemProtobuf = this.lyrics_;
        return lyricsItemProtobuf == null ? LyricsItemProtobuf.getDefaultInstance() : lyricsItemProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public LyricsItemProtobufOrBuilder getLyricsOrBuilder() {
        LyricsItemProtobuf lyricsItemProtobuf = this.lyrics_;
        return lyricsItemProtobuf == null ? LyricsItemProtobuf.getDefaultInstance() : lyricsItemProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public ContentItemMetadataProtobuf getMetadata() {
        ContentItemMetadataProtobuf contentItemMetadataProtobuf = this.metadata_;
        return contentItemMetadataProtobuf == null ? ContentItemMetadataProtobuf.getDefaultInstance() : contentItemMetadataProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public ContentItemMetadataProtobufOrBuilder getMetadataOrBuilder() {
        ContentItemMetadataProtobuf contentItemMetadataProtobuf = this.metadata_;
        return contentItemMetadataProtobuf == null ? ContentItemMetadataProtobuf.getDefaultInstance() : contentItemMetadataProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public String getParentIdentifier() {
        Object obj = this.parentIdentifier_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.parentIdentifier_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public AbstractC17989h getParentIdentifierBytes() {
        Object obj = this.parentIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.parentIdentifier_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<ContentItemProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public String getQueueIdentifier() {
        Object obj = this.queueIdentifier_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.queueIdentifier_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public AbstractC17989h getQueueIdentifierBytes() {
        Object obj = this.queueIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.queueIdentifier_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public RemoteArtworkProtobuf getRemoteArtworks(int i10) {
        return this.remoteArtworks_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public int getRemoteArtworksCount() {
        return this.remoteArtworks_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public List<RemoteArtworkProtobuf> getRemoteArtworksList() {
        return this.remoteArtworks_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public RemoteArtworkProtobufOrBuilder getRemoteArtworksOrBuilder(int i10) {
        return this.remoteArtworks_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public List<? extends RemoteArtworkProtobufOrBuilder> getRemoteArtworksOrBuilderList() {
        return this.remoteArtworks_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public String getRequestIdentifier() {
        Object obj = this.requestIdentifier_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.requestIdentifier_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public AbstractC17989h getRequestIdentifierBytes() {
        Object obj = this.requestIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.requestIdentifier_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public ContentItemProtobuf getSections(int i10) {
        return this.sections_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public int getSectionsCount() {
        return this.sections_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public List<ContentItemProtobuf> getSectionsList() {
        return this.sections_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public ContentItemProtobufOrBuilder getSectionsOrBuilder(int i10) {
        return this.sections_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public List<? extends ContentItemProtobufOrBuilder> getSectionsOrBuilderList() {
        return this.sections_;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iComputeStringSize = (this.bitField0_ & 1) != 0 ? AbstractC17945I.computeStringSize(1, this.identifier_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iComputeStringSize += AbstractC17995k.m23572o(2, getMetadata());
        }
        if ((this.bitField0_ & 4) != 0) {
            iComputeStringSize += AbstractC17995k.m23560c(3, this.artworkData_);
        }
        if ((this.bitField0_ & 8) != 0) {
            iComputeStringSize += AbstractC17945I.computeStringSize(4, this.info_);
        }
        for (int i11 = 0; i11 < this.availableLanguageOptions_.size(); i11++) {
            iComputeStringSize += AbstractC17995k.m23572o(5, this.availableLanguageOptions_.get(i11));
        }
        for (int i12 = 0; i12 < this.currentLanguageOptions_.size(); i12++) {
            iComputeStringSize += AbstractC17995k.m23572o(6, this.currentLanguageOptions_.get(i12));
        }
        if ((this.bitField0_ & 16) != 0) {
            iComputeStringSize += AbstractC17995k.m23572o(7, getLyrics());
        }
        for (int i13 = 0; i13 < this.sections_.size(); i13++) {
            iComputeStringSize += AbstractC17995k.m23572o(8, this.sections_.get(i13));
        }
        if ((this.bitField0_ & 32) != 0) {
            iComputeStringSize += AbstractC17945I.computeStringSize(9, this.parentIdentifier_);
        }
        if ((this.bitField0_ & 64) != 0) {
            iComputeStringSize += AbstractC17945I.computeStringSize(10, this.ancestorIdentifier_);
        }
        if ((this.bitField0_ & 128) != 0) {
            iComputeStringSize += AbstractC17945I.computeStringSize(11, this.queueIdentifier_);
        }
        if ((this.bitField0_ & 256) != 0) {
            iComputeStringSize += AbstractC17945I.computeStringSize(12, this.requestIdentifier_);
        }
        if ((this.bitField0_ & 512) != 0) {
            iComputeStringSize += AbstractC17995k.m23568k(13, this.artworkDataWidth_);
        }
        if ((this.bitField0_ & 1024) != 0) {
            iComputeStringSize += AbstractC17995k.m23568k(14, this.artworkDataHeight_);
        }
        if ((this.bitField0_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            iComputeStringSize += AbstractC17945I.computeStringSize(15, this.associatedParticipantIdentifier_);
        }
        int iComputeStringSizeNoTag = 0;
        for (int i14 = 0; i14 < this.availableArtworkFormats_.size(); i14++) {
            iComputeStringSizeNoTag += AbstractC17945I.computeStringSizeNoTag(this.availableArtworkFormats_.mo23335C(i14));
        }
        int size = (getAvailableArtworkFormatsList().size() * 2) + iComputeStringSize + iComputeStringSizeNoTag;
        int iComputeStringSizeNoTag2 = 0;
        for (int i15 = 0; i15 < this.availableRemoteArtworkFormats_.size(); i15++) {
            iComputeStringSizeNoTag2 += AbstractC17945I.computeStringSizeNoTag(this.availableRemoteArtworkFormats_.mo23335C(i15));
        }
        int size2 = (getAvailableRemoteArtworkFormatsList().size() * 2) + size + iComputeStringSizeNoTag2;
        for (int i16 = 0; i16 < this.dataArtworks_.size(); i16++) {
            size2 += AbstractC17995k.m23572o(18, this.dataArtworks_.get(i16));
        }
        for (int i17 = 0; i17 < this.remoteArtworks_.size(); i17++) {
            size2 += AbstractC17995k.m23572o(19, this.remoteArtworks_.get(i17));
        }
        int serializedSize = getUnknownFields().getSerializedSize() + size2;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public boolean hasAncestorIdentifier() {
        return (this.bitField0_ & 64) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public boolean hasArtworkData() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public boolean hasArtworkDataHeight() {
        return (this.bitField0_ & 1024) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public boolean hasArtworkDataWidth() {
        return (this.bitField0_ & 512) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public boolean hasAssociatedParticipantIdentifier() {
        return (this.bitField0_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public boolean hasIdentifier() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public boolean hasInfo() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public boolean hasLyrics() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public boolean hasMetadata() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public boolean hasParentIdentifier() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public boolean hasQueueIdentifier() {
        return (this.bitField0_ & 128) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public boolean hasRequestIdentifier() {
        return (this.bitField0_ & 256) != 0;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getIdentifier().hashCode();
        }
        if (hasMetadata()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getMetadata().hashCode();
        }
        if (hasArtworkData()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getArtworkData().hashCode();
        }
        if (hasInfo()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + getInfo().hashCode();
        }
        if (getAvailableLanguageOptionsCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 5, 53) + getAvailableLanguageOptionsList().hashCode();
        }
        if (getCurrentLanguageOptionsCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 6, 53) + getCurrentLanguageOptionsList().hashCode();
        }
        if (hasLyrics()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 7, 53) + getLyrics().hashCode();
        }
        if (getSectionsCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 8, 53) + getSectionsList().hashCode();
        }
        if (hasParentIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 9, 53) + getParentIdentifier().hashCode();
        }
        if (hasAncestorIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 10, 53) + getAncestorIdentifier().hashCode();
        }
        if (hasQueueIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 11, 53) + getQueueIdentifier().hashCode();
        }
        if (hasRequestIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 12, 53) + getRequestIdentifier().hashCode();
        }
        if (hasArtworkDataWidth()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 13, 53) + getArtworkDataWidth();
        }
        if (hasArtworkDataHeight()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 14, 53) + getArtworkDataHeight();
        }
        if (hasAssociatedParticipantIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 15, 53) + getAssociatedParticipantIdentifier().hashCode();
        }
        if (getAvailableArtworkFormatsCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 16, 53) + getAvailableArtworkFormatsList().hashCode();
        }
        if (getAvailableRemoteArtworkFormatsCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 17, 53) + getAvailableRemoteArtworkFormatsList().hashCode();
        }
        if (getDataArtworksCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 18, 53) + getDataArtworksList().hashCode();
        }
        if (getRemoteArtworksCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 19, 53) + getRemoteArtworksList().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRContentItemProto.internal_static_ContentItemProtobuf_fieldAccessorTable;
        fVar.m23256c(ContentItemProtobuf.class, Builder.class);
        return fVar;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final boolean isInitialized() {
        byte b10 = this.memoizedIsInitialized;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.memoizedIsInitialized = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Object newInstance(AbstractC17945I.g gVar) {
        return new ContentItemProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 1, this.identifier_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC17995k.mo23588J(2, getMetadata());
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC17995k.mo23604z(3, this.artworkData_);
        }
        if ((this.bitField0_ & 8) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 4, this.info_);
        }
        for (int i10 = 0; i10 < this.availableLanguageOptions_.size(); i10++) {
            abstractC17995k.mo23588J(5, this.availableLanguageOptions_.get(i10));
        }
        for (int i11 = 0; i11 < this.currentLanguageOptions_.size(); i11++) {
            abstractC17995k.mo23588J(6, this.currentLanguageOptions_.get(i11));
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC17995k.mo23588J(7, getLyrics());
        }
        for (int i12 = 0; i12 < this.sections_.size(); i12++) {
            abstractC17995k.mo23588J(8, this.sections_.get(i12));
        }
        if ((this.bitField0_ & 32) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 9, this.parentIdentifier_);
        }
        if ((this.bitField0_ & 64) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 10, this.ancestorIdentifier_);
        }
        if ((this.bitField0_ & 128) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 11, this.queueIdentifier_);
        }
        if ((this.bitField0_ & 256) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 12, this.requestIdentifier_);
        }
        if ((this.bitField0_ & 512) != 0) {
            abstractC17995k.mo23586H(13, this.artworkDataWidth_);
        }
        if ((this.bitField0_ & 1024) != 0) {
            abstractC17995k.mo23586H(14, this.artworkDataHeight_);
        }
        if ((this.bitField0_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 15, this.associatedParticipantIdentifier_);
        }
        for (int i13 = 0; i13 < this.availableArtworkFormats_.size(); i13++) {
            AbstractC17945I.writeString(abstractC17995k, 16, this.availableArtworkFormats_.mo23335C(i13));
        }
        for (int i14 = 0; i14 < this.availableRemoteArtworkFormats_.size(); i14++) {
            AbstractC17945I.writeString(abstractC17995k, 17, this.availableRemoteArtworkFormats_.mo23335C(i14));
        }
        for (int i15 = 0; i15 < this.dataArtworks_.size(); i15++) {
            abstractC17995k.mo23588J(18, this.dataArtworks_.get(i15));
        }
        for (int i16 = 0; i16 < this.remoteArtworks_.size(); i16++) {
            abstractC17995k.mo23588J(19, this.remoteArtworks_.get(i16));
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private ContentItemProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.identifier_ = "";
        this.artworkData_ = AbstractC17989h.f57332b;
        this.info_ = "";
        this.parentIdentifier_ = "";
        this.ancestorIdentifier_ = "";
        this.queueIdentifier_ = "";
        this.requestIdentifier_ = "";
        this.artworkDataWidth_ = 0;
        this.artworkDataHeight_ = 0;
        this.associatedParticipantIdentifier_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(ContentItemProtobuf contentItemProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(contentItemProtobuf);
    }

    public static ContentItemProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public InterfaceC18020w0 getAvailableArtworkFormatsList() {
        return this.availableArtworkFormats_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public InterfaceC18020w0 getAvailableRemoteArtworkFormatsList() {
        return this.availableRemoteArtworkFormats_;
    }

    public static ContentItemProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (ContentItemProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static ContentItemProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public ContentItemProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static ContentItemProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static ContentItemProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static ContentItemProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static ContentItemProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (ContentItemProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static ContentItemProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (ContentItemProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static ContentItemProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (ContentItemProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static ContentItemProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (ContentItemProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }

    private ContentItemProtobuf() {
        this.identifier_ = "";
        AbstractC17989h.h hVar = AbstractC17989h.f57332b;
        this.artworkData_ = hVar;
        this.info_ = "";
        this.parentIdentifier_ = "";
        this.ancestorIdentifier_ = "";
        this.queueIdentifier_ = "";
        this.requestIdentifier_ = "";
        this.artworkDataWidth_ = 0;
        this.artworkDataHeight_ = 0;
        this.associatedParticipantIdentifier_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.identifier_ = "";
        this.artworkData_ = hVar;
        this.info_ = "";
        List list = Collections.EMPTY_LIST;
        this.availableLanguageOptions_ = list;
        this.currentLanguageOptions_ = list;
        this.sections_ = list;
        this.parentIdentifier_ = "";
        this.ancestorIdentifier_ = "";
        this.queueIdentifier_ = "";
        this.requestIdentifier_ = "";
        this.associatedParticipantIdentifier_ = "";
        C17959P c17959p = C17959P.f57279c;
        this.availableArtworkFormats_ = c17959p;
        this.availableRemoteArtworkFormats_ = c17959p;
        this.dataArtworks_ = list;
        this.remoteArtworks_ = list;
    }
}
