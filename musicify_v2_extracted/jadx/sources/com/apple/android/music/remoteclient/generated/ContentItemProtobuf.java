package com.apple.android.music.remoteclient.generated;

import H4.b;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import com.google.protobuf.AbstractC4876a;
import com.google.protobuf.AbstractC4878b;
import com.google.protobuf.AbstractC4880c;
import com.google.protobuf.AbstractC4890h;
import com.google.protobuf.AbstractC4892i;
import com.google.protobuf.AbstractC4896k;
import com.google.protobuf.C0;
import com.google.protobuf.C4908q;
import com.google.protobuf.C4919x;
import com.google.protobuf.I;
import com.google.protobuf.InterfaceC4883d0;
import com.google.protobuf.InterfaceC4912s0;
import com.google.protobuf.K;
import com.google.protobuf.K0;
import com.google.protobuf.L;
import com.google.protobuf.M0;
import com.google.protobuf.P;
import com.google.protobuf.Q;
import com.google.protobuf.w0;
import com.google.protobuf.z0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class ContentItemProtobuf extends I implements ContentItemProtobufOrBuilder {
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
    private AbstractC4890h artworkData_;
    private volatile Object associatedParticipantIdentifier_;
    private Q availableArtworkFormats_;
    private List<LanguageOptionGroupProtobuf> availableLanguageOptions_;
    private Q availableRemoteArtworkFormats_;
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
    public static final InterfaceC4912s0<ContentItemProtobuf> PARSER = new AbstractC4880c<ContentItemProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.ContentItemProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public ContentItemProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = ContentItemProtobuf.newBuilder();
            try {
                builderNewBuilder.mergeFrom(abstractC4892i, c4919x);
                return builderNewBuilder.buildPartial();
            } catch (K0 e10) {
                L lA = e10.a();
                lA.f55777a = builderNewBuilder.buildPartial();
                throw lA;
            } catch (L e11) {
                e11.f55777a = builderNewBuilder.buildPartial();
                throw e11;
            } catch (IOException e12) {
                L l = new L(e12);
                l.f55777a = builderNewBuilder.buildPartial();
                throw l;
            }
        }
    };

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends I.b<Builder> implements ContentItemProtobufOrBuilder {
        private Object ancestorIdentifier_;
        private int artworkDataHeight_;
        private int artworkDataWidth_;
        private AbstractC4890h artworkData_;
        private Object associatedParticipantIdentifier_;
        private Q availableArtworkFormats_;
        private z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> availableLanguageOptionsBuilder_;
        private List<LanguageOptionGroupProtobuf> availableLanguageOptions_;
        private Q availableRemoteArtworkFormats_;
        private int bitField0_;
        private z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> currentLanguageOptionsBuilder_;
        private List<LanguageOptionProtobuf> currentLanguageOptions_;
        private z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> dataArtworksBuilder_;
        private List<DataArtworkProtobuf> dataArtworks_;
        private Object identifier_;
        private Object info_;
        private C0<LyricsItemProtobuf, LyricsItemProtobuf.Builder, LyricsItemProtobufOrBuilder> lyricsBuilder_;
        private LyricsItemProtobuf lyrics_;
        private C0<ContentItemMetadataProtobuf, ContentItemMetadataProtobuf.Builder, ContentItemMetadataProtobufOrBuilder> metadataBuilder_;
        private ContentItemMetadataProtobuf metadata_;
        private Object parentIdentifier_;
        private Object queueIdentifier_;
        private z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> remoteArtworksBuilder_;
        private List<RemoteArtworkProtobuf> remoteArtworks_;
        private Object requestIdentifier_;
        private z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> sectionsBuilder_;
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
                C0<ContentItemMetadataProtobuf, ContentItemMetadataProtobuf.Builder, ContentItemMetadataProtobufOrBuilder> c10 = this.metadataBuilder_;
                contentItemProtobuf.metadata_ = c10 == null ? this.metadata_ : (ContentItemMetadataProtobuf) c10.b();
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
                C0<LyricsItemProtobuf, LyricsItemProtobuf.Builder, LyricsItemProtobufOrBuilder> c11 = this.lyricsBuilder_;
                contentItemProtobuf.lyrics_ = c11 == null ? this.lyrics_ : (LyricsItemProtobuf) c11.b();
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
            if ((i11 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                contentItemProtobuf.requestIdentifier_ = this.requestIdentifier_;
                i10 |= 256;
            }
            if ((i11 & 4096) != 0) {
                contentItemProtobuf.artworkDataWidth_ = this.artworkDataWidth_;
                i10 |= 512;
            }
            if ((i11 & C.ROLE_FLAG_EASY_TO_READ) != 0) {
                contentItemProtobuf.artworkDataHeight_ = this.artworkDataHeight_;
                i10 |= 1024;
            }
            if ((i11 & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                contentItemProtobuf.associatedParticipantIdentifier_ = this.associatedParticipantIdentifier_;
                i10 |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            }
            contentItemProtobuf.bitField0_ |= i10;
        }

        private void buildPartialRepeatedFields(ContentItemProtobuf contentItemProtobuf) {
            z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> z0Var = this.availableLanguageOptionsBuilder_;
            if (z0Var == null) {
                if ((this.bitField0_ & 16) != 0) {
                    this.availableLanguageOptions_ = Collections.unmodifiableList(this.availableLanguageOptions_);
                    this.bitField0_ &= -17;
                }
                contentItemProtobuf.availableLanguageOptions_ = this.availableLanguageOptions_;
            } else {
                contentItemProtobuf.availableLanguageOptions_ = z0Var.g();
            }
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var2 = this.currentLanguageOptionsBuilder_;
            if (z0Var2 == null) {
                if ((this.bitField0_ & 32) != 0) {
                    this.currentLanguageOptions_ = Collections.unmodifiableList(this.currentLanguageOptions_);
                    this.bitField0_ &= -33;
                }
                contentItemProtobuf.currentLanguageOptions_ = this.currentLanguageOptions_;
            } else {
                contentItemProtobuf.currentLanguageOptions_ = z0Var2.g();
            }
            z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> z0Var3 = this.sectionsBuilder_;
            if (z0Var3 == null) {
                if ((this.bitField0_ & 128) != 0) {
                    this.sections_ = Collections.unmodifiableList(this.sections_);
                    this.bitField0_ &= -129;
                }
                contentItemProtobuf.sections_ = this.sections_;
            } else {
                contentItemProtobuf.sections_ = z0Var3.g();
            }
            if ((this.bitField0_ & 32768) != 0) {
                this.availableArtworkFormats_ = this.availableArtworkFormats_.o();
                this.bitField0_ &= -32769;
            }
            contentItemProtobuf.availableArtworkFormats_ = this.availableArtworkFormats_;
            if ((this.bitField0_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                this.availableRemoteArtworkFormats_ = this.availableRemoteArtworkFormats_.o();
                this.bitField0_ &= -65537;
            }
            contentItemProtobuf.availableRemoteArtworkFormats_ = this.availableRemoteArtworkFormats_;
            z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> z0Var4 = this.dataArtworksBuilder_;
            if (z0Var4 == null) {
                if ((this.bitField0_ & 131072) != 0) {
                    this.dataArtworks_ = Collections.unmodifiableList(this.dataArtworks_);
                    this.bitField0_ &= -131073;
                }
                contentItemProtobuf.dataArtworks_ = this.dataArtworks_;
            } else {
                contentItemProtobuf.dataArtworks_ = z0Var4.g();
            }
            z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> z0Var5 = this.remoteArtworksBuilder_;
            if (z0Var5 != null) {
                contentItemProtobuf.remoteArtworks_ = z0Var5.g();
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
                this.availableArtworkFormats_ = new P(this.availableArtworkFormats_);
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
            if ((this.bitField0_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) == 0) {
                this.availableRemoteArtworkFormats_ = new P(this.availableRemoteArtworkFormats_);
                this.bitField0_ |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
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

        private z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> getAvailableLanguageOptionsFieldBuilder() {
            if (this.availableLanguageOptionsBuilder_ == null) {
                this.availableLanguageOptionsBuilder_ = new z0<>(this.availableLanguageOptions_, (this.bitField0_ & 16) != 0, getParentForChildren(), isClean());
                this.availableLanguageOptions_ = null;
            }
            return this.availableLanguageOptionsBuilder_;
        }

        private z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> getCurrentLanguageOptionsFieldBuilder() {
            if (this.currentLanguageOptionsBuilder_ == null) {
                this.currentLanguageOptionsBuilder_ = new z0<>(this.currentLanguageOptions_, (this.bitField0_ & 32) != 0, getParentForChildren(), isClean());
                this.currentLanguageOptions_ = null;
            }
            return this.currentLanguageOptionsBuilder_;
        }

        private z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> getDataArtworksFieldBuilder() {
            if (this.dataArtworksBuilder_ == null) {
                this.dataArtworksBuilder_ = new z0<>(this.dataArtworks_, (this.bitField0_ & 131072) != 0, getParentForChildren(), isClean());
                this.dataArtworks_ = null;
            }
            return this.dataArtworksBuilder_;
        }

        public static final C4908q.b getDescriptor() {
            return MRContentItemProto.internal_static_ContentItemProtobuf_descriptor;
        }

        private C0<LyricsItemProtobuf, LyricsItemProtobuf.Builder, LyricsItemProtobufOrBuilder> getLyricsFieldBuilder() {
            if (this.lyricsBuilder_ == null) {
                this.lyricsBuilder_ = new C0<>(getLyrics(), getParentForChildren(), isClean());
                this.lyrics_ = null;
            }
            return this.lyricsBuilder_;
        }

        private C0<ContentItemMetadataProtobuf, ContentItemMetadataProtobuf.Builder, ContentItemMetadataProtobufOrBuilder> getMetadataFieldBuilder() {
            if (this.metadataBuilder_ == null) {
                this.metadataBuilder_ = new C0<>(getMetadata(), getParentForChildren(), isClean());
                this.metadata_ = null;
            }
            return this.metadataBuilder_;
        }

        private z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> getRemoteArtworksFieldBuilder() {
            if (this.remoteArtworksBuilder_ == null) {
                this.remoteArtworksBuilder_ = new z0<>(this.remoteArtworks_, (this.bitField0_ & 262144) != 0, getParentForChildren(), isClean());
                this.remoteArtworks_ = null;
            }
            return this.remoteArtworksBuilder_;
        }

        private z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> getSectionsFieldBuilder() {
            if (this.sectionsBuilder_ == null) {
                this.sectionsBuilder_ = new z0<>(this.sections_, (this.bitField0_ & 128) != 0, getParentForChildren(), isClean());
                this.sections_ = null;
            }
            return this.sectionsBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (I.alwaysUseFieldBuilders) {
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
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.availableArtworkFormats_);
            onChanged();
            return this;
        }

        public Builder addAllAvailableLanguageOptions(Iterable<? extends LanguageOptionGroupProtobuf> iterable) {
            z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> z0Var = this.availableLanguageOptionsBuilder_;
            if (z0Var != null) {
                z0Var.b(iterable);
                return this;
            }
            ensureAvailableLanguageOptionsIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.availableLanguageOptions_);
            onChanged();
            return this;
        }

        public Builder addAllAvailableRemoteArtworkFormats(Iterable<String> iterable) {
            ensureAvailableRemoteArtworkFormatsIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.availableRemoteArtworkFormats_);
            onChanged();
            return this;
        }

        public Builder addAllCurrentLanguageOptions(Iterable<? extends LanguageOptionProtobuf> iterable) {
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var = this.currentLanguageOptionsBuilder_;
            if (z0Var != null) {
                z0Var.b(iterable);
                return this;
            }
            ensureCurrentLanguageOptionsIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.currentLanguageOptions_);
            onChanged();
            return this;
        }

        public Builder addAllDataArtworks(Iterable<? extends DataArtworkProtobuf> iterable) {
            z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> z0Var = this.dataArtworksBuilder_;
            if (z0Var != null) {
                z0Var.b(iterable);
                return this;
            }
            ensureDataArtworksIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.dataArtworks_);
            onChanged();
            return this;
        }

        public Builder addAllRemoteArtworks(Iterable<? extends RemoteArtworkProtobuf> iterable) {
            z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> z0Var = this.remoteArtworksBuilder_;
            if (z0Var != null) {
                z0Var.b(iterable);
                return this;
            }
            ensureRemoteArtworksIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.remoteArtworks_);
            onChanged();
            return this;
        }

        public Builder addAllSections(Iterable<? extends ContentItemProtobuf> iterable) {
            z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> z0Var = this.sectionsBuilder_;
            if (z0Var != null) {
                z0Var.b(iterable);
                return this;
            }
            ensureSectionsIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.sections_);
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

        public Builder addAvailableArtworkFormatsBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            ensureAvailableArtworkFormatsIsMutable();
            this.availableArtworkFormats_.G(abstractC4890h);
            onChanged();
            return this;
        }

        public Builder addAvailableLanguageOptions(LanguageOptionGroupProtobuf languageOptionGroupProtobuf) {
            z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> z0Var = this.availableLanguageOptionsBuilder_;
            if (z0Var != null) {
                z0Var.f(languageOptionGroupProtobuf);
                return this;
            }
            languageOptionGroupProtobuf.getClass();
            ensureAvailableLanguageOptionsIsMutable();
            this.availableLanguageOptions_.add(languageOptionGroupProtobuf);
            onChanged();
            return this;
        }

        public LanguageOptionGroupProtobuf.Builder addAvailableLanguageOptionsBuilder() {
            return (LanguageOptionGroupProtobuf.Builder) getAvailableLanguageOptionsFieldBuilder().d(LanguageOptionGroupProtobuf.getDefaultInstance());
        }

        public Builder addAvailableRemoteArtworkFormats(String str) {
            str.getClass();
            ensureAvailableRemoteArtworkFormatsIsMutable();
            this.availableRemoteArtworkFormats_.add(str);
            onChanged();
            return this;
        }

        public Builder addAvailableRemoteArtworkFormatsBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            ensureAvailableRemoteArtworkFormatsIsMutable();
            this.availableRemoteArtworkFormats_.G(abstractC4890h);
            onChanged();
            return this;
        }

        public Builder addCurrentLanguageOptions(LanguageOptionProtobuf languageOptionProtobuf) {
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var = this.currentLanguageOptionsBuilder_;
            if (z0Var != null) {
                z0Var.f(languageOptionProtobuf);
                return this;
            }
            languageOptionProtobuf.getClass();
            ensureCurrentLanguageOptionsIsMutable();
            this.currentLanguageOptions_.add(languageOptionProtobuf);
            onChanged();
            return this;
        }

        public LanguageOptionProtobuf.Builder addCurrentLanguageOptionsBuilder() {
            return (LanguageOptionProtobuf.Builder) getCurrentLanguageOptionsFieldBuilder().d(LanguageOptionProtobuf.getDefaultInstance());
        }

        public Builder addDataArtworks(DataArtworkProtobuf dataArtworkProtobuf) {
            z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> z0Var = this.dataArtworksBuilder_;
            if (z0Var != null) {
                z0Var.f(dataArtworkProtobuf);
                return this;
            }
            dataArtworkProtobuf.getClass();
            ensureDataArtworksIsMutable();
            this.dataArtworks_.add(dataArtworkProtobuf);
            onChanged();
            return this;
        }

        public DataArtworkProtobuf.Builder addDataArtworksBuilder() {
            return (DataArtworkProtobuf.Builder) getDataArtworksFieldBuilder().d(DataArtworkProtobuf.getDefaultInstance());
        }

        public Builder addRemoteArtworks(RemoteArtworkProtobuf remoteArtworkProtobuf) {
            z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> z0Var = this.remoteArtworksBuilder_;
            if (z0Var != null) {
                z0Var.f(remoteArtworkProtobuf);
                return this;
            }
            remoteArtworkProtobuf.getClass();
            ensureRemoteArtworksIsMutable();
            this.remoteArtworks_.add(remoteArtworkProtobuf);
            onChanged();
            return this;
        }

        public RemoteArtworkProtobuf.Builder addRemoteArtworksBuilder() {
            return (RemoteArtworkProtobuf.Builder) getRemoteArtworksFieldBuilder().d(RemoteArtworkProtobuf.getDefaultInstance());
        }

        public Builder addSections(ContentItemProtobuf contentItemProtobuf) {
            z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> z0Var = this.sectionsBuilder_;
            if (z0Var != null) {
                z0Var.f(contentItemProtobuf);
                return this;
            }
            contentItemProtobuf.getClass();
            ensureSectionsIsMutable();
            this.sections_.add(contentItemProtobuf);
            onChanged();
            return this;
        }

        public Builder addSectionsBuilder() {
            return (Builder) getSectionsFieldBuilder().d(ContentItemProtobuf.getDefaultInstance());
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
            this.availableArtworkFormats_ = P.f55801c;
            this.bitField0_ &= -32769;
            onChanged();
            return this;
        }

        public Builder clearAvailableLanguageOptions() {
            z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> z0Var = this.availableLanguageOptionsBuilder_;
            if (z0Var != null) {
                z0Var.h();
                return this;
            }
            this.availableLanguageOptions_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -17;
            onChanged();
            return this;
        }

        public Builder clearAvailableRemoteArtworkFormats() {
            this.availableRemoteArtworkFormats_ = P.f55801c;
            this.bitField0_ &= -65537;
            onChanged();
            return this;
        }

        public Builder clearCurrentLanguageOptions() {
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var = this.currentLanguageOptionsBuilder_;
            if (z0Var != null) {
                z0Var.h();
                return this;
            }
            this.currentLanguageOptions_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -33;
            onChanged();
            return this;
        }

        public Builder clearDataArtworks() {
            z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> z0Var = this.dataArtworksBuilder_;
            if (z0Var != null) {
                z0Var.h();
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
            C0<LyricsItemProtobuf, LyricsItemProtobuf.Builder, LyricsItemProtobufOrBuilder> c10 = this.lyricsBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.lyricsBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearMetadata() {
            this.bitField0_ &= -3;
            this.metadata_ = null;
            C0<ContentItemMetadataProtobuf, ContentItemMetadataProtobuf.Builder, ContentItemMetadataProtobufOrBuilder> c10 = this.metadataBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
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
            z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> z0Var = this.remoteArtworksBuilder_;
            if (z0Var != null) {
                z0Var.h();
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
            z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> z0Var = this.sectionsBuilder_;
            if (z0Var != null) {
                z0Var.h();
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
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.ancestorIdentifier_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public AbstractC4890h getAncestorIdentifierBytes() {
            Object obj = this.ancestorIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.ancestorIdentifier_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public AbstractC4890h getArtworkData() {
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
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.associatedParticipantIdentifier_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public AbstractC4890h getAssociatedParticipantIdentifierBytes() {
            Object obj = this.associatedParticipantIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.associatedParticipantIdentifier_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public String getAvailableArtworkFormats(int i10) {
            return this.availableArtworkFormats_.get(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public AbstractC4890h getAvailableArtworkFormatsBytes(int i10) {
            return this.availableArtworkFormats_.t(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public int getAvailableArtworkFormatsCount() {
            return this.availableArtworkFormats_.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public LanguageOptionGroupProtobuf getAvailableLanguageOptions(int i10) {
            z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> z0Var = this.availableLanguageOptionsBuilder_;
            return z0Var == null ? this.availableLanguageOptions_.get(i10) : (LanguageOptionGroupProtobuf) z0Var.m(i10, false);
        }

        public LanguageOptionGroupProtobuf.Builder getAvailableLanguageOptionsBuilder(int i10) {
            return (LanguageOptionGroupProtobuf.Builder) getAvailableLanguageOptionsFieldBuilder().k(i10);
        }

        public List<LanguageOptionGroupProtobuf.Builder> getAvailableLanguageOptionsBuilderList() {
            return getAvailableLanguageOptionsFieldBuilder().l();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public int getAvailableLanguageOptionsCount() {
            z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> z0Var = this.availableLanguageOptionsBuilder_;
            return z0Var == null ? this.availableLanguageOptions_.size() : z0Var.f56488b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public List<LanguageOptionGroupProtobuf> getAvailableLanguageOptionsList() {
            z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> z0Var = this.availableLanguageOptionsBuilder_;
            return z0Var == null ? Collections.unmodifiableList(this.availableLanguageOptions_) : z0Var.n();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public LanguageOptionGroupProtobufOrBuilder getAvailableLanguageOptionsOrBuilder(int i10) {
            z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> z0Var = this.availableLanguageOptionsBuilder_;
            return z0Var == null ? this.availableLanguageOptions_.get(i10) : (LanguageOptionGroupProtobufOrBuilder) z0Var.o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public List<? extends LanguageOptionGroupProtobufOrBuilder> getAvailableLanguageOptionsOrBuilderList() {
            z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> z0Var = this.availableLanguageOptionsBuilder_;
            return z0Var != null ? z0Var.p() : Collections.unmodifiableList(this.availableLanguageOptions_);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public String getAvailableRemoteArtworkFormats(int i10) {
            return this.availableRemoteArtworkFormats_.get(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public AbstractC4890h getAvailableRemoteArtworkFormatsBytes(int i10) {
            return this.availableRemoteArtworkFormats_.t(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public int getAvailableRemoteArtworkFormatsCount() {
            return this.availableRemoteArtworkFormats_.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public LanguageOptionProtobuf getCurrentLanguageOptions(int i10) {
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var = this.currentLanguageOptionsBuilder_;
            return z0Var == null ? this.currentLanguageOptions_.get(i10) : (LanguageOptionProtobuf) z0Var.m(i10, false);
        }

        public LanguageOptionProtobuf.Builder getCurrentLanguageOptionsBuilder(int i10) {
            return (LanguageOptionProtobuf.Builder) getCurrentLanguageOptionsFieldBuilder().k(i10);
        }

        public List<LanguageOptionProtobuf.Builder> getCurrentLanguageOptionsBuilderList() {
            return getCurrentLanguageOptionsFieldBuilder().l();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public int getCurrentLanguageOptionsCount() {
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var = this.currentLanguageOptionsBuilder_;
            return z0Var == null ? this.currentLanguageOptions_.size() : z0Var.f56488b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public List<LanguageOptionProtobuf> getCurrentLanguageOptionsList() {
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var = this.currentLanguageOptionsBuilder_;
            return z0Var == null ? Collections.unmodifiableList(this.currentLanguageOptions_) : z0Var.n();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public LanguageOptionProtobufOrBuilder getCurrentLanguageOptionsOrBuilder(int i10) {
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var = this.currentLanguageOptionsBuilder_;
            return z0Var == null ? this.currentLanguageOptions_.get(i10) : (LanguageOptionProtobufOrBuilder) z0Var.o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public List<? extends LanguageOptionProtobufOrBuilder> getCurrentLanguageOptionsOrBuilderList() {
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var = this.currentLanguageOptionsBuilder_;
            return z0Var != null ? z0Var.p() : Collections.unmodifiableList(this.currentLanguageOptions_);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public DataArtworkProtobuf getDataArtworks(int i10) {
            z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> z0Var = this.dataArtworksBuilder_;
            return z0Var == null ? this.dataArtworks_.get(i10) : (DataArtworkProtobuf) z0Var.m(i10, false);
        }

        public DataArtworkProtobuf.Builder getDataArtworksBuilder(int i10) {
            return (DataArtworkProtobuf.Builder) getDataArtworksFieldBuilder().k(i10);
        }

        public List<DataArtworkProtobuf.Builder> getDataArtworksBuilderList() {
            return getDataArtworksFieldBuilder().l();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public int getDataArtworksCount() {
            z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> z0Var = this.dataArtworksBuilder_;
            return z0Var == null ? this.dataArtworks_.size() : z0Var.f56488b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public List<DataArtworkProtobuf> getDataArtworksList() {
            z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> z0Var = this.dataArtworksBuilder_;
            return z0Var == null ? Collections.unmodifiableList(this.dataArtworks_) : z0Var.n();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public DataArtworkProtobufOrBuilder getDataArtworksOrBuilder(int i10) {
            z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> z0Var = this.dataArtworksBuilder_;
            return z0Var == null ? this.dataArtworks_.get(i10) : (DataArtworkProtobufOrBuilder) z0Var.o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public List<? extends DataArtworkProtobufOrBuilder> getDataArtworksOrBuilderList() {
            z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> z0Var = this.dataArtworksBuilder_;
            return z0Var != null ? z0Var.p() : Collections.unmodifiableList(this.dataArtworks_);
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRContentItemProto.internal_static_ContentItemProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public String getIdentifier() {
            Object obj = this.identifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.identifier_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public AbstractC4890h getIdentifierBytes() {
            Object obj = this.identifier_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.identifier_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public String getInfo() {
            Object obj = this.info_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.info_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public AbstractC4890h getInfoBytes() {
            Object obj = this.info_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.info_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public LyricsItemProtobuf getLyrics() {
            C0<LyricsItemProtobuf, LyricsItemProtobuf.Builder, LyricsItemProtobufOrBuilder> c10 = this.lyricsBuilder_;
            if (c10 != null) {
                return (LyricsItemProtobuf) c10.e();
            }
            LyricsItemProtobuf lyricsItemProtobuf = this.lyrics_;
            return lyricsItemProtobuf == null ? LyricsItemProtobuf.getDefaultInstance() : lyricsItemProtobuf;
        }

        public LyricsItemProtobuf.Builder getLyricsBuilder() {
            this.bitField0_ |= 64;
            onChanged();
            return (LyricsItemProtobuf.Builder) getLyricsFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public LyricsItemProtobufOrBuilder getLyricsOrBuilder() {
            C0<LyricsItemProtobuf, LyricsItemProtobuf.Builder, LyricsItemProtobufOrBuilder> c10 = this.lyricsBuilder_;
            if (c10 != null) {
                return (LyricsItemProtobufOrBuilder) c10.f();
            }
            LyricsItemProtobuf lyricsItemProtobuf = this.lyrics_;
            return lyricsItemProtobuf == null ? LyricsItemProtobuf.getDefaultInstance() : lyricsItemProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public ContentItemMetadataProtobuf getMetadata() {
            C0<ContentItemMetadataProtobuf, ContentItemMetadataProtobuf.Builder, ContentItemMetadataProtobufOrBuilder> c10 = this.metadataBuilder_;
            if (c10 != null) {
                return (ContentItemMetadataProtobuf) c10.e();
            }
            ContentItemMetadataProtobuf contentItemMetadataProtobuf = this.metadata_;
            return contentItemMetadataProtobuf == null ? ContentItemMetadataProtobuf.getDefaultInstance() : contentItemMetadataProtobuf;
        }

        public ContentItemMetadataProtobuf.Builder getMetadataBuilder() {
            this.bitField0_ |= 2;
            onChanged();
            return (ContentItemMetadataProtobuf.Builder) getMetadataFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public ContentItemMetadataProtobufOrBuilder getMetadataOrBuilder() {
            C0<ContentItemMetadataProtobuf, ContentItemMetadataProtobuf.Builder, ContentItemMetadataProtobufOrBuilder> c10 = this.metadataBuilder_;
            if (c10 != null) {
                return (ContentItemMetadataProtobufOrBuilder) c10.f();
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
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.parentIdentifier_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public AbstractC4890h getParentIdentifierBytes() {
            Object obj = this.parentIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.parentIdentifier_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public String getQueueIdentifier() {
            Object obj = this.queueIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.queueIdentifier_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public AbstractC4890h getQueueIdentifierBytes() {
            Object obj = this.queueIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.queueIdentifier_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public RemoteArtworkProtobuf getRemoteArtworks(int i10) {
            z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> z0Var = this.remoteArtworksBuilder_;
            return z0Var == null ? this.remoteArtworks_.get(i10) : (RemoteArtworkProtobuf) z0Var.m(i10, false);
        }

        public RemoteArtworkProtobuf.Builder getRemoteArtworksBuilder(int i10) {
            return (RemoteArtworkProtobuf.Builder) getRemoteArtworksFieldBuilder().k(i10);
        }

        public List<RemoteArtworkProtobuf.Builder> getRemoteArtworksBuilderList() {
            return getRemoteArtworksFieldBuilder().l();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public int getRemoteArtworksCount() {
            z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> z0Var = this.remoteArtworksBuilder_;
            return z0Var == null ? this.remoteArtworks_.size() : z0Var.f56488b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public List<RemoteArtworkProtobuf> getRemoteArtworksList() {
            z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> z0Var = this.remoteArtworksBuilder_;
            return z0Var == null ? Collections.unmodifiableList(this.remoteArtworks_) : z0Var.n();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public RemoteArtworkProtobufOrBuilder getRemoteArtworksOrBuilder(int i10) {
            z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> z0Var = this.remoteArtworksBuilder_;
            return z0Var == null ? this.remoteArtworks_.get(i10) : (RemoteArtworkProtobufOrBuilder) z0Var.o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public List<? extends RemoteArtworkProtobufOrBuilder> getRemoteArtworksOrBuilderList() {
            z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> z0Var = this.remoteArtworksBuilder_;
            return z0Var != null ? z0Var.p() : Collections.unmodifiableList(this.remoteArtworks_);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public String getRequestIdentifier() {
            Object obj = this.requestIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.requestIdentifier_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public AbstractC4890h getRequestIdentifierBytes() {
            Object obj = this.requestIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.requestIdentifier_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public ContentItemProtobuf getSections(int i10) {
            z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> z0Var = this.sectionsBuilder_;
            return z0Var == null ? this.sections_.get(i10) : (ContentItemProtobuf) z0Var.m(i10, false);
        }

        public Builder getSectionsBuilder(int i10) {
            return (Builder) getSectionsFieldBuilder().k(i10);
        }

        public List<Builder> getSectionsBuilderList() {
            return getSectionsFieldBuilder().l();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public int getSectionsCount() {
            z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> z0Var = this.sectionsBuilder_;
            return z0Var == null ? this.sections_.size() : z0Var.f56488b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public List<ContentItemProtobuf> getSectionsList() {
            z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> z0Var = this.sectionsBuilder_;
            return z0Var == null ? Collections.unmodifiableList(this.sections_) : z0Var.n();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public ContentItemProtobufOrBuilder getSectionsOrBuilder(int i10) {
            z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> z0Var = this.sectionsBuilder_;
            return z0Var == null ? this.sections_.get(i10) : (ContentItemProtobufOrBuilder) z0Var.o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public List<? extends ContentItemProtobufOrBuilder> getSectionsOrBuilderList() {
            z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> z0Var = this.sectionsBuilder_;
            return z0Var != null ? z0Var.p() : Collections.unmodifiableList(this.sections_);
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
            return (this.bitField0_ & C.ROLE_FLAG_EASY_TO_READ) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public boolean hasArtworkDataWidth() {
            return (this.bitField0_ & 4096) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public boolean hasAssociatedParticipantIdentifier() {
            return (this.bitField0_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0;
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
            return (this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRContentItemProto.internal_static_ContentItemProtobuf_fieldAccessorTable;
            fVar.c(ContentItemProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeLyrics(LyricsItemProtobuf lyricsItemProtobuf) {
            LyricsItemProtobuf lyricsItemProtobuf2;
            C0<LyricsItemProtobuf, LyricsItemProtobuf.Builder, LyricsItemProtobufOrBuilder> c10 = this.lyricsBuilder_;
            if (c10 != null) {
                c10.g(lyricsItemProtobuf);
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
            C0<ContentItemMetadataProtobuf, ContentItemMetadataProtobuf.Builder, ContentItemMetadataProtobufOrBuilder> c10 = this.metadataBuilder_;
            if (c10 != null) {
                c10.g(contentItemMetadataProtobuf);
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
            z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> z0Var = this.availableLanguageOptionsBuilder_;
            if (z0Var != null) {
                z0Var.s(i10);
                return this;
            }
            ensureAvailableLanguageOptionsIsMutable();
            this.availableLanguageOptions_.remove(i10);
            onChanged();
            return this;
        }

        public Builder removeCurrentLanguageOptions(int i10) {
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var = this.currentLanguageOptionsBuilder_;
            if (z0Var != null) {
                z0Var.s(i10);
                return this;
            }
            ensureCurrentLanguageOptionsIsMutable();
            this.currentLanguageOptions_.remove(i10);
            onChanged();
            return this;
        }

        public Builder removeDataArtworks(int i10) {
            z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> z0Var = this.dataArtworksBuilder_;
            if (z0Var != null) {
                z0Var.s(i10);
                return this;
            }
            ensureDataArtworksIsMutable();
            this.dataArtworks_.remove(i10);
            onChanged();
            return this;
        }

        public Builder removeRemoteArtworks(int i10) {
            z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> z0Var = this.remoteArtworksBuilder_;
            if (z0Var != null) {
                z0Var.s(i10);
                return this;
            }
            ensureRemoteArtworksIsMutable();
            this.remoteArtworks_.remove(i10);
            onChanged();
            return this;
        }

        public Builder removeSections(int i10) {
            z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> z0Var = this.sectionsBuilder_;
            if (z0Var != null) {
                z0Var.s(i10);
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

        public Builder setAncestorIdentifierBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.ancestorIdentifier_ = abstractC4890h;
            this.bitField0_ |= 512;
            onChanged();
            return this;
        }

        public Builder setArtworkData(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.artworkData_ = abstractC4890h;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setArtworkDataHeight(int i10) {
            this.artworkDataHeight_ = i10;
            this.bitField0_ |= C.ROLE_FLAG_EASY_TO_READ;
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
            this.bitField0_ |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            onChanged();
            return this;
        }

        public Builder setAssociatedParticipantIdentifierBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.associatedParticipantIdentifier_ = abstractC4890h;
            this.bitField0_ |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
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
            z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> z0Var = this.availableLanguageOptionsBuilder_;
            if (z0Var != null) {
                z0Var.t(i10, languageOptionGroupProtobuf);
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
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var = this.currentLanguageOptionsBuilder_;
            if (z0Var != null) {
                z0Var.t(i10, languageOptionProtobuf);
                return this;
            }
            languageOptionProtobuf.getClass();
            ensureCurrentLanguageOptionsIsMutable();
            this.currentLanguageOptions_.set(i10, languageOptionProtobuf);
            onChanged();
            return this;
        }

        public Builder setDataArtworks(int i10, DataArtworkProtobuf dataArtworkProtobuf) {
            z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> z0Var = this.dataArtworksBuilder_;
            if (z0Var != null) {
                z0Var.t(i10, dataArtworkProtobuf);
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

        public Builder setIdentifierBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.identifier_ = abstractC4890h;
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

        public Builder setInfoBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.info_ = abstractC4890h;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setLyrics(LyricsItemProtobuf lyricsItemProtobuf) {
            C0<LyricsItemProtobuf, LyricsItemProtobuf.Builder, LyricsItemProtobufOrBuilder> c10 = this.lyricsBuilder_;
            if (c10 == null) {
                lyricsItemProtobuf.getClass();
                this.lyrics_ = lyricsItemProtobuf;
            } else {
                c10.i(lyricsItemProtobuf);
            }
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setMetadata(ContentItemMetadataProtobuf contentItemMetadataProtobuf) {
            C0<ContentItemMetadataProtobuf, ContentItemMetadataProtobuf.Builder, ContentItemMetadataProtobufOrBuilder> c10 = this.metadataBuilder_;
            if (c10 == null) {
                contentItemMetadataProtobuf.getClass();
                this.metadata_ = contentItemMetadataProtobuf;
            } else {
                c10.i(contentItemMetadataProtobuf);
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

        public Builder setParentIdentifierBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.parentIdentifier_ = abstractC4890h;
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

        public Builder setQueueIdentifierBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.queueIdentifier_ = abstractC4890h;
            this.bitField0_ |= 1024;
            onChanged();
            return this;
        }

        public Builder setRemoteArtworks(int i10, RemoteArtworkProtobuf remoteArtworkProtobuf) {
            z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> z0Var = this.remoteArtworksBuilder_;
            if (z0Var != null) {
                z0Var.t(i10, remoteArtworkProtobuf);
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
            this.bitField0_ |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            onChanged();
            return this;
        }

        public Builder setRequestIdentifierBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.requestIdentifier_ = abstractC4890h;
            this.bitField0_ |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            onChanged();
            return this;
        }

        public Builder setSections(int i10, ContentItemProtobuf contentItemProtobuf) {
            z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> z0Var = this.sectionsBuilder_;
            if (z0Var != null) {
                z0Var.t(i10, contentItemProtobuf);
                return this;
            }
            contentItemProtobuf.getClass();
            ensureSectionsIsMutable();
            this.sections_.set(i10, contentItemProtobuf);
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public w0 getAvailableArtworkFormatsList() {
            return this.availableArtworkFormats_.o();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public w0 getAvailableRemoteArtworkFormatsList() {
            return this.availableRemoteArtworkFormats_.o();
        }

        private Builder() {
            this.identifier_ = "";
            this.artworkData_ = AbstractC4890h.f55854b;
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
            P p8 = P.f55801c;
            this.availableArtworkFormats_ = p8;
            this.availableRemoteArtworkFormats_ = p8;
            this.dataArtworks_ = list;
            this.remoteArtworks_ = list;
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public ContentItemProtobuf build() {
            ContentItemProtobuf contentItemProtobufBuildPartial = buildPartial();
            if (contentItemProtobufBuildPartial.isInitialized()) {
                return contentItemProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) contentItemProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public ContentItemProtobuf buildPartial() {
            ContentItemProtobuf contentItemProtobuf = new ContentItemProtobuf(this);
            buildPartialRepeatedFields(contentItemProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(contentItemProtobuf);
            }
            onBuilt();
            return contentItemProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public ContentItemProtobuf getDefaultInstanceForType() {
            return ContentItemProtobuf.getDefaultInstance();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder setField(C4908q.g gVar, Object obj) {
            return (Builder) super.setField(gVar, obj);
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public Builder mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
            return (Builder) super.mo31setRepeatedField(gVar, i10, obj);
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final Builder setUnknownFields(M0 m10) {
            return (Builder) super.setUnknownFields(m10);
        }

        public LanguageOptionGroupProtobuf.Builder addAvailableLanguageOptionsBuilder(int i10) {
            return (LanguageOptionGroupProtobuf.Builder) getAvailableLanguageOptionsFieldBuilder().c(i10, LanguageOptionGroupProtobuf.getDefaultInstance());
        }

        public LanguageOptionProtobuf.Builder addCurrentLanguageOptionsBuilder(int i10) {
            return (LanguageOptionProtobuf.Builder) getCurrentLanguageOptionsFieldBuilder().c(i10, LanguageOptionProtobuf.getDefaultInstance());
        }

        public DataArtworkProtobuf.Builder addDataArtworksBuilder(int i10) {
            return (DataArtworkProtobuf.Builder) getDataArtworksFieldBuilder().c(i10, DataArtworkProtobuf.getDefaultInstance());
        }

        public RemoteArtworkProtobuf.Builder addRemoteArtworksBuilder(int i10) {
            return (RemoteArtworkProtobuf.Builder) getRemoteArtworksFieldBuilder().c(i10, RemoteArtworkProtobuf.getDefaultInstance());
        }

        public Builder addSectionsBuilder(int i10) {
            return (Builder) getSectionsFieldBuilder().c(i10, ContentItemProtobuf.getDefaultInstance());
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public Builder mo28clearOneof(C4908q.k kVar) {
            return (Builder) super.mo28clearOneof(kVar);
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public final Builder mo30mergeUnknownFields(M0 m10) {
            return (Builder) super.mo30mergeUnknownFields(m10);
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public Builder mo27clear() {
            super.mo27clear();
            this.bitField0_ = 0;
            this.identifier_ = "";
            this.metadata_ = null;
            C0<ContentItemMetadataProtobuf, ContentItemMetadataProtobuf.Builder, ContentItemMetadataProtobufOrBuilder> c10 = this.metadataBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.metadataBuilder_ = null;
            }
            this.artworkData_ = AbstractC4890h.f55854b;
            this.info_ = "";
            z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> z0Var = this.availableLanguageOptionsBuilder_;
            if (z0Var == null) {
                this.availableLanguageOptions_ = Collections.EMPTY_LIST;
            } else {
                this.availableLanguageOptions_ = null;
                z0Var.h();
            }
            this.bitField0_ &= -17;
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var2 = this.currentLanguageOptionsBuilder_;
            if (z0Var2 == null) {
                this.currentLanguageOptions_ = Collections.EMPTY_LIST;
            } else {
                this.currentLanguageOptions_ = null;
                z0Var2.h();
            }
            this.bitField0_ &= -33;
            this.lyrics_ = null;
            C0<LyricsItemProtobuf, LyricsItemProtobuf.Builder, LyricsItemProtobufOrBuilder> c11 = this.lyricsBuilder_;
            if (c11 != null) {
                c11.f55632a = null;
                this.lyricsBuilder_ = null;
            }
            z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> z0Var3 = this.sectionsBuilder_;
            if (z0Var3 == null) {
                this.sections_ = Collections.EMPTY_LIST;
            } else {
                this.sections_ = null;
                z0Var3.h();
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
            P p8 = P.f55801c;
            this.availableArtworkFormats_ = p8;
            this.availableRemoteArtworkFormats_ = p8;
            this.bitField0_ = (-98433) & i10;
            z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> z0Var4 = this.dataArtworksBuilder_;
            if (z0Var4 == null) {
                this.dataArtworks_ = Collections.EMPTY_LIST;
            } else {
                this.dataArtworks_ = null;
                z0Var4.h();
            }
            this.bitField0_ &= -131073;
            z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> z0Var5 = this.remoteArtworksBuilder_;
            if (z0Var5 == null) {
                this.remoteArtworks_ = Collections.EMPTY_LIST;
            } else {
                this.remoteArtworks_ = null;
                z0Var5.h();
            }
            this.bitField0_ &= -262145;
            return this;
        }

        public Builder addAvailableLanguageOptions(int i10, LanguageOptionGroupProtobuf languageOptionGroupProtobuf) {
            z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> z0Var = this.availableLanguageOptionsBuilder_;
            if (z0Var == null) {
                languageOptionGroupProtobuf.getClass();
                ensureAvailableLanguageOptionsIsMutable();
                this.availableLanguageOptions_.add(i10, languageOptionGroupProtobuf);
                onChanged();
                return this;
            }
            z0Var.e(i10, languageOptionGroupProtobuf);
            return this;
        }

        public Builder addCurrentLanguageOptions(int i10, LanguageOptionProtobuf languageOptionProtobuf) {
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var = this.currentLanguageOptionsBuilder_;
            if (z0Var == null) {
                languageOptionProtobuf.getClass();
                ensureCurrentLanguageOptionsIsMutable();
                this.currentLanguageOptions_.add(i10, languageOptionProtobuf);
                onChanged();
                return this;
            }
            z0Var.e(i10, languageOptionProtobuf);
            return this;
        }

        public Builder addDataArtworks(int i10, DataArtworkProtobuf dataArtworkProtobuf) {
            z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> z0Var = this.dataArtworksBuilder_;
            if (z0Var == null) {
                dataArtworkProtobuf.getClass();
                ensureDataArtworksIsMutable();
                this.dataArtworks_.add(i10, dataArtworkProtobuf);
                onChanged();
                return this;
            }
            z0Var.e(i10, dataArtworkProtobuf);
            return this;
        }

        public Builder addRemoteArtworks(int i10, RemoteArtworkProtobuf remoteArtworkProtobuf) {
            z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> z0Var = this.remoteArtworksBuilder_;
            if (z0Var == null) {
                remoteArtworkProtobuf.getClass();
                ensureRemoteArtworksIsMutable();
                this.remoteArtworks_.add(i10, remoteArtworkProtobuf);
                onChanged();
                return this;
            }
            z0Var.e(i10, remoteArtworkProtobuf);
            return this;
        }

        public Builder addSections(int i10, ContentItemProtobuf contentItemProtobuf) {
            z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> z0Var = this.sectionsBuilder_;
            if (z0Var == null) {
                contentItemProtobuf.getClass();
                ensureSectionsIsMutable();
                this.sections_.add(i10, contentItemProtobuf);
                onChanged();
                return this;
            }
            z0Var.e(i10, contentItemProtobuf);
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof ContentItemProtobuf) {
                return mergeFrom((ContentItemProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setAvailableLanguageOptions(int i10, LanguageOptionGroupProtobuf.Builder builder) {
            z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> z0Var = this.availableLanguageOptionsBuilder_;
            if (z0Var == null) {
                ensureAvailableLanguageOptionsIsMutable();
                this.availableLanguageOptions_.set(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.t(i10, builder.build());
            return this;
        }

        public Builder setCurrentLanguageOptions(int i10, LanguageOptionProtobuf.Builder builder) {
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var = this.currentLanguageOptionsBuilder_;
            if (z0Var == null) {
                ensureCurrentLanguageOptionsIsMutable();
                this.currentLanguageOptions_.set(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.t(i10, builder.build());
            return this;
        }

        public Builder setDataArtworks(int i10, DataArtworkProtobuf.Builder builder) {
            z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> z0Var = this.dataArtworksBuilder_;
            if (z0Var == null) {
                ensureDataArtworksIsMutable();
                this.dataArtworks_.set(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.t(i10, builder.build());
            return this;
        }

        public Builder setLyrics(LyricsItemProtobuf.Builder builder) {
            C0<LyricsItemProtobuf, LyricsItemProtobuf.Builder, LyricsItemProtobufOrBuilder> c10 = this.lyricsBuilder_;
            if (c10 == null) {
                this.lyrics_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setMetadata(ContentItemMetadataProtobuf.Builder builder) {
            C0<ContentItemMetadataProtobuf, ContentItemMetadataProtobuf.Builder, ContentItemMetadataProtobufOrBuilder> c10 = this.metadataBuilder_;
            if (c10 == null) {
                this.metadata_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setRemoteArtworks(int i10, RemoteArtworkProtobuf.Builder builder) {
            z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> z0Var = this.remoteArtworksBuilder_;
            if (z0Var == null) {
                ensureRemoteArtworksIsMutable();
                this.remoteArtworks_.set(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.t(i10, builder.build());
            return this;
        }

        public Builder setSections(int i10, Builder builder) {
            z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> z0Var = this.sectionsBuilder_;
            if (z0Var == null) {
                ensureSectionsIsMutable();
                this.sections_.set(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.t(i10, builder.build());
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
                if (!this.availableLanguageOptionsBuilder_.f56488b.isEmpty()) {
                    this.availableLanguageOptionsBuilder_.b(contentItemProtobuf.availableLanguageOptions_);
                } else {
                    this.availableLanguageOptionsBuilder_.f56487a = null;
                    this.availableLanguageOptionsBuilder_ = null;
                    this.availableLanguageOptions_ = contentItemProtobuf.availableLanguageOptions_;
                    this.bitField0_ &= -17;
                    this.availableLanguageOptionsBuilder_ = I.alwaysUseFieldBuilders ? getAvailableLanguageOptionsFieldBuilder() : null;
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
                if (!this.currentLanguageOptionsBuilder_.f56488b.isEmpty()) {
                    this.currentLanguageOptionsBuilder_.b(contentItemProtobuf.currentLanguageOptions_);
                } else {
                    this.currentLanguageOptionsBuilder_.f56487a = null;
                    this.currentLanguageOptionsBuilder_ = null;
                    this.currentLanguageOptions_ = contentItemProtobuf.currentLanguageOptions_;
                    this.bitField0_ &= -33;
                    this.currentLanguageOptionsBuilder_ = I.alwaysUseFieldBuilders ? getCurrentLanguageOptionsFieldBuilder() : null;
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
                if (!this.sectionsBuilder_.f56488b.isEmpty()) {
                    this.sectionsBuilder_.b(contentItemProtobuf.sections_);
                } else {
                    this.sectionsBuilder_.f56487a = null;
                    this.sectionsBuilder_ = null;
                    this.sections_ = contentItemProtobuf.sections_;
                    this.bitField0_ &= -129;
                    this.sectionsBuilder_ = I.alwaysUseFieldBuilders ? getSectionsFieldBuilder() : null;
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
                this.bitField0_ |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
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
                this.bitField0_ |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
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
                if (!this.dataArtworksBuilder_.f56488b.isEmpty()) {
                    this.dataArtworksBuilder_.b(contentItemProtobuf.dataArtworks_);
                } else {
                    this.dataArtworksBuilder_.f56487a = null;
                    this.dataArtworksBuilder_ = null;
                    this.dataArtworks_ = contentItemProtobuf.dataArtworks_;
                    this.bitField0_ &= -131073;
                    this.dataArtworksBuilder_ = I.alwaysUseFieldBuilders ? getDataArtworksFieldBuilder() : null;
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
                if (!this.remoteArtworksBuilder_.f56488b.isEmpty()) {
                    this.remoteArtworksBuilder_.b(contentItemProtobuf.remoteArtworks_);
                } else {
                    this.remoteArtworksBuilder_.f56487a = null;
                    this.remoteArtworksBuilder_ = null;
                    this.remoteArtworks_ = contentItemProtobuf.remoteArtworks_;
                    this.bitField0_ &= -262145;
                    this.remoteArtworksBuilder_ = I.alwaysUseFieldBuilders ? getRemoteArtworksFieldBuilder() : null;
                }
            }
            mo30mergeUnknownFields(contentItemProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addAvailableLanguageOptions(LanguageOptionGroupProtobuf.Builder builder) {
            z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> z0Var = this.availableLanguageOptionsBuilder_;
            if (z0Var == null) {
                ensureAvailableLanguageOptionsIsMutable();
                this.availableLanguageOptions_.add(builder.build());
                onChanged();
                return this;
            }
            z0Var.f(builder.build());
            return this;
        }

        public Builder addCurrentLanguageOptions(LanguageOptionProtobuf.Builder builder) {
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var = this.currentLanguageOptionsBuilder_;
            if (z0Var == null) {
                ensureCurrentLanguageOptionsIsMutable();
                this.currentLanguageOptions_.add(builder.build());
                onChanged();
                return this;
            }
            z0Var.f(builder.build());
            return this;
        }

        public Builder addDataArtworks(DataArtworkProtobuf.Builder builder) {
            z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> z0Var = this.dataArtworksBuilder_;
            if (z0Var == null) {
                ensureDataArtworksIsMutable();
                this.dataArtworks_.add(builder.build());
                onChanged();
                return this;
            }
            z0Var.f(builder.build());
            return this;
        }

        public Builder addRemoteArtworks(RemoteArtworkProtobuf.Builder builder) {
            z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> z0Var = this.remoteArtworksBuilder_;
            if (z0Var == null) {
                ensureRemoteArtworksIsMutable();
                this.remoteArtworks_.add(builder.build());
                onChanged();
                return this;
            }
            z0Var.f(builder.build());
            return this;
        }

        public Builder addSections(Builder builder) {
            z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> z0Var = this.sectionsBuilder_;
            if (z0Var == null) {
                ensureSectionsIsMutable();
                this.sections_.add(builder.build());
                onChanged();
                return this;
            }
            z0Var.f(builder.build());
            return this;
        }

        public Builder addAvailableLanguageOptions(int i10, LanguageOptionGroupProtobuf.Builder builder) {
            z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> z0Var = this.availableLanguageOptionsBuilder_;
            if (z0Var == null) {
                ensureAvailableLanguageOptionsIsMutable();
                this.availableLanguageOptions_.add(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.e(i10, builder.build());
            return this;
        }

        public Builder addCurrentLanguageOptions(int i10, LanguageOptionProtobuf.Builder builder) {
            z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var = this.currentLanguageOptionsBuilder_;
            if (z0Var == null) {
                ensureCurrentLanguageOptionsIsMutable();
                this.currentLanguageOptions_.add(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.e(i10, builder.build());
            return this;
        }

        public Builder addDataArtworks(int i10, DataArtworkProtobuf.Builder builder) {
            z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> z0Var = this.dataArtworksBuilder_;
            if (z0Var == null) {
                ensureDataArtworksIsMutable();
                this.dataArtworks_.add(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.e(i10, builder.build());
            return this;
        }

        public Builder addRemoteArtworks(int i10, RemoteArtworkProtobuf.Builder builder) {
            z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> z0Var = this.remoteArtworksBuilder_;
            if (z0Var == null) {
                ensureRemoteArtworksIsMutable();
                this.remoteArtworks_.add(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.e(i10, builder.build());
            return this;
        }

        public Builder addSections(int i10, Builder builder) {
            z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> z0Var = this.sectionsBuilder_;
            if (z0Var == null) {
                ensureSectionsIsMutable();
                this.sections_.add(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.e(i10, builder.build());
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.identifier_ = "";
            this.artworkData_ = AbstractC4890h.f55854b;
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
            P p8 = P.f55801c;
            this.availableArtworkFormats_ = p8;
            this.availableRemoteArtworkFormats_ = p8;
            this.dataArtworks_ = list;
            this.remoteArtworks_ = list;
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public Builder mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
            c4919x.getClass();
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iF = abstractC4892i.F();
                        switch (iF) {
                            case 0:
                                break;
                            case 10:
                                this.identifier_ = abstractC4892i.m();
                                this.bitField0_ |= 1;
                                continue;
                            case 18:
                                abstractC4892i.w(getMetadataFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 2;
                                continue;
                            case 26:
                                this.artworkData_ = abstractC4892i.m();
                                this.bitField0_ |= 4;
                                continue;
                            case 34:
                                this.info_ = abstractC4892i.m();
                                this.bitField0_ |= 8;
                                continue;
                            case 42:
                                LanguageOptionGroupProtobuf languageOptionGroupProtobuf = (LanguageOptionGroupProtobuf) abstractC4892i.v(LanguageOptionGroupProtobuf.PARSER, c4919x);
                                z0<LanguageOptionGroupProtobuf, LanguageOptionGroupProtobuf.Builder, LanguageOptionGroupProtobufOrBuilder> z0Var = this.availableLanguageOptionsBuilder_;
                                if (z0Var == null) {
                                    ensureAvailableLanguageOptionsIsMutable();
                                    this.availableLanguageOptions_.add(languageOptionGroupProtobuf);
                                } else {
                                    z0Var.f(languageOptionGroupProtobuf);
                                    continue;
                                }
                                break;
                            case 50:
                                LanguageOptionProtobuf languageOptionProtobuf = (LanguageOptionProtobuf) abstractC4892i.v(LanguageOptionProtobuf.PARSER, c4919x);
                                z0<LanguageOptionProtobuf, LanguageOptionProtobuf.Builder, LanguageOptionProtobufOrBuilder> z0Var2 = this.currentLanguageOptionsBuilder_;
                                if (z0Var2 == null) {
                                    ensureCurrentLanguageOptionsIsMutable();
                                    this.currentLanguageOptions_.add(languageOptionProtobuf);
                                } else {
                                    z0Var2.f(languageOptionProtobuf);
                                    continue;
                                }
                                break;
                            case 58:
                                abstractC4892i.w(getLyricsFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 64;
                                continue;
                            case 66:
                                ContentItemProtobuf contentItemProtobuf = (ContentItemProtobuf) abstractC4892i.v(ContentItemProtobuf.PARSER, c4919x);
                                z0<ContentItemProtobuf, Builder, ContentItemProtobufOrBuilder> z0Var3 = this.sectionsBuilder_;
                                if (z0Var3 == null) {
                                    ensureSectionsIsMutable();
                                    this.sections_.add(contentItemProtobuf);
                                } else {
                                    z0Var3.f(contentItemProtobuf);
                                    continue;
                                }
                                break;
                            case 74:
                                this.parentIdentifier_ = abstractC4892i.m();
                                this.bitField0_ |= 256;
                                continue;
                            case 82:
                                this.ancestorIdentifier_ = abstractC4892i.m();
                                this.bitField0_ |= 512;
                                continue;
                            case 90:
                                this.queueIdentifier_ = abstractC4892i.m();
                                this.bitField0_ |= 1024;
                                continue;
                            case 98:
                                this.requestIdentifier_ = abstractC4892i.m();
                                this.bitField0_ |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                                continue;
                            case 104:
                                this.artworkDataWidth_ = abstractC4892i.t();
                                this.bitField0_ |= 4096;
                                continue;
                            case 112:
                                this.artworkDataHeight_ = abstractC4892i.t();
                                this.bitField0_ |= C.ROLE_FLAG_EASY_TO_READ;
                                continue;
                            case 122:
                                this.associatedParticipantIdentifier_ = abstractC4892i.m();
                                this.bitField0_ |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                                continue;
                            case 130:
                                AbstractC4890h.C0647h c0647hM = abstractC4892i.m();
                                ensureAvailableArtworkFormatsIsMutable();
                                this.availableArtworkFormats_.G(c0647hM);
                                continue;
                            case 138:
                                AbstractC4890h.C0647h c0647hM2 = abstractC4892i.m();
                                ensureAvailableRemoteArtworkFormatsIsMutable();
                                this.availableRemoteArtworkFormats_.G(c0647hM2);
                                continue;
                            case BR.footnote /* 146 */:
                                DataArtworkProtobuf dataArtworkProtobuf = (DataArtworkProtobuf) abstractC4892i.v(DataArtworkProtobuf.PARSER, c4919x);
                                z0<DataArtworkProtobuf, DataArtworkProtobuf.Builder, DataArtworkProtobufOrBuilder> z0Var4 = this.dataArtworksBuilder_;
                                if (z0Var4 == null) {
                                    ensureDataArtworksIsMutable();
                                    this.dataArtworks_.add(dataArtworkProtobuf);
                                } else {
                                    z0Var4.f(dataArtworkProtobuf);
                                    continue;
                                }
                                break;
                            case BR.hasArtistLink /* 154 */:
                                RemoteArtworkProtobuf remoteArtworkProtobuf = (RemoteArtworkProtobuf) abstractC4892i.v(RemoteArtworkProtobuf.PARSER, c4919x);
                                z0<RemoteArtworkProtobuf, RemoteArtworkProtobuf.Builder, RemoteArtworkProtobufOrBuilder> z0Var5 = this.remoteArtworksBuilder_;
                                if (z0Var5 == null) {
                                    ensureRemoteArtworksIsMutable();
                                    this.remoteArtworks_.add(remoteArtworkProtobuf);
                                } else {
                                    z0Var5.f(remoteArtworkProtobuf);
                                    continue;
                                }
                                break;
                            default:
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                    break;
                                }
                                break;
                        }
                        z10 = true;
                    } catch (L e10) {
                        throw e10.i();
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
        this((I.b<?>) builder);
    }

    public static ContentItemProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRContentItemProto.internal_static_ContentItemProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static ContentItemProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ContentItemProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ContentItemProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<ContentItemProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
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
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.ancestorIdentifier_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public AbstractC4890h getAncestorIdentifierBytes() {
        Object obj = this.ancestorIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.ancestorIdentifier_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public AbstractC4890h getArtworkData() {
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
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.associatedParticipantIdentifier_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public AbstractC4890h getAssociatedParticipantIdentifierBytes() {
        Object obj = this.associatedParticipantIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.associatedParticipantIdentifier_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public String getAvailableArtworkFormats(int i10) {
        return this.availableArtworkFormats_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public AbstractC4890h getAvailableArtworkFormatsBytes(int i10) {
        return this.availableArtworkFormats_.t(i10);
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
    public AbstractC4890h getAvailableRemoteArtworkFormatsBytes(int i10) {
        return this.availableRemoteArtworkFormats_.t(i10);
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
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.identifier_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public AbstractC4890h getIdentifierBytes() {
        Object obj = this.identifier_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.identifier_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public String getInfo() {
        Object obj = this.info_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.info_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public AbstractC4890h getInfoBytes() {
        Object obj = this.info_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.info_ = c0647hG;
        return c0647hG;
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
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.parentIdentifier_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public AbstractC4890h getParentIdentifierBytes() {
        Object obj = this.parentIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.parentIdentifier_ = c0647hG;
        return c0647hG;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<ContentItemProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public String getQueueIdentifier() {
        Object obj = this.queueIdentifier_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.queueIdentifier_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public AbstractC4890h getQueueIdentifierBytes() {
        Object obj = this.queueIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.queueIdentifier_ = c0647hG;
        return c0647hG;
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
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.requestIdentifier_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public AbstractC4890h getRequestIdentifierBytes() {
        Object obj = this.requestIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.requestIdentifier_ = c0647hG;
        return c0647hG;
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

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iComputeStringSize = (this.bitField0_ & 1) != 0 ? I.computeStringSize(1, this.identifier_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iComputeStringSize += AbstractC4896k.o(2, getMetadata());
        }
        if ((this.bitField0_ & 4) != 0) {
            iComputeStringSize += AbstractC4896k.c(3, this.artworkData_);
        }
        if ((this.bitField0_ & 8) != 0) {
            iComputeStringSize += I.computeStringSize(4, this.info_);
        }
        for (int i11 = 0; i11 < this.availableLanguageOptions_.size(); i11++) {
            iComputeStringSize += AbstractC4896k.o(5, this.availableLanguageOptions_.get(i11));
        }
        for (int i12 = 0; i12 < this.currentLanguageOptions_.size(); i12++) {
            iComputeStringSize += AbstractC4896k.o(6, this.currentLanguageOptions_.get(i12));
        }
        if ((this.bitField0_ & 16) != 0) {
            iComputeStringSize += AbstractC4896k.o(7, getLyrics());
        }
        for (int i13 = 0; i13 < this.sections_.size(); i13++) {
            iComputeStringSize += AbstractC4896k.o(8, this.sections_.get(i13));
        }
        if ((this.bitField0_ & 32) != 0) {
            iComputeStringSize += I.computeStringSize(9, this.parentIdentifier_);
        }
        if ((this.bitField0_ & 64) != 0) {
            iComputeStringSize += I.computeStringSize(10, this.ancestorIdentifier_);
        }
        if ((this.bitField0_ & 128) != 0) {
            iComputeStringSize += I.computeStringSize(11, this.queueIdentifier_);
        }
        if ((this.bitField0_ & 256) != 0) {
            iComputeStringSize += I.computeStringSize(12, this.requestIdentifier_);
        }
        if ((this.bitField0_ & 512) != 0) {
            iComputeStringSize += AbstractC4896k.k(13, this.artworkDataWidth_);
        }
        if ((this.bitField0_ & 1024) != 0) {
            iComputeStringSize += AbstractC4896k.k(14, this.artworkDataHeight_);
        }
        if ((this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            iComputeStringSize += I.computeStringSize(15, this.associatedParticipantIdentifier_);
        }
        int iComputeStringSizeNoTag = 0;
        for (int i14 = 0; i14 < this.availableArtworkFormats_.size(); i14++) {
            iComputeStringSizeNoTag += I.computeStringSizeNoTag(this.availableArtworkFormats_.C(i14));
        }
        int size = (getAvailableArtworkFormatsList().size() * 2) + iComputeStringSize + iComputeStringSizeNoTag;
        int iComputeStringSizeNoTag2 = 0;
        for (int i15 = 0; i15 < this.availableRemoteArtworkFormats_.size(); i15++) {
            iComputeStringSizeNoTag2 += I.computeStringSizeNoTag(this.availableRemoteArtworkFormats_.C(i15));
        }
        int size2 = (getAvailableRemoteArtworkFormatsList().size() * 2) + size + iComputeStringSizeNoTag2;
        for (int i16 = 0; i16 < this.dataArtworks_.size(); i16++) {
            size2 += AbstractC4896k.o(18, this.dataArtworks_.get(i16));
        }
        for (int i17 = 0; i17 < this.remoteArtworks_.size(); i17++) {
            size2 += AbstractC4896k.o(19, this.remoteArtworks_.get(i17));
        }
        int serializedSize = getUnknownFields().getSerializedSize() + size2;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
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
        return (this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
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

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasIdentifier()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + getIdentifier().hashCode();
        }
        if (hasMetadata()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getMetadata().hashCode();
        }
        if (hasArtworkData()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getArtworkData().hashCode();
        }
        if (hasInfo()) {
            iHashCode = b.a(iHashCode, 37, 4, 53) + getInfo().hashCode();
        }
        if (getAvailableLanguageOptionsCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 5, 53) + getAvailableLanguageOptionsList().hashCode();
        }
        if (getCurrentLanguageOptionsCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 6, 53) + getCurrentLanguageOptionsList().hashCode();
        }
        if (hasLyrics()) {
            iHashCode = b.a(iHashCode, 37, 7, 53) + getLyrics().hashCode();
        }
        if (getSectionsCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 8, 53) + getSectionsList().hashCode();
        }
        if (hasParentIdentifier()) {
            iHashCode = b.a(iHashCode, 37, 9, 53) + getParentIdentifier().hashCode();
        }
        if (hasAncestorIdentifier()) {
            iHashCode = b.a(iHashCode, 37, 10, 53) + getAncestorIdentifier().hashCode();
        }
        if (hasQueueIdentifier()) {
            iHashCode = b.a(iHashCode, 37, 11, 53) + getQueueIdentifier().hashCode();
        }
        if (hasRequestIdentifier()) {
            iHashCode = b.a(iHashCode, 37, 12, 53) + getRequestIdentifier().hashCode();
        }
        if (hasArtworkDataWidth()) {
            iHashCode = b.a(iHashCode, 37, 13, 53) + getArtworkDataWidth();
        }
        if (hasArtworkDataHeight()) {
            iHashCode = b.a(iHashCode, 37, 14, 53) + getArtworkDataHeight();
        }
        if (hasAssociatedParticipantIdentifier()) {
            iHashCode = b.a(iHashCode, 37, 15, 53) + getAssociatedParticipantIdentifier().hashCode();
        }
        if (getAvailableArtworkFormatsCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 16, 53) + getAvailableArtworkFormatsList().hashCode();
        }
        if (getAvailableRemoteArtworkFormatsCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 17, 53) + getAvailableRemoteArtworkFormatsList().hashCode();
        }
        if (getDataArtworksCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 18, 53) + getDataArtworksList().hashCode();
        }
        if (getRemoteArtworksCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 19, 53) + getRemoteArtworksList().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRContentItemProto.internal_static_ContentItemProtobuf_fieldAccessorTable;
        fVar.c(ContentItemProtobuf.class, Builder.class);
        return fVar;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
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

    @Override // com.google.protobuf.I
    public Object newInstance(I.g gVar) {
        return new ContentItemProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            I.writeString(abstractC4896k, 1, this.identifier_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC4896k.J(2, getMetadata());
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC4896k.z(3, this.artworkData_);
        }
        if ((this.bitField0_ & 8) != 0) {
            I.writeString(abstractC4896k, 4, this.info_);
        }
        for (int i10 = 0; i10 < this.availableLanguageOptions_.size(); i10++) {
            abstractC4896k.J(5, this.availableLanguageOptions_.get(i10));
        }
        for (int i11 = 0; i11 < this.currentLanguageOptions_.size(); i11++) {
            abstractC4896k.J(6, this.currentLanguageOptions_.get(i11));
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC4896k.J(7, getLyrics());
        }
        for (int i12 = 0; i12 < this.sections_.size(); i12++) {
            abstractC4896k.J(8, this.sections_.get(i12));
        }
        if ((this.bitField0_ & 32) != 0) {
            I.writeString(abstractC4896k, 9, this.parentIdentifier_);
        }
        if ((this.bitField0_ & 64) != 0) {
            I.writeString(abstractC4896k, 10, this.ancestorIdentifier_);
        }
        if ((this.bitField0_ & 128) != 0) {
            I.writeString(abstractC4896k, 11, this.queueIdentifier_);
        }
        if ((this.bitField0_ & 256) != 0) {
            I.writeString(abstractC4896k, 12, this.requestIdentifier_);
        }
        if ((this.bitField0_ & 512) != 0) {
            abstractC4896k.H(13, this.artworkDataWidth_);
        }
        if ((this.bitField0_ & 1024) != 0) {
            abstractC4896k.H(14, this.artworkDataHeight_);
        }
        if ((this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            I.writeString(abstractC4896k, 15, this.associatedParticipantIdentifier_);
        }
        for (int i13 = 0; i13 < this.availableArtworkFormats_.size(); i13++) {
            I.writeString(abstractC4896k, 16, this.availableArtworkFormats_.C(i13));
        }
        for (int i14 = 0; i14 < this.availableRemoteArtworkFormats_.size(); i14++) {
            I.writeString(abstractC4896k, 17, this.availableRemoteArtworkFormats_.C(i14));
        }
        for (int i15 = 0; i15 < this.dataArtworks_.size(); i15++) {
            abstractC4896k.J(18, this.dataArtworks_.get(i15));
        }
        for (int i16 = 0; i16 < this.remoteArtworks_.size(); i16++) {
            abstractC4896k.J(19, this.remoteArtworks_.get(i16));
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private ContentItemProtobuf(I.b<?> bVar) {
        super(bVar);
        this.identifier_ = "";
        this.artworkData_ = AbstractC4890h.f55854b;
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

    public static ContentItemProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public w0 getAvailableArtworkFormatsList() {
        return this.availableArtworkFormats_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public w0 getAvailableRemoteArtworkFormatsList() {
        return this.availableRemoteArtworkFormats_;
    }

    public static ContentItemProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (ContentItemProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static ContentItemProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public ContentItemProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static ContentItemProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static ContentItemProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static ContentItemProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static ContentItemProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (ContentItemProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static ContentItemProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (ContentItemProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static ContentItemProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (ContentItemProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static ContentItemProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (ContentItemProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }

    private ContentItemProtobuf() {
        this.identifier_ = "";
        AbstractC4890h.C0647h c0647h = AbstractC4890h.f55854b;
        this.artworkData_ = c0647h;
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
        this.artworkData_ = c0647h;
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
        P p8 = P.f55801c;
        this.availableArtworkFormats_ = p8;
        this.availableRemoteArtworkFormats_ = p8;
        this.dataArtworks_ = list;
        this.remoteArtworks_ = list;
    }
}
