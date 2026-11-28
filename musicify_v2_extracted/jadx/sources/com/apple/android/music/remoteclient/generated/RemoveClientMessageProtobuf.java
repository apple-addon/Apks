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
public final class RemoveClientMessageProtobuf extends I implements RemoveClientMessageProtobufOrBuilder {
    public static final int CLIENT_FIELD_NUMBER = 1;
    private static final RemoveClientMessageProtobuf DEFAULT_INSTANCE = new RemoveClientMessageProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<RemoveClientMessageProtobuf> PARSER = new AbstractC4880c<RemoveClientMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.RemoveClientMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public RemoveClientMessageProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = RemoveClientMessageProtobuf.newBuilder();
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
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private NowPlayingClientProtobuf client_;
    private byte memoizedIsInitialized;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends I.b<Builder> implements RemoveClientMessageProtobufOrBuilder {
        private int bitField0_;
        private C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> clientBuilder_;
        private NowPlayingClientProtobuf client_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(RemoveClientMessageProtobuf removeClientMessageProtobuf) {
            int i10 = 1;
            if ((this.bitField0_ & 1) != 0) {
                C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> c10 = this.clientBuilder_;
                removeClientMessageProtobuf.client_ = c10 == null ? this.client_ : (NowPlayingClientProtobuf) c10.b();
            } else {
                i10 = 0;
            }
            removeClientMessageProtobuf.bitField0_ |= i10;
        }

        private C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> getClientFieldBuilder() {
            if (this.clientBuilder_ == null) {
                this.clientBuilder_ = new C0<>(getClient(), getParentForChildren(), isClean());
                this.client_ = null;
            }
            return this.clientBuilder_;
        }

        public static final C4908q.b getDescriptor() {
            return MRSetStateMessageProto.internal_static_RemoveClientMessageProtobuf_descriptor;
        }

        private void maybeForceBuilderInitialization() {
            if (I.alwaysUseFieldBuilders) {
                getClientFieldBuilder();
            }
        }

        public Builder clearClient() {
            this.bitField0_ &= -2;
            this.client_ = null;
            C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> c10 = this.clientBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.clientBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.RemoveClientMessageProtobufOrBuilder
        public NowPlayingClientProtobuf getClient() {
            C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> c10 = this.clientBuilder_;
            if (c10 != null) {
                return (NowPlayingClientProtobuf) c10.e();
            }
            NowPlayingClientProtobuf nowPlayingClientProtobuf = this.client_;
            return nowPlayingClientProtobuf == null ? NowPlayingClientProtobuf.getDefaultInstance() : nowPlayingClientProtobuf;
        }

        public NowPlayingClientProtobuf.Builder getClientBuilder() {
            this.bitField0_ |= 1;
            onChanged();
            return (NowPlayingClientProtobuf.Builder) getClientFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.RemoveClientMessageProtobufOrBuilder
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
            return MRSetStateMessageProto.internal_static_RemoveClientMessageProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.RemoveClientMessageProtobufOrBuilder
        public boolean hasClient() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRSetStateMessageProto.internal_static_RemoveClientMessageProtobuf_fieldAccessorTable;
            fVar.c(RemoveClientMessageProtobuf.class, Builder.class);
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
            } else if ((this.bitField0_ & 1) == 0 || (nowPlayingClientProtobuf2 = this.client_) == null || nowPlayingClientProtobuf2 == NowPlayingClientProtobuf.getDefaultInstance()) {
                this.client_ = nowPlayingClientProtobuf;
            } else {
                getClientBuilder().mergeFrom(nowPlayingClientProtobuf);
            }
            this.bitField0_ |= 1;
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
            this.bitField0_ |= 1;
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
        public RemoveClientMessageProtobuf build() {
            RemoveClientMessageProtobuf removeClientMessageProtobufBuildPartial = buildPartial();
            if (removeClientMessageProtobufBuildPartial.isInitialized()) {
                return removeClientMessageProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) removeClientMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public RemoveClientMessageProtobuf buildPartial() {
            RemoveClientMessageProtobuf removeClientMessageProtobuf = new RemoveClientMessageProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(removeClientMessageProtobuf);
            }
            onBuilt();
            return removeClientMessageProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public RemoveClientMessageProtobuf getDefaultInstanceForType() {
            return RemoveClientMessageProtobuf.getDefaultInstance();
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
            this.client_ = null;
            C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> c10 = this.clientBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.clientBuilder_ = null;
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
            if (interfaceC4883d0 instanceof RemoveClientMessageProtobuf) {
                return mergeFrom((RemoveClientMessageProtobuf) interfaceC4883d0);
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
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder mergeFrom(RemoveClientMessageProtobuf removeClientMessageProtobuf) {
            if (removeClientMessageProtobuf == RemoveClientMessageProtobuf.getDefaultInstance()) {
                return this;
            }
            if (removeClientMessageProtobuf.hasClient()) {
                mergeClient(removeClientMessageProtobuf.getClient());
            }
            mo30mergeUnknownFields(removeClientMessageProtobuf.getUnknownFields());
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
                            if (iF != 10) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                abstractC4892i.w(getClientFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 1;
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

    public /* synthetic */ RemoveClientMessageProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static RemoveClientMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRSetStateMessageProto.internal_static_RemoveClientMessageProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static RemoveClientMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (RemoveClientMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static RemoveClientMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<RemoveClientMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RemoveClientMessageProtobuf)) {
            return super.equals(obj);
        }
        RemoveClientMessageProtobuf removeClientMessageProtobuf = (RemoveClientMessageProtobuf) obj;
        if (hasClient() != removeClientMessageProtobuf.hasClient()) {
            return false;
        }
        return (!hasClient() || getClient().equals(removeClientMessageProtobuf.getClient())) && getUnknownFields().equals(removeClientMessageProtobuf.getUnknownFields());
    }

    @Override // com.apple.android.music.remoteclient.generated.RemoveClientMessageProtobufOrBuilder
    public NowPlayingClientProtobuf getClient() {
        NowPlayingClientProtobuf nowPlayingClientProtobuf = this.client_;
        return nowPlayingClientProtobuf == null ? NowPlayingClientProtobuf.getDefaultInstance() : nowPlayingClientProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.RemoveClientMessageProtobufOrBuilder
    public NowPlayingClientProtobufOrBuilder getClientOrBuilder() {
        NowPlayingClientProtobuf nowPlayingClientProtobuf = this.client_;
        return nowPlayingClientProtobuf == null ? NowPlayingClientProtobuf.getDefaultInstance() : nowPlayingClientProtobuf;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<RemoveClientMessageProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int serializedSize = getUnknownFields().getSerializedSize() + ((this.bitField0_ & 1) != 0 ? AbstractC4896k.o(1, getClient()) : 0);
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.RemoveClientMessageProtobufOrBuilder
    public boolean hasClient() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasClient()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + getClient().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRSetStateMessageProto.internal_static_RemoveClientMessageProtobuf_fieldAccessorTable;
        fVar.c(RemoveClientMessageProtobuf.class, Builder.class);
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
        return new RemoveClientMessageProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.J(1, getClient());
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private RemoveClientMessageProtobuf(I.b<?> bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(RemoveClientMessageProtobuf removeClientMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(removeClientMessageProtobuf);
    }

    public static RemoveClientMessageProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static RemoveClientMessageProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (RemoveClientMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static RemoveClientMessageProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public RemoveClientMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    private RemoveClientMessageProtobuf() {
        this.memoizedIsInitialized = (byte) -1;
    }

    public static RemoveClientMessageProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static RemoveClientMessageProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static RemoveClientMessageProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static RemoveClientMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (RemoveClientMessageProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static RemoveClientMessageProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (RemoveClientMessageProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static RemoveClientMessageProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (RemoveClientMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static RemoveClientMessageProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (RemoveClientMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
