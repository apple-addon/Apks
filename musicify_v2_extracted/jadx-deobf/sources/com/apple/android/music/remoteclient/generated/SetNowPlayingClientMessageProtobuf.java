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
public final class SetNowPlayingClientMessageProtobuf extends AbstractC17945I implements SetNowPlayingClientMessageProtobufOrBuilder {
    public static final int CLIENT_FIELD_NUMBER = 1;
    private static final SetNowPlayingClientMessageProtobuf DEFAULT_INSTANCE = new SetNowPlayingClientMessageProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<SetNowPlayingClientMessageProtobuf> PARSER = new AbstractC17979c<SetNowPlayingClientMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.SetNowPlayingClientMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public SetNowPlayingClientMessageProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = SetNowPlayingClientMessageProtobuf.newBuilder();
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
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private NowPlayingClientProtobuf client_;
    private byte memoizedIsInitialized;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends AbstractC17945I.b<Builder> implements SetNowPlayingClientMessageProtobufOrBuilder {
        private int bitField0_;
        private C17934C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> clientBuilder_;
        private NowPlayingClientProtobuf client_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(SetNowPlayingClientMessageProtobuf setNowPlayingClientMessageProtobuf) {
            int i10 = 1;
            if ((this.bitField0_ & 1) != 0) {
                C17934C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> c17934c0 = this.clientBuilder_;
                setNowPlayingClientMessageProtobuf.client_ = c17934c0 == null ? this.client_ : (NowPlayingClientProtobuf) c17934c0.m23146b();
            } else {
                i10 = 0;
            }
            setNowPlayingClientMessageProtobuf.bitField0_ |= i10;
        }

        private C17934C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> getClientFieldBuilder() {
            if (this.clientBuilder_ == null) {
                this.clientBuilder_ = new C17934C0<>(getClient(), getParentForChildren(), isClean());
                this.client_ = null;
            }
            return this.clientBuilder_;
        }

        public static final C18007q.b getDescriptor() {
            return MRSetStateMessageProto.internal_static_SetNowPlayingClientMessageProtobuf_descriptor;
        }

        private void maybeForceBuilderInitialization() {
            if (AbstractC17945I.alwaysUseFieldBuilders) {
                getClientFieldBuilder();
            }
        }

        public Builder clearClient() {
            this.bitField0_ &= -2;
            this.client_ = null;
            C17934C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> c17934c0 = this.clientBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.clientBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetNowPlayingClientMessageProtobufOrBuilder
        public NowPlayingClientProtobuf getClient() {
            C17934C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> c17934c0 = this.clientBuilder_;
            if (c17934c0 != null) {
                return (NowPlayingClientProtobuf) c17934c0.m23149e();
            }
            NowPlayingClientProtobuf nowPlayingClientProtobuf = this.client_;
            return nowPlayingClientProtobuf == null ? NowPlayingClientProtobuf.getDefaultInstance() : nowPlayingClientProtobuf;
        }

        public NowPlayingClientProtobuf.Builder getClientBuilder() {
            this.bitField0_ |= 1;
            onChanged();
            return (NowPlayingClientProtobuf.Builder) getClientFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SetNowPlayingClientMessageProtobufOrBuilder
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
            return MRSetStateMessageProto.internal_static_SetNowPlayingClientMessageProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetNowPlayingClientMessageProtobufOrBuilder
        public boolean hasClient() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRSetStateMessageProto.f49660x54624c70;
            fVar.m23256c(SetNowPlayingClientMessageProtobuf.class, Builder.class);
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
            C17934C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> c17934c0 = this.clientBuilder_;
            if (c17934c0 == null) {
                nowPlayingClientProtobuf.getClass();
                this.client_ = nowPlayingClientProtobuf;
            } else {
                c17934c0.m23153i(nowPlayingClientProtobuf);
            }
            this.bitField0_ |= 1;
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
        public SetNowPlayingClientMessageProtobuf build() {
            SetNowPlayingClientMessageProtobuf setNowPlayingClientMessageProtobufBuildPartial = buildPartial();
            if (setNowPlayingClientMessageProtobufBuildPartial.isInitialized()) {
                return setNowPlayingClientMessageProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) setNowPlayingClientMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public SetNowPlayingClientMessageProtobuf buildPartial() {
            SetNowPlayingClientMessageProtobuf setNowPlayingClientMessageProtobuf = new SetNowPlayingClientMessageProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(setNowPlayingClientMessageProtobuf);
            }
            onBuilt();
            return setNowPlayingClientMessageProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public SetNowPlayingClientMessageProtobuf getDefaultInstanceForType() {
            return SetNowPlayingClientMessageProtobuf.getDefaultInstance();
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
            this.client_ = null;
            C17934C0<NowPlayingClientProtobuf, NowPlayingClientProtobuf.Builder, NowPlayingClientProtobufOrBuilder> c17934c0 = this.clientBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.clientBuilder_ = null;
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
            if (interfaceC17982d0 instanceof SetNowPlayingClientMessageProtobuf) {
                return mergeFrom((SetNowPlayingClientMessageProtobuf) interfaceC17982d0);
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
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder mergeFrom(SetNowPlayingClientMessageProtobuf setNowPlayingClientMessageProtobuf) {
            if (setNowPlayingClientMessageProtobuf == SetNowPlayingClientMessageProtobuf.getDefaultInstance()) {
                return this;
            }
            if (setNowPlayingClientMessageProtobuf.hasClient()) {
                mergeClient(setNowPlayingClientMessageProtobuf.getClient());
            }
            mo32335mergeUnknownFields(setNowPlayingClientMessageProtobuf.getUnknownFields());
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
                            if (iMo23461F != 10) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                abstractC17991i.mo23483w(getClientFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 1;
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

    public /* synthetic */ SetNowPlayingClientMessageProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static SetNowPlayingClientMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRSetStateMessageProto.internal_static_SetNowPlayingClientMessageProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static SetNowPlayingClientMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SetNowPlayingClientMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SetNowPlayingClientMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<SetNowPlayingClientMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SetNowPlayingClientMessageProtobuf)) {
            return super.equals(obj);
        }
        SetNowPlayingClientMessageProtobuf setNowPlayingClientMessageProtobuf = (SetNowPlayingClientMessageProtobuf) obj;
        if (hasClient() != setNowPlayingClientMessageProtobuf.hasClient()) {
            return false;
        }
        return (!hasClient() || getClient().equals(setNowPlayingClientMessageProtobuf.getClient())) && getUnknownFields().equals(setNowPlayingClientMessageProtobuf.getUnknownFields());
    }

    @Override // com.apple.android.music.remoteclient.generated.SetNowPlayingClientMessageProtobufOrBuilder
    public NowPlayingClientProtobuf getClient() {
        NowPlayingClientProtobuf nowPlayingClientProtobuf = this.client_;
        return nowPlayingClientProtobuf == null ? NowPlayingClientProtobuf.getDefaultInstance() : nowPlayingClientProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetNowPlayingClientMessageProtobufOrBuilder
    public NowPlayingClientProtobufOrBuilder getClientOrBuilder() {
        NowPlayingClientProtobuf nowPlayingClientProtobuf = this.client_;
        return nowPlayingClientProtobuf == null ? NowPlayingClientProtobuf.getDefaultInstance() : nowPlayingClientProtobuf;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<SetNowPlayingClientMessageProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int serializedSize = getUnknownFields().getSerializedSize() + ((this.bitField0_ & 1) != 0 ? AbstractC17995k.m23572o(1, getClient()) : 0);
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetNowPlayingClientMessageProtobufOrBuilder
    public boolean hasClient() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasClient()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getClient().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRSetStateMessageProto.f49660x54624c70;
        fVar.m23256c(SetNowPlayingClientMessageProtobuf.class, Builder.class);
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
        return new SetNowPlayingClientMessageProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23588J(1, getClient());
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private SetNowPlayingClientMessageProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(SetNowPlayingClientMessageProtobuf setNowPlayingClientMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(setNowPlayingClientMessageProtobuf);
    }

    public static SetNowPlayingClientMessageProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static SetNowPlayingClientMessageProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (SetNowPlayingClientMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static SetNowPlayingClientMessageProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public SetNowPlayingClientMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    private SetNowPlayingClientMessageProtobuf() {
        this.memoizedIsInitialized = (byte) -1;
    }

    public static SetNowPlayingClientMessageProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static SetNowPlayingClientMessageProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static SetNowPlayingClientMessageProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static SetNowPlayingClientMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (SetNowPlayingClientMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static SetNowPlayingClientMessageProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (SetNowPlayingClientMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static SetNowPlayingClientMessageProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (SetNowPlayingClientMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static SetNowPlayingClientMessageProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (SetNowPlayingClientMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
