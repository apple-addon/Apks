package com.apple.android.music.remoteclient.generated;

import H4.b;
import com.google.protobuf.AbstractC4876a;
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
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class SetStateMessageProtobuf extends I implements SetStateMessageProtobufOrBuilder {
    public static final int DISPLAYID_FIELD_NUMBER = 4;
    public static final int DISPLAYNAME_FIELD_NUMBER = 5;
    public static final int NOWPLAYINGINFO_FIELD_NUMBER = 1;
    public static final int PLAYBACKQUEUECAPABILITIES_FIELD_NUMBER = 8;
    public static final int PLAYBACKQUEUE_FIELD_NUMBER = 3;
    public static final int PLAYBACKSTATETIMESTAMP_FIELD_NUMBER = 11;
    public static final int PLAYBACKSTATE_FIELD_NUMBER = 6;
    public static final int PLAYERPATH_FIELD_NUMBER = 9;
    public static final int REQUEST_FIELD_NUMBER = 10;
    public static final int SUPPORTEDCOMMANDS_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private volatile Object displayID_;
    private volatile Object displayName_;
    private byte memoizedIsInitialized;
    private NowPlayingInfoProtobuf nowPlayingInfo_;
    private PlaybackQueueCapabilitiesProtobuf playbackQueueCapabilities_;
    private PlaybackQueueProtobuf playbackQueue_;
    private double playbackStateTimestamp_;
    private int playbackState_;
    private NowPlayingPlayerPathProtobuf playerPath_;
    private PlaybackQueueRequestProtobuf request_;
    private SupportedCommandsProtobuf supportedCommands_;
    private static final SetStateMessageProtobuf DEFAULT_INSTANCE = new SetStateMessageProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<SetStateMessageProtobuf> PARSER = new AbstractC4880c<SetStateMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public SetStateMessageProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = SetStateMessageProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements SetStateMessageProtobufOrBuilder {
        private int bitField0_;
        private Object displayID_;
        private Object displayName_;
        private C0<NowPlayingInfoProtobuf, NowPlayingInfoProtobuf.Builder, NowPlayingInfoProtobufOrBuilder> nowPlayingInfoBuilder_;
        private NowPlayingInfoProtobuf nowPlayingInfo_;
        private C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> playbackQueueBuilder_;
        private C0<PlaybackQueueCapabilitiesProtobuf, PlaybackQueueCapabilitiesProtobuf.Builder, PlaybackQueueCapabilitiesProtobufOrBuilder> playbackQueueCapabilitiesBuilder_;
        private PlaybackQueueCapabilitiesProtobuf playbackQueueCapabilities_;
        private PlaybackQueueProtobuf playbackQueue_;
        private double playbackStateTimestamp_;
        private int playbackState_;
        private C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> playerPathBuilder_;
        private NowPlayingPlayerPathProtobuf playerPath_;
        private C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> requestBuilder_;
        private PlaybackQueueRequestProtobuf request_;
        private C0<SupportedCommandsProtobuf, SupportedCommandsProtobuf.Builder, SupportedCommandsProtobufOrBuilder> supportedCommandsBuilder_;
        private SupportedCommandsProtobuf supportedCommands_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(SetStateMessageProtobuf setStateMessageProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                C0<NowPlayingInfoProtobuf, NowPlayingInfoProtobuf.Builder, NowPlayingInfoProtobufOrBuilder> c10 = this.nowPlayingInfoBuilder_;
                setStateMessageProtobuf.nowPlayingInfo_ = c10 == null ? this.nowPlayingInfo_ : (NowPlayingInfoProtobuf) c10.b();
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                C0<SupportedCommandsProtobuf, SupportedCommandsProtobuf.Builder, SupportedCommandsProtobufOrBuilder> c11 = this.supportedCommandsBuilder_;
                setStateMessageProtobuf.supportedCommands_ = c11 == null ? this.supportedCommands_ : (SupportedCommandsProtobuf) c11.b();
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c12 = this.playbackQueueBuilder_;
                setStateMessageProtobuf.playbackQueue_ = c12 == null ? this.playbackQueue_ : (PlaybackQueueProtobuf) c12.b();
                i10 |= 4;
            }
            if ((i11 & 8) != 0) {
                setStateMessageProtobuf.displayID_ = this.displayID_;
                i10 |= 8;
            }
            if ((i11 & 16) != 0) {
                setStateMessageProtobuf.displayName_ = this.displayName_;
                i10 |= 16;
            }
            if ((i11 & 32) != 0) {
                setStateMessageProtobuf.playbackState_ = this.playbackState_;
                i10 |= 32;
            }
            if ((i11 & 64) != 0) {
                C0<PlaybackQueueCapabilitiesProtobuf, PlaybackQueueCapabilitiesProtobuf.Builder, PlaybackQueueCapabilitiesProtobufOrBuilder> c13 = this.playbackQueueCapabilitiesBuilder_;
                setStateMessageProtobuf.playbackQueueCapabilities_ = c13 == null ? this.playbackQueueCapabilities_ : (PlaybackQueueCapabilitiesProtobuf) c13.b();
                i10 |= 64;
            }
            if ((i11 & 128) != 0) {
                C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c14 = this.playerPathBuilder_;
                setStateMessageProtobuf.playerPath_ = c14 == null ? this.playerPath_ : (NowPlayingPlayerPathProtobuf) c14.b();
                i10 |= 128;
            }
            if ((i11 & 256) != 0) {
                C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c15 = this.requestBuilder_;
                setStateMessageProtobuf.request_ = c15 == null ? this.request_ : (PlaybackQueueRequestProtobuf) c15.b();
                i10 |= 256;
            }
            if ((i11 & 512) != 0) {
                setStateMessageProtobuf.playbackStateTimestamp_ = this.playbackStateTimestamp_;
                i10 |= 512;
            }
            setStateMessageProtobuf.bitField0_ |= i10;
        }

        public static final C4908q.b getDescriptor() {
            return MRSetStateMessageProto.internal_static_SetStateMessageProtobuf_descriptor;
        }

        private C0<NowPlayingInfoProtobuf, NowPlayingInfoProtobuf.Builder, NowPlayingInfoProtobufOrBuilder> getNowPlayingInfoFieldBuilder() {
            if (this.nowPlayingInfoBuilder_ == null) {
                this.nowPlayingInfoBuilder_ = new C0<>(getNowPlayingInfo(), getParentForChildren(), isClean());
                this.nowPlayingInfo_ = null;
            }
            return this.nowPlayingInfoBuilder_;
        }

        private C0<PlaybackQueueCapabilitiesProtobuf, PlaybackQueueCapabilitiesProtobuf.Builder, PlaybackQueueCapabilitiesProtobufOrBuilder> getPlaybackQueueCapabilitiesFieldBuilder() {
            if (this.playbackQueueCapabilitiesBuilder_ == null) {
                this.playbackQueueCapabilitiesBuilder_ = new C0<>(getPlaybackQueueCapabilities(), getParentForChildren(), isClean());
                this.playbackQueueCapabilities_ = null;
            }
            return this.playbackQueueCapabilitiesBuilder_;
        }

        private C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> getPlaybackQueueFieldBuilder() {
            if (this.playbackQueueBuilder_ == null) {
                this.playbackQueueBuilder_ = new C0<>(getPlaybackQueue(), getParentForChildren(), isClean());
                this.playbackQueue_ = null;
            }
            return this.playbackQueueBuilder_;
        }

        private C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> getPlayerPathFieldBuilder() {
            if (this.playerPathBuilder_ == null) {
                this.playerPathBuilder_ = new C0<>(getPlayerPath(), getParentForChildren(), isClean());
                this.playerPath_ = null;
            }
            return this.playerPathBuilder_;
        }

        private C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> getRequestFieldBuilder() {
            if (this.requestBuilder_ == null) {
                this.requestBuilder_ = new C0<>(getRequest(), getParentForChildren(), isClean());
                this.request_ = null;
            }
            return this.requestBuilder_;
        }

        private C0<SupportedCommandsProtobuf, SupportedCommandsProtobuf.Builder, SupportedCommandsProtobufOrBuilder> getSupportedCommandsFieldBuilder() {
            if (this.supportedCommandsBuilder_ == null) {
                this.supportedCommandsBuilder_ = new C0<>(getSupportedCommands(), getParentForChildren(), isClean());
                this.supportedCommands_ = null;
            }
            return this.supportedCommandsBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (I.alwaysUseFieldBuilders) {
                getNowPlayingInfoFieldBuilder();
                getSupportedCommandsFieldBuilder();
                getPlaybackQueueFieldBuilder();
                getPlaybackQueueCapabilitiesFieldBuilder();
                getPlayerPathFieldBuilder();
                getRequestFieldBuilder();
            }
        }

        public Builder clearDisplayID() {
            this.displayID_ = SetStateMessageProtobuf.getDefaultInstance().getDisplayID();
            this.bitField0_ &= -9;
            onChanged();
            return this;
        }

        public Builder clearDisplayName() {
            this.displayName_ = SetStateMessageProtobuf.getDefaultInstance().getDisplayName();
            this.bitField0_ &= -17;
            onChanged();
            return this;
        }

        public Builder clearNowPlayingInfo() {
            this.bitField0_ &= -2;
            this.nowPlayingInfo_ = null;
            C0<NowPlayingInfoProtobuf, NowPlayingInfoProtobuf.Builder, NowPlayingInfoProtobufOrBuilder> c10 = this.nowPlayingInfoBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.nowPlayingInfoBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearPlaybackQueue() {
            this.bitField0_ &= -5;
            this.playbackQueue_ = null;
            C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c10 = this.playbackQueueBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.playbackQueueBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearPlaybackQueueCapabilities() {
            this.bitField0_ &= -65;
            this.playbackQueueCapabilities_ = null;
            C0<PlaybackQueueCapabilitiesProtobuf, PlaybackQueueCapabilitiesProtobuf.Builder, PlaybackQueueCapabilitiesProtobufOrBuilder> c10 = this.playbackQueueCapabilitiesBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.playbackQueueCapabilitiesBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearPlaybackState() {
            this.bitField0_ &= -33;
            this.playbackState_ = 0;
            onChanged();
            return this;
        }

        public Builder clearPlaybackStateTimestamp() {
            this.bitField0_ &= -513;
            this.playbackStateTimestamp_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearPlayerPath() {
            this.bitField0_ &= -129;
            this.playerPath_ = null;
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.playerPathBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearRequest() {
            this.bitField0_ &= -257;
            this.request_ = null;
            C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c10 = this.requestBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.requestBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearSupportedCommands() {
            this.bitField0_ &= -3;
            this.supportedCommands_ = null;
            C0<SupportedCommandsProtobuf, SupportedCommandsProtobuf.Builder, SupportedCommandsProtobufOrBuilder> c10 = this.supportedCommandsBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.supportedCommandsBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRSetStateMessageProto.internal_static_SetStateMessageProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public String getDisplayID() {
            Object obj = this.displayID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.displayID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public AbstractC4890h getDisplayIDBytes() {
            Object obj = this.displayID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.displayID_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public String getDisplayName() {
            Object obj = this.displayName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.displayName_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public AbstractC4890h getDisplayNameBytes() {
            Object obj = this.displayName_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.displayName_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public NowPlayingInfoProtobuf getNowPlayingInfo() {
            C0<NowPlayingInfoProtobuf, NowPlayingInfoProtobuf.Builder, NowPlayingInfoProtobufOrBuilder> c10 = this.nowPlayingInfoBuilder_;
            if (c10 != null) {
                return (NowPlayingInfoProtobuf) c10.e();
            }
            NowPlayingInfoProtobuf nowPlayingInfoProtobuf = this.nowPlayingInfo_;
            return nowPlayingInfoProtobuf == null ? NowPlayingInfoProtobuf.getDefaultInstance() : nowPlayingInfoProtobuf;
        }

        public NowPlayingInfoProtobuf.Builder getNowPlayingInfoBuilder() {
            this.bitField0_ |= 1;
            onChanged();
            return (NowPlayingInfoProtobuf.Builder) getNowPlayingInfoFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public NowPlayingInfoProtobufOrBuilder getNowPlayingInfoOrBuilder() {
            C0<NowPlayingInfoProtobuf, NowPlayingInfoProtobuf.Builder, NowPlayingInfoProtobufOrBuilder> c10 = this.nowPlayingInfoBuilder_;
            if (c10 != null) {
                return (NowPlayingInfoProtobufOrBuilder) c10.f();
            }
            NowPlayingInfoProtobuf nowPlayingInfoProtobuf = this.nowPlayingInfo_;
            return nowPlayingInfoProtobuf == null ? NowPlayingInfoProtobuf.getDefaultInstance() : nowPlayingInfoProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public PlaybackQueueProtobuf getPlaybackQueue() {
            C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c10 = this.playbackQueueBuilder_;
            if (c10 != null) {
                return (PlaybackQueueProtobuf) c10.e();
            }
            PlaybackQueueProtobuf playbackQueueProtobuf = this.playbackQueue_;
            return playbackQueueProtobuf == null ? PlaybackQueueProtobuf.getDefaultInstance() : playbackQueueProtobuf;
        }

        public PlaybackQueueProtobuf.Builder getPlaybackQueueBuilder() {
            this.bitField0_ |= 4;
            onChanged();
            return (PlaybackQueueProtobuf.Builder) getPlaybackQueueFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public PlaybackQueueCapabilitiesProtobuf getPlaybackQueueCapabilities() {
            C0<PlaybackQueueCapabilitiesProtobuf, PlaybackQueueCapabilitiesProtobuf.Builder, PlaybackQueueCapabilitiesProtobufOrBuilder> c10 = this.playbackQueueCapabilitiesBuilder_;
            if (c10 != null) {
                return (PlaybackQueueCapabilitiesProtobuf) c10.e();
            }
            PlaybackQueueCapabilitiesProtobuf playbackQueueCapabilitiesProtobuf = this.playbackQueueCapabilities_;
            return playbackQueueCapabilitiesProtobuf == null ? PlaybackQueueCapabilitiesProtobuf.getDefaultInstance() : playbackQueueCapabilitiesProtobuf;
        }

        public PlaybackQueueCapabilitiesProtobuf.Builder getPlaybackQueueCapabilitiesBuilder() {
            this.bitField0_ |= 64;
            onChanged();
            return (PlaybackQueueCapabilitiesProtobuf.Builder) getPlaybackQueueCapabilitiesFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public PlaybackQueueCapabilitiesProtobufOrBuilder getPlaybackQueueCapabilitiesOrBuilder() {
            C0<PlaybackQueueCapabilitiesProtobuf, PlaybackQueueCapabilitiesProtobuf.Builder, PlaybackQueueCapabilitiesProtobufOrBuilder> c10 = this.playbackQueueCapabilitiesBuilder_;
            if (c10 != null) {
                return (PlaybackQueueCapabilitiesProtobufOrBuilder) c10.f();
            }
            PlaybackQueueCapabilitiesProtobuf playbackQueueCapabilitiesProtobuf = this.playbackQueueCapabilities_;
            return playbackQueueCapabilitiesProtobuf == null ? PlaybackQueueCapabilitiesProtobuf.getDefaultInstance() : playbackQueueCapabilitiesProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public PlaybackQueueProtobufOrBuilder getPlaybackQueueOrBuilder() {
            C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c10 = this.playbackQueueBuilder_;
            if (c10 != null) {
                return (PlaybackQueueProtobufOrBuilder) c10.f();
            }
            PlaybackQueueProtobuf playbackQueueProtobuf = this.playbackQueue_;
            return playbackQueueProtobuf == null ? PlaybackQueueProtobuf.getDefaultInstance() : playbackQueueProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public PlaybackStateProtobuf getPlaybackState() {
            PlaybackStateProtobuf playbackStateProtobufForNumber = PlaybackStateProtobuf.forNumber(this.playbackState_);
            return playbackStateProtobufForNumber == null ? PlaybackStateProtobuf.PlaybackStateProtobuf_Unknown : playbackStateProtobufForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public double getPlaybackStateTimestamp() {
            return this.playbackStateTimestamp_;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public NowPlayingPlayerPathProtobuf getPlayerPath() {
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                return (NowPlayingPlayerPathProtobuf) c10.e();
            }
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
            return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
        }

        public NowPlayingPlayerPathProtobuf.Builder getPlayerPathBuilder() {
            this.bitField0_ |= 128;
            onChanged();
            return (NowPlayingPlayerPathProtobuf.Builder) getPlayerPathFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder() {
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                return (NowPlayingPlayerPathProtobufOrBuilder) c10.f();
            }
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
            return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public PlaybackQueueRequestProtobuf getRequest() {
            C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c10 = this.requestBuilder_;
            if (c10 != null) {
                return (PlaybackQueueRequestProtobuf) c10.e();
            }
            PlaybackQueueRequestProtobuf playbackQueueRequestProtobuf = this.request_;
            return playbackQueueRequestProtobuf == null ? PlaybackQueueRequestProtobuf.getDefaultInstance() : playbackQueueRequestProtobuf;
        }

        public PlaybackQueueRequestProtobuf.Builder getRequestBuilder() {
            this.bitField0_ |= 256;
            onChanged();
            return (PlaybackQueueRequestProtobuf.Builder) getRequestFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public PlaybackQueueRequestProtobufOrBuilder getRequestOrBuilder() {
            C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c10 = this.requestBuilder_;
            if (c10 != null) {
                return (PlaybackQueueRequestProtobufOrBuilder) c10.f();
            }
            PlaybackQueueRequestProtobuf playbackQueueRequestProtobuf = this.request_;
            return playbackQueueRequestProtobuf == null ? PlaybackQueueRequestProtobuf.getDefaultInstance() : playbackQueueRequestProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public SupportedCommandsProtobuf getSupportedCommands() {
            C0<SupportedCommandsProtobuf, SupportedCommandsProtobuf.Builder, SupportedCommandsProtobufOrBuilder> c10 = this.supportedCommandsBuilder_;
            if (c10 != null) {
                return (SupportedCommandsProtobuf) c10.e();
            }
            SupportedCommandsProtobuf supportedCommandsProtobuf = this.supportedCommands_;
            return supportedCommandsProtobuf == null ? SupportedCommandsProtobuf.getDefaultInstance() : supportedCommandsProtobuf;
        }

        public SupportedCommandsProtobuf.Builder getSupportedCommandsBuilder() {
            this.bitField0_ |= 2;
            onChanged();
            return (SupportedCommandsProtobuf.Builder) getSupportedCommandsFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public SupportedCommandsProtobufOrBuilder getSupportedCommandsOrBuilder() {
            C0<SupportedCommandsProtobuf, SupportedCommandsProtobuf.Builder, SupportedCommandsProtobufOrBuilder> c10 = this.supportedCommandsBuilder_;
            if (c10 != null) {
                return (SupportedCommandsProtobufOrBuilder) c10.f();
            }
            SupportedCommandsProtobuf supportedCommandsProtobuf = this.supportedCommands_;
            return supportedCommandsProtobuf == null ? SupportedCommandsProtobuf.getDefaultInstance() : supportedCommandsProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public boolean hasDisplayID() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public boolean hasDisplayName() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public boolean hasNowPlayingInfo() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public boolean hasPlaybackQueue() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public boolean hasPlaybackQueueCapabilities() {
            return (this.bitField0_ & 64) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public boolean hasPlaybackState() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public boolean hasPlaybackStateTimestamp() {
            return (this.bitField0_ & 512) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public boolean hasPlayerPath() {
            return (this.bitField0_ & 128) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public boolean hasRequest() {
            return (this.bitField0_ & 256) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public boolean hasSupportedCommands() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRSetStateMessageProto.internal_static_SetStateMessageProtobuf_fieldAccessorTable;
            fVar.c(SetStateMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return !hasSupportedCommands() || getSupportedCommands().isInitialized();
        }

        public Builder mergeNowPlayingInfo(NowPlayingInfoProtobuf nowPlayingInfoProtobuf) {
            NowPlayingInfoProtobuf nowPlayingInfoProtobuf2;
            C0<NowPlayingInfoProtobuf, NowPlayingInfoProtobuf.Builder, NowPlayingInfoProtobufOrBuilder> c10 = this.nowPlayingInfoBuilder_;
            if (c10 != null) {
                c10.g(nowPlayingInfoProtobuf);
            } else if ((this.bitField0_ & 1) == 0 || (nowPlayingInfoProtobuf2 = this.nowPlayingInfo_) == null || nowPlayingInfoProtobuf2 == NowPlayingInfoProtobuf.getDefaultInstance()) {
                this.nowPlayingInfo_ = nowPlayingInfoProtobuf;
            } else {
                getNowPlayingInfoBuilder().mergeFrom(nowPlayingInfoProtobuf);
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder mergePlaybackQueue(PlaybackQueueProtobuf playbackQueueProtobuf) {
            PlaybackQueueProtobuf playbackQueueProtobuf2;
            C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c10 = this.playbackQueueBuilder_;
            if (c10 != null) {
                c10.g(playbackQueueProtobuf);
            } else if ((this.bitField0_ & 4) == 0 || (playbackQueueProtobuf2 = this.playbackQueue_) == null || playbackQueueProtobuf2 == PlaybackQueueProtobuf.getDefaultInstance()) {
                this.playbackQueue_ = playbackQueueProtobuf;
            } else {
                getPlaybackQueueBuilder().mergeFrom(playbackQueueProtobuf);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder mergePlaybackQueueCapabilities(PlaybackQueueCapabilitiesProtobuf playbackQueueCapabilitiesProtobuf) {
            PlaybackQueueCapabilitiesProtobuf playbackQueueCapabilitiesProtobuf2;
            C0<PlaybackQueueCapabilitiesProtobuf, PlaybackQueueCapabilitiesProtobuf.Builder, PlaybackQueueCapabilitiesProtobufOrBuilder> c10 = this.playbackQueueCapabilitiesBuilder_;
            if (c10 != null) {
                c10.g(playbackQueueCapabilitiesProtobuf);
            } else if ((this.bitField0_ & 64) == 0 || (playbackQueueCapabilitiesProtobuf2 = this.playbackQueueCapabilities_) == null || playbackQueueCapabilitiesProtobuf2 == PlaybackQueueCapabilitiesProtobuf.getDefaultInstance()) {
                this.playbackQueueCapabilities_ = playbackQueueCapabilitiesProtobuf;
            } else {
                getPlaybackQueueCapabilitiesBuilder().mergeFrom(playbackQueueCapabilitiesProtobuf);
            }
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder mergePlayerPath(NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf2;
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                c10.g(nowPlayingPlayerPathProtobuf);
            } else if ((this.bitField0_ & 128) == 0 || (nowPlayingPlayerPathProtobuf2 = this.playerPath_) == null || nowPlayingPlayerPathProtobuf2 == NowPlayingPlayerPathProtobuf.getDefaultInstance()) {
                this.playerPath_ = nowPlayingPlayerPathProtobuf;
            } else {
                getPlayerPathBuilder().mergeFrom(nowPlayingPlayerPathProtobuf);
            }
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder mergeRequest(PlaybackQueueRequestProtobuf playbackQueueRequestProtobuf) {
            PlaybackQueueRequestProtobuf playbackQueueRequestProtobuf2;
            C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c10 = this.requestBuilder_;
            if (c10 != null) {
                c10.g(playbackQueueRequestProtobuf);
            } else if ((this.bitField0_ & 256) == 0 || (playbackQueueRequestProtobuf2 = this.request_) == null || playbackQueueRequestProtobuf2 == PlaybackQueueRequestProtobuf.getDefaultInstance()) {
                this.request_ = playbackQueueRequestProtobuf;
            } else {
                getRequestBuilder().mergeFrom(playbackQueueRequestProtobuf);
            }
            this.bitField0_ |= 256;
            onChanged();
            return this;
        }

        public Builder mergeSupportedCommands(SupportedCommandsProtobuf supportedCommandsProtobuf) {
            SupportedCommandsProtobuf supportedCommandsProtobuf2;
            C0<SupportedCommandsProtobuf, SupportedCommandsProtobuf.Builder, SupportedCommandsProtobufOrBuilder> c10 = this.supportedCommandsBuilder_;
            if (c10 != null) {
                c10.g(supportedCommandsProtobuf);
            } else if ((this.bitField0_ & 2) == 0 || (supportedCommandsProtobuf2 = this.supportedCommands_) == null || supportedCommandsProtobuf2 == SupportedCommandsProtobuf.getDefaultInstance()) {
                this.supportedCommands_ = supportedCommandsProtobuf;
            } else {
                getSupportedCommandsBuilder().mergeFrom(supportedCommandsProtobuf);
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setDisplayID(String str) {
            str.getClass();
            this.displayID_ = str;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setDisplayIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.displayID_ = abstractC4890h;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setDisplayName(String str) {
            str.getClass();
            this.displayName_ = str;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setDisplayNameBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.displayName_ = abstractC4890h;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setNowPlayingInfo(NowPlayingInfoProtobuf nowPlayingInfoProtobuf) {
            C0<NowPlayingInfoProtobuf, NowPlayingInfoProtobuf.Builder, NowPlayingInfoProtobufOrBuilder> c10 = this.nowPlayingInfoBuilder_;
            if (c10 == null) {
                nowPlayingInfoProtobuf.getClass();
                this.nowPlayingInfo_ = nowPlayingInfoProtobuf;
            } else {
                c10.i(nowPlayingInfoProtobuf);
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setPlaybackQueue(PlaybackQueueProtobuf playbackQueueProtobuf) {
            C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c10 = this.playbackQueueBuilder_;
            if (c10 == null) {
                playbackQueueProtobuf.getClass();
                this.playbackQueue_ = playbackQueueProtobuf;
            } else {
                c10.i(playbackQueueProtobuf);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setPlaybackQueueCapabilities(PlaybackQueueCapabilitiesProtobuf playbackQueueCapabilitiesProtobuf) {
            C0<PlaybackQueueCapabilitiesProtobuf, PlaybackQueueCapabilitiesProtobuf.Builder, PlaybackQueueCapabilitiesProtobufOrBuilder> c10 = this.playbackQueueCapabilitiesBuilder_;
            if (c10 == null) {
                playbackQueueCapabilitiesProtobuf.getClass();
                this.playbackQueueCapabilities_ = playbackQueueCapabilitiesProtobuf;
            } else {
                c10.i(playbackQueueCapabilitiesProtobuf);
            }
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setPlaybackState(PlaybackStateProtobuf playbackStateProtobuf) {
            playbackStateProtobuf.getClass();
            this.bitField0_ |= 32;
            this.playbackState_ = playbackStateProtobuf.getNumber();
            onChanged();
            return this;
        }

        public Builder setPlaybackStateTimestamp(double d10) {
            this.playbackStateTimestamp_ = d10;
            this.bitField0_ |= 512;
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
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder setRequest(PlaybackQueueRequestProtobuf playbackQueueRequestProtobuf) {
            C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c10 = this.requestBuilder_;
            if (c10 == null) {
                playbackQueueRequestProtobuf.getClass();
                this.request_ = playbackQueueRequestProtobuf;
            } else {
                c10.i(playbackQueueRequestProtobuf);
            }
            this.bitField0_ |= 256;
            onChanged();
            return this;
        }

        public Builder setSupportedCommands(SupportedCommandsProtobuf supportedCommandsProtobuf) {
            C0<SupportedCommandsProtobuf, SupportedCommandsProtobuf.Builder, SupportedCommandsProtobufOrBuilder> c10 = this.supportedCommandsBuilder_;
            if (c10 == null) {
                supportedCommandsProtobuf.getClass();
                this.supportedCommands_ = supportedCommandsProtobuf;
            } else {
                c10.i(supportedCommandsProtobuf);
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.displayID_ = "";
            this.displayName_ = "";
            this.playbackState_ = 0;
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public SetStateMessageProtobuf build() {
            SetStateMessageProtobuf setStateMessageProtobufBuildPartial = buildPartial();
            if (setStateMessageProtobufBuildPartial.isInitialized()) {
                return setStateMessageProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) setStateMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public SetStateMessageProtobuf buildPartial() {
            SetStateMessageProtobuf setStateMessageProtobuf = new SetStateMessageProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(setStateMessageProtobuf);
            }
            onBuilt();
            return setStateMessageProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public SetStateMessageProtobuf getDefaultInstanceForType() {
            return SetStateMessageProtobuf.getDefaultInstance();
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
            this.nowPlayingInfo_ = null;
            C0<NowPlayingInfoProtobuf, NowPlayingInfoProtobuf.Builder, NowPlayingInfoProtobufOrBuilder> c10 = this.nowPlayingInfoBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.nowPlayingInfoBuilder_ = null;
            }
            this.supportedCommands_ = null;
            C0<SupportedCommandsProtobuf, SupportedCommandsProtobuf.Builder, SupportedCommandsProtobufOrBuilder> c11 = this.supportedCommandsBuilder_;
            if (c11 != null) {
                c11.f55632a = null;
                this.supportedCommandsBuilder_ = null;
            }
            this.playbackQueue_ = null;
            C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c12 = this.playbackQueueBuilder_;
            if (c12 != null) {
                c12.f55632a = null;
                this.playbackQueueBuilder_ = null;
            }
            this.displayID_ = "";
            this.displayName_ = "";
            this.playbackState_ = 0;
            this.playbackQueueCapabilities_ = null;
            C0<PlaybackQueueCapabilitiesProtobuf, PlaybackQueueCapabilitiesProtobuf.Builder, PlaybackQueueCapabilitiesProtobufOrBuilder> c13 = this.playbackQueueCapabilitiesBuilder_;
            if (c13 != null) {
                c13.f55632a = null;
                this.playbackQueueCapabilitiesBuilder_ = null;
            }
            this.playerPath_ = null;
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c14 = this.playerPathBuilder_;
            if (c14 != null) {
                c14.f55632a = null;
                this.playerPathBuilder_ = null;
            }
            this.request_ = null;
            C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c15 = this.requestBuilder_;
            if (c15 != null) {
                c15.f55632a = null;
                this.requestBuilder_ = null;
            }
            this.playbackStateTimestamp_ = 0.0d;
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof SetStateMessageProtobuf) {
                return mergeFrom((SetStateMessageProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setNowPlayingInfo(NowPlayingInfoProtobuf.Builder builder) {
            C0<NowPlayingInfoProtobuf, NowPlayingInfoProtobuf.Builder, NowPlayingInfoProtobufOrBuilder> c10 = this.nowPlayingInfoBuilder_;
            if (c10 == null) {
                this.nowPlayingInfo_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setPlaybackQueue(PlaybackQueueProtobuf.Builder builder) {
            C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c10 = this.playbackQueueBuilder_;
            if (c10 == null) {
                this.playbackQueue_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setPlaybackQueueCapabilities(PlaybackQueueCapabilitiesProtobuf.Builder builder) {
            C0<PlaybackQueueCapabilitiesProtobuf, PlaybackQueueCapabilitiesProtobuf.Builder, PlaybackQueueCapabilitiesProtobufOrBuilder> c10 = this.playbackQueueCapabilitiesBuilder_;
            if (c10 == null) {
                this.playbackQueueCapabilities_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 64;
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
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder setRequest(PlaybackQueueRequestProtobuf.Builder builder) {
            C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c10 = this.requestBuilder_;
            if (c10 == null) {
                this.request_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 256;
            onChanged();
            return this;
        }

        public Builder setSupportedCommands(SupportedCommandsProtobuf.Builder builder) {
            C0<SupportedCommandsProtobuf, SupportedCommandsProtobuf.Builder, SupportedCommandsProtobufOrBuilder> c10 = this.supportedCommandsBuilder_;
            if (c10 == null) {
                this.supportedCommands_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.displayID_ = "";
            this.displayName_ = "";
            this.playbackState_ = 0;
            maybeForceBuilderInitialization();
        }

        public Builder mergeFrom(SetStateMessageProtobuf setStateMessageProtobuf) {
            if (setStateMessageProtobuf == SetStateMessageProtobuf.getDefaultInstance()) {
                return this;
            }
            if (setStateMessageProtobuf.hasNowPlayingInfo()) {
                mergeNowPlayingInfo(setStateMessageProtobuf.getNowPlayingInfo());
            }
            if (setStateMessageProtobuf.hasSupportedCommands()) {
                mergeSupportedCommands(setStateMessageProtobuf.getSupportedCommands());
            }
            if (setStateMessageProtobuf.hasPlaybackQueue()) {
                mergePlaybackQueue(setStateMessageProtobuf.getPlaybackQueue());
            }
            if (setStateMessageProtobuf.hasDisplayID()) {
                this.displayID_ = setStateMessageProtobuf.displayID_;
                this.bitField0_ |= 8;
                onChanged();
            }
            if (setStateMessageProtobuf.hasDisplayName()) {
                this.displayName_ = setStateMessageProtobuf.displayName_;
                this.bitField0_ |= 16;
                onChanged();
            }
            if (setStateMessageProtobuf.hasPlaybackState()) {
                setPlaybackState(setStateMessageProtobuf.getPlaybackState());
            }
            if (setStateMessageProtobuf.hasPlaybackQueueCapabilities()) {
                mergePlaybackQueueCapabilities(setStateMessageProtobuf.getPlaybackQueueCapabilities());
            }
            if (setStateMessageProtobuf.hasPlayerPath()) {
                mergePlayerPath(setStateMessageProtobuf.getPlayerPath());
            }
            if (setStateMessageProtobuf.hasRequest()) {
                mergeRequest(setStateMessageProtobuf.getRequest());
            }
            if (setStateMessageProtobuf.hasPlaybackStateTimestamp()) {
                setPlaybackStateTimestamp(setStateMessageProtobuf.getPlaybackStateTimestamp());
            }
            mo30mergeUnknownFields(setStateMessageProtobuf.getUnknownFields());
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
                            case 10:
                                abstractC4892i.w(getNowPlayingInfoFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 1;
                                continue;
                            case 18:
                                abstractC4892i.w(getSupportedCommandsFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 2;
                                continue;
                            case 26:
                                abstractC4892i.w(getPlaybackQueueFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 4;
                                continue;
                            case 34:
                                this.displayID_ = abstractC4892i.m();
                                this.bitField0_ |= 8;
                                continue;
                            case 42:
                                this.displayName_ = abstractC4892i.m();
                                this.bitField0_ |= 16;
                                continue;
                            case 48:
                                int iO = abstractC4892i.o();
                                if (PlaybackStateProtobuf.forNumber(iO) == null) {
                                    mergeUnknownVarintField(6, iO);
                                } else {
                                    this.playbackState_ = iO;
                                    this.bitField0_ |= 32;
                                    continue;
                                }
                                break;
                            case 66:
                                abstractC4892i.w(getPlaybackQueueCapabilitiesFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 64;
                                continue;
                            case 74:
                                abstractC4892i.w(getPlayerPathFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 128;
                                continue;
                            case 82:
                                abstractC4892i.w(getRequestFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 256;
                                continue;
                            case 89:
                                this.playbackStateTimestamp_ = abstractC4892i.n();
                                this.bitField0_ |= 512;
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

    public /* synthetic */ SetStateMessageProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static SetStateMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRSetStateMessageProto.internal_static_SetStateMessageProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static SetStateMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SetStateMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SetStateMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<SetStateMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SetStateMessageProtobuf)) {
            return super.equals(obj);
        }
        SetStateMessageProtobuf setStateMessageProtobuf = (SetStateMessageProtobuf) obj;
        if (hasNowPlayingInfo() != setStateMessageProtobuf.hasNowPlayingInfo()) {
            return false;
        }
        if ((hasNowPlayingInfo() && !getNowPlayingInfo().equals(setStateMessageProtobuf.getNowPlayingInfo())) || hasSupportedCommands() != setStateMessageProtobuf.hasSupportedCommands()) {
            return false;
        }
        if ((hasSupportedCommands() && !getSupportedCommands().equals(setStateMessageProtobuf.getSupportedCommands())) || hasPlaybackQueue() != setStateMessageProtobuf.hasPlaybackQueue()) {
            return false;
        }
        if ((hasPlaybackQueue() && !getPlaybackQueue().equals(setStateMessageProtobuf.getPlaybackQueue())) || hasDisplayID() != setStateMessageProtobuf.hasDisplayID()) {
            return false;
        }
        if ((hasDisplayID() && !getDisplayID().equals(setStateMessageProtobuf.getDisplayID())) || hasDisplayName() != setStateMessageProtobuf.hasDisplayName()) {
            return false;
        }
        if ((hasDisplayName() && !getDisplayName().equals(setStateMessageProtobuf.getDisplayName())) || hasPlaybackState() != setStateMessageProtobuf.hasPlaybackState()) {
            return false;
        }
        if ((hasPlaybackState() && this.playbackState_ != setStateMessageProtobuf.playbackState_) || hasPlaybackQueueCapabilities() != setStateMessageProtobuf.hasPlaybackQueueCapabilities()) {
            return false;
        }
        if ((hasPlaybackQueueCapabilities() && !getPlaybackQueueCapabilities().equals(setStateMessageProtobuf.getPlaybackQueueCapabilities())) || hasPlayerPath() != setStateMessageProtobuf.hasPlayerPath()) {
            return false;
        }
        if ((hasPlayerPath() && !getPlayerPath().equals(setStateMessageProtobuf.getPlayerPath())) || hasRequest() != setStateMessageProtobuf.hasRequest()) {
            return false;
        }
        if ((!hasRequest() || getRequest().equals(setStateMessageProtobuf.getRequest())) && hasPlaybackStateTimestamp() == setStateMessageProtobuf.hasPlaybackStateTimestamp()) {
            return (!hasPlaybackStateTimestamp() || Double.doubleToLongBits(getPlaybackStateTimestamp()) == Double.doubleToLongBits(setStateMessageProtobuf.getPlaybackStateTimestamp())) && getUnknownFields().equals(setStateMessageProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public String getDisplayID() {
        Object obj = this.displayID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.displayID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public AbstractC4890h getDisplayIDBytes() {
        Object obj = this.displayID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.displayID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public String getDisplayName() {
        Object obj = this.displayName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.displayName_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public AbstractC4890h getDisplayNameBytes() {
        Object obj = this.displayName_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.displayName_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public NowPlayingInfoProtobuf getNowPlayingInfo() {
        NowPlayingInfoProtobuf nowPlayingInfoProtobuf = this.nowPlayingInfo_;
        return nowPlayingInfoProtobuf == null ? NowPlayingInfoProtobuf.getDefaultInstance() : nowPlayingInfoProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public NowPlayingInfoProtobufOrBuilder getNowPlayingInfoOrBuilder() {
        NowPlayingInfoProtobuf nowPlayingInfoProtobuf = this.nowPlayingInfo_;
        return nowPlayingInfoProtobuf == null ? NowPlayingInfoProtobuf.getDefaultInstance() : nowPlayingInfoProtobuf;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<SetStateMessageProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public PlaybackQueueProtobuf getPlaybackQueue() {
        PlaybackQueueProtobuf playbackQueueProtobuf = this.playbackQueue_;
        return playbackQueueProtobuf == null ? PlaybackQueueProtobuf.getDefaultInstance() : playbackQueueProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public PlaybackQueueCapabilitiesProtobuf getPlaybackQueueCapabilities() {
        PlaybackQueueCapabilitiesProtobuf playbackQueueCapabilitiesProtobuf = this.playbackQueueCapabilities_;
        return playbackQueueCapabilitiesProtobuf == null ? PlaybackQueueCapabilitiesProtobuf.getDefaultInstance() : playbackQueueCapabilitiesProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public PlaybackQueueCapabilitiesProtobufOrBuilder getPlaybackQueueCapabilitiesOrBuilder() {
        PlaybackQueueCapabilitiesProtobuf playbackQueueCapabilitiesProtobuf = this.playbackQueueCapabilities_;
        return playbackQueueCapabilitiesProtobuf == null ? PlaybackQueueCapabilitiesProtobuf.getDefaultInstance() : playbackQueueCapabilitiesProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public PlaybackQueueProtobufOrBuilder getPlaybackQueueOrBuilder() {
        PlaybackQueueProtobuf playbackQueueProtobuf = this.playbackQueue_;
        return playbackQueueProtobuf == null ? PlaybackQueueProtobuf.getDefaultInstance() : playbackQueueProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public PlaybackStateProtobuf getPlaybackState() {
        PlaybackStateProtobuf playbackStateProtobufForNumber = PlaybackStateProtobuf.forNumber(this.playbackState_);
        return playbackStateProtobufForNumber == null ? PlaybackStateProtobuf.PlaybackStateProtobuf_Unknown : playbackStateProtobufForNumber;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public double getPlaybackStateTimestamp() {
        return this.playbackStateTimestamp_;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public NowPlayingPlayerPathProtobuf getPlayerPath() {
        NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
        return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder() {
        NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
        return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public PlaybackQueueRequestProtobuf getRequest() {
        PlaybackQueueRequestProtobuf playbackQueueRequestProtobuf = this.request_;
        return playbackQueueRequestProtobuf == null ? PlaybackQueueRequestProtobuf.getDefaultInstance() : playbackQueueRequestProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public PlaybackQueueRequestProtobufOrBuilder getRequestOrBuilder() {
        PlaybackQueueRequestProtobuf playbackQueueRequestProtobuf = this.request_;
        return playbackQueueRequestProtobuf == null ? PlaybackQueueRequestProtobuf.getDefaultInstance() : playbackQueueRequestProtobuf;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.bitField0_ & 1) != 0 ? AbstractC4896k.o(1, getNowPlayingInfo()) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iO += AbstractC4896k.o(2, getSupportedCommands());
        }
        if ((this.bitField0_ & 4) != 0) {
            iO += AbstractC4896k.o(3, getPlaybackQueue());
        }
        if ((this.bitField0_ & 8) != 0) {
            iO += I.computeStringSize(4, this.displayID_);
        }
        if ((this.bitField0_ & 16) != 0) {
            iO += I.computeStringSize(5, this.displayName_);
        }
        if ((this.bitField0_ & 32) != 0) {
            iO += AbstractC4896k.f(6, this.playbackState_);
        }
        if ((this.bitField0_ & 64) != 0) {
            iO += AbstractC4896k.o(8, getPlaybackQueueCapabilities());
        }
        if ((this.bitField0_ & 128) != 0) {
            iO += AbstractC4896k.o(9, getPlayerPath());
        }
        if ((this.bitField0_ & 256) != 0) {
            iO += AbstractC4896k.o(10, getRequest());
        }
        if ((this.bitField0_ & 512) != 0) {
            iO += AbstractC4896k.e(11);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iO;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public SupportedCommandsProtobuf getSupportedCommands() {
        SupportedCommandsProtobuf supportedCommandsProtobuf = this.supportedCommands_;
        return supportedCommandsProtobuf == null ? SupportedCommandsProtobuf.getDefaultInstance() : supportedCommandsProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public SupportedCommandsProtobufOrBuilder getSupportedCommandsOrBuilder() {
        SupportedCommandsProtobuf supportedCommandsProtobuf = this.supportedCommands_;
        return supportedCommandsProtobuf == null ? SupportedCommandsProtobuf.getDefaultInstance() : supportedCommandsProtobuf;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public boolean hasDisplayID() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public boolean hasDisplayName() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public boolean hasNowPlayingInfo() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public boolean hasPlaybackQueue() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public boolean hasPlaybackQueueCapabilities() {
        return (this.bitField0_ & 64) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public boolean hasPlaybackState() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public boolean hasPlaybackStateTimestamp() {
        return (this.bitField0_ & 512) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public boolean hasPlayerPath() {
        return (this.bitField0_ & 128) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public boolean hasRequest() {
        return (this.bitField0_ & 256) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public boolean hasSupportedCommands() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasNowPlayingInfo()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + getNowPlayingInfo().hashCode();
        }
        if (hasSupportedCommands()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getSupportedCommands().hashCode();
        }
        if (hasPlaybackQueue()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getPlaybackQueue().hashCode();
        }
        if (hasDisplayID()) {
            iHashCode = b.a(iHashCode, 37, 4, 53) + getDisplayID().hashCode();
        }
        if (hasDisplayName()) {
            iHashCode = b.a(iHashCode, 37, 5, 53) + getDisplayName().hashCode();
        }
        if (hasPlaybackState()) {
            iHashCode = b.a(iHashCode, 37, 6, 53) + this.playbackState_;
        }
        if (hasPlaybackQueueCapabilities()) {
            iHashCode = b.a(iHashCode, 37, 8, 53) + getPlaybackQueueCapabilities().hashCode();
        }
        if (hasPlayerPath()) {
            iHashCode = b.a(iHashCode, 37, 9, 53) + getPlayerPath().hashCode();
        }
        if (hasRequest()) {
            iHashCode = b.a(iHashCode, 37, 10, 53) + getRequest().hashCode();
        }
        if (hasPlaybackStateTimestamp()) {
            iHashCode = b.a(iHashCode, 37, 11, 53) + K.c(Double.doubleToLongBits(getPlaybackStateTimestamp()));
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRSetStateMessageProto.internal_static_SetStateMessageProtobuf_fieldAccessorTable;
        fVar.c(SetStateMessageProtobuf.class, Builder.class);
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
        if (!hasSupportedCommands() || getSupportedCommands().isInitialized()) {
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }
        this.memoizedIsInitialized = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.I
    public Object newInstance(I.g gVar) {
        return new SetStateMessageProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.J(1, getNowPlayingInfo());
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC4896k.J(2, getSupportedCommands());
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC4896k.J(3, getPlaybackQueue());
        }
        if ((this.bitField0_ & 8) != 0) {
            I.writeString(abstractC4896k, 4, this.displayID_);
        }
        if ((this.bitField0_ & 16) != 0) {
            I.writeString(abstractC4896k, 5, this.displayName_);
        }
        if ((this.bitField0_ & 32) != 0) {
            abstractC4896k.H(6, this.playbackState_);
        }
        if ((this.bitField0_ & 64) != 0) {
            abstractC4896k.J(8, getPlaybackQueueCapabilities());
        }
        if ((this.bitField0_ & 128) != 0) {
            abstractC4896k.J(9, getPlayerPath());
        }
        if ((this.bitField0_ & 256) != 0) {
            abstractC4896k.J(10, getRequest());
        }
        if ((this.bitField0_ & 512) != 0) {
            abstractC4896k.B(11, this.playbackStateTimestamp_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private SetStateMessageProtobuf(I.b<?> bVar) {
        super(bVar);
        this.displayID_ = "";
        this.displayName_ = "";
        this.playbackState_ = 0;
        this.playbackStateTimestamp_ = 0.0d;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(SetStateMessageProtobuf setStateMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(setStateMessageProtobuf);
    }

    public static SetStateMessageProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static SetStateMessageProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (SetStateMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static SetStateMessageProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public SetStateMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static SetStateMessageProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static SetStateMessageProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static SetStateMessageProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static SetStateMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (SetStateMessageProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    private SetStateMessageProtobuf() {
        this.displayID_ = "";
        this.displayName_ = "";
        this.playbackState_ = 0;
        this.playbackStateTimestamp_ = 0.0d;
        this.memoizedIsInitialized = (byte) -1;
        this.displayID_ = "";
        this.displayName_ = "";
        this.playbackState_ = 0;
    }

    public static SetStateMessageProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (SetStateMessageProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static SetStateMessageProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (SetStateMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static SetStateMessageProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (SetStateMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
