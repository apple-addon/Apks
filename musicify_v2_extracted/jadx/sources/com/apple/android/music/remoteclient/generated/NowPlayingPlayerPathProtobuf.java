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
import com.google.protobuf.K0;
import com.google.protobuf.L;
import com.google.protobuf.M0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class NowPlayingPlayerPathProtobuf extends I implements NowPlayingPlayerPathProtobufOrBuilder {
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
    public static final InterfaceC4912s0<NowPlayingPlayerPathProtobuf> PARSER = new AbstractC4880c<NowPlayingPlayerPathProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public NowPlayingPlayerPathProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = NowPlayingPlayerPathProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements NowPlayingPlayerPathProtobufOrBuilder {
        private int bitField0_;
        private C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> clientBuilder_;
        private NowPlayingClientProtobuf client_;
        private C0<OriginProtobuf, OriginProtobuf.Builder, OriginProtobufOrBuilder> originBuilder_;
        private OriginProtobuf origin_;
        private C0<NowPlayingPlayerProtobuf, NowPlayingPlayerProtobuf.Builder, NowPlayingPlayerProtobufOrBuilder> playerBuilder_;
        private NowPlayingPlayerProtobuf player_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                C0<OriginProtobuf, OriginProtobuf.Builder, OriginProtobufOrBuilder> c10 = this.originBuilder_;
                nowPlayingPlayerPathProtobuf.origin_ = c10 == null ? this.origin_ : (OriginProtobuf) c10.b();
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> c11 = this.clientBuilder_;
                nowPlayingPlayerPathProtobuf.client_ = c11 == null ? this.client_ : (NowPlayingClientProtobuf) c11.b();
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                C0<NowPlayingPlayerProtobuf, NowPlayingPlayerProtobuf.Builder, NowPlayingPlayerProtobufOrBuilder> c12 = this.playerBuilder_;
                nowPlayingPlayerPathProtobuf.player_ = c12 == null ? this.player_ : (NowPlayingPlayerProtobuf) c12.b();
                i10 |= 4;
            }
            nowPlayingPlayerPathProtobuf.bitField0_ |= i10;
        }

        private C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> getClientFieldBuilder() {
            if (this.clientBuilder_ == null) {
                this.clientBuilder_ = new C0<>(getClient(), getParentForChildren(), isClean());
                this.client_ = null;
            }
            return this.clientBuilder_;
        }

        public static final C4908q.b getDescriptor() {
            return MRNowPlayingPlayerPathProto.internal_static_NowPlayingPlayerPathProtobuf_descriptor;
        }

        private C0<OriginProtobuf, OriginProtobuf.Builder, OriginProtobufOrBuilder> getOriginFieldBuilder() {
            if (this.originBuilder_ == null) {
                this.originBuilder_ = new C0<>(getOrigin(), getParentForChildren(), isClean());
                this.origin_ = null;
            }
            return this.originBuilder_;
        }

        private C0<NowPlayingPlayerProtobuf, NowPlayingPlayerProtobuf.Builder, NowPlayingPlayerProtobufOrBuilder> getPlayerFieldBuilder() {
            if (this.playerBuilder_ == null) {
                this.playerBuilder_ = new C0<>(getPlayer(), getParentForChildren(), isClean());
                this.player_ = null;
            }
            return this.playerBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (I.alwaysUseFieldBuilders) {
                getOriginFieldBuilder();
                getClientFieldBuilder();
                getPlayerFieldBuilder();
            }
        }

        public Builder clearClient() {
            this.bitField0_ &= -3;
            this.client_ = null;
            C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> c10 = this.clientBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.clientBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearOrigin() {
            this.bitField0_ &= -2;
            this.origin_ = null;
            C0<OriginProtobuf, OriginProtobuf.Builder, OriginProtobufOrBuilder> c10 = this.originBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.originBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearPlayer() {
            this.bitField0_ &= -5;
            this.player_ = null;
            C0<NowPlayingPlayerProtobuf, NowPlayingPlayerProtobuf.Builder, NowPlayingPlayerProtobufOrBuilder> c10 = this.playerBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.playerBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
        public NowPlayingClientProtobuf getClient() {
            C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> c10 = this.clientBuilder_;
            if (c10 != null) {
                return (NowPlayingClientProtobuf) c10.e();
            }
            NowPlayingClientProtobuf nowPlayingClientProtobuf = this.client_;
            return nowPlayingClientProtobuf == null ? NowPlayingClientProtobuf.getDefaultInstance() : nowPlayingClientProtobuf;
        }

        public NowPlayingClientProtobuf.Builder getClientBuilder() {
            this.bitField0_ |= 2;
            onChanged();
            return (NowPlayingClientProtobuf.Builder) getClientFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
        public NowPlayingClientProtobufOrBuilder getClientOrBuilder() {
            C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> c10 = this.clientBuilder_;
            if (c10 != null) {
                return (NowPlayingClientProtobufOrBuilder) c10.f();
            }
            NowPlayingClientProtobuf nowPlayingClientProtobuf = this.client_;
            return nowPlayingClientProtobuf == null ? NowPlayingClientProtobuf.getDefaultInstance() : nowPlayingClientProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRNowPlayingPlayerPathProto.internal_static_NowPlayingPlayerPathProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
        public OriginProtobuf getOrigin() {
            C0<OriginProtobuf, OriginProtobuf.Builder, OriginProtobufOrBuilder> c10 = this.originBuilder_;
            if (c10 != null) {
                return (OriginProtobuf) c10.e();
            }
            OriginProtobuf originProtobuf = this.origin_;
            return originProtobuf == null ? OriginProtobuf.getDefaultInstance() : originProtobuf;
        }

        public OriginProtobuf.Builder getOriginBuilder() {
            this.bitField0_ |= 1;
            onChanged();
            return (OriginProtobuf.Builder) getOriginFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
        public OriginProtobufOrBuilder getOriginOrBuilder() {
            C0<OriginProtobuf, OriginProtobuf.Builder, OriginProtobufOrBuilder> c10 = this.originBuilder_;
            if (c10 != null) {
                return (OriginProtobufOrBuilder) c10.f();
            }
            OriginProtobuf originProtobuf = this.origin_;
            return originProtobuf == null ? OriginProtobuf.getDefaultInstance() : originProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
        public NowPlayingPlayerProtobuf getPlayer() {
            C0<NowPlayingPlayerProtobuf, NowPlayingPlayerProtobuf.Builder, NowPlayingPlayerProtobufOrBuilder> c10 = this.playerBuilder_;
            if (c10 != null) {
                return (NowPlayingPlayerProtobuf) c10.e();
            }
            NowPlayingPlayerProtobuf nowPlayingPlayerProtobuf = this.player_;
            return nowPlayingPlayerProtobuf == null ? NowPlayingPlayerProtobuf.getDefaultInstance() : nowPlayingPlayerProtobuf;
        }

        public NowPlayingPlayerProtobuf.Builder getPlayerBuilder() {
            this.bitField0_ |= 4;
            onChanged();
            return (NowPlayingPlayerProtobuf.Builder) getPlayerFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
        public NowPlayingPlayerProtobufOrBuilder getPlayerOrBuilder() {
            C0<NowPlayingPlayerProtobuf, NowPlayingPlayerProtobuf.Builder, NowPlayingPlayerProtobufOrBuilder> c10 = this.playerBuilder_;
            if (c10 != null) {
                return (NowPlayingPlayerProtobufOrBuilder) c10.f();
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

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRNowPlayingPlayerPathProto.internal_static_NowPlayingPlayerPathProtobuf_fieldAccessorTable;
            fVar.c(NowPlayingPlayerPathProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeClient(NowPlayingClientProtobuf nowPlayingClientProtobuf) {
            NowPlayingClientProtobuf nowPlayingClientProtobuf2;
            C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> c10 = this.clientBuilder_;
            if (c10 != null) {
                c10.g(nowPlayingClientProtobuf);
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
            C0<OriginProtobuf, OriginProtobuf.Builder, OriginProtobufOrBuilder> c10 = this.originBuilder_;
            if (c10 != null) {
                c10.g(originProtobuf);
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
            C0<NowPlayingPlayerProtobuf, NowPlayingPlayerProtobuf.Builder, NowPlayingPlayerProtobufOrBuilder> c10 = this.playerBuilder_;
            if (c10 != null) {
                c10.g(nowPlayingPlayerProtobuf);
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
            C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> c10 = this.clientBuilder_;
            if (c10 == null) {
                nowPlayingClientProtobuf.getClass();
                this.client_ = nowPlayingClientProtobuf;
            } else {
                c10.i(nowPlayingClientProtobuf);
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setOrigin(OriginProtobuf originProtobuf) {
            C0<OriginProtobuf, OriginProtobuf.Builder, OriginProtobufOrBuilder> c10 = this.originBuilder_;
            if (c10 == null) {
                originProtobuf.getClass();
                this.origin_ = originProtobuf;
            } else {
                c10.i(originProtobuf);
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setPlayer(NowPlayingPlayerProtobuf nowPlayingPlayerProtobuf) {
            C0<NowPlayingPlayerProtobuf, NowPlayingPlayerProtobuf.Builder, NowPlayingPlayerProtobufOrBuilder> c10 = this.playerBuilder_;
            if (c10 == null) {
                nowPlayingPlayerProtobuf.getClass();
                this.player_ = nowPlayingPlayerProtobuf;
            } else {
                c10.i(nowPlayingPlayerProtobuf);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public NowPlayingPlayerPathProtobuf build() {
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobufBuildPartial = buildPartial();
            if (nowPlayingPlayerPathProtobufBuildPartial.isInitialized()) {
                return nowPlayingPlayerPathProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) nowPlayingPlayerPathProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public NowPlayingPlayerPathProtobuf buildPartial() {
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = new NowPlayingPlayerPathProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(nowPlayingPlayerPathProtobuf);
            }
            onBuilt();
            return nowPlayingPlayerPathProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public NowPlayingPlayerPathProtobuf getDefaultInstanceForType() {
            return NowPlayingPlayerPathProtobuf.getDefaultInstance();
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

        private Builder(I.c cVar) {
            super(cVar);
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public Builder mo27clear() {
            super.mo27clear();
            this.bitField0_ = 0;
            this.origin_ = null;
            C0<OriginProtobuf, OriginProtobuf.Builder, OriginProtobufOrBuilder> c10 = this.originBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.originBuilder_ = null;
            }
            this.client_ = null;
            C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> c11 = this.clientBuilder_;
            if (c11 != null) {
                c11.f55632a = null;
                this.clientBuilder_ = null;
            }
            this.player_ = null;
            C0<NowPlayingPlayerProtobuf, NowPlayingPlayerProtobuf.Builder, NowPlayingPlayerProtobufOrBuilder> c12 = this.playerBuilder_;
            if (c12 != null) {
                c12.f55632a = null;
                this.playerBuilder_ = null;
            }
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof NowPlayingPlayerPathProtobuf) {
                return mergeFrom((NowPlayingPlayerPathProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setClient(NowPlayingClientProtobuf.Builder builder) {
            C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> c10 = this.clientBuilder_;
            if (c10 == null) {
                this.client_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setOrigin(OriginProtobuf.Builder builder) {
            C0<OriginProtobuf, OriginProtobuf.Builder, OriginProtobufOrBuilder> c10 = this.originBuilder_;
            if (c10 == null) {
                this.origin_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setPlayer(NowPlayingPlayerProtobuf.Builder builder) {
            C0<NowPlayingPlayerProtobuf, NowPlayingPlayerProtobuf.Builder, NowPlayingPlayerProtobufOrBuilder> c10 = this.playerBuilder_;
            if (c10 == null) {
                this.player_ = builder.build();
            } else {
                c10.i(builder.build());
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
            mo30mergeUnknownFields(nowPlayingPlayerPathProtobuf.getUnknownFields());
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
                        if (iF != 0) {
                            if (iF == 10) {
                                abstractC4892i.w(getOriginFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 1;
                            } else if (iF == 18) {
                                abstractC4892i.w(getClientFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 2;
                            } else if (iF != 26) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                abstractC4892i.w(getPlayerFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 4;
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

    public /* synthetic */ NowPlayingPlayerPathProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static NowPlayingPlayerPathProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRNowPlayingPlayerPathProto.internal_static_NowPlayingPlayerPathProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static NowPlayingPlayerPathProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (NowPlayingPlayerPathProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static NowPlayingPlayerPathProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<NowPlayingPlayerPathProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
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

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<NowPlayingPlayerPathProtobuf> getParserForType() {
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

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.bitField0_ & 1) != 0 ? AbstractC4896k.o(1, getOrigin()) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iO += AbstractC4896k.o(2, getClient());
        }
        if ((this.bitField0_ & 4) != 0) {
            iO += AbstractC4896k.o(3, getPlayer());
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iO;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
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

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasOrigin()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + getOrigin().hashCode();
        }
        if (hasClient()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getClient().hashCode();
        }
        if (hasPlayer()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getPlayer().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRNowPlayingPlayerPathProto.internal_static_NowPlayingPlayerPathProtobuf_fieldAccessorTable;
        fVar.c(NowPlayingPlayerPathProtobuf.class, Builder.class);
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
        return new NowPlayingPlayerPathProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.J(1, getOrigin());
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC4896k.J(2, getClient());
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC4896k.J(3, getPlayer());
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private NowPlayingPlayerPathProtobuf(I.b<?> bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(nowPlayingPlayerPathProtobuf);
    }

    public static NowPlayingPlayerPathProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static NowPlayingPlayerPathProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (NowPlayingPlayerPathProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static NowPlayingPlayerPathProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public NowPlayingPlayerPathProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    private NowPlayingPlayerPathProtobuf() {
        this.memoizedIsInitialized = (byte) -1;
    }

    public static NowPlayingPlayerPathProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static NowPlayingPlayerPathProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static NowPlayingPlayerPathProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static NowPlayingPlayerPathProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (NowPlayingPlayerPathProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static NowPlayingPlayerPathProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (NowPlayingPlayerPathProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static NowPlayingPlayerPathProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (NowPlayingPlayerPathProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static NowPlayingPlayerPathProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (NowPlayingPlayerPathProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
