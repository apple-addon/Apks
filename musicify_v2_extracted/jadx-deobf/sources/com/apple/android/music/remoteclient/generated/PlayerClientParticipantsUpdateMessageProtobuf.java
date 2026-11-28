package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17977b;
import com.google.protobuf.AbstractC17979c;
import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.AbstractC17991i;
import com.google.protobuf.AbstractC17995k;
import com.google.protobuf.C17934C0;
import com.google.protobuf.C17950K0;
import com.google.protobuf.C17951L;
import com.google.protobuf.C17954M0;
import com.google.protobuf.C18007q;
import com.google.protobuf.C18021x;
import com.google.protobuf.C18026z0;
import com.google.protobuf.InterfaceC17982d0;
import com.google.protobuf.InterfaceC18012s0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p155H4.C1894b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class PlayerClientParticipantsUpdateMessageProtobuf extends AbstractC17945I implements PlayerClientParticipantsUpdateMessageProtobufOrBuilder {
    private static final PlayerClientParticipantsUpdateMessageProtobuf DEFAULT_INSTANCE = new PlayerClientParticipantsUpdateMessageProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<PlayerClientParticipantsUpdateMessageProtobuf> PARSER = new AbstractC17979c<PlayerClientParticipantsUpdateMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public PlayerClientParticipantsUpdateMessageProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = PlayerClientParticipantsUpdateMessageProtobuf.newBuilder();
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
    public static final int PARTICIPANTS_FIELD_NUMBER = 2;
    public static final int PLAYERPATH_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private List<PlaybackQueueParticipantProtobuf> participants_;
    private NowPlayingPlayerPathProtobuf playerPath_;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends AbstractC17945I.b<Builder> implements PlayerClientParticipantsUpdateMessageProtobufOrBuilder {
        private int bitField0_;
        private C18026z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> participantsBuilder_;
        private List<PlaybackQueueParticipantProtobuf> participants_;
        private C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> playerPathBuilder_;
        private NowPlayingPlayerPathProtobuf playerPath_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessageProtobuf) {
            int i10 = 1;
            if ((this.bitField0_ & 1) != 0) {
                C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
                playerClientParticipantsUpdateMessageProtobuf.playerPath_ = c17934c0 == null ? this.playerPath_ : (NowPlayingPlayerPathProtobuf) c17934c0.m23146b();
            } else {
                i10 = 0;
            }
            playerClientParticipantsUpdateMessageProtobuf.bitField0_ |= i10;
        }

        private void buildPartialRepeatedFields(PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessageProtobuf) {
            C18026z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
            if (c18026z0 != null) {
                playerClientParticipantsUpdateMessageProtobuf.participants_ = c18026z0.m23998g();
                return;
            }
            if ((this.bitField0_ & 2) != 0) {
                this.participants_ = Collections.unmodifiableList(this.participants_);
                this.bitField0_ &= -3;
            }
            playerClientParticipantsUpdateMessageProtobuf.participants_ = this.participants_;
        }

        private void ensureParticipantsIsMutable() {
            if ((this.bitField0_ & 2) == 0) {
                this.participants_ = new ArrayList(this.participants_);
                this.bitField0_ |= 2;
            }
        }

        public static final C18007q.b getDescriptor() {
            return MRPlaybackQueueParticipantProto.f49643x4bd85000;
        }

        private C18026z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> getParticipantsFieldBuilder() {
            if (this.participantsBuilder_ == null) {
                this.participantsBuilder_ = new C18026z0<>(this.participants_, (this.bitField0_ & 2) != 0, getParentForChildren(), isClean());
                this.participants_ = null;
            }
            return this.participantsBuilder_;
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
                getPlayerPathFieldBuilder();
                getParticipantsFieldBuilder();
            }
        }

        public Builder addAllParticipants(Iterable<? extends PlaybackQueueParticipantProtobuf> iterable) {
            C18026z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23993b(iterable);
                return this;
            }
            ensureParticipantsIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.participants_);
            onChanged();
            return this;
        }

        public Builder addParticipants(PlaybackQueueParticipantProtobuf playbackQueueParticipantProtobuf) {
            C18026z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23997f(playbackQueueParticipantProtobuf);
                return this;
            }
            playbackQueueParticipantProtobuf.getClass();
            ensureParticipantsIsMutable();
            this.participants_.add(playbackQueueParticipantProtobuf);
            onChanged();
            return this;
        }

        public PlaybackQueueParticipantProtobuf.Builder addParticipantsBuilder() {
            return (PlaybackQueueParticipantProtobuf.Builder) getParticipantsFieldBuilder().m23995d(PlaybackQueueParticipantProtobuf.getDefaultInstance());
        }

        public Builder clearParticipants() {
            C18026z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23999h();
                return this;
            }
            this.participants_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        public Builder clearPlayerPath() {
            this.bitField0_ &= -2;
            this.playerPath_ = null;
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.playerPathBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRPlaybackQueueParticipantProto.f49643x4bd85000;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
        public PlaybackQueueParticipantProtobuf getParticipants(int i10) {
            C18026z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
            return c18026z0 == null ? this.participants_.get(i10) : (PlaybackQueueParticipantProtobuf) c18026z0.m24004m(i10, false);
        }

        public PlaybackQueueParticipantProtobuf.Builder getParticipantsBuilder(int i10) {
            return (PlaybackQueueParticipantProtobuf.Builder) getParticipantsFieldBuilder().m24002k(i10);
        }

        public List<PlaybackQueueParticipantProtobuf.Builder> getParticipantsBuilderList() {
            return getParticipantsFieldBuilder().m24003l();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
        public int getParticipantsCount() {
            C18026z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
            return c18026z0 == null ? this.participants_.size() : c18026z0.f57985b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
        public List<PlaybackQueueParticipantProtobuf> getParticipantsList() {
            C18026z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
            return c18026z0 == null ? Collections.unmodifiableList(this.participants_) : c18026z0.m24005n();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
        public PlaybackQueueParticipantProtobufOrBuilder getParticipantsOrBuilder(int i10) {
            C18026z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
            return c18026z0 == null ? this.participants_.get(i10) : (PlaybackQueueParticipantProtobufOrBuilder) c18026z0.m24006o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
        public List<? extends PlaybackQueueParticipantProtobufOrBuilder> getParticipantsOrBuilderList() {
            C18026z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
            return c18026z0 != null ? c18026z0.m24007p() : Collections.unmodifiableList(this.participants_);
        }

        @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
        public NowPlayingPlayerPathProtobuf getPlayerPath() {
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                return (NowPlayingPlayerPathProtobuf) c17934c0.m23149e();
            }
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
            return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
        }

        public NowPlayingPlayerPathProtobuf.Builder getPlayerPathBuilder() {
            this.bitField0_ |= 1;
            onChanged();
            return (NowPlayingPlayerPathProtobuf.Builder) getPlayerPathFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
        public NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder() {
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                return (NowPlayingPlayerPathProtobufOrBuilder) c17934c0.m23150f();
            }
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
            return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
        public boolean hasPlayerPath() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRPlaybackQueueParticipantProto.f49644x79f7767e;
            fVar.m23256c(PlayerClientParticipantsUpdateMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergePlayerPath(NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf2;
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(nowPlayingPlayerPathProtobuf);
            } else if ((this.bitField0_ & 1) == 0 || (nowPlayingPlayerPathProtobuf2 = this.playerPath_) == null || nowPlayingPlayerPathProtobuf2 == NowPlayingPlayerPathProtobuf.getDefaultInstance()) {
                this.playerPath_ = nowPlayingPlayerPathProtobuf;
            } else {
                getPlayerPathBuilder().mergeFrom(nowPlayingPlayerPathProtobuf);
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder removeParticipants(int i10) {
            C18026z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24010s(i10);
                return this;
            }
            ensureParticipantsIsMutable();
            this.participants_.remove(i10);
            onChanged();
            return this;
        }

        public Builder setParticipants(int i10, PlaybackQueueParticipantProtobuf playbackQueueParticipantProtobuf) {
            C18026z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24011t(i10, playbackQueueParticipantProtobuf);
                return this;
            }
            playbackQueueParticipantProtobuf.getClass();
            ensureParticipantsIsMutable();
            this.participants_.set(i10, playbackQueueParticipantProtobuf);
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
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.participants_ = Collections.EMPTY_LIST;
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public PlayerClientParticipantsUpdateMessageProtobuf build() {
            PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessageProtobufBuildPartial = buildPartial();
            if (playerClientParticipantsUpdateMessageProtobufBuildPartial.isInitialized()) {
                return playerClientParticipantsUpdateMessageProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) playerClientParticipantsUpdateMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public PlayerClientParticipantsUpdateMessageProtobuf buildPartial() {
            PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessageProtobuf = new PlayerClientParticipantsUpdateMessageProtobuf(this);
            buildPartialRepeatedFields(playerClientParticipantsUpdateMessageProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(playerClientParticipantsUpdateMessageProtobuf);
            }
            onBuilt();
            return playerClientParticipantsUpdateMessageProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public PlayerClientParticipantsUpdateMessageProtobuf getDefaultInstanceForType() {
            return PlayerClientParticipantsUpdateMessageProtobuf.getDefaultInstance();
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

        public PlaybackQueueParticipantProtobuf.Builder addParticipantsBuilder(int i10) {
            return (PlaybackQueueParticipantProtobuf.Builder) getParticipantsFieldBuilder().m23994c(i10, PlaybackQueueParticipantProtobuf.getDefaultInstance());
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
            this.playerPath_ = null;
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.playerPathBuilder_ = null;
            }
            C18026z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
            if (c18026z0 == null) {
                this.participants_ = Collections.EMPTY_LIST;
            } else {
                this.participants_ = null;
                c18026z0.m23999h();
            }
            this.bitField0_ &= -3;
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.participants_ = Collections.EMPTY_LIST;
            maybeForceBuilderInitialization();
        }

        public Builder addParticipants(int i10, PlaybackQueueParticipantProtobuf playbackQueueParticipantProtobuf) {
            C18026z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
            if (c18026z0 == null) {
                playbackQueueParticipantProtobuf.getClass();
                ensureParticipantsIsMutable();
                this.participants_.add(i10, playbackQueueParticipantProtobuf);
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, playbackQueueParticipantProtobuf);
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof PlayerClientParticipantsUpdateMessageProtobuf) {
                return mergeFrom((PlayerClientParticipantsUpdateMessageProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setParticipants(int i10, PlaybackQueueParticipantProtobuf.Builder builder) {
            C18026z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
            if (c18026z0 == null) {
                ensureParticipantsIsMutable();
                this.participants_.set(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m24011t(i10, builder.build());
            return this;
        }

        public Builder setPlayerPath(NowPlayingPlayerPathProtobuf.Builder builder) {
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 == null) {
                this.playerPath_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder mergeFrom(PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessageProtobuf) {
            if (playerClientParticipantsUpdateMessageProtobuf == PlayerClientParticipantsUpdateMessageProtobuf.getDefaultInstance()) {
                return this;
            }
            if (playerClientParticipantsUpdateMessageProtobuf.hasPlayerPath()) {
                mergePlayerPath(playerClientParticipantsUpdateMessageProtobuf.getPlayerPath());
            }
            if (this.participantsBuilder_ == null) {
                if (!playerClientParticipantsUpdateMessageProtobuf.participants_.isEmpty()) {
                    if (this.participants_.isEmpty()) {
                        this.participants_ = playerClientParticipantsUpdateMessageProtobuf.participants_;
                        this.bitField0_ &= -3;
                    } else {
                        ensureParticipantsIsMutable();
                        this.participants_.addAll(playerClientParticipantsUpdateMessageProtobuf.participants_);
                    }
                    onChanged();
                }
            } else if (!playerClientParticipantsUpdateMessageProtobuf.participants_.isEmpty()) {
                if (!this.participantsBuilder_.f57985b.isEmpty()) {
                    this.participantsBuilder_.m23993b(playerClientParticipantsUpdateMessageProtobuf.participants_);
                } else {
                    this.participantsBuilder_.f57984a = null;
                    this.participantsBuilder_ = null;
                    this.participants_ = playerClientParticipantsUpdateMessageProtobuf.participants_;
                    this.bitField0_ &= -3;
                    this.participantsBuilder_ = AbstractC17945I.alwaysUseFieldBuilders ? getParticipantsFieldBuilder() : null;
                }
            }
            mo32335mergeUnknownFields(playerClientParticipantsUpdateMessageProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addParticipants(PlaybackQueueParticipantProtobuf.Builder builder) {
            C18026z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
            if (c18026z0 == null) {
                ensureParticipantsIsMutable();
                this.participants_.add(builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23997f(builder.build());
            return this;
        }

        public Builder addParticipants(int i10, PlaybackQueueParticipantProtobuf.Builder builder) {
            C18026z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
            if (c18026z0 == null) {
                ensureParticipantsIsMutable();
                this.participants_.add(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, builder.build());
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
                        if (iMo23461F != 0) {
                            if (iMo23461F == 10) {
                                abstractC17991i.mo23483w(getPlayerPathFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 1;
                            } else if (iMo23461F != 18) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                PlaybackQueueParticipantProtobuf playbackQueueParticipantProtobuf = (PlaybackQueueParticipantProtobuf) abstractC17991i.mo23482v(PlaybackQueueParticipantProtobuf.PARSER, c18021x);
                                C18026z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
                                if (c18026z0 == null) {
                                    ensureParticipantsIsMutable();
                                    this.participants_.add(playbackQueueParticipantProtobuf);
                                } else {
                                    c18026z0.m23997f(playbackQueueParticipantProtobuf);
                                }
                            }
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

    public /* synthetic */ PlayerClientParticipantsUpdateMessageProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static PlayerClientParticipantsUpdateMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRPlaybackQueueParticipantProto.f49643x4bd85000;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static PlayerClientParticipantsUpdateMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (PlayerClientParticipantsUpdateMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PlayerClientParticipantsUpdateMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<PlayerClientParticipantsUpdateMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PlayerClientParticipantsUpdateMessageProtobuf)) {
            return super.equals(obj);
        }
        PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessageProtobuf = (PlayerClientParticipantsUpdateMessageProtobuf) obj;
        if (hasPlayerPath() != playerClientParticipantsUpdateMessageProtobuf.hasPlayerPath()) {
            return false;
        }
        return (!hasPlayerPath() || getPlayerPath().equals(playerClientParticipantsUpdateMessageProtobuf.getPlayerPath())) && getParticipantsList().equals(playerClientParticipantsUpdateMessageProtobuf.getParticipantsList()) && getUnknownFields().equals(playerClientParticipantsUpdateMessageProtobuf.getUnknownFields());
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<PlayerClientParticipantsUpdateMessageProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
    public PlaybackQueueParticipantProtobuf getParticipants(int i10) {
        return this.participants_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
    public int getParticipantsCount() {
        return this.participants_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
    public List<PlaybackQueueParticipantProtobuf> getParticipantsList() {
        return this.participants_;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
    public PlaybackQueueParticipantProtobufOrBuilder getParticipantsOrBuilder(int i10) {
        return this.participants_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
    public List<? extends PlaybackQueueParticipantProtobufOrBuilder> getParticipantsOrBuilderList() {
        return this.participants_;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
    public NowPlayingPlayerPathProtobuf getPlayerPath() {
        NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
        return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
    public NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder() {
        NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
        return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23572o = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23572o(1, getPlayerPath()) : 0;
        for (int i11 = 0; i11 < this.participants_.size(); i11++) {
            iM23572o += AbstractC17995k.m23572o(2, this.participants_.get(i11));
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iM23572o;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
    public boolean hasPlayerPath() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasPlayerPath()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getPlayerPath().hashCode();
        }
        if (getParticipantsCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getParticipantsList().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRPlaybackQueueParticipantProto.f49644x79f7767e;
        fVar.m23256c(PlayerClientParticipantsUpdateMessageProtobuf.class, Builder.class);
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
        return new PlayerClientParticipantsUpdateMessageProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23588J(1, getPlayerPath());
        }
        for (int i10 = 0; i10 < this.participants_.size(); i10++) {
            abstractC17995k.mo23588J(2, this.participants_.get(i10));
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private PlayerClientParticipantsUpdateMessageProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(playerClientParticipantsUpdateMessageProtobuf);
    }

    public static PlayerClientParticipantsUpdateMessageProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static PlayerClientParticipantsUpdateMessageProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (PlayerClientParticipantsUpdateMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static PlayerClientParticipantsUpdateMessageProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public PlayerClientParticipantsUpdateMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    private PlayerClientParticipantsUpdateMessageProtobuf() {
        this.memoizedIsInitialized = (byte) -1;
        this.participants_ = Collections.EMPTY_LIST;
    }

    public static PlayerClientParticipantsUpdateMessageProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static PlayerClientParticipantsUpdateMessageProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static PlayerClientParticipantsUpdateMessageProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static PlayerClientParticipantsUpdateMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (PlayerClientParticipantsUpdateMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static PlayerClientParticipantsUpdateMessageProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (PlayerClientParticipantsUpdateMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static PlayerClientParticipantsUpdateMessageProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (PlayerClientParticipantsUpdateMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static PlayerClientParticipantsUpdateMessageProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (PlayerClientParticipantsUpdateMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
