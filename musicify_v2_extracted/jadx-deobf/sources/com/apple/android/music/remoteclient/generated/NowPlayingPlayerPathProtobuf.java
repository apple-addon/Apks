package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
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
import com.google.protobuf.InterfaceC17982d0;
import com.google.protobuf.InterfaceC18012s0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p155H4.C1894b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class NowPlayingPlayerPathProtobuf extends AbstractC17945I implements NowPlayingPlayerPathProtobufOrBuilder {
    public static final int CLIENT_FIELD_NUMBER = 2;
    public static final int ORIGIN_FIELD_NUMBER = 1;
    public static final int PLAYER_FIELD_NUMBER = 3;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private NowPlayingClientProtobuf client_;
    private byte memoizedIsInitialized;
    private OriginProtobuf origin_;
    private NowPlayingPlayerProtobuf player_;
    private static final NowPlayingPlayerPathProtobuf DEFAULT_INSTANCE = new NowPlayingPlayerPathProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<NowPlayingPlayerPathProtobuf> PARSER = new AbstractC17979c<NowPlayingPlayerPathProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public NowPlayingPlayerPathProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = NowPlayingPlayerPathProtobuf.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements NowPlayingPlayerPathProtobufOrBuilder {
        private int bitField0_;
        private C17934C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> clientBuilder_;
        private NowPlayingClientProtobuf client_;
        private C17934C0<OriginProtobuf, OriginProtobuf.Builder, OriginProtobufOrBuilder> originBuilder_;
        private OriginProtobuf origin_;
        private C17934C0<NowPlayingPlayerProtobuf, NowPlayingPlayerProtobuf.Builder, NowPlayingPlayerProtobufOrBuilder> playerBuilder_;
        private NowPlayingPlayerProtobuf player_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                C17934C0<OriginProtobuf, OriginProtobuf.Builder, OriginProtobufOrBuilder> c17934c0 = this.originBuilder_;
                nowPlayingPlayerPathProtobuf.origin_ = c17934c0 == null ? this.origin_ : (OriginProtobuf) c17934c0.m23146b();
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                C17934C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> c17934c1 = this.clientBuilder_;
                nowPlayingPlayerPathProtobuf.client_ = c17934c1 == null ? this.client_ : (NowPlayingClientProtobuf) c17934c1.m23146b();
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                C17934C0<NowPlayingPlayerProtobuf, NowPlayingPlayerProtobuf.Builder, NowPlayingPlayerProtobufOrBuilder> c17934c2 = this.playerBuilder_;
                nowPlayingPlayerPathProtobuf.player_ = c17934c2 == null ? this.player_ : (NowPlayingPlayerProtobuf) c17934c2.m23146b();
                i10 |= 4;
            }
            nowPlayingPlayerPathProtobuf.bitField0_ |= i10;
        }

        private C17934C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> getClientFieldBuilder() {
            if (this.clientBuilder_ == null) {
                this.clientBuilder_ = new C17934C0<>(getClient(), getParentForChildren(), isClean());
                this.client_ = null;
            }
            return this.clientBuilder_;
        }

        public static final C18007q.b getDescriptor() {
            return MRNowPlayingPlayerPathProto.internal_static_NowPlayingPlayerPathProtobuf_descriptor;
        }

        private C17934C0<OriginProtobuf, OriginProtobuf.Builder, OriginProtobufOrBuilder> getOriginFieldBuilder() {
            if (this.originBuilder_ == null) {
                this.originBuilder_ = new C17934C0<>(getOrigin(), getParentForChildren(), isClean());
                this.origin_ = null;
            }
            return this.originBuilder_;
        }

        private C17934C0<NowPlayingPlayerProtobuf, NowPlayingPlayerProtobuf.Builder, NowPlayingPlayerProtobufOrBuilder> getPlayerFieldBuilder() {
            if (this.playerBuilder_ == null) {
                this.playerBuilder_ = new C17934C0<>(getPlayer(), getParentForChildren(), isClean());
                this.player_ = null;
            }
            return this.playerBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (AbstractC17945I.alwaysUseFieldBuilders) {
                getOriginFieldBuilder();
                getClientFieldBuilder();
                getPlayerFieldBuilder();
            }
        }

        public Builder clearClient() {
            this.bitField0_ &= -3;
            this.client_ = null;
            C17934C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> c17934c0 = this.clientBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.clientBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearOrigin() {
            this.bitField0_ &= -2;
            this.origin_ = null;
            C17934C0<OriginProtobuf, OriginProtobuf.Builder, OriginProtobufOrBuilder> c17934c0 = this.originBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.originBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearPlayer() {
            this.bitField0_ &= -5;
            this.player_ = null;
            C17934C0<NowPlayingPlayerProtobuf, NowPlayingPlayerProtobuf.Builder, NowPlayingPlayerProtobufOrBuilder> c17934c0 = this.playerBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.playerBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
        public NowPlayingClientProtobuf getClient() {
            C17934C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> c17934c0 = this.clientBuilder_;
            if (c17934c0 != null) {
                return (NowPlayingClientProtobuf) c17934c0.m23149e();
            }
            NowPlayingClientProtobuf nowPlayingClientProtobuf = this.client_;
            return nowPlayingClientProtobuf == null ? NowPlayingClientProtobuf.getDefaultInstance() : nowPlayingClientProtobuf;
        }

        public NowPlayingClientProtobuf.Builder getClientBuilder() {
            this.bitField0_ |= 2;
            onChanged();
            return (NowPlayingClientProtobuf.Builder) getClientFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
        public NowPlayingClientProtobufOrBuilder getClientOrBuilder() {
            C17934C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> c17934c0 = this.clientBuilder_;
            if (c17934c0 != null) {
                return (NowPlayingClientProtobufOrBuilder) c17934c0.m23150f();
            }
            NowPlayingClientProtobuf nowPlayingClientProtobuf = this.client_;
            return nowPlayingClientProtobuf == null ? NowPlayingClientProtobuf.getDefaultInstance() : nowPlayingClientProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRNowPlayingPlayerPathProto.internal_static_NowPlayingPlayerPathProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
        public OriginProtobuf getOrigin() {
            C17934C0<OriginProtobuf, OriginProtobuf.Builder, OriginProtobufOrBuilder> c17934c0 = this.originBuilder_;
            if (c17934c0 != null) {
                return (OriginProtobuf) c17934c0.m23149e();
            }
            OriginProtobuf originProtobuf = this.origin_;
            return originProtobuf == null ? OriginProtobuf.getDefaultInstance() : originProtobuf;
        }

        public OriginProtobuf.Builder getOriginBuilder() {
            this.bitField0_ |= 1;
            onChanged();
            return (OriginProtobuf.Builder) getOriginFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
        public OriginProtobufOrBuilder getOriginOrBuilder() {
            C17934C0<OriginProtobuf, OriginProtobuf.Builder, OriginProtobufOrBuilder> c17934c0 = this.originBuilder_;
            if (c17934c0 != null) {
                return (OriginProtobufOrBuilder) c17934c0.m23150f();
            }
            OriginProtobuf originProtobuf = this.origin_;
            return originProtobuf == null ? OriginProtobuf.getDefaultInstance() : originProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
        public NowPlayingPlayerProtobuf getPlayer() {
            C17934C0<NowPlayingPlayerProtobuf, NowPlayingPlayerProtobuf.Builder, NowPlayingPlayerProtobufOrBuilder> c17934c0 = this.playerBuilder_;
            if (c17934c0 != null) {
                return (NowPlayingPlayerProtobuf) c17934c0.m23149e();
            }
            NowPlayingPlayerProtobuf nowPlayingPlayerProtobuf = this.player_;
            return nowPlayingPlayerProtobuf == null ? NowPlayingPlayerProtobuf.getDefaultInstance() : nowPlayingPlayerProtobuf;
        }

        public NowPlayingPlayerProtobuf.Builder getPlayerBuilder() {
            this.bitField0_ |= 4;
            onChanged();
            return (NowPlayingPlayerProtobuf.Builder) getPlayerFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
        public NowPlayingPlayerProtobufOrBuilder getPlayerOrBuilder() {
            C17934C0<NowPlayingPlayerProtobuf, NowPlayingPlayerProtobuf.Builder, NowPlayingPlayerProtobufOrBuilder> c17934c0 = this.playerBuilder_;
            if (c17934c0 != null) {
                return (NowPlayingPlayerProtobufOrBuilder) c17934c0.m23150f();
            }
            NowPlayingPlayerProtobuf nowPlayingPlayerProtobuf = this.player_;
            return nowPlayingPlayerProtobuf == null ? NowPlayingPlayerProtobuf.getDefaultInstance() : nowPlayingPlayerProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
        public boolean hasClient() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
        public boolean hasOrigin() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
        public boolean hasPlayer() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRNowPlayingPlayerPathProto.internal_static_NowPlayingPlayerPathProtobuf_fieldAccessorTable;
            fVar.m23256c(NowPlayingPlayerPathProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeClient(NowPlayingClientProtobuf nowPlayingClientProtobuf) {
            NowPlayingClientProtobuf nowPlayingClientProtobuf2;
            C17934C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> c17934c0 = this.clientBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(nowPlayingClientProtobuf);
            } else if ((this.bitField0_ & 2) == 0 || (nowPlayingClientProtobuf2 = this.client_) == null || nowPlayingClientProtobuf2 == NowPlayingClientProtobuf.getDefaultInstance()) {
                this.client_ = nowPlayingClientProtobuf;
            } else {
                getClientBuilder().mergeFrom(nowPlayingClientProtobuf);
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder mergeOrigin(OriginProtobuf originProtobuf) {
            OriginProtobuf originProtobuf2;
            C17934C0<OriginProtobuf, OriginProtobuf.Builder, OriginProtobufOrBuilder> c17934c0 = this.originBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(originProtobuf);
            } else if ((this.bitField0_ & 1) == 0 || (originProtobuf2 = this.origin_) == null || originProtobuf2 == OriginProtobuf.getDefaultInstance()) {
                this.origin_ = originProtobuf;
            } else {
                getOriginBuilder().mergeFrom(originProtobuf);
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder mergePlayer(NowPlayingPlayerProtobuf nowPlayingPlayerProtobuf) {
            NowPlayingPlayerProtobuf nowPlayingPlayerProtobuf2;
            C17934C0<NowPlayingPlayerProtobuf, NowPlayingPlayerProtobuf.Builder, NowPlayingPlayerProtobufOrBuilder> c17934c0 = this.playerBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(nowPlayingPlayerProtobuf);
            } else if ((this.bitField0_ & 4) == 0 || (nowPlayingPlayerProtobuf2 = this.player_) == null || nowPlayingPlayerProtobuf2 == NowPlayingPlayerProtobuf.getDefaultInstance()) {
                this.player_ = nowPlayingPlayerProtobuf;
            } else {
                getPlayerBuilder().mergeFrom(nowPlayingPlayerProtobuf);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setClient(NowPlayingClientProtobuf nowPlayingClientProtobuf) {
            C17934C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> c17934c0 = this.clientBuilder_;
            if (c17934c0 == null) {
                nowPlayingClientProtobuf.getClass();
                this.client_ = nowPlayingClientProtobuf;
            } else {
                c17934c0.m23153i(nowPlayingClientProtobuf);
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setOrigin(OriginProtobuf originProtobuf) {
            C17934C0<OriginProtobuf, OriginProtobuf.Builder, OriginProtobufOrBuilder> c17934c0 = this.originBuilder_;
            if (c17934c0 == null) {
                originProtobuf.getClass();
                this.origin_ = originProtobuf;
            } else {
                c17934c0.m23153i(originProtobuf);
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setPlayer(NowPlayingPlayerProtobuf nowPlayingPlayerProtobuf) {
            C17934C0<NowPlayingPlayerProtobuf, NowPlayingPlayerProtobuf.Builder, NowPlayingPlayerProtobufOrBuilder> c17934c0 = this.playerBuilder_;
            if (c17934c0 == null) {
                nowPlayingPlayerProtobuf.getClass();
                this.player_ = nowPlayingPlayerProtobuf;
            } else {
                c17934c0.m23153i(nowPlayingPlayerProtobuf);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public NowPlayingPlayerPathProtobuf build() {
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobufBuildPartial = buildPartial();
            if (nowPlayingPlayerPathProtobufBuildPartial.isInitialized()) {
                return nowPlayingPlayerPathProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) nowPlayingPlayerPathProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public NowPlayingPlayerPathProtobuf buildPartial() {
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = new NowPlayingPlayerPathProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(nowPlayingPlayerPathProtobuf);
            }
            onBuilt();
            return nowPlayingPlayerPathProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public NowPlayingPlayerPathProtobuf getDefaultInstanceForType() {
            return NowPlayingPlayerPathProtobuf.getDefaultInstance();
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

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: clear */
        public Builder mo32332clear() {
            super.mo32332clear();
            this.bitField0_ = 0;
            this.origin_ = null;
            C17934C0<OriginProtobuf, OriginProtobuf.Builder, OriginProtobufOrBuilder> c17934c0 = this.originBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.originBuilder_ = null;
            }
            this.client_ = null;
            C17934C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> c17934c1 = this.clientBuilder_;
            if (c17934c1 != null) {
                c17934c1.f57109a = null;
                this.clientBuilder_ = null;
            }
            this.player_ = null;
            C17934C0<NowPlayingPlayerProtobuf, NowPlayingPlayerProtobuf.Builder, NowPlayingPlayerProtobufOrBuilder> c17934c2 = this.playerBuilder_;
            if (c17934c2 != null) {
                c17934c2.f57109a = null;
                this.playerBuilder_ = null;
            }
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof NowPlayingPlayerPathProtobuf) {
                return mergeFrom((NowPlayingPlayerPathProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setClient(NowPlayingClientProtobuf.Builder builder) {
            C17934C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> c17934c0 = this.clientBuilder_;
            if (c17934c0 == null) {
                this.client_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setOrigin(OriginProtobuf.Builder builder) {
            C17934C0<OriginProtobuf, OriginProtobuf.Builder, OriginProtobufOrBuilder> c17934c0 = this.originBuilder_;
            if (c17934c0 == null) {
                this.origin_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setPlayer(NowPlayingPlayerProtobuf.Builder builder) {
            C17934C0<NowPlayingPlayerProtobuf, NowPlayingPlayerProtobuf.Builder, NowPlayingPlayerProtobufOrBuilder> c17934c0 = this.playerBuilder_;
            if (c17934c0 == null) {
                this.player_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder mergeFrom(NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
            if (nowPlayingPlayerPathProtobuf == NowPlayingPlayerPathProtobuf.getDefaultInstance()) {
                return this;
            }
            if (nowPlayingPlayerPathProtobuf.hasOrigin()) {
                mergeOrigin(nowPlayingPlayerPathProtobuf.getOrigin());
            }
            if (nowPlayingPlayerPathProtobuf.hasClient()) {
                mergeClient(nowPlayingPlayerPathProtobuf.getClient());
            }
            if (nowPlayingPlayerPathProtobuf.hasPlayer()) {
                mergePlayer(nowPlayingPlayerPathProtobuf.getPlayer());
            }
            mo32335mergeUnknownFields(nowPlayingPlayerPathProtobuf.getUnknownFields());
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
                        if (iMo23461F != 0) {
                            if (iMo23461F == 10) {
                                abstractC17991i.mo23483w(getOriginFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 1;
                            } else if (iMo23461F == 18) {
                                abstractC17991i.mo23483w(getClientFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 2;
                            } else if (iMo23461F != 26) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                abstractC17991i.mo23483w(getPlayerFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 4;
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

    public /* synthetic */ NowPlayingPlayerPathProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static NowPlayingPlayerPathProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRNowPlayingPlayerPathProto.internal_static_NowPlayingPlayerPathProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static NowPlayingPlayerPathProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (NowPlayingPlayerPathProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static NowPlayingPlayerPathProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<NowPlayingPlayerPathProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NowPlayingPlayerPathProtobuf)) {
            return super.equals(obj);
        }
        NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = (NowPlayingPlayerPathProtobuf) obj;
        if (hasOrigin() != nowPlayingPlayerPathProtobuf.hasOrigin()) {
            return false;
        }
        if ((hasOrigin() && !getOrigin().equals(nowPlayingPlayerPathProtobuf.getOrigin())) || hasClient() != nowPlayingPlayerPathProtobuf.hasClient()) {
            return false;
        }
        if ((!hasClient() || getClient().equals(nowPlayingPlayerPathProtobuf.getClient())) && hasPlayer() == nowPlayingPlayerPathProtobuf.hasPlayer()) {
            return (!hasPlayer() || getPlayer().equals(nowPlayingPlayerPathProtobuf.getPlayer())) && getUnknownFields().equals(nowPlayingPlayerPathProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
    public NowPlayingClientProtobuf getClient() {
        NowPlayingClientProtobuf nowPlayingClientProtobuf = this.client_;
        return nowPlayingClientProtobuf == null ? NowPlayingClientProtobuf.getDefaultInstance() : nowPlayingClientProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
    public NowPlayingClientProtobufOrBuilder getClientOrBuilder() {
        NowPlayingClientProtobuf nowPlayingClientProtobuf = this.client_;
        return nowPlayingClientProtobuf == null ? NowPlayingClientProtobuf.getDefaultInstance() : nowPlayingClientProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
    public OriginProtobuf getOrigin() {
        OriginProtobuf originProtobuf = this.origin_;
        return originProtobuf == null ? OriginProtobuf.getDefaultInstance() : originProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
    public OriginProtobufOrBuilder getOriginOrBuilder() {
        OriginProtobuf originProtobuf = this.origin_;
        return originProtobuf == null ? OriginProtobuf.getDefaultInstance() : originProtobuf;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<NowPlayingPlayerPathProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
    public NowPlayingPlayerProtobuf getPlayer() {
        NowPlayingPlayerProtobuf nowPlayingPlayerProtobuf = this.player_;
        return nowPlayingPlayerProtobuf == null ? NowPlayingPlayerProtobuf.getDefaultInstance() : nowPlayingPlayerProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
    public NowPlayingPlayerProtobufOrBuilder getPlayerOrBuilder() {
        NowPlayingPlayerProtobuf nowPlayingPlayerProtobuf = this.player_;
        return nowPlayingPlayerProtobuf == null ? NowPlayingPlayerProtobuf.getDefaultInstance() : nowPlayingPlayerProtobuf;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23572o = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23572o(1, getOrigin()) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM23572o += AbstractC17995k.m23572o(2, getClient());
        }
        if ((this.bitField0_ & 4) != 0) {
            iM23572o += AbstractC17995k.m23572o(3, getPlayer());
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iM23572o;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
    public boolean hasClient() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
    public boolean hasOrigin() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
    public boolean hasPlayer() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasOrigin()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getOrigin().hashCode();
        }
        if (hasClient()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getClient().hashCode();
        }
        if (hasPlayer()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getPlayer().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRNowPlayingPlayerPathProto.internal_static_NowPlayingPlayerPathProtobuf_fieldAccessorTable;
        fVar.m23256c(NowPlayingPlayerPathProtobuf.class, Builder.class);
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
        return new NowPlayingPlayerPathProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23588J(1, getOrigin());
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC17995k.mo23588J(2, getClient());
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC17995k.mo23588J(3, getPlayer());
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private NowPlayingPlayerPathProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(nowPlayingPlayerPathProtobuf);
    }

    public static NowPlayingPlayerPathProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static NowPlayingPlayerPathProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (NowPlayingPlayerPathProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static NowPlayingPlayerPathProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public NowPlayingPlayerPathProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    private NowPlayingPlayerPathProtobuf() {
        this.memoizedIsInitialized = (byte) -1;
    }

    public static NowPlayingPlayerPathProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static NowPlayingPlayerPathProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static NowPlayingPlayerPathProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static NowPlayingPlayerPathProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (NowPlayingPlayerPathProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static NowPlayingPlayerPathProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (NowPlayingPlayerPathProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static NowPlayingPlayerPathProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (NowPlayingPlayerPathProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static NowPlayingPlayerPathProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (NowPlayingPlayerPathProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
