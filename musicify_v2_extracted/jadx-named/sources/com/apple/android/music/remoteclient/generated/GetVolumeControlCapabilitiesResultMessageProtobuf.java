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
public final class GetVolumeControlCapabilitiesResultMessageProtobuf extends AbstractC17945I implements GetVolumeControlCapabilitiesResultMessageProtobufOrBuilder {
    public static final int CAPABILITIES_FIELD_NUMBER = 1;
    private static final GetVolumeControlCapabilitiesResultMessageProtobuf DEFAULT_INSTANCE = new GetVolumeControlCapabilitiesResultMessageProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<GetVolumeControlCapabilitiesResultMessageProtobuf> PARSER = new AbstractC17979c<GetVolumeControlCapabilitiesResultMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public GetVolumeControlCapabilitiesResultMessageProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = GetVolumeControlCapabilitiesResultMessageProtobuf.newBuilder();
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
    private VolumeControlAvailabilityProtobuf capabilities_;
    private byte memoizedIsInitialized;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends AbstractC17945I.b<Builder> implements GetVolumeControlCapabilitiesResultMessageProtobufOrBuilder {
        private int bitField0_;
        private C17934C0<VolumeControlAvailabilityProtobuf, VolumeControlAvailabilityProtobuf.Builder, VolumeControlAvailabilityProtobufOrBuilder> capabilitiesBuilder_;
        private VolumeControlAvailabilityProtobuf capabilities_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(GetVolumeControlCapabilitiesResultMessageProtobuf getVolumeControlCapabilitiesResultMessageProtobuf) {
            int i10 = 1;
            if ((this.bitField0_ & 1) != 0) {
                C17934C0<VolumeControlAvailabilityProtobuf, VolumeControlAvailabilityProtobuf.Builder, VolumeControlAvailabilityProtobufOrBuilder> c17934c0 = this.capabilitiesBuilder_;
                getVolumeControlCapabilitiesResultMessageProtobuf.capabilities_ = c17934c0 == null ? this.capabilities_ : (VolumeControlAvailabilityProtobuf) c17934c0.m23146b();
            } else {
                i10 = 0;
            }
            getVolumeControlCapabilitiesResultMessageProtobuf.bitField0_ |= i10;
        }

        private C17934C0<VolumeControlAvailabilityProtobuf, VolumeControlAvailabilityProtobuf.Builder, VolumeControlAvailabilityProtobufOrBuilder> getCapabilitiesFieldBuilder() {
            if (this.capabilitiesBuilder_ == null) {
                this.capabilitiesBuilder_ = new C17934C0<>(getCapabilities(), getParentForChildren(), isClean());
                this.capabilities_ = null;
            }
            return this.capabilitiesBuilder_;
        }

        public static final C18007q.b getDescriptor() {
            return MRVolumeMessageProto.f49667xcb0aa48b;
        }

        private void maybeForceBuilderInitialization() {
            if (AbstractC17945I.alwaysUseFieldBuilders) {
                getCapabilitiesFieldBuilder();
            }
        }

        public Builder clearCapabilities() {
            this.bitField0_ &= -2;
            this.capabilities_ = null;
            C17934C0<VolumeControlAvailabilityProtobuf, VolumeControlAvailabilityProtobuf.Builder, VolumeControlAvailabilityProtobufOrBuilder> c17934c0 = this.capabilitiesBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.capabilitiesBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobufOrBuilder
        public VolumeControlAvailabilityProtobuf getCapabilities() {
            C17934C0<VolumeControlAvailabilityProtobuf, VolumeControlAvailabilityProtobuf.Builder, VolumeControlAvailabilityProtobufOrBuilder> c17934c0 = this.capabilitiesBuilder_;
            if (c17934c0 != null) {
                return (VolumeControlAvailabilityProtobuf) c17934c0.m23149e();
            }
            VolumeControlAvailabilityProtobuf volumeControlAvailabilityProtobuf = this.capabilities_;
            return volumeControlAvailabilityProtobuf == null ? VolumeControlAvailabilityProtobuf.getDefaultInstance() : volumeControlAvailabilityProtobuf;
        }

        public VolumeControlAvailabilityProtobuf.Builder getCapabilitiesBuilder() {
            this.bitField0_ |= 1;
            onChanged();
            return (VolumeControlAvailabilityProtobuf.Builder) getCapabilitiesFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobufOrBuilder
        public VolumeControlAvailabilityProtobufOrBuilder getCapabilitiesOrBuilder() {
            C17934C0<VolumeControlAvailabilityProtobuf, VolumeControlAvailabilityProtobuf.Builder, VolumeControlAvailabilityProtobufOrBuilder> c17934c0 = this.capabilitiesBuilder_;
            if (c17934c0 != null) {
                return (VolumeControlAvailabilityProtobufOrBuilder) c17934c0.m23150f();
            }
            VolumeControlAvailabilityProtobuf volumeControlAvailabilityProtobuf = this.capabilities_;
            return volumeControlAvailabilityProtobuf == null ? VolumeControlAvailabilityProtobuf.getDefaultInstance() : volumeControlAvailabilityProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRVolumeMessageProto.f49667xcb0aa48b;
        }

        @Override // com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobufOrBuilder
        public boolean hasCapabilities() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRVolumeMessageProto.f49668x9cbe1009;
            fVar.m23256c(GetVolumeControlCapabilitiesResultMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeCapabilities(VolumeControlAvailabilityProtobuf volumeControlAvailabilityProtobuf) {
            VolumeControlAvailabilityProtobuf volumeControlAvailabilityProtobuf2;
            C17934C0<VolumeControlAvailabilityProtobuf, VolumeControlAvailabilityProtobuf.Builder, VolumeControlAvailabilityProtobufOrBuilder> c17934c0 = this.capabilitiesBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(volumeControlAvailabilityProtobuf);
            } else if ((this.bitField0_ & 1) == 0 || (volumeControlAvailabilityProtobuf2 = this.capabilities_) == null || volumeControlAvailabilityProtobuf2 == VolumeControlAvailabilityProtobuf.getDefaultInstance()) {
                this.capabilities_ = volumeControlAvailabilityProtobuf;
            } else {
                getCapabilitiesBuilder().mergeFrom(volumeControlAvailabilityProtobuf);
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setCapabilities(VolumeControlAvailabilityProtobuf volumeControlAvailabilityProtobuf) {
            C17934C0<VolumeControlAvailabilityProtobuf, VolumeControlAvailabilityProtobuf.Builder, VolumeControlAvailabilityProtobufOrBuilder> c17934c0 = this.capabilitiesBuilder_;
            if (c17934c0 == null) {
                volumeControlAvailabilityProtobuf.getClass();
                this.capabilities_ = volumeControlAvailabilityProtobuf;
            } else {
                c17934c0.m23153i(volumeControlAvailabilityProtobuf);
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
        public GetVolumeControlCapabilitiesResultMessageProtobuf build() {
            GetVolumeControlCapabilitiesResultMessageProtobuf getVolumeControlCapabilitiesResultMessageProtobufBuildPartial = buildPartial();
            if (getVolumeControlCapabilitiesResultMessageProtobufBuildPartial.isInitialized()) {
                return getVolumeControlCapabilitiesResultMessageProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) getVolumeControlCapabilitiesResultMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public GetVolumeControlCapabilitiesResultMessageProtobuf buildPartial() {
            GetVolumeControlCapabilitiesResultMessageProtobuf getVolumeControlCapabilitiesResultMessageProtobuf = new GetVolumeControlCapabilitiesResultMessageProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(getVolumeControlCapabilitiesResultMessageProtobuf);
            }
            onBuilt();
            return getVolumeControlCapabilitiesResultMessageProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public GetVolumeControlCapabilitiesResultMessageProtobuf getDefaultInstanceForType() {
            return GetVolumeControlCapabilitiesResultMessageProtobuf.getDefaultInstance();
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
            this.capabilities_ = null;
            C17934C0<VolumeControlAvailabilityProtobuf, VolumeControlAvailabilityProtobuf.Builder, VolumeControlAvailabilityProtobufOrBuilder> c17934c0 = this.capabilitiesBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.capabilitiesBuilder_ = null;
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
            if (interfaceC17982d0 instanceof GetVolumeControlCapabilitiesResultMessageProtobuf) {
                return mergeFrom((GetVolumeControlCapabilitiesResultMessageProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setCapabilities(VolumeControlAvailabilityProtobuf.Builder builder) {
            C17934C0<VolumeControlAvailabilityProtobuf, VolumeControlAvailabilityProtobuf.Builder, VolumeControlAvailabilityProtobufOrBuilder> c17934c0 = this.capabilitiesBuilder_;
            if (c17934c0 == null) {
                this.capabilities_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder mergeFrom(GetVolumeControlCapabilitiesResultMessageProtobuf getVolumeControlCapabilitiesResultMessageProtobuf) {
            if (getVolumeControlCapabilitiesResultMessageProtobuf == GetVolumeControlCapabilitiesResultMessageProtobuf.getDefaultInstance()) {
                return this;
            }
            if (getVolumeControlCapabilitiesResultMessageProtobuf.hasCapabilities()) {
                mergeCapabilities(getVolumeControlCapabilitiesResultMessageProtobuf.getCapabilities());
            }
            mo32335mergeUnknownFields(getVolumeControlCapabilitiesResultMessageProtobuf.getUnknownFields());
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
                                abstractC17991i.mo23483w(getCapabilitiesFieldBuilder().m23148d(), c18021x);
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

    public /* synthetic */ GetVolumeControlCapabilitiesResultMessageProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static GetVolumeControlCapabilitiesResultMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRVolumeMessageProto.f49667xcb0aa48b;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static GetVolumeControlCapabilitiesResultMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (GetVolumeControlCapabilitiesResultMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static GetVolumeControlCapabilitiesResultMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<GetVolumeControlCapabilitiesResultMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetVolumeControlCapabilitiesResultMessageProtobuf)) {
            return super.equals(obj);
        }
        GetVolumeControlCapabilitiesResultMessageProtobuf getVolumeControlCapabilitiesResultMessageProtobuf = (GetVolumeControlCapabilitiesResultMessageProtobuf) obj;
        if (hasCapabilities() != getVolumeControlCapabilitiesResultMessageProtobuf.hasCapabilities()) {
            return false;
        }
        return (!hasCapabilities() || getCapabilities().equals(getVolumeControlCapabilitiesResultMessageProtobuf.getCapabilities())) && getUnknownFields().equals(getVolumeControlCapabilitiesResultMessageProtobuf.getUnknownFields());
    }

    @Override // com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobufOrBuilder
    public VolumeControlAvailabilityProtobuf getCapabilities() {
        VolumeControlAvailabilityProtobuf volumeControlAvailabilityProtobuf = this.capabilities_;
        return volumeControlAvailabilityProtobuf == null ? VolumeControlAvailabilityProtobuf.getDefaultInstance() : volumeControlAvailabilityProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobufOrBuilder
    public VolumeControlAvailabilityProtobufOrBuilder getCapabilitiesOrBuilder() {
        VolumeControlAvailabilityProtobuf volumeControlAvailabilityProtobuf = this.capabilities_;
        return volumeControlAvailabilityProtobuf == null ? VolumeControlAvailabilityProtobuf.getDefaultInstance() : volumeControlAvailabilityProtobuf;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<GetVolumeControlCapabilitiesResultMessageProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int serializedSize = getUnknownFields().getSerializedSize() + ((this.bitField0_ & 1) != 0 ? AbstractC17995k.m23572o(1, getCapabilities()) : 0);
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobufOrBuilder
    public boolean hasCapabilities() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasCapabilities()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getCapabilities().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRVolumeMessageProto.f49668x9cbe1009;
        fVar.m23256c(GetVolumeControlCapabilitiesResultMessageProtobuf.class, Builder.class);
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
        return new GetVolumeControlCapabilitiesResultMessageProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23588J(1, getCapabilities());
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private GetVolumeControlCapabilitiesResultMessageProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(GetVolumeControlCapabilitiesResultMessageProtobuf getVolumeControlCapabilitiesResultMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(getVolumeControlCapabilitiesResultMessageProtobuf);
    }

    public static GetVolumeControlCapabilitiesResultMessageProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static GetVolumeControlCapabilitiesResultMessageProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (GetVolumeControlCapabilitiesResultMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static GetVolumeControlCapabilitiesResultMessageProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public GetVolumeControlCapabilitiesResultMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    private GetVolumeControlCapabilitiesResultMessageProtobuf() {
        this.memoizedIsInitialized = (byte) -1;
    }

    public static GetVolumeControlCapabilitiesResultMessageProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static GetVolumeControlCapabilitiesResultMessageProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static GetVolumeControlCapabilitiesResultMessageProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static GetVolumeControlCapabilitiesResultMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (GetVolumeControlCapabilitiesResultMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static GetVolumeControlCapabilitiesResultMessageProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (GetVolumeControlCapabilitiesResultMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static GetVolumeControlCapabilitiesResultMessageProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (GetVolumeControlCapabilitiesResultMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static GetVolumeControlCapabilitiesResultMessageProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (GetVolumeControlCapabilitiesResultMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
