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
public final class VolumeMutedDidChangeMessageProtobuf extends I implements VolumeMutedDidChangeMessageProtobufOrBuilder {
    public static final int ISMUTED_FIELD_NUMBER = 1;
    public static final int OUTPUTDEVICEUID_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private boolean isMuted_;
    private byte memoizedIsInitialized;
    private volatile Object outputDeviceUID_;
    private static final VolumeMutedDidChangeMessageProtobuf DEFAULT_INSTANCE = new VolumeMutedDidChangeMessageProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<VolumeMutedDidChangeMessageProtobuf> PARSER = new AbstractC4880c<VolumeMutedDidChangeMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.VolumeMutedDidChangeMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public VolumeMutedDidChangeMessageProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = VolumeMutedDidChangeMessageProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements VolumeMutedDidChangeMessageProtobufOrBuilder {
        private int bitField0_;
        private boolean isMuted_;
        private Object outputDeviceUID_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(VolumeMutedDidChangeMessageProtobuf volumeMutedDidChangeMessageProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                volumeMutedDidChangeMessageProtobuf.isMuted_ = this.isMuted_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                volumeMutedDidChangeMessageProtobuf.outputDeviceUID_ = this.outputDeviceUID_;
                i10 |= 2;
            }
            volumeMutedDidChangeMessageProtobuf.bitField0_ |= i10;
        }

        public static final C4908q.b getDescriptor() {
            return MRVolumeMessageProto.internal_static_VolumeMutedDidChangeMessageProtobuf_descriptor;
        }

        public Builder clearIsMuted() {
            this.bitField0_ &= -2;
            this.isMuted_ = false;
            onChanged();
            return this;
        }

        public Builder clearOutputDeviceUID() {
            this.outputDeviceUID_ = VolumeMutedDidChangeMessageProtobuf.getDefaultInstance().getOutputDeviceUID();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRVolumeMessageProto.internal_static_VolumeMutedDidChangeMessageProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeMutedDidChangeMessageProtobufOrBuilder
        public boolean getIsMuted() {
            return this.isMuted_;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeMutedDidChangeMessageProtobufOrBuilder
        public String getOutputDeviceUID() {
            Object obj = this.outputDeviceUID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.outputDeviceUID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeMutedDidChangeMessageProtobufOrBuilder
        public AbstractC4890h getOutputDeviceUIDBytes() {
            Object obj = this.outputDeviceUID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.outputDeviceUID_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeMutedDidChangeMessageProtobufOrBuilder
        public boolean hasIsMuted() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeMutedDidChangeMessageProtobufOrBuilder
        public boolean hasOutputDeviceUID() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRVolumeMessageProto.internal_static_VolumeMutedDidChangeMessageProtobuf_fieldAccessorTable;
            fVar.c(VolumeMutedDidChangeMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setIsMuted(boolean z10) {
            this.isMuted_ = z10;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setOutputDeviceUID(String str) {
            str.getClass();
            this.outputDeviceUID_ = str;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setOutputDeviceUIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.outputDeviceUID_ = abstractC4890h;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.outputDeviceUID_ = "";
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public VolumeMutedDidChangeMessageProtobuf build() {
            VolumeMutedDidChangeMessageProtobuf volumeMutedDidChangeMessageProtobufBuildPartial = buildPartial();
            if (volumeMutedDidChangeMessageProtobufBuildPartial.isInitialized()) {
                return volumeMutedDidChangeMessageProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) volumeMutedDidChangeMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public VolumeMutedDidChangeMessageProtobuf buildPartial() {
            VolumeMutedDidChangeMessageProtobuf volumeMutedDidChangeMessageProtobuf = new VolumeMutedDidChangeMessageProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(volumeMutedDidChangeMessageProtobuf);
            }
            onBuilt();
            return volumeMutedDidChangeMessageProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public VolumeMutedDidChangeMessageProtobuf getDefaultInstanceForType() {
            return VolumeMutedDidChangeMessageProtobuf.getDefaultInstance();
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
            this.outputDeviceUID_ = "";
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public Builder mo27clear() {
            super.mo27clear();
            this.bitField0_ = 0;
            this.isMuted_ = false;
            this.outputDeviceUID_ = "";
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof VolumeMutedDidChangeMessageProtobuf) {
                return mergeFrom((VolumeMutedDidChangeMessageProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder mergeFrom(VolumeMutedDidChangeMessageProtobuf volumeMutedDidChangeMessageProtobuf) {
            if (volumeMutedDidChangeMessageProtobuf == VolumeMutedDidChangeMessageProtobuf.getDefaultInstance()) {
                return this;
            }
            if (volumeMutedDidChangeMessageProtobuf.hasIsMuted()) {
                setIsMuted(volumeMutedDidChangeMessageProtobuf.getIsMuted());
            }
            if (volumeMutedDidChangeMessageProtobuf.hasOutputDeviceUID()) {
                this.outputDeviceUID_ = volumeMutedDidChangeMessageProtobuf.outputDeviceUID_;
                this.bitField0_ |= 2;
                onChanged();
            }
            mo30mergeUnknownFields(volumeMutedDidChangeMessageProtobuf.getUnknownFields());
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
                                this.isMuted_ = abstractC4892i.l();
                                this.bitField0_ |= 1;
                            } else if (iF != 18) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                this.outputDeviceUID_ = abstractC4892i.m();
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

    public /* synthetic */ VolumeMutedDidChangeMessageProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static VolumeMutedDidChangeMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRVolumeMessageProto.internal_static_VolumeMutedDidChangeMessageProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static VolumeMutedDidChangeMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (VolumeMutedDidChangeMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static VolumeMutedDidChangeMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<VolumeMutedDidChangeMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VolumeMutedDidChangeMessageProtobuf)) {
            return super.equals(obj);
        }
        VolumeMutedDidChangeMessageProtobuf volumeMutedDidChangeMessageProtobuf = (VolumeMutedDidChangeMessageProtobuf) obj;
        if (hasIsMuted() != volumeMutedDidChangeMessageProtobuf.hasIsMuted()) {
            return false;
        }
        if ((!hasIsMuted() || getIsMuted() == volumeMutedDidChangeMessageProtobuf.getIsMuted()) && hasOutputDeviceUID() == volumeMutedDidChangeMessageProtobuf.hasOutputDeviceUID()) {
            return (!hasOutputDeviceUID() || getOutputDeviceUID().equals(volumeMutedDidChangeMessageProtobuf.getOutputDeviceUID())) && getUnknownFields().equals(volumeMutedDidChangeMessageProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeMutedDidChangeMessageProtobufOrBuilder
    public boolean getIsMuted() {
        return this.isMuted_;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeMutedDidChangeMessageProtobufOrBuilder
    public String getOutputDeviceUID() {
        Object obj = this.outputDeviceUID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.outputDeviceUID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeMutedDidChangeMessageProtobufOrBuilder
    public AbstractC4890h getOutputDeviceUIDBytes() {
        Object obj = this.outputDeviceUID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.outputDeviceUID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<VolumeMutedDidChangeMessageProtobuf> getParserForType() {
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
            iB += I.computeStringSize(2, this.outputDeviceUID_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iB;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeMutedDidChangeMessageProtobufOrBuilder
    public boolean hasIsMuted() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeMutedDidChangeMessageProtobufOrBuilder
    public boolean hasOutputDeviceUID() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasIsMuted()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + K.b(getIsMuted());
        }
        if (hasOutputDeviceUID()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getOutputDeviceUID().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRVolumeMessageProto.internal_static_VolumeMutedDidChangeMessageProtobuf_fieldAccessorTable;
        fVar.c(VolumeMutedDidChangeMessageProtobuf.class, Builder.class);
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
        return new VolumeMutedDidChangeMessageProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.x(1, this.isMuted_);
        }
        if ((this.bitField0_ & 2) != 0) {
            I.writeString(abstractC4896k, 2, this.outputDeviceUID_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private VolumeMutedDidChangeMessageProtobuf(I.b<?> bVar) {
        super(bVar);
        this.isMuted_ = false;
        this.outputDeviceUID_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(VolumeMutedDidChangeMessageProtobuf volumeMutedDidChangeMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(volumeMutedDidChangeMessageProtobuf);
    }

    public static VolumeMutedDidChangeMessageProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static VolumeMutedDidChangeMessageProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (VolumeMutedDidChangeMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static VolumeMutedDidChangeMessageProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public VolumeMutedDidChangeMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static VolumeMutedDidChangeMessageProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static VolumeMutedDidChangeMessageProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    private VolumeMutedDidChangeMessageProtobuf() {
        this.isMuted_ = false;
        this.outputDeviceUID_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.outputDeviceUID_ = "";
    }

    public static VolumeMutedDidChangeMessageProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static VolumeMutedDidChangeMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (VolumeMutedDidChangeMessageProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static VolumeMutedDidChangeMessageProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (VolumeMutedDidChangeMessageProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static VolumeMutedDidChangeMessageProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (VolumeMutedDidChangeMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static VolumeMutedDidChangeMessageProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (VolumeMutedDidChangeMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
