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
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class PlaybackQueueRequestProtobuf extends I implements PlaybackQueueRequestProtobufOrBuilder {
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
    private Q contentItemIdentifiers_;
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
    private Q requestedArtworkFormats_;
    private Q requestedRemoteArtworkFormats_;
    private boolean returnContentItemAssetsInUserCompletion_;
    private static final PlaybackQueueRequestProtobuf DEFAULT_INSTANCE = new PlaybackQueueRequestProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<PlaybackQueueRequestProtobuf> PARSER = new AbstractC4880c<PlaybackQueueRequestProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public PlaybackQueueRequestProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = PlaybackQueueRequestProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements PlaybackQueueRequestProtobufOrBuilder {
        private double artworkHeight_;
        private double artworkWidth_;
        private int bitField0_;
        private int cachingPolicy_;
        private Q contentItemIdentifiers_;
        private C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> contextBuilder_;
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
        private C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> playerPathBuilder_;
        private NowPlayingPlayerPathProtobuf playerPath_;
        private Object requestID_;
        private Q requestedArtworkFormats_;
        private Q requestedRemoteArtworkFormats_;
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
                C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c10 = this.contextBuilder_;
                playbackQueueRequestProtobuf.context_ = c10 == null ? this.context_ : (PlaybackQueueContextProtobuf) c10.b();
                i10 |= 512;
            }
            if ((i11 & 1024) != 0) {
                playbackQueueRequestProtobuf.requestID_ = this.requestID_;
                i10 |= 1024;
            }
            if ((i11 & 4096) != 0) {
                playbackQueueRequestProtobuf.returnContentItemAssetsInUserCompletion_ = this.returnContentItemAssetsInUserCompletion_;
                i10 |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            }
            if ((i11 & C.ROLE_FLAG_EASY_TO_READ) != 0) {
                C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c11 = this.playerPathBuilder_;
                playbackQueueRequestProtobuf.playerPath_ = c11 == null ? this.playerPath_ : (NowPlayingPlayerPathProtobuf) c11.b();
                i10 |= 4096;
            }
            if ((i11 & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                playbackQueueRequestProtobuf.cachingPolicy_ = this.cachingPolicy_;
                i10 |= C.ROLE_FLAG_EASY_TO_READ;
            }
            if ((i11 & 32768) != 0) {
                playbackQueueRequestProtobuf.label_ = this.label_;
                i10 |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            }
            if ((i11 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                playbackQueueRequestProtobuf.isLegacyNowPlayingInfoRequest_ = this.isLegacyNowPlayingInfoRequest_;
                i10 |= 32768;
            }
            if ((i11 & 131072) != 0) {
                playbackQueueRequestProtobuf.includeParticipants_ = this.includeParticipants_;
                i10 |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            if ((i11 & 262144) != 0) {
                playbackQueueRequestProtobuf.includeAvailableArtworkFormats_ = this.includeAvailableArtworkFormats_;
                i10 |= 131072;
            }
            playbackQueueRequestProtobuf.bitField0_ |= i10;
        }

        private void buildPartialRepeatedFields(PlaybackQueueRequestProtobuf playbackQueueRequestProtobuf) {
            if ((this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                this.contentItemIdentifiers_ = this.contentItemIdentifiers_.o();
                this.bitField0_ &= -2049;
            }
            playbackQueueRequestProtobuf.contentItemIdentifiers_ = this.contentItemIdentifiers_;
            if ((this.bitField0_ & 524288) != 0) {
                this.requestedArtworkFormats_ = this.requestedArtworkFormats_.o();
                this.bitField0_ &= -524289;
            }
            playbackQueueRequestProtobuf.requestedArtworkFormats_ = this.requestedArtworkFormats_;
            if ((this.bitField0_ & 1048576) != 0) {
                this.requestedRemoteArtworkFormats_ = this.requestedRemoteArtworkFormats_.o();
                this.bitField0_ &= -1048577;
            }
            playbackQueueRequestProtobuf.requestedRemoteArtworkFormats_ = this.requestedRemoteArtworkFormats_;
        }

        private void ensureContentItemIdentifiersIsMutable() {
            if ((this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 0) {
                this.contentItemIdentifiers_ = new P(this.contentItemIdentifiers_);
                this.bitField0_ |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            }
        }

        private void ensureRequestedArtworkFormatsIsMutable() {
            if ((this.bitField0_ & 524288) == 0) {
                this.requestedArtworkFormats_ = new P(this.requestedArtworkFormats_);
                this.bitField0_ |= 524288;
            }
        }

        private void ensureRequestedRemoteArtworkFormatsIsMutable() {
            if ((this.bitField0_ & 1048576) == 0) {
                this.requestedRemoteArtworkFormats_ = new P(this.requestedRemoteArtworkFormats_);
                this.bitField0_ |= 1048576;
            }
        }

        private C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> getContextFieldBuilder() {
            if (this.contextBuilder_ == null) {
                this.contextBuilder_ = new C0<>(getContext(), getParentForChildren(), isClean());
                this.context_ = null;
            }
            return this.contextBuilder_;
        }

        public static final C4908q.b getDescriptor() {
            return MRPlaybackQueueProto.internal_static_PlaybackQueueRequestProtobuf_descriptor;
        }

        private C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> getPlayerPathFieldBuilder() {
            if (this.playerPathBuilder_ == null) {
                this.playerPathBuilder_ = new C0<>(getPlayerPath(), getParentForChildren(), isClean());
                this.playerPath_ = null;
            }
            return this.playerPathBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (I.alwaysUseFieldBuilders) {
                getContextFieldBuilder();
                getPlayerPathFieldBuilder();
            }
        }

        public Builder addAllContentItemIdentifiers(Iterable<String> iterable) {
            ensureContentItemIdentifiersIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.contentItemIdentifiers_);
            onChanged();
            return this;
        }

        public Builder addAllRequestedArtworkFormats(Iterable<String> iterable) {
            ensureRequestedArtworkFormatsIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.requestedArtworkFormats_);
            onChanged();
            return this;
        }

        public Builder addAllRequestedRemoteArtworkFormats(Iterable<String> iterable) {
            ensureRequestedRemoteArtworkFormatsIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.requestedRemoteArtworkFormats_);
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

        public Builder addContentItemIdentifiersBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            ensureContentItemIdentifiersIsMutable();
            this.contentItemIdentifiers_.G(abstractC4890h);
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

        public Builder addRequestedArtworkFormatsBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            ensureRequestedArtworkFormatsIsMutable();
            this.requestedArtworkFormats_.G(abstractC4890h);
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

        public Builder addRequestedRemoteArtworkFormatsBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            ensureRequestedRemoteArtworkFormatsIsMutable();
            this.requestedRemoteArtworkFormats_.G(abstractC4890h);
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
            this.contentItemIdentifiers_ = P.f55801c;
            this.bitField0_ &= -2049;
            onChanged();
            return this;
        }

        public Builder clearContext() {
            this.bitField0_ &= -513;
            this.context_ = null;
            C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c10 = this.contextBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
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
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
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
            this.requestedArtworkFormats_ = P.f55801c;
            this.bitField0_ &= -524289;
            onChanged();
            return this;
        }

        public Builder clearRequestedRemoteArtworkFormats() {
            this.requestedRemoteArtworkFormats_ = P.f55801c;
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
        public AbstractC4890h getContentItemIdentifiersBytes(int i10) {
            return this.contentItemIdentifiers_.t(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public int getContentItemIdentifiersCount() {
            return this.contentItemIdentifiers_.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public PlaybackQueueContextProtobuf getContext() {
            C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c10 = this.contextBuilder_;
            if (c10 != null) {
                return (PlaybackQueueContextProtobuf) c10.e();
            }
            PlaybackQueueContextProtobuf playbackQueueContextProtobuf = this.context_;
            return playbackQueueContextProtobuf == null ? PlaybackQueueContextProtobuf.getDefaultInstance() : playbackQueueContextProtobuf;
        }

        public PlaybackQueueContextProtobuf.Builder getContextBuilder() {
            this.bitField0_ |= 512;
            onChanged();
            return (PlaybackQueueContextProtobuf.Builder) getContextFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public PlaybackQueueContextProtobufOrBuilder getContextOrBuilder() {
            C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c10 = this.contextBuilder_;
            if (c10 != null) {
                return (PlaybackQueueContextProtobufOrBuilder) c10.f();
            }
            PlaybackQueueContextProtobuf playbackQueueContextProtobuf = this.context_;
            return playbackQueueContextProtobuf == null ? PlaybackQueueContextProtobuf.getDefaultInstance() : playbackQueueContextProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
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
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.label_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public AbstractC4890h getLabelBytes() {
            Object obj = this.label_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.label_ = c0647hG;
            return c0647hG;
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
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                return (NowPlayingPlayerPathProtobuf) c10.e();
            }
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
            return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
        }

        public NowPlayingPlayerPathProtobuf.Builder getPlayerPathBuilder() {
            this.bitField0_ |= C.ROLE_FLAG_EASY_TO_READ;
            onChanged();
            return (NowPlayingPlayerPathProtobuf.Builder) getPlayerPathFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder() {
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                return (NowPlayingPlayerPathProtobufOrBuilder) c10.f();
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
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.requestID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public AbstractC4890h getRequestIDBytes() {
            Object obj = this.requestID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.requestID_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public String getRequestedArtworkFormats(int i10) {
            return this.requestedArtworkFormats_.get(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public AbstractC4890h getRequestedArtworkFormatsBytes(int i10) {
            return this.requestedArtworkFormats_.t(i10);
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
        public AbstractC4890h getRequestedRemoteArtworkFormatsBytes(int i10) {
            return this.requestedRemoteArtworkFormats_.t(i10);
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
            return (this.bitField0_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0;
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
            return (this.bitField0_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0;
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
            return (this.bitField0_ & C.ROLE_FLAG_EASY_TO_READ) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasRequestID() {
            return (this.bitField0_ & 1024) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasReturnContentItemAssetsInUserCompletion() {
            return (this.bitField0_ & 4096) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRPlaybackQueueProto.internal_static_PlaybackQueueRequestProtobuf_fieldAccessorTable;
            fVar.c(PlaybackQueueRequestProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeContext(PlaybackQueueContextProtobuf playbackQueueContextProtobuf) {
            PlaybackQueueContextProtobuf playbackQueueContextProtobuf2;
            C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c10 = this.contextBuilder_;
            if (c10 != null) {
                c10.g(playbackQueueContextProtobuf);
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
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                c10.g(nowPlayingPlayerPathProtobuf);
            } else if ((this.bitField0_ & C.ROLE_FLAG_EASY_TO_READ) == 0 || (nowPlayingPlayerPathProtobuf2 = this.playerPath_) == null || nowPlayingPlayerPathProtobuf2 == NowPlayingPlayerPathProtobuf.getDefaultInstance()) {
                this.playerPath_ = nowPlayingPlayerPathProtobuf;
            } else {
                getPlayerPathBuilder().mergeFrom(nowPlayingPlayerPathProtobuf);
            }
            this.bitField0_ |= C.ROLE_FLAG_EASY_TO_READ;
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
            this.bitField0_ |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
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
            C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c10 = this.contextBuilder_;
            if (c10 == null) {
                playbackQueueContextProtobuf.getClass();
                this.context_ = playbackQueueContextProtobuf;
            } else {
                c10.i(playbackQueueContextProtobuf);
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
            this.bitField0_ |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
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

        public Builder setLabelBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.label_ = abstractC4890h;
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
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 == null) {
                nowPlayingPlayerPathProtobuf.getClass();
                this.playerPath_ = nowPlayingPlayerPathProtobuf;
            } else {
                c10.i(nowPlayingPlayerPathProtobuf);
            }
            this.bitField0_ |= C.ROLE_FLAG_EASY_TO_READ;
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

        public Builder setRequestIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.requestID_ = abstractC4890h;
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

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public w0 getContentItemIdentifiersList() {
            return this.contentItemIdentifiers_.o();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public w0 getRequestedArtworkFormatsList() {
            return this.requestedArtworkFormats_.o();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public w0 getRequestedRemoteArtworkFormatsList() {
            return this.requestedRemoteArtworkFormats_.o();
        }

        private Builder() {
            this.requestID_ = "";
            P p8 = P.f55801c;
            this.contentItemIdentifiers_ = p8;
            this.label_ = "";
            this.requestedArtworkFormats_ = p8;
            this.requestedRemoteArtworkFormats_ = p8;
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public PlaybackQueueRequestProtobuf build() {
            PlaybackQueueRequestProtobuf playbackQueueRequestProtobufBuildPartial = buildPartial();
            if (playbackQueueRequestProtobufBuildPartial.isInitialized()) {
                return playbackQueueRequestProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) playbackQueueRequestProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public PlaybackQueueRequestProtobuf buildPartial() {
            PlaybackQueueRequestProtobuf playbackQueueRequestProtobuf = new PlaybackQueueRequestProtobuf(this);
            buildPartialRepeatedFields(playbackQueueRequestProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(playbackQueueRequestProtobuf);
            }
            onBuilt();
            return playbackQueueRequestProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public PlaybackQueueRequestProtobuf getDefaultInstanceForType() {
            return PlaybackQueueRequestProtobuf.getDefaultInstance();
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
            C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c10 = this.contextBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.contextBuilder_ = null;
            }
            this.requestID_ = "";
            P p8 = P.f55801c;
            this.contentItemIdentifiers_ = p8;
            this.bitField0_ = 0;
            this.returnContentItemAssetsInUserCompletion_ = false;
            this.playerPath_ = null;
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c11 = this.playerPathBuilder_;
            if (c11 != null) {
                c11.f55632a = null;
                this.playerPathBuilder_ = null;
            }
            this.cachingPolicy_ = 0;
            this.label_ = "";
            this.isLegacyNowPlayingInfoRequest_ = false;
            this.includeParticipants_ = false;
            this.includeAvailableArtworkFormats_ = false;
            this.requestedArtworkFormats_ = p8;
            this.requestedRemoteArtworkFormats_ = p8;
            this.bitField0_ = 0;
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof PlaybackQueueRequestProtobuf) {
                return mergeFrom((PlaybackQueueRequestProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setContext(PlaybackQueueContextProtobuf.Builder builder) {
            C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c10 = this.contextBuilder_;
            if (c10 == null) {
                this.context_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 512;
            onChanged();
            return this;
        }

        public Builder setPlayerPath(NowPlayingPlayerPathProtobuf.Builder builder) {
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 == null) {
                this.playerPath_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= C.ROLE_FLAG_EASY_TO_READ;
            onChanged();
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.requestID_ = "";
            P p8 = P.f55801c;
            this.contentItemIdentifiers_ = p8;
            this.label_ = "";
            this.requestedArtworkFormats_ = p8;
            this.requestedRemoteArtworkFormats_ = p8;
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
            mo30mergeUnknownFields(playbackQueueRequestProtobuf.getUnknownFields());
            onChanged();
            return this;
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
                            case 8:
                                this.location_ = abstractC4892i.t();
                                this.bitField0_ |= 1;
                                continue;
                            case 16:
                                this.length_ = abstractC4892i.t();
                                this.bitField0_ |= 2;
                                continue;
                            case 24:
                                this.includeMetadata_ = abstractC4892i.l();
                                this.bitField0_ |= 4;
                                continue;
                            case 33:
                                this.artworkWidth_ = abstractC4892i.n();
                                this.bitField0_ |= 8;
                                continue;
                            case 41:
                                this.artworkHeight_ = abstractC4892i.n();
                                this.bitField0_ |= 16;
                                continue;
                            case 48:
                                this.includeLyrics_ = abstractC4892i.l();
                                this.bitField0_ |= 32;
                                continue;
                            case 56:
                                this.includeSections_ = abstractC4892i.l();
                                this.bitField0_ |= 64;
                                continue;
                            case 64:
                                this.includeInfo_ = abstractC4892i.l();
                                this.bitField0_ |= 128;
                                continue;
                            case 72:
                                this.includeLanguageOptions_ = abstractC4892i.l();
                                this.bitField0_ |= 256;
                                continue;
                            case 82:
                                abstractC4892i.w(getContextFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 512;
                                continue;
                            case 90:
                                this.requestID_ = abstractC4892i.m();
                                this.bitField0_ |= 1024;
                                continue;
                            case 98:
                                AbstractC4890h.C0647h c0647hM = abstractC4892i.m();
                                ensureContentItemIdentifiersIsMutable();
                                this.contentItemIdentifiers_.G(c0647hM);
                                continue;
                            case 104:
                                this.returnContentItemAssetsInUserCompletion_ = abstractC4892i.l();
                                this.bitField0_ |= 4096;
                                continue;
                            case 114:
                                abstractC4892i.w(getPlayerPathFieldBuilder().d(), c4919x);
                                this.bitField0_ |= C.ROLE_FLAG_EASY_TO_READ;
                                continue;
                            case 120:
                                this.cachingPolicy_ = abstractC4892i.t();
                                this.bitField0_ |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                                continue;
                            case 130:
                                this.label_ = abstractC4892i.m();
                                this.bitField0_ |= 32768;
                                continue;
                            case BR.explanation /* 136 */:
                                this.isLegacyNowPlayingInfoRequest_ = abstractC4892i.l();
                                this.bitField0_ |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
                                continue;
                            case 144:
                                this.includeParticipants_ = abstractC4892i.l();
                                this.bitField0_ |= 131072;
                                continue;
                            case BR.genre /* 152 */:
                                this.includeAvailableArtworkFormats_ = abstractC4892i.l();
                                this.bitField0_ |= 262144;
                                continue;
                            case BR.heroArtwork /* 162 */:
                                AbstractC4890h.C0647h c0647hM2 = abstractC4892i.m();
                                ensureRequestedArtworkFormatsIsMutable();
                                this.requestedArtworkFormats_.G(c0647hM2);
                                continue;
                            case BR.hideEllipse /* 170 */:
                                AbstractC4890h.C0647h c0647hM3 = abstractC4892i.m();
                                ensureRequestedRemoteArtworkFormatsIsMutable();
                                this.requestedRemoteArtworkFormats_.G(c0647hM3);
                                continue;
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

    public /* synthetic */ PlaybackQueueRequestProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static PlaybackQueueRequestProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRPlaybackQueueProto.internal_static_PlaybackQueueRequestProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static PlaybackQueueRequestProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (PlaybackQueueRequestProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PlaybackQueueRequestProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<PlaybackQueueRequestProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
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
    public AbstractC4890h getContentItemIdentifiersBytes(int i10) {
        return this.contentItemIdentifiers_.t(i10);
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
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.label_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public AbstractC4890h getLabelBytes() {
        Object obj = this.label_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.label_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public int getLength() {
        return this.length_;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public int getLocation() {
        return this.location_;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<PlaybackQueueRequestProtobuf> getParserForType() {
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
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.requestID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public AbstractC4890h getRequestIDBytes() {
        Object obj = this.requestID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.requestID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public String getRequestedArtworkFormats(int i10) {
        return this.requestedArtworkFormats_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public AbstractC4890h getRequestedArtworkFormatsBytes(int i10) {
        return this.requestedArtworkFormats_.t(i10);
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
    public AbstractC4890h getRequestedRemoteArtworkFormatsBytes(int i10) {
        return this.requestedRemoteArtworkFormats_.t(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public int getRequestedRemoteArtworkFormatsCount() {
        return this.requestedRemoteArtworkFormats_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean getReturnContentItemAssetsInUserCompletion() {
        return this.returnContentItemAssetsInUserCompletion_;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iK = (this.bitField0_ & 1) != 0 ? AbstractC4896k.k(1, this.location_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iK += AbstractC4896k.k(2, this.length_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iK += AbstractC4896k.b(3);
        }
        if ((this.bitField0_ & 8) != 0) {
            iK += AbstractC4896k.e(4);
        }
        if ((this.bitField0_ & 16) != 0) {
            iK += AbstractC4896k.e(5);
        }
        if ((this.bitField0_ & 32) != 0) {
            iK += AbstractC4896k.b(6);
        }
        if ((this.bitField0_ & 64) != 0) {
            iK += AbstractC4896k.b(7);
        }
        if ((this.bitField0_ & 128) != 0) {
            iK += AbstractC4896k.b(8);
        }
        if ((this.bitField0_ & 256) != 0) {
            iK += AbstractC4896k.b(9);
        }
        if ((this.bitField0_ & 512) != 0) {
            iK += AbstractC4896k.o(10, getContext());
        }
        if ((this.bitField0_ & 1024) != 0) {
            iK += I.computeStringSize(11, this.requestID_);
        }
        int iComputeStringSizeNoTag = 0;
        for (int i11 = 0; i11 < this.contentItemIdentifiers_.size(); i11++) {
            iComputeStringSizeNoTag += I.computeStringSizeNoTag(this.contentItemIdentifiers_.C(i11));
        }
        int size = getContentItemIdentifiersList().size() + iK + iComputeStringSizeNoTag;
        if ((this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            size += AbstractC4896k.b(13);
        }
        if ((this.bitField0_ & 4096) != 0) {
            size += AbstractC4896k.o(14, getPlayerPath());
        }
        if ((this.bitField0_ & C.ROLE_FLAG_EASY_TO_READ) != 0) {
            size += AbstractC4896k.k(15, this.cachingPolicy_);
        }
        if ((this.bitField0_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
            size += I.computeStringSize(16, this.label_);
        }
        if ((this.bitField0_ & 32768) != 0) {
            size += AbstractC4896k.b(17);
        }
        if ((this.bitField0_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            size += AbstractC4896k.b(18);
        }
        if ((this.bitField0_ & 131072) != 0) {
            size += AbstractC4896k.b(19);
        }
        int iComputeStringSizeNoTag2 = 0;
        for (int i12 = 0; i12 < this.requestedArtworkFormats_.size(); i12++) {
            iComputeStringSizeNoTag2 += I.computeStringSizeNoTag(this.requestedArtworkFormats_.C(i12));
        }
        int size2 = (getRequestedArtworkFormatsList().size() * 2) + size + iComputeStringSizeNoTag2;
        int iComputeStringSizeNoTag3 = 0;
        for (int i13 = 0; i13 < this.requestedRemoteArtworkFormats_.size(); i13++) {
            iComputeStringSizeNoTag3 += I.computeStringSizeNoTag(this.requestedRemoteArtworkFormats_.C(i13));
        }
        int serializedSize = getUnknownFields().getSerializedSize() + (getRequestedRemoteArtworkFormatsList().size() * 2) + size2 + iComputeStringSizeNoTag3;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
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
        return (this.bitField0_ & C.ROLE_FLAG_EASY_TO_READ) != 0;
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
        return (this.bitField0_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0;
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
        return (this.bitField0_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0;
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
        return (this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasLocation()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + getLocation();
        }
        if (hasLength()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getLength();
        }
        if (hasIncludeMetadata()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + K.b(getIncludeMetadata());
        }
        if (hasArtworkWidth()) {
            iHashCode = b.a(iHashCode, 37, 4, 53) + K.c(Double.doubleToLongBits(getArtworkWidth()));
        }
        if (hasArtworkHeight()) {
            iHashCode = b.a(iHashCode, 37, 5, 53) + K.c(Double.doubleToLongBits(getArtworkHeight()));
        }
        if (hasIncludeLyrics()) {
            iHashCode = b.a(iHashCode, 37, 6, 53) + K.b(getIncludeLyrics());
        }
        if (hasIncludeSections()) {
            iHashCode = b.a(iHashCode, 37, 7, 53) + K.b(getIncludeSections());
        }
        if (hasIncludeInfo()) {
            iHashCode = b.a(iHashCode, 37, 8, 53) + K.b(getIncludeInfo());
        }
        if (hasIncludeLanguageOptions()) {
            iHashCode = b.a(iHashCode, 37, 9, 53) + K.b(getIncludeLanguageOptions());
        }
        if (hasContext()) {
            iHashCode = b.a(iHashCode, 37, 10, 53) + getContext().hashCode();
        }
        if (hasRequestID()) {
            iHashCode = b.a(iHashCode, 37, 11, 53) + getRequestID().hashCode();
        }
        if (getContentItemIdentifiersCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 12, 53) + getContentItemIdentifiersList().hashCode();
        }
        if (hasReturnContentItemAssetsInUserCompletion()) {
            iHashCode = b.a(iHashCode, 37, 13, 53) + K.b(getReturnContentItemAssetsInUserCompletion());
        }
        if (hasPlayerPath()) {
            iHashCode = b.a(iHashCode, 37, 14, 53) + getPlayerPath().hashCode();
        }
        if (hasCachingPolicy()) {
            iHashCode = b.a(iHashCode, 37, 15, 53) + getCachingPolicy();
        }
        if (hasLabel()) {
            iHashCode = b.a(iHashCode, 37, 16, 53) + getLabel().hashCode();
        }
        if (hasIsLegacyNowPlayingInfoRequest()) {
            iHashCode = b.a(iHashCode, 37, 17, 53) + K.b(getIsLegacyNowPlayingInfoRequest());
        }
        if (hasIncludeParticipants()) {
            iHashCode = b.a(iHashCode, 37, 18, 53) + K.b(getIncludeParticipants());
        }
        if (hasIncludeAvailableArtworkFormats()) {
            iHashCode = b.a(iHashCode, 37, 19, 53) + K.b(getIncludeAvailableArtworkFormats());
        }
        if (getRequestedArtworkFormatsCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 20, 53) + getRequestedArtworkFormatsList().hashCode();
        }
        if (getRequestedRemoteArtworkFormatsCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 21, 53) + getRequestedRemoteArtworkFormatsList().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRPlaybackQueueProto.internal_static_PlaybackQueueRequestProtobuf_fieldAccessorTable;
        fVar.c(PlaybackQueueRequestProtobuf.class, Builder.class);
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
        return new PlaybackQueueRequestProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.H(1, this.location_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC4896k.H(2, this.length_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC4896k.x(3, this.includeMetadata_);
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC4896k.B(4, this.artworkWidth_);
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC4896k.B(5, this.artworkHeight_);
        }
        if ((this.bitField0_ & 32) != 0) {
            abstractC4896k.x(6, this.includeLyrics_);
        }
        if ((this.bitField0_ & 64) != 0) {
            abstractC4896k.x(7, this.includeSections_);
        }
        if ((this.bitField0_ & 128) != 0) {
            abstractC4896k.x(8, this.includeInfo_);
        }
        if ((this.bitField0_ & 256) != 0) {
            abstractC4896k.x(9, this.includeLanguageOptions_);
        }
        if ((this.bitField0_ & 512) != 0) {
            abstractC4896k.J(10, getContext());
        }
        if ((this.bitField0_ & 1024) != 0) {
            I.writeString(abstractC4896k, 11, this.requestID_);
        }
        for (int i10 = 0; i10 < this.contentItemIdentifiers_.size(); i10++) {
            I.writeString(abstractC4896k, 12, this.contentItemIdentifiers_.C(i10));
        }
        if ((this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            abstractC4896k.x(13, this.returnContentItemAssetsInUserCompletion_);
        }
        if ((this.bitField0_ & 4096) != 0) {
            abstractC4896k.J(14, getPlayerPath());
        }
        if ((this.bitField0_ & C.ROLE_FLAG_EASY_TO_READ) != 0) {
            abstractC4896k.H(15, this.cachingPolicy_);
        }
        if ((this.bitField0_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
            I.writeString(abstractC4896k, 16, this.label_);
        }
        if ((this.bitField0_ & 32768) != 0) {
            abstractC4896k.x(17, this.isLegacyNowPlayingInfoRequest_);
        }
        if ((this.bitField0_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            abstractC4896k.x(18, this.includeParticipants_);
        }
        if ((this.bitField0_ & 131072) != 0) {
            abstractC4896k.x(19, this.includeAvailableArtworkFormats_);
        }
        for (int i11 = 0; i11 < this.requestedArtworkFormats_.size(); i11++) {
            I.writeString(abstractC4896k, 20, this.requestedArtworkFormats_.C(i11));
        }
        for (int i12 = 0; i12 < this.requestedRemoteArtworkFormats_.size(); i12++) {
            I.writeString(abstractC4896k, 21, this.requestedRemoteArtworkFormats_.C(i12));
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private PlaybackQueueRequestProtobuf(I.b<?> bVar) {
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

    public static PlaybackQueueRequestProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public w0 getContentItemIdentifiersList() {
        return this.contentItemIdentifiers_;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public w0 getRequestedArtworkFormatsList() {
        return this.requestedArtworkFormats_;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public w0 getRequestedRemoteArtworkFormatsList() {
        return this.requestedRemoteArtworkFormats_;
    }

    public static PlaybackQueueRequestProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (PlaybackQueueRequestProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static PlaybackQueueRequestProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public PlaybackQueueRequestProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static PlaybackQueueRequestProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static PlaybackQueueRequestProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static PlaybackQueueRequestProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static PlaybackQueueRequestProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (PlaybackQueueRequestProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static PlaybackQueueRequestProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (PlaybackQueueRequestProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static PlaybackQueueRequestProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (PlaybackQueueRequestProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static PlaybackQueueRequestProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (PlaybackQueueRequestProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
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
        P p8 = P.f55801c;
        this.contentItemIdentifiers_ = p8;
        this.label_ = "";
        this.requestedArtworkFormats_ = p8;
        this.requestedRemoteArtworkFormats_ = p8;
    }
}
