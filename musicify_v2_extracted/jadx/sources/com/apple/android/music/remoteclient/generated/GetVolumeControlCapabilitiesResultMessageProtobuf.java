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
public final class GetVolumeControlCapabilitiesResultMessageProtobuf extends I implements GetVolumeControlCapabilitiesResultMessageProtobufOrBuilder {
    public static final int CAPABILITIES_FIELD_NUMBER = 1;
    private static final GetVolumeControlCapabilitiesResultMessageProtobuf DEFAULT_INSTANCE = new GetVolumeControlCapabilitiesResultMessageProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<GetVolumeControlCapabilitiesResultMessageProtobuf> PARSER = new AbstractC4880c<GetVolumeControlCapabilitiesResultMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public GetVolumeControlCapabilitiesResultMessageProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = GetVolumeControlCapabilitiesResultMessageProtobuf.newBuilder();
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
    private VolumeControlAvailabilityProtobuf capabilities_;
    private byte memoizedIsInitialized;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends I.b<Builder> implements GetVolumeControlCapabilitiesResultMessageProtobufOrBuilder {
        private int bitField0_;
        private C0<VolumeControlAvailabilityProtobuf, VolumeControlAvailabilityProtobuf.Builder, VolumeControlAvailabilityProtobufOrBuilder> capabilitiesBuilder_;
        private VolumeControlAvailabilityProtobuf capabilities_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(GetVolumeControlCapabilitiesResultMessageProtobuf getVolumeControlCapabilitiesResultMessageProtobuf) {
            int i10 = 1;
            if ((this.bitField0_ & 1) != 0) {
                C0<VolumeControlAvailabilityProtobuf, VolumeControlAvailabilityProtobuf.Builder, VolumeControlAvailabilityProtobufOrBuilder> c10 = this.capabilitiesBuilder_;
                getVolumeControlCapabilitiesResultMessageProtobuf.capabilities_ = c10 == null ? this.capabilities_ : (VolumeControlAvailabilityProtobuf) c10.b();
            } else {
                i10 = 0;
            }
            getVolumeControlCapabilitiesResultMessageProtobuf.bitField0_ |= i10;
        }

        private C0<VolumeControlAvailabilityProtobuf, VolumeControlAvailabilityProtobuf.Builder, VolumeControlAvailabilityProtobufOrBuilder> getCapabilitiesFieldBuilder() {
            if (this.capabilitiesBuilder_ == null) {
                this.capabilitiesBuilder_ = new C0<>(getCapabilities(), getParentForChildren(), isClean());
                this.capabilities_ = null;
            }
            return this.capabilitiesBuilder_;
        }

        public static final C4908q.b getDescriptor() {
            return MRVolumeMessageProto.internal_static_GetVolumeControlCapabilitiesResultMessageProtobuf_descriptor;
        }

        private void maybeForceBuilderInitialization() {
            if (I.alwaysUseFieldBuilders) {
                getCapabilitiesFieldBuilder();
            }
        }

        public Builder clearCapabilities() {
            this.bitField0_ &= -2;
            this.capabilities_ = null;
            C0<VolumeControlAvailabilityProtobuf, VolumeControlAvailabilityProtobuf.Builder, VolumeControlAvailabilityProtobufOrBuilder> c10 = this.capabilitiesBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.capabilitiesBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobufOrBuilder
        public VolumeControlAvailabilityProtobuf getCapabilities() {
            C0<VolumeControlAvailabilityProtobuf, VolumeControlAvailabilityProtobuf.Builder, VolumeControlAvailabilityProtobufOrBuilder> c10 = this.capabilitiesBuilder_;
            if (c10 != null) {
                return (VolumeControlAvailabilityProtobuf) c10.e();
            }
            VolumeControlAvailabilityProtobuf volumeControlAvailabilityProtobuf = this.capabilities_;
            return volumeControlAvailabilityProtobuf == null ? VolumeControlAvailabilityProtobuf.getDefaultInstance() : volumeControlAvailabilityProtobuf;
        }

        public VolumeControlAvailabilityProtobuf.Builder getCapabilitiesBuilder() {
            this.bitField0_ |= 1;
            onChanged();
            return (VolumeControlAvailabilityProtobuf.Builder) getCapabilitiesFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobufOrBuilder
        public VolumeControlAvailabilityProtobufOrBuilder getCapabilitiesOrBuilder() {
            C0<VolumeControlAvailabilityProtobuf, VolumeControlAvailabilityProtobuf.Builder, VolumeControlAvailabilityProtobufOrBuilder> c10 = this.capabilitiesBuilder_;
            if (c10 != null) {
                return (VolumeControlAvailabilityProtobufOrBuilder) c10.f();
            }
            VolumeControlAvailabilityProtobuf volumeControlAvailabilityProtobuf = this.capabilities_;
            return volumeControlAvailabilityProtobuf == null ? VolumeControlAvailabilityProtobuf.getDefaultInstance() : volumeControlAvailabilityProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRVolumeMessageProto.internal_static_GetVolumeControlCapabilitiesResultMessageProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobufOrBuilder
        public boolean hasCapabilities() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRVolumeMessageProto.internal_static_GetVolumeControlCapabilitiesResultMessageProtobuf_fieldAccessorTable;
            fVar.c(GetVolumeControlCapabilitiesResultMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeCapabilities(VolumeControlAvailabilityProtobuf volumeControlAvailabilityProtobuf) {
            VolumeControlAvailabilityProtobuf volumeControlAvailabilityProtobuf2;
            C0<VolumeControlAvailabilityProtobuf, VolumeControlAvailabilityProtobuf.Builder, VolumeControlAvailabilityProtobufOrBuilder> c10 = this.capabilitiesBuilder_;
            if (c10 != null) {
                c10.g(volumeControlAvailabilityProtobuf);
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
            C0<VolumeControlAvailabilityProtobuf, VolumeControlAvailabilityProtobuf.Builder, VolumeControlAvailabilityProtobufOrBuilder> c10 = this.capabilitiesBuilder_;
            if (c10 == null) {
                volumeControlAvailabilityProtobuf.getClass();
                this.capabilities_ = volumeControlAvailabilityProtobuf;
            } else {
                c10.i(volumeControlAvailabilityProtobuf);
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
        public GetVolumeControlCapabilitiesResultMessageProtobuf build() {
            GetVolumeControlCapabilitiesResultMessageProtobuf getVolumeControlCapabilitiesResultMessageProtobufBuildPartial = buildPartial();
            if (getVolumeControlCapabilitiesResultMessageProtobufBuildPartial.isInitialized()) {
                return getVolumeControlCapabilitiesResultMessageProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) getVolumeControlCapabilitiesResultMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public GetVolumeControlCapabilitiesResultMessageProtobuf buildPartial() {
            GetVolumeControlCapabilitiesResultMessageProtobuf getVolumeControlCapabilitiesResultMessageProtobuf = new GetVolumeControlCapabilitiesResultMessageProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(getVolumeControlCapabilitiesResultMessageProtobuf);
            }
            onBuilt();
            return getVolumeControlCapabilitiesResultMessageProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public GetVolumeControlCapabilitiesResultMessageProtobuf getDefaultInstanceForType() {
            return GetVolumeControlCapabilitiesResultMessageProtobuf.getDefaultInstance();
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
            this.capabilities_ = null;
            C0<VolumeControlAvailabilityProtobuf, VolumeControlAvailabilityProtobuf.Builder, VolumeControlAvailabilityProtobufOrBuilder> c10 = this.capabilitiesBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.capabilitiesBuilder_ = null;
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
            if (interfaceC4883d0 instanceof GetVolumeControlCapabilitiesResultMessageProtobuf) {
                return mergeFrom((GetVolumeControlCapabilitiesResultMessageProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setCapabilities(VolumeControlAvailabilityProtobuf.Builder builder) {
            C0<VolumeControlAvailabilityProtobuf, VolumeControlAvailabilityProtobuf.Builder, VolumeControlAvailabilityProtobufOrBuilder> c10 = this.capabilitiesBuilder_;
            if (c10 == null) {
                this.capabilities_ = builder.build();
            } else {
                c10.i(builder.build());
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
            mo30mergeUnknownFields(getVolumeControlCapabilitiesResultMessageProtobuf.getUnknownFields());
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
                                abstractC4892i.w(getCapabilitiesFieldBuilder().d(), c4919x);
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

    public /* synthetic */ GetVolumeControlCapabilitiesResultMessageProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static GetVolumeControlCapabilitiesResultMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRVolumeMessageProto.internal_static_GetVolumeControlCapabilitiesResultMessageProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static GetVolumeControlCapabilitiesResultMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (GetVolumeControlCapabilitiesResultMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static GetVolumeControlCapabilitiesResultMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<GetVolumeControlCapabilitiesResultMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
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

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<GetVolumeControlCapabilitiesResultMessageProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int serializedSize = getUnknownFields().getSerializedSize() + ((this.bitField0_ & 1) != 0 ? AbstractC4896k.o(1, getCapabilities()) : 0);
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobufOrBuilder
    public boolean hasCapabilities() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasCapabilities()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + getCapabilities().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRVolumeMessageProto.internal_static_GetVolumeControlCapabilitiesResultMessageProtobuf_fieldAccessorTable;
        fVar.c(GetVolumeControlCapabilitiesResultMessageProtobuf.class, Builder.class);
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
        return new GetVolumeControlCapabilitiesResultMessageProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.J(1, getCapabilities());
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private GetVolumeControlCapabilitiesResultMessageProtobuf(I.b<?> bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(GetVolumeControlCapabilitiesResultMessageProtobuf getVolumeControlCapabilitiesResultMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(getVolumeControlCapabilitiesResultMessageProtobuf);
    }

    public static GetVolumeControlCapabilitiesResultMessageProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static GetVolumeControlCapabilitiesResultMessageProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (GetVolumeControlCapabilitiesResultMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static GetVolumeControlCapabilitiesResultMessageProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public GetVolumeControlCapabilitiesResultMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    private GetVolumeControlCapabilitiesResultMessageProtobuf() {
        this.memoizedIsInitialized = (byte) -1;
    }

    public static GetVolumeControlCapabilitiesResultMessageProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static GetVolumeControlCapabilitiesResultMessageProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static GetVolumeControlCapabilitiesResultMessageProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static GetVolumeControlCapabilitiesResultMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (GetVolumeControlCapabilitiesResultMessageProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static GetVolumeControlCapabilitiesResultMessageProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (GetVolumeControlCapabilitiesResultMessageProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static GetVolumeControlCapabilitiesResultMessageProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (GetVolumeControlCapabilitiesResultMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static GetVolumeControlCapabilitiesResultMessageProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (GetVolumeControlCapabilitiesResultMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
