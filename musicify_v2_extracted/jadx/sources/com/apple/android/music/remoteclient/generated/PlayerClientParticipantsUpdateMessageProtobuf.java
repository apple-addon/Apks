package com.apple.android.music.remoteclient.generated;

import H4.b;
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
import com.google.protobuf.K0;
import com.google.protobuf.L;
import com.google.protobuf.M0;
import com.google.protobuf.z0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class PlayerClientParticipantsUpdateMessageProtobuf extends I implements PlayerClientParticipantsUpdateMessageProtobufOrBuilder {
    private static final PlayerClientParticipantsUpdateMessageProtobuf DEFAULT_INSTANCE = new PlayerClientParticipantsUpdateMessageProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<PlayerClientParticipantsUpdateMessageProtobuf> PARSER = new AbstractC4880c<PlayerClientParticipantsUpdateMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public PlayerClientParticipantsUpdateMessageProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = PlayerClientParticipantsUpdateMessageProtobuf.newBuilder();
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
    public static final int PARTICIPANTS_FIELD_NUMBER = 2;
    public static final int PLAYERPATH_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private List<PlaybackQueueParticipantProtobuf> participants_;
    private NowPlayingPlayerPathProtobuf playerPath_;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends I.b<Builder> implements PlayerClientParticipantsUpdateMessageProtobufOrBuilder {
        private int bitField0_;
        private z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> participantsBuilder_;
        private List<PlaybackQueueParticipantProtobuf> participants_;
        private C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> playerPathBuilder_;
        private NowPlayingPlayerPathProtobuf playerPath_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessageProtobuf) {
            int i10 = 1;
            if ((this.bitField0_ & 1) != 0) {
                C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
                playerClientParticipantsUpdateMessageProtobuf.playerPath_ = c10 == null ? this.playerPath_ : (NowPlayingPlayerPathProtobuf) c10.b();
            } else {
                i10 = 0;
            }
            playerClientParticipantsUpdateMessageProtobuf.bitField0_ |= i10;
        }

        private void buildPartialRepeatedFields(PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessageProtobuf) {
            z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> z0Var = this.participantsBuilder_;
            if (z0Var != null) {
                playerClientParticipantsUpdateMessageProtobuf.participants_ = z0Var.g();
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

        public static final C4908q.b getDescriptor() {
            return MRPlaybackQueueParticipantProto.internal_static_PlayerClientParticipantsUpdateMessageProtobuf_descriptor;
        }

        private z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> getParticipantsFieldBuilder() {
            if (this.participantsBuilder_ == null) {
                this.participantsBuilder_ = new z0<>(this.participants_, (this.bitField0_ & 2) != 0, getParentForChildren(), isClean());
                this.participants_ = null;
            }
            return this.participantsBuilder_;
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
                getPlayerPathFieldBuilder();
                getParticipantsFieldBuilder();
            }
        }

        public Builder addAllParticipants(Iterable<? extends PlaybackQueueParticipantProtobuf> iterable) {
            z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> z0Var = this.participantsBuilder_;
            if (z0Var != null) {
                z0Var.b(iterable);
                return this;
            }
            ensureParticipantsIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.participants_);
            onChanged();
            return this;
        }

        public Builder addParticipants(PlaybackQueueParticipantProtobuf playbackQueueParticipantProtobuf) {
            z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> z0Var = this.participantsBuilder_;
            if (z0Var != null) {
                z0Var.f(playbackQueueParticipantProtobuf);
                return this;
            }
            playbackQueueParticipantProtobuf.getClass();
            ensureParticipantsIsMutable();
            this.participants_.add(playbackQueueParticipantProtobuf);
            onChanged();
            return this;
        }

        public PlaybackQueueParticipantProtobuf.Builder addParticipantsBuilder() {
            return (PlaybackQueueParticipantProtobuf.Builder) getParticipantsFieldBuilder().d(PlaybackQueueParticipantProtobuf.getDefaultInstance());
        }

        public Builder clearParticipants() {
            z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> z0Var = this.participantsBuilder_;
            if (z0Var != null) {
                z0Var.h();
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
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.playerPathBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRPlaybackQueueParticipantProto.internal_static_PlayerClientParticipantsUpdateMessageProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
        public PlaybackQueueParticipantProtobuf getParticipants(int i10) {
            z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> z0Var = this.participantsBuilder_;
            return z0Var == null ? this.participants_.get(i10) : (PlaybackQueueParticipantProtobuf) z0Var.m(i10, false);
        }

        public PlaybackQueueParticipantProtobuf.Builder getParticipantsBuilder(int i10) {
            return (PlaybackQueueParticipantProtobuf.Builder) getParticipantsFieldBuilder().k(i10);
        }

        public List<PlaybackQueueParticipantProtobuf.Builder> getParticipantsBuilderList() {
            return getParticipantsFieldBuilder().l();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
        public int getParticipantsCount() {
            z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> z0Var = this.participantsBuilder_;
            return z0Var == null ? this.participants_.size() : z0Var.f56488b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
        public List<PlaybackQueueParticipantProtobuf> getParticipantsList() {
            z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> z0Var = this.participantsBuilder_;
            return z0Var == null ? Collections.unmodifiableList(this.participants_) : z0Var.n();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
        public PlaybackQueueParticipantProtobufOrBuilder getParticipantsOrBuilder(int i10) {
            z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> z0Var = this.participantsBuilder_;
            return z0Var == null ? this.participants_.get(i10) : (PlaybackQueueParticipantProtobufOrBuilder) z0Var.o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
        public List<? extends PlaybackQueueParticipantProtobufOrBuilder> getParticipantsOrBuilderList() {
            z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> z0Var = this.participantsBuilder_;
            return z0Var != null ? z0Var.p() : Collections.unmodifiableList(this.participants_);
        }

        @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
        public NowPlayingPlayerPathProtobuf getPlayerPath() {
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                return (NowPlayingPlayerPathProtobuf) c10.e();
            }
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
            return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
        }

        public NowPlayingPlayerPathProtobuf.Builder getPlayerPathBuilder() {
            this.bitField0_ |= 1;
            onChanged();
            return (NowPlayingPlayerPathProtobuf.Builder) getPlayerPathFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
        public NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder() {
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                return (NowPlayingPlayerPathProtobufOrBuilder) c10.f();
            }
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
            return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
        public boolean hasPlayerPath() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRPlaybackQueueParticipantProto.internal_static_PlayerClientParticipantsUpdateMessageProtobuf_fieldAccessorTable;
            fVar.c(PlayerClientParticipantsUpdateMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergePlayerPath(NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf2;
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                c10.g(nowPlayingPlayerPathProtobuf);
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
            z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> z0Var = this.participantsBuilder_;
            if (z0Var != null) {
                z0Var.s(i10);
                return this;
            }
            ensureParticipantsIsMutable();
            this.participants_.remove(i10);
            onChanged();
            return this;
        }

        public Builder setParticipants(int i10, PlaybackQueueParticipantProtobuf playbackQueueParticipantProtobuf) {
            z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> z0Var = this.participantsBuilder_;
            if (z0Var != null) {
                z0Var.t(i10, playbackQueueParticipantProtobuf);
                return this;
            }
            playbackQueueParticipantProtobuf.getClass();
            ensureParticipantsIsMutable();
            this.participants_.set(i10, playbackQueueParticipantProtobuf);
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
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.participants_ = Collections.EMPTY_LIST;
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public PlayerClientParticipantsUpdateMessageProtobuf build() {
            PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessageProtobufBuildPartial = buildPartial();
            if (playerClientParticipantsUpdateMessageProtobufBuildPartial.isInitialized()) {
                return playerClientParticipantsUpdateMessageProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) playerClientParticipantsUpdateMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public PlayerClientParticipantsUpdateMessageProtobuf buildPartial() {
            PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessageProtobuf = new PlayerClientParticipantsUpdateMessageProtobuf(this);
            buildPartialRepeatedFields(playerClientParticipantsUpdateMessageProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(playerClientParticipantsUpdateMessageProtobuf);
            }
            onBuilt();
            return playerClientParticipantsUpdateMessageProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public PlayerClientParticipantsUpdateMessageProtobuf getDefaultInstanceForType() {
            return PlayerClientParticipantsUpdateMessageProtobuf.getDefaultInstance();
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

        public PlaybackQueueParticipantProtobuf.Builder addParticipantsBuilder(int i10) {
            return (PlaybackQueueParticipantProtobuf.Builder) getParticipantsFieldBuilder().c(i10, PlaybackQueueParticipantProtobuf.getDefaultInstance());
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
            this.playerPath_ = null;
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.playerPathBuilder_ = null;
            }
            z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> z0Var = this.participantsBuilder_;
            if (z0Var == null) {
                this.participants_ = Collections.EMPTY_LIST;
            } else {
                this.participants_ = null;
                z0Var.h();
            }
            this.bitField0_ &= -3;
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.participants_ = Collections.EMPTY_LIST;
            maybeForceBuilderInitialization();
        }

        public Builder addParticipants(int i10, PlaybackQueueParticipantProtobuf playbackQueueParticipantProtobuf) {
            z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> z0Var = this.participantsBuilder_;
            if (z0Var == null) {
                playbackQueueParticipantProtobuf.getClass();
                ensureParticipantsIsMutable();
                this.participants_.add(i10, playbackQueueParticipantProtobuf);
                onChanged();
                return this;
            }
            z0Var.e(i10, playbackQueueParticipantProtobuf);
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof PlayerClientParticipantsUpdateMessageProtobuf) {
                return mergeFrom((PlayerClientParticipantsUpdateMessageProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setParticipants(int i10, PlaybackQueueParticipantProtobuf.Builder builder) {
            z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> z0Var = this.participantsBuilder_;
            if (z0Var == null) {
                ensureParticipantsIsMutable();
                this.participants_.set(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.t(i10, builder.build());
            return this;
        }

        public Builder setPlayerPath(NowPlayingPlayerPathProtobuf.Builder builder) {
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 == null) {
                this.playerPath_ = builder.build();
            } else {
                c10.i(builder.build());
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
                if (!this.participantsBuilder_.f56488b.isEmpty()) {
                    this.participantsBuilder_.b(playerClientParticipantsUpdateMessageProtobuf.participants_);
                } else {
                    this.participantsBuilder_.f56487a = null;
                    this.participantsBuilder_ = null;
                    this.participants_ = playerClientParticipantsUpdateMessageProtobuf.participants_;
                    this.bitField0_ &= -3;
                    this.participantsBuilder_ = I.alwaysUseFieldBuilders ? getParticipantsFieldBuilder() : null;
                }
            }
            mo30mergeUnknownFields(playerClientParticipantsUpdateMessageProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addParticipants(PlaybackQueueParticipantProtobuf.Builder builder) {
            z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> z0Var = this.participantsBuilder_;
            if (z0Var == null) {
                ensureParticipantsIsMutable();
                this.participants_.add(builder.build());
                onChanged();
                return this;
            }
            z0Var.f(builder.build());
            return this;
        }

        public Builder addParticipants(int i10, PlaybackQueueParticipantProtobuf.Builder builder) {
            z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> z0Var = this.participantsBuilder_;
            if (z0Var == null) {
                ensureParticipantsIsMutable();
                this.participants_.add(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.e(i10, builder.build());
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
                        if (iF != 0) {
                            if (iF == 10) {
                                abstractC4892i.w(getPlayerPathFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 1;
                            } else if (iF != 18) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                PlaybackQueueParticipantProtobuf playbackQueueParticipantProtobuf = (PlaybackQueueParticipantProtobuf) abstractC4892i.v(PlaybackQueueParticipantProtobuf.PARSER, c4919x);
                                z0<PlaybackQueueParticipantProtobuf, PlaybackQueueParticipantProtobuf.Builder, PlaybackQueueParticipantProtobufOrBuilder> z0Var = this.participantsBuilder_;
                                if (z0Var == null) {
                                    ensureParticipantsIsMutable();
                                    this.participants_.add(playbackQueueParticipantProtobuf);
                                } else {
                                    z0Var.f(playbackQueueParticipantProtobuf);
                                }
                            }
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

    public /* synthetic */ PlayerClientParticipantsUpdateMessageProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static PlayerClientParticipantsUpdateMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRPlaybackQueueParticipantProto.internal_static_PlayerClientParticipantsUpdateMessageProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static PlayerClientParticipantsUpdateMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (PlayerClientParticipantsUpdateMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PlayerClientParticipantsUpdateMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<PlayerClientParticipantsUpdateMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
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

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<PlayerClientParticipantsUpdateMessageProtobuf> getParserForType() {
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

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.bitField0_ & 1) != 0 ? AbstractC4896k.o(1, getPlayerPath()) : 0;
        for (int i11 = 0; i11 < this.participants_.size(); i11++) {
            iO += AbstractC4896k.o(2, this.participants_.get(i11));
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iO;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
    public boolean hasPlayerPath() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasPlayerPath()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + getPlayerPath().hashCode();
        }
        if (getParticipantsCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getParticipantsList().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRPlaybackQueueParticipantProto.internal_static_PlayerClientParticipantsUpdateMessageProtobuf_fieldAccessorTable;
        fVar.c(PlayerClientParticipantsUpdateMessageProtobuf.class, Builder.class);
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
        return new PlayerClientParticipantsUpdateMessageProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.J(1, getPlayerPath());
        }
        for (int i10 = 0; i10 < this.participants_.size(); i10++) {
            abstractC4896k.J(2, this.participants_.get(i10));
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private PlayerClientParticipantsUpdateMessageProtobuf(I.b<?> bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(playerClientParticipantsUpdateMessageProtobuf);
    }

    public static PlayerClientParticipantsUpdateMessageProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static PlayerClientParticipantsUpdateMessageProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (PlayerClientParticipantsUpdateMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static PlayerClientParticipantsUpdateMessageProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public PlayerClientParticipantsUpdateMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    private PlayerClientParticipantsUpdateMessageProtobuf() {
        this.memoizedIsInitialized = (byte) -1;
        this.participants_ = Collections.EMPTY_LIST;
    }

    public static PlayerClientParticipantsUpdateMessageProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static PlayerClientParticipantsUpdateMessageProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static PlayerClientParticipantsUpdateMessageProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static PlayerClientParticipantsUpdateMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (PlayerClientParticipantsUpdateMessageProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static PlayerClientParticipantsUpdateMessageProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (PlayerClientParticipantsUpdateMessageProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static PlayerClientParticipantsUpdateMessageProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (PlayerClientParticipantsUpdateMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static PlayerClientParticipantsUpdateMessageProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (PlayerClientParticipantsUpdateMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
