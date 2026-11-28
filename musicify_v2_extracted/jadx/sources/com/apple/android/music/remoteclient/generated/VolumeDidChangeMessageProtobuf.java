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
public final class VolumeDidChangeMessageProtobuf extends I implements VolumeDidChangeMessageProtobufOrBuilder {
    public static final int ENDPOINTUID_FIELD_NUMBER = 2;
    public static final int OUTPUTDEVICEUID_FIELD_NUMBER = 3;
    public static final int VOLUME_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private volatile Object endpointUID_;
    private byte memoizedIsInitialized;
    private volatile Object outputDeviceUID_;
    private float volume_;
    private static final VolumeDidChangeMessageProtobuf DEFAULT_INSTANCE = new VolumeDidChangeMessageProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<VolumeDidChangeMessageProtobuf> PARSER = new AbstractC4880c<VolumeDidChangeMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public VolumeDidChangeMessageProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = VolumeDidChangeMessageProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements VolumeDidChangeMessageProtobufOrBuilder {
        private int bitField0_;
        private Object endpointUID_;
        private Object outputDeviceUID_;
        private float volume_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(VolumeDidChangeMessageProtobuf volumeDidChangeMessageProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                volumeDidChangeMessageProtobuf.volume_ = this.volume_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                volumeDidChangeMessageProtobuf.endpointUID_ = this.endpointUID_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                volumeDidChangeMessageProtobuf.outputDeviceUID_ = this.outputDeviceUID_;
                i10 |= 4;
            }
            volumeDidChangeMessageProtobuf.bitField0_ |= i10;
        }

        public static final C4908q.b getDescriptor() {
            return MRVolumeMessageProto.internal_static_VolumeDidChangeMessageProtobuf_descriptor;
        }

        public Builder clearEndpointUID() {
            this.endpointUID_ = VolumeDidChangeMessageProtobuf.getDefaultInstance().getEndpointUID();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        public Builder clearOutputDeviceUID() {
            this.outputDeviceUID_ = VolumeDidChangeMessageProtobuf.getDefaultInstance().getOutputDeviceUID();
            this.bitField0_ &= -5;
            onChanged();
            return this;
        }

        public Builder clearVolume() {
            this.bitField0_ &= -2;
            this.volume_ = 0.0f;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRVolumeMessageProto.internal_static_VolumeDidChangeMessageProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
        public String getEndpointUID() {
            Object obj = this.endpointUID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.endpointUID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
        public AbstractC4890h getEndpointUIDBytes() {
            Object obj = this.endpointUID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.endpointUID_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
        public AbstractC4890h getOutputDeviceUIDBytes() {
            Object obj = this.outputDeviceUID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.outputDeviceUID_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
        public float getVolume() {
            return this.volume_;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
        public boolean hasEndpointUID() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
        public boolean hasOutputDeviceUID() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
        public boolean hasVolume() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRVolumeMessageProto.internal_static_VolumeDidChangeMessageProtobuf_fieldAccessorTable;
            fVar.c(VolumeDidChangeMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setEndpointUID(String str) {
            str.getClass();
            this.endpointUID_ = str;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setEndpointUIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.endpointUID_ = abstractC4890h;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setOutputDeviceUID(String str) {
            str.getClass();
            this.outputDeviceUID_ = str;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setOutputDeviceUIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.outputDeviceUID_ = abstractC4890h;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setVolume(float f10) {
            this.volume_ = f10;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.endpointUID_ = "";
            this.outputDeviceUID_ = "";
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public VolumeDidChangeMessageProtobuf build() {
            VolumeDidChangeMessageProtobuf volumeDidChangeMessageProtobufBuildPartial = buildPartial();
            if (volumeDidChangeMessageProtobufBuildPartial.isInitialized()) {
                return volumeDidChangeMessageProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) volumeDidChangeMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public VolumeDidChangeMessageProtobuf buildPartial() {
            VolumeDidChangeMessageProtobuf volumeDidChangeMessageProtobuf = new VolumeDidChangeMessageProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(volumeDidChangeMessageProtobuf);
            }
            onBuilt();
            return volumeDidChangeMessageProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public VolumeDidChangeMessageProtobuf getDefaultInstanceForType() {
            return VolumeDidChangeMessageProtobuf.getDefaultInstance();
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

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public Builder mo27clear() {
            super.mo27clear();
            this.bitField0_ = 0;
            this.volume_ = 0.0f;
            this.endpointUID_ = "";
            this.outputDeviceUID_ = "";
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.endpointUID_ = "";
            this.outputDeviceUID_ = "";
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof VolumeDidChangeMessageProtobuf) {
                return mergeFrom((VolumeDidChangeMessageProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder mergeFrom(VolumeDidChangeMessageProtobuf volumeDidChangeMessageProtobuf) {
            if (volumeDidChangeMessageProtobuf == VolumeDidChangeMessageProtobuf.getDefaultInstance()) {
                return this;
            }
            if (volumeDidChangeMessageProtobuf.hasVolume()) {
                setVolume(volumeDidChangeMessageProtobuf.getVolume());
            }
            if (volumeDidChangeMessageProtobuf.hasEndpointUID()) {
                this.endpointUID_ = volumeDidChangeMessageProtobuf.endpointUID_;
                this.bitField0_ |= 2;
                onChanged();
            }
            if (volumeDidChangeMessageProtobuf.hasOutputDeviceUID()) {
                this.outputDeviceUID_ = volumeDidChangeMessageProtobuf.outputDeviceUID_;
                this.bitField0_ |= 4;
                onChanged();
            }
            mo30mergeUnknownFields(volumeDidChangeMessageProtobuf.getUnknownFields());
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
                            if (iF == 13) {
                                this.volume_ = abstractC4892i.r();
                                this.bitField0_ |= 1;
                            } else if (iF == 18) {
                                this.endpointUID_ = abstractC4892i.m();
                                this.bitField0_ |= 2;
                            } else if (iF != 26) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                this.outputDeviceUID_ = abstractC4892i.m();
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

    public /* synthetic */ VolumeDidChangeMessageProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static VolumeDidChangeMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRVolumeMessageProto.internal_static_VolumeDidChangeMessageProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static VolumeDidChangeMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (VolumeDidChangeMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static VolumeDidChangeMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<VolumeDidChangeMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VolumeDidChangeMessageProtobuf)) {
            return super.equals(obj);
        }
        VolumeDidChangeMessageProtobuf volumeDidChangeMessageProtobuf = (VolumeDidChangeMessageProtobuf) obj;
        if (hasVolume() != volumeDidChangeMessageProtobuf.hasVolume()) {
            return false;
        }
        if ((hasVolume() && Float.floatToIntBits(getVolume()) != Float.floatToIntBits(volumeDidChangeMessageProtobuf.getVolume())) || hasEndpointUID() != volumeDidChangeMessageProtobuf.hasEndpointUID()) {
            return false;
        }
        if ((!hasEndpointUID() || getEndpointUID().equals(volumeDidChangeMessageProtobuf.getEndpointUID())) && hasOutputDeviceUID() == volumeDidChangeMessageProtobuf.hasOutputDeviceUID()) {
            return (!hasOutputDeviceUID() || getOutputDeviceUID().equals(volumeDidChangeMessageProtobuf.getOutputDeviceUID())) && getUnknownFields().equals(volumeDidChangeMessageProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
    public String getEndpointUID() {
        Object obj = this.endpointUID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.endpointUID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
    public AbstractC4890h getEndpointUIDBytes() {
        Object obj = this.endpointUID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.endpointUID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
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
    public InterfaceC4912s0<VolumeDidChangeMessageProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int i11 = (this.bitField0_ & 1) != 0 ? AbstractC4896k.i(1) : 0;
        if ((this.bitField0_ & 2) != 0) {
            i11 += I.computeStringSize(2, this.endpointUID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            i11 += I.computeStringSize(3, this.outputDeviceUID_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + i11;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
    public float getVolume() {
        return this.volume_;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
    public boolean hasEndpointUID() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
    public boolean hasOutputDeviceUID() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
    public boolean hasVolume() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasVolume()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + Float.floatToIntBits(getVolume());
        }
        if (hasEndpointUID()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getEndpointUID().hashCode();
        }
        if (hasOutputDeviceUID()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getOutputDeviceUID().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRVolumeMessageProto.internal_static_VolumeDidChangeMessageProtobuf_fieldAccessorTable;
        fVar.c(VolumeDidChangeMessageProtobuf.class, Builder.class);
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
        return new VolumeDidChangeMessageProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.G(this.volume_, 1);
        }
        if ((this.bitField0_ & 2) != 0) {
            I.writeString(abstractC4896k, 2, this.endpointUID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            I.writeString(abstractC4896k, 3, this.outputDeviceUID_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private VolumeDidChangeMessageProtobuf(I.b<?> bVar) {
        super(bVar);
        this.volume_ = 0.0f;
        this.endpointUID_ = "";
        this.outputDeviceUID_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(VolumeDidChangeMessageProtobuf volumeDidChangeMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(volumeDidChangeMessageProtobuf);
    }

    public static VolumeDidChangeMessageProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static VolumeDidChangeMessageProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (VolumeDidChangeMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static VolumeDidChangeMessageProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public VolumeDidChangeMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static VolumeDidChangeMessageProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static VolumeDidChangeMessageProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static VolumeDidChangeMessageProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    private VolumeDidChangeMessageProtobuf() {
        this.volume_ = 0.0f;
        this.endpointUID_ = "";
        this.outputDeviceUID_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.endpointUID_ = "";
        this.outputDeviceUID_ = "";
    }

    public static VolumeDidChangeMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (VolumeDidChangeMessageProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static VolumeDidChangeMessageProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (VolumeDidChangeMessageProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static VolumeDidChangeMessageProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (VolumeDidChangeMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static VolumeDidChangeMessageProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (VolumeDidChangeMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
