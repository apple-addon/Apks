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
import com.google.protobuf.InterfaceC17961Q;
import com.google.protobuf.InterfaceC17982d0;
import com.google.protobuf.InterfaceC18012s0;
import com.google.protobuf.InterfaceC18020w0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p155H4.C1894b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class PlaybackQueueRequestProtobuf extends AbstractC17945I implements PlaybackQueueRequestProtobufOrBuilder {
    public static final int ARTWORKHEIGHT_FIELD_NUMBER = 5;
    public static final int ARTWORKWIDTH_FIELD_NUMBER = 4;
    public static final int CACHINGPOLICY_FIELD_NUMBER = 15;
    public static final int CONTENTITEMIDENTIFIERS_FIELD_NUMBER = 12;
    public static final int CONTEXT_FIELD_NUMBER = 10;
    public static final int INCLUDEAVAILABLEARTWORKFORMATS_FIELD_NUMBER = 19;
    public static final int INCLUDEINFO_FIELD_NUMBER = 8;
    public static final int INCLUDELANGUAGEOPTIONS_FIELD_NUMBER = 9;
    public static final int INCLUDELYRICS_FIELD_NUMBER = 6;
    public static final int INCLUDEMETADATA_FIELD_NUMBER = 3;
    public static final int INCLUDEPARTICIPANTS_FIELD_NUMBER = 18;
    public static final int INCLUDESECTIONS_FIELD_NUMBER = 7;
    public static final int ISLEGACYNOWPLAYINGINFOREQUEST_FIELD_NUMBER = 17;
    public static final int LABEL_FIELD_NUMBER = 16;
    public static final int LENGTH_FIELD_NUMBER = 2;
    public static final int LOCATION_FIELD_NUMBER = 1;
    public static final int PLAYERPATH_FIELD_NUMBER = 14;
    public static final int REQUESTEDARTWORKFORMATS_FIELD_NUMBER = 20;
    public static final int REQUESTEDREMOTEARTWORKFORMATS_FIELD_NUMBER = 21;
    public static final int REQUESTID_FIELD_NUMBER = 11;
    public static final int RETURNCONTENTITEMASSETSINUSERCOMPLETION_FIELD_NUMBER = 13;
    private static final long serialVersionUID = 0;
    private double artworkHeight_;
    private double artworkWidth_;
    private int bitField0_;
    private int cachingPolicy_;
    private InterfaceC17961Q contentItemIdentifiers_;
    private PlaybackQueueContextProtobuf context_;
    private boolean includeAvailableArtworkFormats_;
    private boolean includeInfo_;
    private boolean includeLanguageOptions_;
    private boolean includeLyrics_;
    private boolean includeMetadata_;
    private boolean includeParticipants_;
    private boolean includeSections_;
    private boolean isLegacyNowPlayingInfoRequest_;
    private volatile Object label_;
    private int length_;
    private int location_;
    private byte memoizedIsInitialized;
    private NowPlayingPlayerPathProtobuf playerPath_;
    private volatile Object requestID_;
    private InterfaceC17961Q requestedArtworkFormats_;
    private InterfaceC17961Q requestedRemoteArtworkFormats_;
    private boolean returnContentItemAssetsInUserCompletion_;
    private static final PlaybackQueueRequestProtobuf DEFAULT_INSTANCE = new PlaybackQueueRequestProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<PlaybackQueueRequestProtobuf> PARSER = new AbstractC17979c<PlaybackQueueRequestProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public PlaybackQueueRequestProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = PlaybackQueueRequestProtobuf.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements PlaybackQueueRequestProtobufOrBuilder {
        private double artworkHeight_;
        private double artworkWidth_;
        private int bitField0_;
        private int cachingPolicy_;
        private InterfaceC17961Q contentItemIdentifiers_;
        private C17934C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> contextBuilder_;
        private PlaybackQueueContextProtobuf context_;
        private boolean includeAvailableArtworkFormats_;
        private boolean includeInfo_;
        private boolean includeLanguageOptions_;
        private boolean includeLyrics_;
        private boolean includeMetadata_;
        private boolean includeParticipants_;
        private boolean includeSections_;
        private boolean isLegacyNowPlayingInfoRequest_;
        private Object label_;
        private int length_;
        private int location_;
        private C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> playerPathBuilder_;
        private NowPlayingPlayerPathProtobuf playerPath_;
        private Object requestID_;
        private InterfaceC17961Q requestedArtworkFormats_;
        private InterfaceC17961Q requestedRemoteArtworkFormats_;
        private boolean returnContentItemAssetsInUserCompletion_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(PlaybackQueueRequestProtobuf playbackQueueRequestProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                playbackQueueRequestProtobuf.location_ = this.location_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                playbackQueueRequestProtobuf.length_ = this.length_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                playbackQueueRequestProtobuf.includeMetadata_ = this.includeMetadata_;
                i10 |= 4;
            }
            if ((i11 & 8) != 0) {
                playbackQueueRequestProtobuf.artworkWidth_ = this.artworkWidth_;
                i10 |= 8;
            }
            if ((i11 & 16) != 0) {
                playbackQueueRequestProtobuf.artworkHeight_ = this.artworkHeight_;
                i10 |= 16;
            }
            if ((i11 & 32) != 0) {
                playbackQueueRequestProtobuf.includeLyrics_ = this.includeLyrics_;
                i10 |= 32;
            }
            if ((i11 & 64) != 0) {
                playbackQueueRequestProtobuf.includeSections_ = this.includeSections_;
                i10 |= 64;
            }
            if ((i11 & 128) != 0) {
                playbackQueueRequestProtobuf.includeInfo_ = this.includeInfo_;
                i10 |= 128;
            }
            if ((i11 & 256) != 0) {
                playbackQueueRequestProtobuf.includeLanguageOptions_ = this.includeLanguageOptions_;
                i10 |= 256;
            }
            if ((i11 & 512) != 0) {
                C17934C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c17934c0 = this.contextBuilder_;
                playbackQueueRequestProtobuf.context_ = c17934c0 == null ? this.context_ : (PlaybackQueueContextProtobuf) c17934c0.m23146b();
                i10 |= 512;
            }
            if ((i11 & 1024) != 0) {
                playbackQueueRequestProtobuf.requestID_ = this.requestID_;
                i10 |= 1024;
            }
            if ((i11 & 4096) != 0) {
                playbackQueueRequestProtobuf.returnContentItemAssetsInUserCompletion_ = this.returnContentItemAssetsInUserCompletion_;
                i10 |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            }
            if ((i11 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
                C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c1 = this.playerPathBuilder_;
                playbackQueueRequestProtobuf.playerPath_ = c17934c1 == null ? this.playerPath_ : (NowPlayingPlayerPathProtobuf) c17934c1.m23146b();
                i10 |= 4096;
            }
            if ((i11 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                playbackQueueRequestProtobuf.cachingPolicy_ = this.cachingPolicy_;
                i10 |= C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            if ((i11 & 32768) != 0) {
                playbackQueueRequestProtobuf.label_ = this.label_;
                i10 |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            }
            if ((i11 & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                playbackQueueRequestProtobuf.isLegacyNowPlayingInfoRequest_ = this.isLegacyNowPlayingInfoRequest_;
                i10 |= 32768;
            }
            if ((i11 & 131072) != 0) {
                playbackQueueRequestProtobuf.includeParticipants_ = this.includeParticipants_;
                i10 |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            if ((i11 & 262144) != 0) {
                playbackQueueRequestProtobuf.includeAvailableArtworkFormats_ = this.includeAvailableArtworkFormats_;
                i10 |= 131072;
            }
            playbackQueueRequestProtobuf.bitField0_ |= i10;
        }

        private void buildPartialRepeatedFields(PlaybackQueueRequestProtobuf playbackQueueRequestProtobuf) {
            if ((this.bitField0_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                this.contentItemIdentifiers_ = this.contentItemIdentifiers_.mo23338o();
                this.bitField0_ &= -2049;
            }
            playbackQueueRequestProtobuf.contentItemIdentifiers_ = this.contentItemIdentifiers_;
            if ((this.bitField0_ & 524288) != 0) {
                this.requestedArtworkFormats_ = this.requestedArtworkFormats_.mo23338o();
                this.bitField0_ &= -524289;
            }
            playbackQueueRequestProtobuf.requestedArtworkFormats_ = this.requestedArtworkFormats_;
            if ((this.bitField0_ & 1048576) != 0) {
                this.requestedRemoteArtworkFormats_ = this.requestedRemoteArtworkFormats_.mo23338o();
                this.bitField0_ &= -1048577;
            }
            playbackQueueRequestProtobuf.requestedRemoteArtworkFormats_ = this.requestedRemoteArtworkFormats_;
        }

        private void ensureContentItemIdentifiersIsMutable() {
            if ((this.bitField0_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 0) {
                this.contentItemIdentifiers_ = new C17959P(this.contentItemIdentifiers_);
                this.bitField0_ |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            }
        }

        private void ensureRequestedArtworkFormatsIsMutable() {
            if ((this.bitField0_ & 524288) == 0) {
                this.requestedArtworkFormats_ = new C17959P(this.requestedArtworkFormats_);
                this.bitField0_ |= 524288;
            }
        }

        private void ensureRequestedRemoteArtworkFormatsIsMutable() {
            if ((this.bitField0_ & 1048576) == 0) {
                this.requestedRemoteArtworkFormats_ = new C17959P(this.requestedRemoteArtworkFormats_);
                this.bitField0_ |= 1048576;
            }
        }

        private C17934C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> getContextFieldBuilder() {
            if (this.contextBuilder_ == null) {
                this.contextBuilder_ = new C17934C0<>(getContext(), getParentForChildren(), isClean());
                this.context_ = null;
            }
            return this.contextBuilder_;
        }

        public static final C18007q.b getDescriptor() {
            return MRPlaybackQueueProto.internal_static_PlaybackQueueRequestProtobuf_descriptor;
        }

        private C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> getPlayerPathFieldBuilder() {
            if (this.playerPathBuilder_ == null) {
                this.playerPathBuilder_ = new C17934C0<>(getPlayerPath(), getParentForChildren(), isClean());
                this.playerPath_ = null;
            }
            return this.playerPathBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (AbstractC17945I.alwaysUseFieldBuilders) {
                getContextFieldBuilder();
                getPlayerPathFieldBuilder();
            }
        }

        public Builder addAllContentItemIdentifiers(Iterable<String> iterable) {
            ensureContentItemIdentifiersIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.contentItemIdentifiers_);
            onChanged();
            return this;
        }

        public Builder addAllRequestedArtworkFormats(Iterable<String> iterable) {
            ensureRequestedArtworkFormatsIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.requestedArtworkFormats_);
            onChanged();
            return this;
        }

        public Builder addAllRequestedRemoteArtworkFormats(Iterable<String> iterable) {
            ensureRequestedRemoteArtworkFormatsIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.requestedRemoteArtworkFormats_);
            onChanged();
            return this;
        }

        public Builder addContentItemIdentifiers(String str) {
            str.getClass();
            ensureContentItemIdentifiersIsMutable();
            this.contentItemIdentifiers_.add(str);
            onChanged();
            return this;
        }

        public Builder addContentItemIdentifiersBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            ensureContentItemIdentifiersIsMutable();
            this.contentItemIdentifiers_.mo23336G(abstractC17989h);
            onChanged();
            return this;
        }

        public Builder addRequestedArtworkFormats(String str) {
            str.getClass();
            ensureRequestedArtworkFormatsIsMutable();
            this.requestedArtworkFormats_.add(str);
            onChanged();
            return this;
        }

        public Builder addRequestedArtworkFormatsBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            ensureRequestedArtworkFormatsIsMutable();
            this.requestedArtworkFormats_.mo23336G(abstractC17989h);
            onChanged();
            return this;
        }

        public Builder addRequestedRemoteArtworkFormats(String str) {
            str.getClass();
            ensureRequestedRemoteArtworkFormatsIsMutable();
            this.requestedRemoteArtworkFormats_.add(str);
            onChanged();
            return this;
        }

        public Builder addRequestedRemoteArtworkFormatsBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            ensureRequestedRemoteArtworkFormatsIsMutable();
            this.requestedRemoteArtworkFormats_.mo23336G(abstractC17989h);
            onChanged();
            return this;
        }

        public Builder clearArtworkHeight() {
            this.bitField0_ &= -17;
            this.artworkHeight_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearArtworkWidth() {
            this.bitField0_ &= -9;
            this.artworkWidth_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearCachingPolicy() {
            this.bitField0_ &= -16385;
            this.cachingPolicy_ = 0;
            onChanged();
            return this;
        }

        public Builder clearContentItemIdentifiers() {
            this.contentItemIdentifiers_ = C17959P.f57279c;
            this.bitField0_ &= -2049;
            onChanged();
            return this;
        }

        public Builder clearContext() {
            this.bitField0_ &= -513;
            this.context_ = null;
            C17934C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c17934c0 = this.contextBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.contextBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearIncludeAvailableArtworkFormats() {
            this.bitField0_ &= -262145;
            this.includeAvailableArtworkFormats_ = false;
            onChanged();
            return this;
        }

        public Builder clearIncludeInfo() {
            this.bitField0_ &= -129;
            this.includeInfo_ = false;
            onChanged();
            return this;
        }

        public Builder clearIncludeLanguageOptions() {
            this.bitField0_ &= -257;
            this.includeLanguageOptions_ = false;
            onChanged();
            return this;
        }

        public Builder clearIncludeLyrics() {
            this.bitField0_ &= -33;
            this.includeLyrics_ = false;
            onChanged();
            return this;
        }

        public Builder clearIncludeMetadata() {
            this.bitField0_ &= -5;
            this.includeMetadata_ = false;
            onChanged();
            return this;
        }

        @Deprecated
        public Builder clearIncludeParticipants() {
            this.bitField0_ &= -131073;
            this.includeParticipants_ = false;
            onChanged();
            return this;
        }

        public Builder clearIncludeSections() {
            this.bitField0_ &= -65;
            this.includeSections_ = false;
            onChanged();
            return this;
        }

        public Builder clearIsLegacyNowPlayingInfoRequest() {
            this.bitField0_ &= -65537;
            this.isLegacyNowPlayingInfoRequest_ = false;
            onChanged();
            return this;
        }

        public Builder clearLabel() {
            this.label_ = PlaybackQueueRequestProtobuf.getDefaultInstance().getLabel();
            this.bitField0_ &= -32769;
            onChanged();
            return this;
        }

        public Builder clearLength() {
            this.bitField0_ &= -3;
            this.length_ = 0;
            onChanged();
            return this;
        }

        public Builder clearLocation() {
            this.bitField0_ &= -2;
            this.location_ = 0;
            onChanged();
            return this;
        }

        public Builder clearPlayerPath() {
            this.bitField0_ &= -8193;
            this.playerPath_ = null;
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.playerPathBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearRequestID() {
            this.requestID_ = PlaybackQueueRequestProtobuf.getDefaultInstance().getRequestID();
            this.bitField0_ &= -1025;
            onChanged();
            return this;
        }

        public Builder clearRequestedArtworkFormats() {
            this.requestedArtworkFormats_ = C17959P.f57279c;
            this.bitField0_ &= -524289;
            onChanged();
            return this;
        }

        public Builder clearRequestedRemoteArtworkFormats() {
            this.requestedRemoteArtworkFormats_ = C17959P.f57279c;
            this.bitField0_ &= -1048577;
            onChanged();
            return this;
        }

        public Builder clearReturnContentItemAssetsInUserCompletion() {
            this.bitField0_ &= -4097;
            this.returnContentItemAssetsInUserCompletion_ = false;
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public double getArtworkHeight() {
            return this.artworkHeight_;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public double getArtworkWidth() {
            return this.artworkWidth_;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public int getCachingPolicy() {
            return this.cachingPolicy_;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public String getContentItemIdentifiers(int i10) {
            return this.contentItemIdentifiers_.get(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public AbstractC17989h getContentItemIdentifiersBytes(int i10) {
            return this.contentItemIdentifiers_.mo23339t(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public int getContentItemIdentifiersCount() {
            return this.contentItemIdentifiers_.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public PlaybackQueueContextProtobuf getContext() {
            C17934C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c17934c0 = this.contextBuilder_;
            if (c17934c0 != null) {
                return (PlaybackQueueContextProtobuf) c17934c0.m23149e();
            }
            PlaybackQueueContextProtobuf playbackQueueContextProtobuf = this.context_;
            return playbackQueueContextProtobuf == null ? PlaybackQueueContextProtobuf.getDefaultInstance() : playbackQueueContextProtobuf;
        }

        public PlaybackQueueContextProtobuf.Builder getContextBuilder() {
            this.bitField0_ |= 512;
            onChanged();
            return (PlaybackQueueContextProtobuf.Builder) getContextFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public PlaybackQueueContextProtobufOrBuilder getContextOrBuilder() {
            C17934C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c17934c0 = this.contextBuilder_;
            if (c17934c0 != null) {
                return (PlaybackQueueContextProtobufOrBuilder) c17934c0.m23150f();
            }
            PlaybackQueueContextProtobuf playbackQueueContextProtobuf = this.context_;
            return playbackQueueContextProtobuf == null ? PlaybackQueueContextProtobuf.getDefaultInstance() : playbackQueueContextProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRPlaybackQueueProto.internal_static_PlaybackQueueRequestProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean getIncludeAvailableArtworkFormats() {
            return this.includeAvailableArtworkFormats_;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean getIncludeInfo() {
            return this.includeInfo_;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean getIncludeLanguageOptions() {
            return this.includeLanguageOptions_;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean getIncludeLyrics() {
            return this.includeLyrics_;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean getIncludeMetadata() {
            return this.includeMetadata_;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        @Deprecated
        public boolean getIncludeParticipants() {
            return this.includeParticipants_;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean getIncludeSections() {
            return this.includeSections_;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean getIsLegacyNowPlayingInfoRequest() {
            return this.isLegacyNowPlayingInfoRequest_;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public String getLabel() {
            Object obj = this.label_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.label_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public AbstractC17989h getLabelBytes() {
            Object obj = this.label_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.label_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public int getLength() {
            return this.length_;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public int getLocation() {
            return this.location_;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public NowPlayingPlayerPathProtobuf getPlayerPath() {
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                return (NowPlayingPlayerPathProtobuf) c17934c0.m23149e();
            }
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
            return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
        }

        public NowPlayingPlayerPathProtobuf.Builder getPlayerPathBuilder() {
            this.bitField0_ |= C16311C.ROLE_FLAG_EASY_TO_READ;
            onChanged();
            return (NowPlayingPlayerPathProtobuf.Builder) getPlayerPathFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder() {
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                return (NowPlayingPlayerPathProtobufOrBuilder) c17934c0.m23150f();
            }
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
            return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public String getRequestID() {
            Object obj = this.requestID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.requestID_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public AbstractC17989h getRequestIDBytes() {
            Object obj = this.requestID_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.requestID_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public String getRequestedArtworkFormats(int i10) {
            return this.requestedArtworkFormats_.get(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public AbstractC17989h getRequestedArtworkFormatsBytes(int i10) {
            return this.requestedArtworkFormats_.mo23339t(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public int getRequestedArtworkFormatsCount() {
            return this.requestedArtworkFormats_.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public String getRequestedRemoteArtworkFormats(int i10) {
            return this.requestedRemoteArtworkFormats_.get(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public AbstractC17989h getRequestedRemoteArtworkFormatsBytes(int i10) {
            return this.requestedRemoteArtworkFormats_.mo23339t(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public int getRequestedRemoteArtworkFormatsCount() {
            return this.requestedRemoteArtworkFormats_.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean getReturnContentItemAssetsInUserCompletion() {
            return this.returnContentItemAssetsInUserCompletion_;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasArtworkHeight() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasArtworkWidth() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasCachingPolicy() {
            return (this.bitField0_ & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasContext() {
            return (this.bitField0_ & 512) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasIncludeAvailableArtworkFormats() {
            return (this.bitField0_ & 262144) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasIncludeInfo() {
            return (this.bitField0_ & 128) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasIncludeLanguageOptions() {
            return (this.bitField0_ & 256) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasIncludeLyrics() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasIncludeMetadata() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        @Deprecated
        public boolean hasIncludeParticipants() {
            return (this.bitField0_ & 131072) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasIncludeSections() {
            return (this.bitField0_ & 64) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasIsLegacyNowPlayingInfoRequest() {
            return (this.bitField0_ & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasLabel() {
            return (this.bitField0_ & 32768) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasLength() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasLocation() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasPlayerPath() {
            return (this.bitField0_ & C16311C.ROLE_FLAG_EASY_TO_READ) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasRequestID() {
            return (this.bitField0_ & 1024) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasReturnContentItemAssetsInUserCompletion() {
            return (this.bitField0_ & 4096) != 0;
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRPlaybackQueueProto.internal_static_PlaybackQueueRequestProtobuf_fieldAccessorTable;
            fVar.m23256c(PlaybackQueueRequestProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeContext(PlaybackQueueContextProtobuf playbackQueueContextProtobuf) {
            PlaybackQueueContextProtobuf playbackQueueContextProtobuf2;
            C17934C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c17934c0 = this.contextBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(playbackQueueContextProtobuf);
            } else if ((this.bitField0_ & 512) == 0 || (playbackQueueContextProtobuf2 = this.context_) == null || playbackQueueContextProtobuf2 == PlaybackQueueContextProtobuf.getDefaultInstance()) {
                this.context_ = playbackQueueContextProtobuf;
            } else {
                getContextBuilder().mergeFrom(playbackQueueContextProtobuf);
            }
            this.bitField0_ |= 512;
            onChanged();
            return this;
        }

        public Builder mergePlayerPath(NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf2;
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(nowPlayingPlayerPathProtobuf);
            } else if ((this.bitField0_ & C16311C.ROLE_FLAG_EASY_TO_READ) == 0 || (nowPlayingPlayerPathProtobuf2 = this.playerPath_) == null || nowPlayingPlayerPathProtobuf2 == NowPlayingPlayerPathProtobuf.getDefaultInstance()) {
                this.playerPath_ = nowPlayingPlayerPathProtobuf;
            } else {
                getPlayerPathBuilder().mergeFrom(nowPlayingPlayerPathProtobuf);
            }
            this.bitField0_ |= C16311C.ROLE_FLAG_EASY_TO_READ;
            onChanged();
            return this;
        }

        public Builder setArtworkHeight(double d10) {
            this.artworkHeight_ = d10;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setArtworkWidth(double d10) {
            this.artworkWidth_ = d10;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setCachingPolicy(int i10) {
            this.cachingPolicy_ = i10;
            this.bitField0_ |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            onChanged();
            return this;
        }

        public Builder setContentItemIdentifiers(int i10, String str) {
            str.getClass();
            ensureContentItemIdentifiersIsMutable();
            this.contentItemIdentifiers_.set(i10, str);
            onChanged();
            return this;
        }

        public Builder setContext(PlaybackQueueContextProtobuf playbackQueueContextProtobuf) {
            C17934C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c17934c0 = this.contextBuilder_;
            if (c17934c0 == null) {
                playbackQueueContextProtobuf.getClass();
                this.context_ = playbackQueueContextProtobuf;
            } else {
                c17934c0.m23153i(playbackQueueContextProtobuf);
            }
            this.bitField0_ |= 512;
            onChanged();
            return this;
        }

        public Builder setIncludeAvailableArtworkFormats(boolean z10) {
            this.includeAvailableArtworkFormats_ = z10;
            this.bitField0_ |= 262144;
            onChanged();
            return this;
        }

        public Builder setIncludeInfo(boolean z10) {
            this.includeInfo_ = z10;
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder setIncludeLanguageOptions(boolean z10) {
            this.includeLanguageOptions_ = z10;
            this.bitField0_ |= 256;
            onChanged();
            return this;
        }

        public Builder setIncludeLyrics(boolean z10) {
            this.includeLyrics_ = z10;
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setIncludeMetadata(boolean z10) {
            this.includeMetadata_ = z10;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        @Deprecated
        public Builder setIncludeParticipants(boolean z10) {
            this.includeParticipants_ = z10;
            this.bitField0_ |= 131072;
            onChanged();
            return this;
        }

        public Builder setIncludeSections(boolean z10) {
            this.includeSections_ = z10;
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setIsLegacyNowPlayingInfoRequest(boolean z10) {
            this.isLegacyNowPlayingInfoRequest_ = z10;
            this.bitField0_ |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            onChanged();
            return this;
        }

        public Builder setLabel(String str) {
            str.getClass();
            this.label_ = str;
            this.bitField0_ |= 32768;
            onChanged();
            return this;
        }

        public Builder setLabelBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.label_ = abstractC17989h;
            this.bitField0_ |= 32768;
            onChanged();
            return this;
        }

        public Builder setLength(int i10) {
            this.length_ = i10;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setLocation(int i10) {
            this.location_ = i10;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setPlayerPath(NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 == null) {
                nowPlayingPlayerPathProtobuf.getClass();
                this.playerPath_ = nowPlayingPlayerPathProtobuf;
            } else {
                c17934c0.m23153i(nowPlayingPlayerPathProtobuf);
            }
            this.bitField0_ |= C16311C.ROLE_FLAG_EASY_TO_READ;
            onChanged();
            return this;
        }

        public Builder setRequestID(String str) {
            str.getClass();
            this.requestID_ = str;
            this.bitField0_ |= 1024;
            onChanged();
            return this;
        }

        public Builder setRequestIDBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.requestID_ = abstractC17989h;
            this.bitField0_ |= 1024;
            onChanged();
            return this;
        }

        public Builder setRequestedArtworkFormats(int i10, String str) {
            str.getClass();
            ensureRequestedArtworkFormatsIsMutable();
            this.requestedArtworkFormats_.set(i10, str);
            onChanged();
            return this;
        }

        public Builder setRequestedRemoteArtworkFormats(int i10, String str) {
            str.getClass();
            ensureRequestedRemoteArtworkFormatsIsMutable();
            this.requestedRemoteArtworkFormats_.set(i10, str);
            onChanged();
            return this;
        }

        public Builder setReturnContentItemAssetsInUserCompletion(boolean z10) {
            this.returnContentItemAssetsInUserCompletion_ = z10;
            this.bitField0_ |= 4096;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public InterfaceC18020w0 getContentItemIdentifiersList() {
            return this.contentItemIdentifiers_.mo23338o();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public InterfaceC18020w0 getRequestedArtworkFormatsList() {
            return this.requestedArtworkFormats_.mo23338o();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public InterfaceC18020w0 getRequestedRemoteArtworkFormatsList() {
            return this.requestedRemoteArtworkFormats_.mo23338o();
        }

        private Builder() {
            this.requestID_ = "";
            C17959P c17959p = C17959P.f57279c;
            this.contentItemIdentifiers_ = c17959p;
            this.label_ = "";
            this.requestedArtworkFormats_ = c17959p;
            this.requestedRemoteArtworkFormats_ = c17959p;
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public PlaybackQueueRequestProtobuf build() {
            PlaybackQueueRequestProtobuf playbackQueueRequestProtobufBuildPartial = buildPartial();
            if (playbackQueueRequestProtobufBuildPartial.isInitialized()) {
                return playbackQueueRequestProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) playbackQueueRequestProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public PlaybackQueueRequestProtobuf buildPartial() {
            PlaybackQueueRequestProtobuf playbackQueueRequestProtobuf = new PlaybackQueueRequestProtobuf(this);
            buildPartialRepeatedFields(playbackQueueRequestProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(playbackQueueRequestProtobuf);
            }
            onBuilt();
            return playbackQueueRequestProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public PlaybackQueueRequestProtobuf getDefaultInstanceForType() {
            return PlaybackQueueRequestProtobuf.getDefaultInstance();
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
            this.location_ = 0;
            this.length_ = 0;
            this.includeMetadata_ = false;
            this.artworkWidth_ = 0.0d;
            this.artworkHeight_ = 0.0d;
            this.includeLyrics_ = false;
            this.includeSections_ = false;
            this.includeInfo_ = false;
            this.includeLanguageOptions_ = false;
            this.context_ = null;
            C17934C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c17934c0 = this.contextBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.contextBuilder_ = null;
            }
            this.requestID_ = "";
            C17959P c17959p = C17959P.f57279c;
            this.contentItemIdentifiers_ = c17959p;
            this.bitField0_ = 0;
            this.returnContentItemAssetsInUserCompletion_ = false;
            this.playerPath_ = null;
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c1 = this.playerPathBuilder_;
            if (c17934c1 != null) {
                c17934c1.f57109a = null;
                this.playerPathBuilder_ = null;
            }
            this.cachingPolicy_ = 0;
            this.label_ = "";
            this.isLegacyNowPlayingInfoRequest_ = false;
            this.includeParticipants_ = false;
            this.includeAvailableArtworkFormats_ = false;
            this.requestedArtworkFormats_ = c17959p;
            this.requestedRemoteArtworkFormats_ = c17959p;
            this.bitField0_ = 0;
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof PlaybackQueueRequestProtobuf) {
                return mergeFrom((PlaybackQueueRequestProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setContext(PlaybackQueueContextProtobuf.Builder builder) {
            C17934C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c17934c0 = this.contextBuilder_;
            if (c17934c0 == null) {
                this.context_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 512;
            onChanged();
            return this;
        }

        public Builder setPlayerPath(NowPlayingPlayerPathProtobuf.Builder builder) {
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 == null) {
                this.playerPath_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= C16311C.ROLE_FLAG_EASY_TO_READ;
            onChanged();
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.requestID_ = "";
            C17959P c17959p = C17959P.f57279c;
            this.contentItemIdentifiers_ = c17959p;
            this.label_ = "";
            this.requestedArtworkFormats_ = c17959p;
            this.requestedRemoteArtworkFormats_ = c17959p;
            maybeForceBuilderInitialization();
        }

        public Builder mergeFrom(PlaybackQueueRequestProtobuf playbackQueueRequestProtobuf) {
            if (playbackQueueRequestProtobuf == PlaybackQueueRequestProtobuf.getDefaultInstance()) {
                return this;
            }
            if (playbackQueueRequestProtobuf.hasLocation()) {
                setLocation(playbackQueueRequestProtobuf.getLocation());
            }
            if (playbackQueueRequestProtobuf.hasLength()) {
                setLength(playbackQueueRequestProtobuf.getLength());
            }
            if (playbackQueueRequestProtobuf.hasIncludeMetadata()) {
                setIncludeMetadata(playbackQueueRequestProtobuf.getIncludeMetadata());
            }
            if (playbackQueueRequestProtobuf.hasArtworkWidth()) {
                setArtworkWidth(playbackQueueRequestProtobuf.getArtworkWidth());
            }
            if (playbackQueueRequestProtobuf.hasArtworkHeight()) {
                setArtworkHeight(playbackQueueRequestProtobuf.getArtworkHeight());
            }
            if (playbackQueueRequestProtobuf.hasIncludeLyrics()) {
                setIncludeLyrics(playbackQueueRequestProtobuf.getIncludeLyrics());
            }
            if (playbackQueueRequestProtobuf.hasIncludeSections()) {
                setIncludeSections(playbackQueueRequestProtobuf.getIncludeSections());
            }
            if (playbackQueueRequestProtobuf.hasIncludeInfo()) {
                setIncludeInfo(playbackQueueRequestProtobuf.getIncludeInfo());
            }
            if (playbackQueueRequestProtobuf.hasIncludeLanguageOptions()) {
                setIncludeLanguageOptions(playbackQueueRequestProtobuf.getIncludeLanguageOptions());
            }
            if (playbackQueueRequestProtobuf.hasContext()) {
                mergeContext(playbackQueueRequestProtobuf.getContext());
            }
            if (playbackQueueRequestProtobuf.hasRequestID()) {
                this.requestID_ = playbackQueueRequestProtobuf.requestID_;
                this.bitField0_ |= 1024;
                onChanged();
            }
            if (!playbackQueueRequestProtobuf.contentItemIdentifiers_.isEmpty()) {
                if (this.contentItemIdentifiers_.isEmpty()) {
                    this.contentItemIdentifiers_ = playbackQueueRequestProtobuf.contentItemIdentifiers_;
                    this.bitField0_ &= -2049;
                } else {
                    ensureContentItemIdentifiersIsMutable();
                    this.contentItemIdentifiers_.addAll(playbackQueueRequestProtobuf.contentItemIdentifiers_);
                }
                onChanged();
            }
            if (playbackQueueRequestProtobuf.hasReturnContentItemAssetsInUserCompletion()) {
                setReturnContentItemAssetsInUserCompletion(playbackQueueRequestProtobuf.getReturnContentItemAssetsInUserCompletion());
            }
            if (playbackQueueRequestProtobuf.hasPlayerPath()) {
                mergePlayerPath(playbackQueueRequestProtobuf.getPlayerPath());
            }
            if (playbackQueueRequestProtobuf.hasCachingPolicy()) {
                setCachingPolicy(playbackQueueRequestProtobuf.getCachingPolicy());
            }
            if (playbackQueueRequestProtobuf.hasLabel()) {
                this.label_ = playbackQueueRequestProtobuf.label_;
                this.bitField0_ |= 32768;
                onChanged();
            }
            if (playbackQueueRequestProtobuf.hasIsLegacyNowPlayingInfoRequest()) {
                setIsLegacyNowPlayingInfoRequest(playbackQueueRequestProtobuf.getIsLegacyNowPlayingInfoRequest());
            }
            if (playbackQueueRequestProtobuf.hasIncludeParticipants()) {
                setIncludeParticipants(playbackQueueRequestProtobuf.getIncludeParticipants());
            }
            if (playbackQueueRequestProtobuf.hasIncludeAvailableArtworkFormats()) {
                setIncludeAvailableArtworkFormats(playbackQueueRequestProtobuf.getIncludeAvailableArtworkFormats());
            }
            if (!playbackQueueRequestProtobuf.requestedArtworkFormats_.isEmpty()) {
                if (this.requestedArtworkFormats_.isEmpty()) {
                    this.requestedArtworkFormats_ = playbackQueueRequestProtobuf.requestedArtworkFormats_;
                    this.bitField0_ &= -524289;
                } else {
                    ensureRequestedArtworkFormatsIsMutable();
                    this.requestedArtworkFormats_.addAll(playbackQueueRequestProtobuf.requestedArtworkFormats_);
                }
                onChanged();
            }
            if (!playbackQueueRequestProtobuf.requestedRemoteArtworkFormats_.isEmpty()) {
                if (this.requestedRemoteArtworkFormats_.isEmpty()) {
                    this.requestedRemoteArtworkFormats_ = playbackQueueRequestProtobuf.requestedRemoteArtworkFormats_;
                    this.bitField0_ &= -1048577;
                } else {
                    ensureRequestedRemoteArtworkFormatsIsMutable();
                    this.requestedRemoteArtworkFormats_.addAll(playbackQueueRequestProtobuf.requestedRemoteArtworkFormats_);
                }
                onChanged();
            }
            mo32335mergeUnknownFields(playbackQueueRequestProtobuf.getUnknownFields());
            onChanged();
            return this;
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
                            case 8:
                                this.location_ = abstractC17991i.mo23480t();
                                this.bitField0_ |= 1;
                                continue;
                            case 16:
                                this.length_ = abstractC17991i.mo23480t();
                                this.bitField0_ |= 2;
                                continue;
                            case 24:
                                this.includeMetadata_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 4;
                                continue;
                            case 33:
                                this.artworkWidth_ = abstractC17991i.mo23474n();
                                this.bitField0_ |= 8;
                                continue;
                            case 41:
                                this.artworkHeight_ = abstractC17991i.mo23474n();
                                this.bitField0_ |= 16;
                                continue;
                            case 48:
                                this.includeLyrics_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 32;
                                continue;
                            case 56:
                                this.includeSections_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 64;
                                continue;
                            case 64:
                                this.includeInfo_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 128;
                                continue;
                            case 72:
                                this.includeLanguageOptions_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 256;
                                continue;
                            case 82:
                                abstractC17991i.mo23483w(getContextFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 512;
                                continue;
                            case 90:
                                this.requestID_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 1024;
                                continue;
                            case 98:
                                AbstractC17989h.h hVarMo23473m = abstractC17991i.mo23473m();
                                ensureContentItemIdentifiersIsMutable();
                                this.contentItemIdentifiers_.mo23336G(hVarMo23473m);
                                continue;
                            case 104:
                                this.returnContentItemAssetsInUserCompletion_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 4096;
                                continue;
                            case 114:
                                abstractC17991i.mo23483w(getPlayerPathFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= C16311C.ROLE_FLAG_EASY_TO_READ;
                                continue;
                            case 120:
                                this.cachingPolicy_ = abstractC17991i.mo23480t();
                                this.bitField0_ |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                                continue;
                            case 130:
                                this.label_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 32768;
                                continue;
                            case C13449BR.explanation /* 136 */:
                                this.isLegacyNowPlayingInfoRequest_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                                continue;
                            case 144:
                                this.includeParticipants_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 131072;
                                continue;
                            case C13449BR.genre /* 152 */:
                                this.includeAvailableArtworkFormats_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 262144;
                                continue;
                            case C13449BR.heroArtwork /* 162 */:
                                AbstractC17989h.h hVarMo23473m2 = abstractC17991i.mo23473m();
                                ensureRequestedArtworkFormatsIsMutable();
                                this.requestedArtworkFormats_.mo23336G(hVarMo23473m2);
                                continue;
                            case C13449BR.hideEllipse /* 170 */:
                                AbstractC17989h.h hVarMo23473m3 = abstractC17991i.mo23473m();
                                ensureRequestedRemoteArtworkFormatsIsMutable();
                                this.requestedRemoteArtworkFormats_.mo23336G(hVarMo23473m3);
                                continue;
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

    public /* synthetic */ PlaybackQueueRequestProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static PlaybackQueueRequestProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRPlaybackQueueProto.internal_static_PlaybackQueueRequestProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static PlaybackQueueRequestProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (PlaybackQueueRequestProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PlaybackQueueRequestProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<PlaybackQueueRequestProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PlaybackQueueRequestProtobuf)) {
            return super.equals(obj);
        }
        PlaybackQueueRequestProtobuf playbackQueueRequestProtobuf = (PlaybackQueueRequestProtobuf) obj;
        if (hasLocation() != playbackQueueRequestProtobuf.hasLocation()) {
            return false;
        }
        if ((hasLocation() && getLocation() != playbackQueueRequestProtobuf.getLocation()) || hasLength() != playbackQueueRequestProtobuf.hasLength()) {
            return false;
        }
        if ((hasLength() && getLength() != playbackQueueRequestProtobuf.getLength()) || hasIncludeMetadata() != playbackQueueRequestProtobuf.hasIncludeMetadata()) {
            return false;
        }
        if ((hasIncludeMetadata() && getIncludeMetadata() != playbackQueueRequestProtobuf.getIncludeMetadata()) || hasArtworkWidth() != playbackQueueRequestProtobuf.hasArtworkWidth()) {
            return false;
        }
        if ((hasArtworkWidth() && Double.doubleToLongBits(getArtworkWidth()) != Double.doubleToLongBits(playbackQueueRequestProtobuf.getArtworkWidth())) || hasArtworkHeight() != playbackQueueRequestProtobuf.hasArtworkHeight()) {
            return false;
        }
        if ((hasArtworkHeight() && Double.doubleToLongBits(getArtworkHeight()) != Double.doubleToLongBits(playbackQueueRequestProtobuf.getArtworkHeight())) || hasIncludeLyrics() != playbackQueueRequestProtobuf.hasIncludeLyrics()) {
            return false;
        }
        if ((hasIncludeLyrics() && getIncludeLyrics() != playbackQueueRequestProtobuf.getIncludeLyrics()) || hasIncludeSections() != playbackQueueRequestProtobuf.hasIncludeSections()) {
            return false;
        }
        if ((hasIncludeSections() && getIncludeSections() != playbackQueueRequestProtobuf.getIncludeSections()) || hasIncludeInfo() != playbackQueueRequestProtobuf.hasIncludeInfo()) {
            return false;
        }
        if ((hasIncludeInfo() && getIncludeInfo() != playbackQueueRequestProtobuf.getIncludeInfo()) || hasIncludeLanguageOptions() != playbackQueueRequestProtobuf.hasIncludeLanguageOptions()) {
            return false;
        }
        if ((hasIncludeLanguageOptions() && getIncludeLanguageOptions() != playbackQueueRequestProtobuf.getIncludeLanguageOptions()) || hasContext() != playbackQueueRequestProtobuf.hasContext()) {
            return false;
        }
        if ((hasContext() && !getContext().equals(playbackQueueRequestProtobuf.getContext())) || hasRequestID() != playbackQueueRequestProtobuf.hasRequestID()) {
            return false;
        }
        if ((hasRequestID() && !getRequestID().equals(playbackQueueRequestProtobuf.getRequestID())) || !getContentItemIdentifiersList().equals(playbackQueueRequestProtobuf.getContentItemIdentifiersList()) || hasReturnContentItemAssetsInUserCompletion() != playbackQueueRequestProtobuf.hasReturnContentItemAssetsInUserCompletion()) {
            return false;
        }
        if ((hasReturnContentItemAssetsInUserCompletion() && getReturnContentItemAssetsInUserCompletion() != playbackQueueRequestProtobuf.getReturnContentItemAssetsInUserCompletion()) || hasPlayerPath() != playbackQueueRequestProtobuf.hasPlayerPath()) {
            return false;
        }
        if ((hasPlayerPath() && !getPlayerPath().equals(playbackQueueRequestProtobuf.getPlayerPath())) || hasCachingPolicy() != playbackQueueRequestProtobuf.hasCachingPolicy()) {
            return false;
        }
        if ((hasCachingPolicy() && getCachingPolicy() != playbackQueueRequestProtobuf.getCachingPolicy()) || hasLabel() != playbackQueueRequestProtobuf.hasLabel()) {
            return false;
        }
        if ((hasLabel() && !getLabel().equals(playbackQueueRequestProtobuf.getLabel())) || hasIsLegacyNowPlayingInfoRequest() != playbackQueueRequestProtobuf.hasIsLegacyNowPlayingInfoRequest()) {
            return false;
        }
        if ((hasIsLegacyNowPlayingInfoRequest() && getIsLegacyNowPlayingInfoRequest() != playbackQueueRequestProtobuf.getIsLegacyNowPlayingInfoRequest()) || hasIncludeParticipants() != playbackQueueRequestProtobuf.hasIncludeParticipants()) {
            return false;
        }
        if ((!hasIncludeParticipants() || getIncludeParticipants() == playbackQueueRequestProtobuf.getIncludeParticipants()) && hasIncludeAvailableArtworkFormats() == playbackQueueRequestProtobuf.hasIncludeAvailableArtworkFormats()) {
            return (!hasIncludeAvailableArtworkFormats() || getIncludeAvailableArtworkFormats() == playbackQueueRequestProtobuf.getIncludeAvailableArtworkFormats()) && getRequestedArtworkFormatsList().equals(playbackQueueRequestProtobuf.getRequestedArtworkFormatsList()) && getRequestedRemoteArtworkFormatsList().equals(playbackQueueRequestProtobuf.getRequestedRemoteArtworkFormatsList()) && getUnknownFields().equals(playbackQueueRequestProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public double getArtworkHeight() {
        return this.artworkHeight_;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public double getArtworkWidth() {
        return this.artworkWidth_;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public int getCachingPolicy() {
        return this.cachingPolicy_;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public String getContentItemIdentifiers(int i10) {
        return this.contentItemIdentifiers_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public AbstractC17989h getContentItemIdentifiersBytes(int i10) {
        return this.contentItemIdentifiers_.mo23339t(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public int getContentItemIdentifiersCount() {
        return this.contentItemIdentifiers_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public PlaybackQueueContextProtobuf getContext() {
        PlaybackQueueContextProtobuf playbackQueueContextProtobuf = this.context_;
        return playbackQueueContextProtobuf == null ? PlaybackQueueContextProtobuf.getDefaultInstance() : playbackQueueContextProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public PlaybackQueueContextProtobufOrBuilder getContextOrBuilder() {
        PlaybackQueueContextProtobuf playbackQueueContextProtobuf = this.context_;
        return playbackQueueContextProtobuf == null ? PlaybackQueueContextProtobuf.getDefaultInstance() : playbackQueueContextProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean getIncludeAvailableArtworkFormats() {
        return this.includeAvailableArtworkFormats_;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean getIncludeInfo() {
        return this.includeInfo_;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean getIncludeLanguageOptions() {
        return this.includeLanguageOptions_;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean getIncludeLyrics() {
        return this.includeLyrics_;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean getIncludeMetadata() {
        return this.includeMetadata_;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    @Deprecated
    public boolean getIncludeParticipants() {
        return this.includeParticipants_;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean getIncludeSections() {
        return this.includeSections_;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean getIsLegacyNowPlayingInfoRequest() {
        return this.isLegacyNowPlayingInfoRequest_;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public String getLabel() {
        Object obj = this.label_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.label_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public AbstractC17989h getLabelBytes() {
        Object obj = this.label_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.label_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public int getLength() {
        return this.length_;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public int getLocation() {
        return this.location_;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<PlaybackQueueRequestProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public NowPlayingPlayerPathProtobuf getPlayerPath() {
        NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
        return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder() {
        NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
        return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public String getRequestID() {
        Object obj = this.requestID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.requestID_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public AbstractC17989h getRequestIDBytes() {
        Object obj = this.requestID_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.requestID_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public String getRequestedArtworkFormats(int i10) {
        return this.requestedArtworkFormats_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public AbstractC17989h getRequestedArtworkFormatsBytes(int i10) {
        return this.requestedArtworkFormats_.mo23339t(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public int getRequestedArtworkFormatsCount() {
        return this.requestedArtworkFormats_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public String getRequestedRemoteArtworkFormats(int i10) {
        return this.requestedRemoteArtworkFormats_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public AbstractC17989h getRequestedRemoteArtworkFormatsBytes(int i10) {
        return this.requestedRemoteArtworkFormats_.mo23339t(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public int getRequestedRemoteArtworkFormatsCount() {
        return this.requestedRemoteArtworkFormats_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean getReturnContentItemAssetsInUserCompletion() {
        return this.returnContentItemAssetsInUserCompletion_;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23568k = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23568k(1, this.location_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM23568k += AbstractC17995k.m23568k(2, this.length_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iM23568k += AbstractC17995k.m23559b(3);
        }
        if ((this.bitField0_ & 8) != 0) {
            iM23568k += AbstractC17995k.m23562e(4);
        }
        if ((this.bitField0_ & 16) != 0) {
            iM23568k += AbstractC17995k.m23562e(5);
        }
        if ((this.bitField0_ & 32) != 0) {
            iM23568k += AbstractC17995k.m23559b(6);
        }
        if ((this.bitField0_ & 64) != 0) {
            iM23568k += AbstractC17995k.m23559b(7);
        }
        if ((this.bitField0_ & 128) != 0) {
            iM23568k += AbstractC17995k.m23559b(8);
        }
        if ((this.bitField0_ & 256) != 0) {
            iM23568k += AbstractC17995k.m23559b(9);
        }
        if ((this.bitField0_ & 512) != 0) {
            iM23568k += AbstractC17995k.m23572o(10, getContext());
        }
        if ((this.bitField0_ & 1024) != 0) {
            iM23568k += AbstractC17945I.computeStringSize(11, this.requestID_);
        }
        int iComputeStringSizeNoTag = 0;
        for (int i11 = 0; i11 < this.contentItemIdentifiers_.size(); i11++) {
            iComputeStringSizeNoTag += AbstractC17945I.computeStringSizeNoTag(this.contentItemIdentifiers_.mo23335C(i11));
        }
        int size = getContentItemIdentifiersList().size() + iM23568k + iComputeStringSizeNoTag;
        if ((this.bitField0_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            size += AbstractC17995k.m23559b(13);
        }
        if ((this.bitField0_ & 4096) != 0) {
            size += AbstractC17995k.m23572o(14, getPlayerPath());
        }
        if ((this.bitField0_ & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
            size += AbstractC17995k.m23568k(15, this.cachingPolicy_);
        }
        if ((this.bitField0_ & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
            size += AbstractC17945I.computeStringSize(16, this.label_);
        }
        if ((this.bitField0_ & 32768) != 0) {
            size += AbstractC17995k.m23559b(17);
        }
        if ((this.bitField0_ & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            size += AbstractC17995k.m23559b(18);
        }
        if ((this.bitField0_ & 131072) != 0) {
            size += AbstractC17995k.m23559b(19);
        }
        int iComputeStringSizeNoTag2 = 0;
        for (int i12 = 0; i12 < this.requestedArtworkFormats_.size(); i12++) {
            iComputeStringSizeNoTag2 += AbstractC17945I.computeStringSizeNoTag(this.requestedArtworkFormats_.mo23335C(i12));
        }
        int size2 = (getRequestedArtworkFormatsList().size() * 2) + size + iComputeStringSizeNoTag2;
        int iComputeStringSizeNoTag3 = 0;
        for (int i13 = 0; i13 < this.requestedRemoteArtworkFormats_.size(); i13++) {
            iComputeStringSizeNoTag3 += AbstractC17945I.computeStringSizeNoTag(this.requestedRemoteArtworkFormats_.mo23335C(i13));
        }
        int serializedSize = getUnknownFields().getSerializedSize() + (getRequestedRemoteArtworkFormatsList().size() * 2) + size2 + iComputeStringSizeNoTag3;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasArtworkHeight() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasArtworkWidth() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasCachingPolicy() {
        return (this.bitField0_ & C16311C.ROLE_FLAG_EASY_TO_READ) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasContext() {
        return (this.bitField0_ & 512) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasIncludeAvailableArtworkFormats() {
        return (this.bitField0_ & 131072) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasIncludeInfo() {
        return (this.bitField0_ & 128) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasIncludeLanguageOptions() {
        return (this.bitField0_ & 256) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasIncludeLyrics() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasIncludeMetadata() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    @Deprecated
    public boolean hasIncludeParticipants() {
        return (this.bitField0_ & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasIncludeSections() {
        return (this.bitField0_ & 64) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasIsLegacyNowPlayingInfoRequest() {
        return (this.bitField0_ & 32768) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasLabel() {
        return (this.bitField0_ & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasLength() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasLocation() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasPlayerPath() {
        return (this.bitField0_ & 4096) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasRequestID() {
        return (this.bitField0_ & 1024) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasReturnContentItemAssetsInUserCompletion() {
        return (this.bitField0_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasLocation()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getLocation();
        }
        if (hasLength()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getLength();
        }
        if (hasIncludeMetadata()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + C17949K.m23277b(getIncludeMetadata());
        }
        if (hasArtworkWidth()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + C17949K.m23278c(Double.doubleToLongBits(getArtworkWidth()));
        }
        if (hasArtworkHeight()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 5, 53) + C17949K.m23278c(Double.doubleToLongBits(getArtworkHeight()));
        }
        if (hasIncludeLyrics()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 6, 53) + C17949K.m23277b(getIncludeLyrics());
        }
        if (hasIncludeSections()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 7, 53) + C17949K.m23277b(getIncludeSections());
        }
        if (hasIncludeInfo()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 8, 53) + C17949K.m23277b(getIncludeInfo());
        }
        if (hasIncludeLanguageOptions()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 9, 53) + C17949K.m23277b(getIncludeLanguageOptions());
        }
        if (hasContext()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 10, 53) + getContext().hashCode();
        }
        if (hasRequestID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 11, 53) + getRequestID().hashCode();
        }
        if (getContentItemIdentifiersCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 12, 53) + getContentItemIdentifiersList().hashCode();
        }
        if (hasReturnContentItemAssetsInUserCompletion()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 13, 53) + C17949K.m23277b(getReturnContentItemAssetsInUserCompletion());
        }
        if (hasPlayerPath()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 14, 53) + getPlayerPath().hashCode();
        }
        if (hasCachingPolicy()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 15, 53) + getCachingPolicy();
        }
        if (hasLabel()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 16, 53) + getLabel().hashCode();
        }
        if (hasIsLegacyNowPlayingInfoRequest()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 17, 53) + C17949K.m23277b(getIsLegacyNowPlayingInfoRequest());
        }
        if (hasIncludeParticipants()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 18, 53) + C17949K.m23277b(getIncludeParticipants());
        }
        if (hasIncludeAvailableArtworkFormats()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 19, 53) + C17949K.m23277b(getIncludeAvailableArtworkFormats());
        }
        if (getRequestedArtworkFormatsCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 20, 53) + getRequestedArtworkFormatsList().hashCode();
        }
        if (getRequestedRemoteArtworkFormatsCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 21, 53) + getRequestedRemoteArtworkFormatsList().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRPlaybackQueueProto.internal_static_PlaybackQueueRequestProtobuf_fieldAccessorTable;
        fVar.m23256c(PlaybackQueueRequestProtobuf.class, Builder.class);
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
        return new PlaybackQueueRequestProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23586H(1, this.location_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC17995k.mo23586H(2, this.length_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC17995k.mo23602x(3, this.includeMetadata_);
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC17995k.m23580B(4, this.artworkWidth_);
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC17995k.m23580B(5, this.artworkHeight_);
        }
        if ((this.bitField0_ & 32) != 0) {
            abstractC17995k.mo23602x(6, this.includeLyrics_);
        }
        if ((this.bitField0_ & 64) != 0) {
            abstractC17995k.mo23602x(7, this.includeSections_);
        }
        if ((this.bitField0_ & 128) != 0) {
            abstractC17995k.mo23602x(8, this.includeInfo_);
        }
        if ((this.bitField0_ & 256) != 0) {
            abstractC17995k.mo23602x(9, this.includeLanguageOptions_);
        }
        if ((this.bitField0_ & 512) != 0) {
            abstractC17995k.mo23588J(10, getContext());
        }
        if ((this.bitField0_ & 1024) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 11, this.requestID_);
        }
        for (int i10 = 0; i10 < this.contentItemIdentifiers_.size(); i10++) {
            AbstractC17945I.writeString(abstractC17995k, 12, this.contentItemIdentifiers_.mo23335C(i10));
        }
        if ((this.bitField0_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            abstractC17995k.mo23602x(13, this.returnContentItemAssetsInUserCompletion_);
        }
        if ((this.bitField0_ & 4096) != 0) {
            abstractC17995k.mo23588J(14, getPlayerPath());
        }
        if ((this.bitField0_ & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
            abstractC17995k.mo23586H(15, this.cachingPolicy_);
        }
        if ((this.bitField0_ & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 16, this.label_);
        }
        if ((this.bitField0_ & 32768) != 0) {
            abstractC17995k.mo23602x(17, this.isLegacyNowPlayingInfoRequest_);
        }
        if ((this.bitField0_ & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            abstractC17995k.mo23602x(18, this.includeParticipants_);
        }
        if ((this.bitField0_ & 131072) != 0) {
            abstractC17995k.mo23602x(19, this.includeAvailableArtworkFormats_);
        }
        for (int i11 = 0; i11 < this.requestedArtworkFormats_.size(); i11++) {
            AbstractC17945I.writeString(abstractC17995k, 20, this.requestedArtworkFormats_.mo23335C(i11));
        }
        for (int i12 = 0; i12 < this.requestedRemoteArtworkFormats_.size(); i12++) {
            AbstractC17945I.writeString(abstractC17995k, 21, this.requestedRemoteArtworkFormats_.mo23335C(i12));
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private PlaybackQueueRequestProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.location_ = 0;
        this.length_ = 0;
        this.includeMetadata_ = false;
        this.artworkWidth_ = 0.0d;
        this.artworkHeight_ = 0.0d;
        this.includeLyrics_ = false;
        this.includeSections_ = false;
        this.includeInfo_ = false;
        this.includeLanguageOptions_ = false;
        this.requestID_ = "";
        this.returnContentItemAssetsInUserCompletion_ = false;
        this.cachingPolicy_ = 0;
        this.label_ = "";
        this.isLegacyNowPlayingInfoRequest_ = false;
        this.includeParticipants_ = false;
        this.includeAvailableArtworkFormats_ = false;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(PlaybackQueueRequestProtobuf playbackQueueRequestProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(playbackQueueRequestProtobuf);
    }

    public static PlaybackQueueRequestProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public InterfaceC18020w0 getContentItemIdentifiersList() {
        return this.contentItemIdentifiers_;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public InterfaceC18020w0 getRequestedArtworkFormatsList() {
        return this.requestedArtworkFormats_;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public InterfaceC18020w0 getRequestedRemoteArtworkFormatsList() {
        return this.requestedRemoteArtworkFormats_;
    }

    public static PlaybackQueueRequestProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (PlaybackQueueRequestProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static PlaybackQueueRequestProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public PlaybackQueueRequestProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static PlaybackQueueRequestProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static PlaybackQueueRequestProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static PlaybackQueueRequestProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static PlaybackQueueRequestProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (PlaybackQueueRequestProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static PlaybackQueueRequestProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (PlaybackQueueRequestProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static PlaybackQueueRequestProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (PlaybackQueueRequestProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static PlaybackQueueRequestProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (PlaybackQueueRequestProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }

    private PlaybackQueueRequestProtobuf() {
        this.location_ = 0;
        this.length_ = 0;
        this.includeMetadata_ = false;
        this.artworkWidth_ = 0.0d;
        this.artworkHeight_ = 0.0d;
        this.includeLyrics_ = false;
        this.includeSections_ = false;
        this.includeInfo_ = false;
        this.includeLanguageOptions_ = false;
        this.requestID_ = "";
        this.returnContentItemAssetsInUserCompletion_ = false;
        this.cachingPolicy_ = 0;
        this.label_ = "";
        this.isLegacyNowPlayingInfoRequest_ = false;
        this.includeParticipants_ = false;
        this.includeAvailableArtworkFormats_ = false;
        this.memoizedIsInitialized = (byte) -1;
        this.requestID_ = "";
        C17959P c17959p = C17959P.f57279c;
        this.contentItemIdentifiers_ = c17959p;
        this.label_ = "";
        this.requestedArtworkFormats_ = c17959p;
        this.requestedRemoteArtworkFormats_ = c17959p;
    }
}
