package com.apple.android.music.remoteclient.generated;

import H4.b;
import com.google.protobuf.AbstractC4876a;
import com.google.protobuf.AbstractC4880c;
import com.google.protobuf.AbstractC4890h;
import com.google.protobuf.AbstractC4892i;
import com.google.protobuf.AbstractC4896k;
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
public final class VolumeControlAvailabilityProtobuf extends I implements VolumeControlAvailabilityProtobufOrBuilder {
    private static final VolumeControlAvailabilityProtobuf DEFAULT_INSTANCE = new VolumeControlAvailabilityProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<VolumeControlAvailabilityProtobuf> PARSER = new AbstractC4880c<VolumeControlAvailabilityProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public VolumeControlAvailabilityProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = VolumeControlAvailabilityProtobuf.newBuilder();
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
    public static final int VOLUMECAPABILITIES_FIELD_NUMBER = 2;
    public static final int VOLUMECONTROLAVAILABLE_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private int volumeCapabilities_;
    private boolean volumeControlAvailable_;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends I.b<Builder> implements VolumeControlAvailabilityProtobufOrBuilder {
        private int bitField0_;
        private int volumeCapabilities_;
        private boolean volumeControlAvailable_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(VolumeControlAvailabilityProtobuf volumeControlAvailabilityProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                volumeControlAvailabilityProtobuf.volumeControlAvailable_ = this.volumeControlAvailable_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                volumeControlAvailabilityProtobuf.volumeCapabilities_ = this.volumeCapabilities_;
                i10 |= 2;
            }
            volumeControlAvailabilityProtobuf.bitField0_ |= i10;
        }

        public static final C4908q.b getDescriptor() {
            return MRVolumeMessageProto.internal_static_VolumeControlAvailabilityProtobuf_descriptor;
        }

        public Builder clearVolumeCapabilities() {
            this.bitField0_ &= -3;
            this.volumeCapabilities_ = 0;
            onChanged();
            return this;
        }

        public Builder clearVolumeControlAvailable() {
            this.bitField0_ &= -2;
            this.volumeControlAvailable_ = false;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRVolumeMessageProto.internal_static_VolumeControlAvailabilityProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder
        public int getVolumeCapabilities() {
            return this.volumeCapabilities_;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder
        public boolean getVolumeControlAvailable() {
            return this.volumeControlAvailable_;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder
        public boolean hasVolumeCapabilities() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder
        public boolean hasVolumeControlAvailable() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRVolumeMessageProto.internal_static_VolumeControlAvailabilityProtobuf_fieldAccessorTable;
            fVar.c(VolumeControlAvailabilityProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setVolumeCapabilities(int i10) {
            this.volumeCapabilities_ = i10;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setVolumeControlAvailable(boolean z10) {
            this.volumeControlAvailable_ = z10;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public VolumeControlAvailabilityProtobuf build() {
            VolumeControlAvailabilityProtobuf volumeControlAvailabilityProtobufBuildPartial = buildPartial();
            if (volumeControlAvailabilityProtobufBuildPartial.isInitialized()) {
                return volumeControlAvailabilityProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) volumeControlAvailabilityProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public VolumeControlAvailabilityProtobuf buildPartial() {
            VolumeControlAvailabilityProtobuf volumeControlAvailabilityProtobuf = new VolumeControlAvailabilityProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(volumeControlAvailabilityProtobuf);
            }
            onBuilt();
            return volumeControlAvailabilityProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public VolumeControlAvailabilityProtobuf getDefaultInstanceForType() {
            return VolumeControlAvailabilityProtobuf.getDefaultInstance();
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

        private Builder(I.c cVar) {
            super(cVar);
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
            this.volumeControlAvailable_ = false;
            this.volumeCapabilities_ = 0;
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof VolumeControlAvailabilityProtobuf) {
                return mergeFrom((VolumeControlAvailabilityProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder mergeFrom(VolumeControlAvailabilityProtobuf volumeControlAvailabilityProtobuf) {
            if (volumeControlAvailabilityProtobuf == VolumeControlAvailabilityProtobuf.getDefaultInstance()) {
                return this;
            }
            if (volumeControlAvailabilityProtobuf.hasVolumeControlAvailable()) {
                setVolumeControlAvailable(volumeControlAvailabilityProtobuf.getVolumeControlAvailable());
            }
            if (volumeControlAvailabilityProtobuf.hasVolumeCapabilities()) {
                setVolumeCapabilities(volumeControlAvailabilityProtobuf.getVolumeCapabilities());
            }
            mo30mergeUnknownFields(volumeControlAvailabilityProtobuf.getUnknownFields());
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
                            if (iF == 8) {
                                this.volumeControlAvailable_ = abstractC4892i.l();
                                this.bitField0_ |= 1;
                            } else if (iF != 16) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                this.volumeCapabilities_ = abstractC4892i.t();
                                this.bitField0_ |= 2;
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

    public /* synthetic */ VolumeControlAvailabilityProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static VolumeControlAvailabilityProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRVolumeMessageProto.internal_static_VolumeControlAvailabilityProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static VolumeControlAvailabilityProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (VolumeControlAvailabilityProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static VolumeControlAvailabilityProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<VolumeControlAvailabilityProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VolumeControlAvailabilityProtobuf)) {
            return super.equals(obj);
        }
        VolumeControlAvailabilityProtobuf volumeControlAvailabilityProtobuf = (VolumeControlAvailabilityProtobuf) obj;
        if (hasVolumeControlAvailable() != volumeControlAvailabilityProtobuf.hasVolumeControlAvailable()) {
            return false;
        }
        if ((!hasVolumeControlAvailable() || getVolumeControlAvailable() == volumeControlAvailabilityProtobuf.getVolumeControlAvailable()) && hasVolumeCapabilities() == volumeControlAvailabilityProtobuf.hasVolumeCapabilities()) {
            return (!hasVolumeCapabilities() || getVolumeCapabilities() == volumeControlAvailabilityProtobuf.getVolumeCapabilities()) && getUnknownFields().equals(volumeControlAvailabilityProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<VolumeControlAvailabilityProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.bitField0_ & 1) != 0 ? AbstractC4896k.b(1) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iB += AbstractC4896k.k(2, this.volumeCapabilities_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iB;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder
    public int getVolumeCapabilities() {
        return this.volumeCapabilities_;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder
    public boolean getVolumeControlAvailable() {
        return this.volumeControlAvailable_;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder
    public boolean hasVolumeCapabilities() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder
    public boolean hasVolumeControlAvailable() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasVolumeControlAvailable()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + K.b(getVolumeControlAvailable());
        }
        if (hasVolumeCapabilities()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getVolumeCapabilities();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRVolumeMessageProto.internal_static_VolumeControlAvailabilityProtobuf_fieldAccessorTable;
        fVar.c(VolumeControlAvailabilityProtobuf.class, Builder.class);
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
        return new VolumeControlAvailabilityProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.x(1, this.volumeControlAvailable_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC4896k.H(2, this.volumeCapabilities_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private VolumeControlAvailabilityProtobuf(I.b<?> bVar) {
        super(bVar);
        this.volumeControlAvailable_ = false;
        this.volumeCapabilities_ = 0;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(VolumeControlAvailabilityProtobuf volumeControlAvailabilityProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(volumeControlAvailabilityProtobuf);
    }

    public static VolumeControlAvailabilityProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static VolumeControlAvailabilityProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (VolumeControlAvailabilityProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static VolumeControlAvailabilityProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public VolumeControlAvailabilityProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static VolumeControlAvailabilityProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static VolumeControlAvailabilityProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    private VolumeControlAvailabilityProtobuf() {
        this.volumeControlAvailable_ = false;
        this.volumeCapabilities_ = 0;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static VolumeControlAvailabilityProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static VolumeControlAvailabilityProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (VolumeControlAvailabilityProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static VolumeControlAvailabilityProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (VolumeControlAvailabilityProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static VolumeControlAvailabilityProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (VolumeControlAvailabilityProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static VolumeControlAvailabilityProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (VolumeControlAvailabilityProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
