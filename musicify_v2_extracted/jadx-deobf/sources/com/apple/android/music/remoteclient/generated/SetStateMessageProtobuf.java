package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17979c;
import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.AbstractC17991i;
import com.google.protobuf.AbstractC17995k;
import com.google.protobuf.C17934C0;
import com.google.protobuf.C17949K;
import com.google.protobuf.C17950K0;
import com.google.protobuf.C17951L;
import com.google.protobuf.C17954M0;
import com.google.protobuf.C18007q;
import com.google.protobuf.C18021x;
import com.google.protobuf.InterfaceC17982d0;
import com.google.protobuf.InterfaceC18012s0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p155H4.C1894b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class SetStateMessageProtobuf extends AbstractC17945I implements SetStateMessageProtobufOrBuilder {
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
    public static final InterfaceC18012s0<SetStateMessageProtobuf> PARSER = new AbstractC17979c<SetStateMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public SetStateMessageProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = SetStateMessageProtobuf.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements SetStateMessageProtobufOrBuilder {
        private int bitField0_;
        private Object displayID_;
        private Object displayName_;
        private C17934C0<NowPlayingInfoProtobuf, NowPlayingInfoProtobuf.Builder, NowPlayingInfoProtobufOrBuilder> nowPlayingInfoBuilder_;
        private NowPlayingInfoProtobuf nowPlayingInfo_;
        private C17934C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> playbackQueueBuilder_;
        private C17934C0<PlaybackQueueCapabilitiesProtobuf, PlaybackQueueCapabilitiesProtobuf.Builder, PlaybackQueueCapabilitiesProtobufOrBuilder> playbackQueueCapabilitiesBuilder_;
        private PlaybackQueueCapabilitiesProtobuf playbackQueueCapabilities_;
        private PlaybackQueueProtobuf playbackQueue_;
        private double playbackStateTimestamp_;
        private int playbackState_;
        private C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> playerPathBuilder_;
        private NowPlayingPlayerPathProtobuf playerPath_;
        private C17934C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> requestBuilder_;
        private PlaybackQueueRequestProtobuf request_;
        private C17934C0<SupportedCommandsProtobuf, SupportedCommandsProtobuf.Builder, SupportedCommandsProtobufOrBuilder> supportedCommandsBuilder_;
        private SupportedCommandsProtobuf supportedCommands_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(SetStateMessageProtobuf setStateMessageProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                C17934C0<NowPlayingInfoProtobuf, NowPlayingInfoProtobuf.Builder, NowPlayingInfoProtobufOrBuilder> c17934c0 = this.nowPlayingInfoBuilder_;
                setStateMessageProtobuf.nowPlayingInfo_ = c17934c0 == null ? this.nowPlayingInfo_ : (NowPlayingInfoProtobuf) c17934c0.m23146b();
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                C17934C0<SupportedCommandsProtobuf, SupportedCommandsProtobuf.Builder, SupportedCommandsProtobufOrBuilder> c17934c1 = this.supportedCommandsBuilder_;
                setStateMessageProtobuf.supportedCommands_ = c17934c1 == null ? this.supportedCommands_ : (SupportedCommandsProtobuf) c17934c1.m23146b();
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                C17934C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c17934c2 = this.playbackQueueBuilder_;
                setStateMessageProtobuf.playbackQueue_ = c17934c2 == null ? this.playbackQueue_ : (PlaybackQueueProtobuf) c17934c2.m23146b();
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
                C17934C0<PlaybackQueueCapabilitiesProtobuf, PlaybackQueueCapabilitiesProtobuf.Builder, PlaybackQueueCapabilitiesProtobufOrBuilder> c17934c3 = this.playbackQueueCapabilitiesBuilder_;
                setStateMessageProtobuf.playbackQueueCapabilities_ = c17934c3 == null ? this.playbackQueueCapabilities_ : (PlaybackQueueCapabilitiesProtobuf) c17934c3.m23146b();
                i10 |= 64;
            }
            if ((i11 & 128) != 0) {
                C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c4 = this.playerPathBuilder_;
                setStateMessageProtobuf.playerPath_ = c17934c4 == null ? this.playerPath_ : (NowPlayingPlayerPathProtobuf) c17934c4.m23146b();
                i10 |= 128;
            }
            if ((i11 & 256) != 0) {
                C17934C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c17934c5 = this.requestBuilder_;
                setStateMessageProtobuf.request_ = c17934c5 == null ? this.request_ : (PlaybackQueueRequestProtobuf) c17934c5.m23146b();
                i10 |= 256;
            }
            if ((i11 & 512) != 0) {
                setStateMessageProtobuf.playbackStateTimestamp_ = this.playbackStateTimestamp_;
                i10 |= 512;
            }
            setStateMessageProtobuf.bitField0_ |= i10;
        }

        public static final C18007q.b getDescriptor() {
            return MRSetStateMessageProto.internal_static_SetStateMessageProtobuf_descriptor;
        }

        private C17934C0<NowPlayingInfoProtobuf, NowPlayingInfoProtobuf.Builder, NowPlayingInfoProtobufOrBuilder> getNowPlayingInfoFieldBuilder() {
            if (this.nowPlayingInfoBuilder_ == null) {
                this.nowPlayingInfoBuilder_ = new C17934C0<>(getNowPlayingInfo(), getParentForChildren(), isClean());
                this.nowPlayingInfo_ = null;
            }
            return this.nowPlayingInfoBuilder_;
        }

        private C17934C0<PlaybackQueueCapabilitiesProtobuf, PlaybackQueueCapabilitiesProtobuf.Builder, PlaybackQueueCapabilitiesProtobufOrBuilder> getPlaybackQueueCapabilitiesFieldBuilder() {
            if (this.playbackQueueCapabilitiesBuilder_ == null) {
                this.playbackQueueCapabilitiesBuilder_ = new C17934C0<>(getPlaybackQueueCapabilities(), getParentForChildren(), isClean());
                this.playbackQueueCapabilities_ = null;
            }
            return this.playbackQueueCapabilitiesBuilder_;
        }

        private C17934C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> getPlaybackQueueFieldBuilder() {
            if (this.playbackQueueBuilder_ == null) {
                this.playbackQueueBuilder_ = new C17934C0<>(getPlaybackQueue(), getParentForChildren(), isClean());
                this.playbackQueue_ = null;
            }
            return this.playbackQueueBuilder_;
        }

        private C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> getPlayerPathFieldBuilder() {
            if (this.playerPathBuilder_ == null) {
                this.playerPathBuilder_ = new C17934C0<>(getPlayerPath(), getParentForChildren(), isClean());
                this.playerPath_ = null;
            }
            return this.playerPathBuilder_;
        }

        private C17934C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> getRequestFieldBuilder() {
            if (this.requestBuilder_ == null) {
                this.requestBuilder_ = new C17934C0<>(getRequest(), getParentForChildren(), isClean());
                this.request_ = null;
            }
            return this.requestBuilder_;
        }

        private C17934C0<SupportedCommandsProtobuf, SupportedCommandsProtobuf.Builder, SupportedCommandsProtobufOrBuilder> getSupportedCommandsFieldBuilder() {
            if (this.supportedCommandsBuilder_ == null) {
                this.supportedCommandsBuilder_ = new C17934C0<>(getSupportedCommands(), getParentForChildren(), isClean());
                this.supportedCommands_ = null;
            }
            return this.supportedCommandsBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (AbstractC17945I.alwaysUseFieldBuilders) {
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
            C17934C0<NowPlayingInfoProtobuf, NowPlayingInfoProtobuf.Builder, NowPlayingInfoProtobufOrBuilder> c17934c0 = this.nowPlayingInfoBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.nowPlayingInfoBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearPlaybackQueue() {
            this.bitField0_ &= -5;
            this.playbackQueue_ = null;
            C17934C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c17934c0 = this.playbackQueueBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.playbackQueueBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearPlaybackQueueCapabilities() {
            this.bitField0_ &= -65;
            this.playbackQueueCapabilities_ = null;
            C17934C0<PlaybackQueueCapabilitiesProtobuf, PlaybackQueueCapabilitiesProtobuf.Builder, PlaybackQueueCapabilitiesProtobufOrBuilder> c17934c0 = this.playbackQueueCapabilitiesBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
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
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.playerPathBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearRequest() {
            this.bitField0_ &= -257;
            this.request_ = null;
            C17934C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c17934c0 = this.requestBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.requestBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearSupportedCommands() {
            this.bitField0_ &= -3;
            this.supportedCommands_ = null;
            C17934C0<SupportedCommandsProtobuf, SupportedCommandsProtobuf.Builder, SupportedCommandsProtobufOrBuilder> c17934c0 = this.supportedCommandsBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.supportedCommandsBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRSetStateMessageProto.internal_static_SetStateMessageProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public String getDisplayID() {
            Object obj = this.displayID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.displayID_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public AbstractC17989h getDisplayIDBytes() {
            Object obj = this.displayID_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.displayID_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public String getDisplayName() {
            Object obj = this.displayName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.displayName_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public AbstractC17989h getDisplayNameBytes() {
            Object obj = this.displayName_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.displayName_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public NowPlayingInfoProtobuf getNowPlayingInfo() {
            C17934C0<NowPlayingInfoProtobuf, NowPlayingInfoProtobuf.Builder, NowPlayingInfoProtobufOrBuilder> c17934c0 = this.nowPlayingInfoBuilder_;
            if (c17934c0 != null) {
                return (NowPlayingInfoProtobuf) c17934c0.m23149e();
            }
            NowPlayingInfoProtobuf nowPlayingInfoProtobuf = this.nowPlayingInfo_;
            return nowPlayingInfoProtobuf == null ? NowPlayingInfoProtobuf.getDefaultInstance() : nowPlayingInfoProtobuf;
        }

        public NowPlayingInfoProtobuf.Builder getNowPlayingInfoBuilder() {
            this.bitField0_ |= 1;
            onChanged();
            return (NowPlayingInfoProtobuf.Builder) getNowPlayingInfoFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public NowPlayingInfoProtobufOrBuilder getNowPlayingInfoOrBuilder() {
            C17934C0<NowPlayingInfoProtobuf, NowPlayingInfoProtobuf.Builder, NowPlayingInfoProtobufOrBuilder> c17934c0 = this.nowPlayingInfoBuilder_;
            if (c17934c0 != null) {
                return (NowPlayingInfoProtobufOrBuilder) c17934c0.m23150f();
            }
            NowPlayingInfoProtobuf nowPlayingInfoProtobuf = this.nowPlayingInfo_;
            return nowPlayingInfoProtobuf == null ? NowPlayingInfoProtobuf.getDefaultInstance() : nowPlayingInfoProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public PlaybackQueueProtobuf getPlaybackQueue() {
            C17934C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c17934c0 = this.playbackQueueBuilder_;
            if (c17934c0 != null) {
                return (PlaybackQueueProtobuf) c17934c0.m23149e();
            }
            PlaybackQueueProtobuf playbackQueueProtobuf = this.playbackQueue_;
            return playbackQueueProtobuf == null ? PlaybackQueueProtobuf.getDefaultInstance() : playbackQueueProtobuf;
        }

        public PlaybackQueueProtobuf.Builder getPlaybackQueueBuilder() {
            this.bitField0_ |= 4;
            onChanged();
            return (PlaybackQueueProtobuf.Builder) getPlaybackQueueFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public PlaybackQueueCapabilitiesProtobuf getPlaybackQueueCapabilities() {
            C17934C0<PlaybackQueueCapabilitiesProtobuf, PlaybackQueueCapabilitiesProtobuf.Builder, PlaybackQueueCapabilitiesProtobufOrBuilder> c17934c0 = this.playbackQueueCapabilitiesBuilder_;
            if (c17934c0 != null) {
                return (PlaybackQueueCapabilitiesProtobuf) c17934c0.m23149e();
            }
            PlaybackQueueCapabilitiesProtobuf playbackQueueCapabilitiesProtobuf = this.playbackQueueCapabilities_;
            return playbackQueueCapabilitiesProtobuf == null ? PlaybackQueueCapabilitiesProtobuf.getDefaultInstance() : playbackQueueCapabilitiesProtobuf;
        }

        public PlaybackQueueCapabilitiesProtobuf.Builder getPlaybackQueueCapabilitiesBuilder() {
            this.bitField0_ |= 64;
            onChanged();
            return (PlaybackQueueCapabilitiesProtobuf.Builder) getPlaybackQueueCapabilitiesFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public PlaybackQueueCapabilitiesProtobufOrBuilder getPlaybackQueueCapabilitiesOrBuilder() {
            C17934C0<PlaybackQueueCapabilitiesProtobuf, PlaybackQueueCapabilitiesProtobuf.Builder, PlaybackQueueCapabilitiesProtobufOrBuilder> c17934c0 = this.playbackQueueCapabilitiesBuilder_;
            if (c17934c0 != null) {
                return (PlaybackQueueCapabilitiesProtobufOrBuilder) c17934c0.m23150f();
            }
            PlaybackQueueCapabilitiesProtobuf playbackQueueCapabilitiesProtobuf = this.playbackQueueCapabilities_;
            return playbackQueueCapabilitiesProtobuf == null ? PlaybackQueueCapabilitiesProtobuf.getDefaultInstance() : playbackQueueCapabilitiesProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public PlaybackQueueProtobufOrBuilder getPlaybackQueueOrBuilder() {
            C17934C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c17934c0 = this.playbackQueueBuilder_;
            if (c17934c0 != null) {
                return (PlaybackQueueProtobufOrBuilder) c17934c0.m23150f();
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
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                return (NowPlayingPlayerPathProtobuf) c17934c0.m23149e();
            }
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
            return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
        }

        public NowPlayingPlayerPathProtobuf.Builder getPlayerPathBuilder() {
            this.bitField0_ |= 128;
            onChanged();
            return (NowPlayingPlayerPathProtobuf.Builder) getPlayerPathFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder() {
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                return (NowPlayingPlayerPathProtobufOrBuilder) c17934c0.m23150f();
            }
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
            return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public PlaybackQueueRequestProtobuf getRequest() {
            C17934C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c17934c0 = this.requestBuilder_;
            if (c17934c0 != null) {
                return (PlaybackQueueRequestProtobuf) c17934c0.m23149e();
            }
            PlaybackQueueRequestProtobuf playbackQueueRequestProtobuf = this.request_;
            return playbackQueueRequestProtobuf == null ? PlaybackQueueRequestProtobuf.getDefaultInstance() : playbackQueueRequestProtobuf;
        }

        public PlaybackQueueRequestProtobuf.Builder getRequestBuilder() {
            this.bitField0_ |= 256;
            onChanged();
            return (PlaybackQueueRequestProtobuf.Builder) getRequestFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public PlaybackQueueRequestProtobufOrBuilder getRequestOrBuilder() {
            C17934C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c17934c0 = this.requestBuilder_;
            if (c17934c0 != null) {
                return (PlaybackQueueRequestProtobufOrBuilder) c17934c0.m23150f();
            }
            PlaybackQueueRequestProtobuf playbackQueueRequestProtobuf = this.request_;
            return playbackQueueRequestProtobuf == null ? PlaybackQueueRequestProtobuf.getDefaultInstance() : playbackQueueRequestProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public SupportedCommandsProtobuf getSupportedCommands() {
            C17934C0<SupportedCommandsProtobuf, SupportedCommandsProtobuf.Builder, SupportedCommandsProtobufOrBuilder> c17934c0 = this.supportedCommandsBuilder_;
            if (c17934c0 != null) {
                return (SupportedCommandsProtobuf) c17934c0.m23149e();
            }
            SupportedCommandsProtobuf supportedCommandsProtobuf = this.supportedCommands_;
            return supportedCommandsProtobuf == null ? SupportedCommandsProtobuf.getDefaultInstance() : supportedCommandsProtobuf;
        }

        public SupportedCommandsProtobuf.Builder getSupportedCommandsBuilder() {
            this.bitField0_ |= 2;
            onChanged();
            return (SupportedCommandsProtobuf.Builder) getSupportedCommandsFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public SupportedCommandsProtobufOrBuilder getSupportedCommandsOrBuilder() {
            C17934C0<SupportedCommandsProtobuf, SupportedCommandsProtobuf.Builder, SupportedCommandsProtobufOrBuilder> c17934c0 = this.supportedCommandsBuilder_;
            if (c17934c0 != null) {
                return (SupportedCommandsProtobufOrBuilder) c17934c0.m23150f();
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

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRSetStateMessageProto.internal_static_SetStateMessageProtobuf_fieldAccessorTable;
            fVar.m23256c(SetStateMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return !hasSupportedCommands() || getSupportedCommands().isInitialized();
        }

        public Builder mergeNowPlayingInfo(NowPlayingInfoProtobuf nowPlayingInfoProtobuf) {
            NowPlayingInfoProtobuf nowPlayingInfoProtobuf2;
            C17934C0<NowPlayingInfoProtobuf, NowPlayingInfoProtobuf.Builder, NowPlayingInfoProtobufOrBuilder> c17934c0 = this.nowPlayingInfoBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(nowPlayingInfoProtobuf);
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
            C17934C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c17934c0 = this.playbackQueueBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(playbackQueueProtobuf);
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
            C17934C0<PlaybackQueueCapabilitiesProtobuf, PlaybackQueueCapabilitiesProtobuf.Builder, PlaybackQueueCapabilitiesProtobufOrBuilder> c17934c0 = this.playbackQueueCapabilitiesBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(playbackQueueCapabilitiesProtobuf);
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
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(nowPlayingPlayerPathProtobuf);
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
            C17934C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c17934c0 = this.requestBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(playbackQueueRequestProtobuf);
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
            C17934C0<SupportedCommandsProtobuf, SupportedCommandsProtobuf.Builder, SupportedCommandsProtobufOrBuilder> c17934c0 = this.supportedCommandsBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(supportedCommandsProtobuf);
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

        public Builder setDisplayIDBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.displayID_ = abstractC17989h;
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

        public Builder setDisplayNameBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.displayName_ = abstractC17989h;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setNowPlayingInfo(NowPlayingInfoProtobuf nowPlayingInfoProtobuf) {
            C17934C0<NowPlayingInfoProtobuf, NowPlayingInfoProtobuf.Builder, NowPlayingInfoProtobufOrBuilder> c17934c0 = this.nowPlayingInfoBuilder_;
            if (c17934c0 == null) {
                nowPlayingInfoProtobuf.getClass();
                this.nowPlayingInfo_ = nowPlayingInfoProtobuf;
            } else {
                c17934c0.m23153i(nowPlayingInfoProtobuf);
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setPlaybackQueue(PlaybackQueueProtobuf playbackQueueProtobuf) {
            C17934C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c17934c0 = this.playbackQueueBuilder_;
            if (c17934c0 == null) {
                playbackQueueProtobuf.getClass();
                this.playbackQueue_ = playbackQueueProtobuf;
            } else {
                c17934c0.m23153i(playbackQueueProtobuf);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setPlaybackQueueCapabilities(PlaybackQueueCapabilitiesProtobuf playbackQueueCapabilitiesProtobuf) {
            C17934C0<PlaybackQueueCapabilitiesProtobuf, PlaybackQueueCapabilitiesProtobuf.Builder, PlaybackQueueCapabilitiesProtobufOrBuilder> c17934c0 = this.playbackQueueCapabilitiesBuilder_;
            if (c17934c0 == null) {
                playbackQueueCapabilitiesProtobuf.getClass();
                this.playbackQueueCapabilities_ = playbackQueueCapabilitiesProtobuf;
            } else {
                c17934c0.m23153i(playbackQueueCapabilitiesProtobuf);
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
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 == null) {
                nowPlayingPlayerPathProtobuf.getClass();
                this.playerPath_ = nowPlayingPlayerPathProtobuf;
            } else {
                c17934c0.m23153i(nowPlayingPlayerPathProtobuf);
            }
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder setRequest(PlaybackQueueRequestProtobuf playbackQueueRequestProtobuf) {
            C17934C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c17934c0 = this.requestBuilder_;
            if (c17934c0 == null) {
                playbackQueueRequestProtobuf.getClass();
                this.request_ = playbackQueueRequestProtobuf;
            } else {
                c17934c0.m23153i(playbackQueueRequestProtobuf);
            }
            this.bitField0_ |= 256;
            onChanged();
            return this;
        }

        public Builder setSupportedCommands(SupportedCommandsProtobuf supportedCommandsProtobuf) {
            C17934C0<SupportedCommandsProtobuf, SupportedCommandsProtobuf.Builder, SupportedCommandsProtobufOrBuilder> c17934c0 = this.supportedCommandsBuilder_;
            if (c17934c0 == null) {
                supportedCommandsProtobuf.getClass();
                this.supportedCommands_ = supportedCommandsProtobuf;
            } else {
                c17934c0.m23153i(supportedCommandsProtobuf);
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.displayID_ = "";
            this.displayName_ = "";
            this.playbackState_ = 0;
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public SetStateMessageProtobuf build() {
            SetStateMessageProtobuf setStateMessageProtobufBuildPartial = buildPartial();
            if (setStateMessageProtobufBuildPartial.isInitialized()) {
                return setStateMessageProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) setStateMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public SetStateMessageProtobuf buildPartial() {
            SetStateMessageProtobuf setStateMessageProtobuf = new SetStateMessageProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(setStateMessageProtobuf);
            }
            onBuilt();
            return setStateMessageProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public SetStateMessageProtobuf getDefaultInstanceForType() {
            return SetStateMessageProtobuf.getDefaultInstance();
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
            this.nowPlayingInfo_ = null;
            C17934C0<NowPlayingInfoProtobuf, NowPlayingInfoProtobuf.Builder, NowPlayingInfoProtobufOrBuilder> c17934c0 = this.nowPlayingInfoBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.nowPlayingInfoBuilder_ = null;
            }
            this.supportedCommands_ = null;
            C17934C0<SupportedCommandsProtobuf, SupportedCommandsProtobuf.Builder, SupportedCommandsProtobufOrBuilder> c17934c1 = this.supportedCommandsBuilder_;
            if (c17934c1 != null) {
                c17934c1.f57109a = null;
                this.supportedCommandsBuilder_ = null;
            }
            this.playbackQueue_ = null;
            C17934C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c17934c2 = this.playbackQueueBuilder_;
            if (c17934c2 != null) {
                c17934c2.f57109a = null;
                this.playbackQueueBuilder_ = null;
            }
            this.displayID_ = "";
            this.displayName_ = "";
            this.playbackState_ = 0;
            this.playbackQueueCapabilities_ = null;
            C17934C0<PlaybackQueueCapabilitiesProtobuf, PlaybackQueueCapabilitiesProtobuf.Builder, PlaybackQueueCapabilitiesProtobufOrBuilder> c17934c3 = this.playbackQueueCapabilitiesBuilder_;
            if (c17934c3 != null) {
                c17934c3.f57109a = null;
                this.playbackQueueCapabilitiesBuilder_ = null;
            }
            this.playerPath_ = null;
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c4 = this.playerPathBuilder_;
            if (c17934c4 != null) {
                c17934c4.f57109a = null;
                this.playerPathBuilder_ = null;
            }
            this.request_ = null;
            C17934C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c17934c5 = this.requestBuilder_;
            if (c17934c5 != null) {
                c17934c5.f57109a = null;
                this.requestBuilder_ = null;
            }
            this.playbackStateTimestamp_ = 0.0d;
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof SetStateMessageProtobuf) {
                return mergeFrom((SetStateMessageProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setNowPlayingInfo(NowPlayingInfoProtobuf.Builder builder) {
            C17934C0<NowPlayingInfoProtobuf, NowPlayingInfoProtobuf.Builder, NowPlayingInfoProtobufOrBuilder> c17934c0 = this.nowPlayingInfoBuilder_;
            if (c17934c0 == null) {
                this.nowPlayingInfo_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setPlaybackQueue(PlaybackQueueProtobuf.Builder builder) {
            C17934C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c17934c0 = this.playbackQueueBuilder_;
            if (c17934c0 == null) {
                this.playbackQueue_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setPlaybackQueueCapabilities(PlaybackQueueCapabilitiesProtobuf.Builder builder) {
            C17934C0<PlaybackQueueCapabilitiesProtobuf, PlaybackQueueCapabilitiesProtobuf.Builder, PlaybackQueueCapabilitiesProtobufOrBuilder> c17934c0 = this.playbackQueueCapabilitiesBuilder_;
            if (c17934c0 == null) {
                this.playbackQueueCapabilities_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 64;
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
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder setRequest(PlaybackQueueRequestProtobuf.Builder builder) {
            C17934C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c17934c0 = this.requestBuilder_;
            if (c17934c0 == null) {
                this.request_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 256;
            onChanged();
            return this;
        }

        public Builder setSupportedCommands(SupportedCommandsProtobuf.Builder builder) {
            C17934C0<SupportedCommandsProtobuf, SupportedCommandsProtobuf.Builder, SupportedCommandsProtobufOrBuilder> c17934c0 = this.supportedCommandsBuilder_;
            if (c17934c0 == null) {
                this.supportedCommands_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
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
            mo32335mergeUnknownFields(setStateMessageProtobuf.getUnknownFields());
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
                            case 10:
                                abstractC17991i.mo23483w(getNowPlayingInfoFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 1;
                                continue;
                            case 18:
                                abstractC17991i.mo23483w(getSupportedCommandsFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 2;
                                continue;
                            case 26:
                                abstractC17991i.mo23483w(getPlaybackQueueFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 4;
                                continue;
                            case 34:
                                this.displayID_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 8;
                                continue;
                            case 42:
                                this.displayName_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 16;
                                continue;
                            case 48:
                                int iMo23475o = abstractC17991i.mo23475o();
                                if (PlaybackStateProtobuf.forNumber(iMo23475o) == null) {
                                    mergeUnknownVarintField(6, iMo23475o);
                                } else {
                                    this.playbackState_ = iMo23475o;
                                    this.bitField0_ |= 32;
                                    continue;
                                }
                                break;
                            case 66:
                                abstractC17991i.mo23483w(getPlaybackQueueCapabilitiesFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 64;
                                continue;
                            case 74:
                                abstractC17991i.mo23483w(getPlayerPathFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 128;
                                continue;
                            case 82:
                                abstractC17991i.mo23483w(getRequestFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 256;
                                continue;
                            case 89:
                                this.playbackStateTimestamp_ = abstractC17991i.mo23474n();
                                this.bitField0_ |= 512;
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

    public /* synthetic */ SetStateMessageProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static SetStateMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRSetStateMessageProto.internal_static_SetStateMessageProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static SetStateMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SetStateMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SetStateMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<SetStateMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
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
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.displayID_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public AbstractC17989h getDisplayIDBytes() {
        Object obj = this.displayID_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.displayID_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public String getDisplayName() {
        Object obj = this.displayName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.displayName_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public AbstractC17989h getDisplayNameBytes() {
        Object obj = this.displayName_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.displayName_ = hVarM23436g;
        return hVarM23436g;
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

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<SetStateMessageProtobuf> getParserForType() {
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

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23572o = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23572o(1, getNowPlayingInfo()) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM23572o += AbstractC17995k.m23572o(2, getSupportedCommands());
        }
        if ((this.bitField0_ & 4) != 0) {
            iM23572o += AbstractC17995k.m23572o(3, getPlaybackQueue());
        }
        if ((this.bitField0_ & 8) != 0) {
            iM23572o += AbstractC17945I.computeStringSize(4, this.displayID_);
        }
        if ((this.bitField0_ & 16) != 0) {
            iM23572o += AbstractC17945I.computeStringSize(5, this.displayName_);
        }
        if ((this.bitField0_ & 32) != 0) {
            iM23572o += AbstractC17995k.m23563f(6, this.playbackState_);
        }
        if ((this.bitField0_ & 64) != 0) {
            iM23572o += AbstractC17995k.m23572o(8, getPlaybackQueueCapabilities());
        }
        if ((this.bitField0_ & 128) != 0) {
            iM23572o += AbstractC17995k.m23572o(9, getPlayerPath());
        }
        if ((this.bitField0_ & 256) != 0) {
            iM23572o += AbstractC17995k.m23572o(10, getRequest());
        }
        if ((this.bitField0_ & 512) != 0) {
            iM23572o += AbstractC17995k.m23562e(11);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iM23572o;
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

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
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

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasNowPlayingInfo()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getNowPlayingInfo().hashCode();
        }
        if (hasSupportedCommands()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getSupportedCommands().hashCode();
        }
        if (hasPlaybackQueue()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getPlaybackQueue().hashCode();
        }
        if (hasDisplayID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + getDisplayID().hashCode();
        }
        if (hasDisplayName()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 5, 53) + getDisplayName().hashCode();
        }
        if (hasPlaybackState()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 6, 53) + this.playbackState_;
        }
        if (hasPlaybackQueueCapabilities()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 8, 53) + getPlaybackQueueCapabilities().hashCode();
        }
        if (hasPlayerPath()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 9, 53) + getPlayerPath().hashCode();
        }
        if (hasRequest()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 10, 53) + getRequest().hashCode();
        }
        if (hasPlaybackStateTimestamp()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 11, 53) + C17949K.m23278c(Double.doubleToLongBits(getPlaybackStateTimestamp()));
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRSetStateMessageProto.internal_static_SetStateMessageProtobuf_fieldAccessorTable;
        fVar.m23256c(SetStateMessageProtobuf.class, Builder.class);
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
        if (!hasSupportedCommands() || getSupportedCommands().isInitialized()) {
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }
        this.memoizedIsInitialized = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Object newInstance(AbstractC17945I.g gVar) {
        return new SetStateMessageProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23588J(1, getNowPlayingInfo());
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC17995k.mo23588J(2, getSupportedCommands());
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC17995k.mo23588J(3, getPlaybackQueue());
        }
        if ((this.bitField0_ & 8) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 4, this.displayID_);
        }
        if ((this.bitField0_ & 16) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 5, this.displayName_);
        }
        if ((this.bitField0_ & 32) != 0) {
            abstractC17995k.mo23586H(6, this.playbackState_);
        }
        if ((this.bitField0_ & 64) != 0) {
            abstractC17995k.mo23588J(8, getPlaybackQueueCapabilities());
        }
        if ((this.bitField0_ & 128) != 0) {
            abstractC17995k.mo23588J(9, getPlayerPath());
        }
        if ((this.bitField0_ & 256) != 0) {
            abstractC17995k.mo23588J(10, getRequest());
        }
        if ((this.bitField0_ & 512) != 0) {
            abstractC17995k.m23580B(11, this.playbackStateTimestamp_);
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private SetStateMessageProtobuf(AbstractC17945I.b<?> bVar) {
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

    public static SetStateMessageProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static SetStateMessageProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (SetStateMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static SetStateMessageProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public SetStateMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static SetStateMessageProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static SetStateMessageProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static SetStateMessageProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static SetStateMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (SetStateMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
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

    public static SetStateMessageProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (SetStateMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static SetStateMessageProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (SetStateMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static SetStateMessageProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (SetStateMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
