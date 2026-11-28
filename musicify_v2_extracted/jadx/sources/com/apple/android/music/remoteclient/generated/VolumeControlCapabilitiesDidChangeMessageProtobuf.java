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
import com.google.protobuf.K;
import com.google.protobuf.K0;
import com.google.protobuf.L;
import com.google.protobuf.M0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class VolumeControlCapabilitiesDidChangeMessageProtobuf extends I implements VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder {
    public static final int CAPABILITIES_FIELD_NUMBER = 1;
    public static final int ENDPOINTUID_FIELD_NUMBER = 3;
    public static final int OUTPUTDEVICEUID_FIELD_NUMBER = 4;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private VolumeControlAvailabilityProtobuf capabilities_;
    private volatile Object endpointUID_;
    private byte memoizedIsInitialized;
    private volatile Object outputDeviceUID_;
    private static final VolumeControlCapabilitiesDidChangeMessageProtobuf DEFAULT_INSTANCE = new VolumeControlCapabilitiesDidChangeMessageProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<VolumeControlCapabilitiesDidChangeMessageProtobuf> PARSER = new AbstractC4880c<VolumeControlCapabilitiesDidChangeMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public VolumeControlCapabilitiesDidChangeMessageProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = VolumeControlCapabilitiesDidChangeMessageProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder {
        private int bitField0_;
        private C0<VolumeControlAvailabilityProtobuf, VolumeControlAvailabilityProtobuf.Builder, VolumeControlAvailabilityProtobufOrBuilder> capabilitiesBuilder_;
        private VolumeControlAvailabilityProtobuf capabilities_;
        private Object endpointUID_;
        private Object outputDeviceUID_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(VolumeControlCapabilitiesDidChangeMessageProtobuf volumeControlCapabilitiesDidChangeMessageProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                C0<VolumeControlAvailabilityProtobuf, VolumeControlAvailabilityProtobuf.Builder, VolumeControlAvailabilityProtobufOrBuilder> c10 = this.capabilitiesBuilder_;
                volumeControlCapabilitiesDidChangeMessageProtobuf.capabilities_ = c10 == null ? this.capabilities_ : (VolumeControlAvailabilityProtobuf) c10.b();
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                volumeControlCapabilitiesDidChangeMessageProtobuf.endpointUID_ = this.endpointUID_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                volumeControlCapabilitiesDidChangeMessageProtobuf.outputDeviceUID_ = this.outputDeviceUID_;
                i10 |= 4;
            }
            volumeControlCapabilitiesDidChangeMessageProtobuf.bitField0_ |= i10;
        }

        private C0<VolumeControlAvailabilityProtobuf, VolumeControlAvailabilityProtobuf.Builder, VolumeControlAvailabilityProtobufOrBuilder> getCapabilitiesFieldBuilder() {
            if (this.capabilitiesBuilder_ == null) {
                this.capabilitiesBuilder_ = new C0<>(getCapabilities(), getParentForChildren(), isClean());
                this.capabilities_ = null;
            }
            return this.capabilitiesBuilder_;
        }

        public static final C4908q.b getDescriptor() {
            return MRVolumeMessageProto.internal_static_VolumeControlCapabilitiesDidChangeMessageProtobuf_descriptor;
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

        public Builder clearEndpointUID() {
            this.endpointUID_ = VolumeControlCapabilitiesDidChangeMessageProtobuf.getDefaultInstance().getEndpointUID();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        public Builder clearOutputDeviceUID() {
            this.outputDeviceUID_ = VolumeControlCapabilitiesDidChangeMessageProtobuf.getDefaultInstance().getOutputDeviceUID();
            this.bitField0_ &= -5;
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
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
            return MRVolumeMessageProto.internal_static_VolumeControlCapabilitiesDidChangeMessageProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
        public AbstractC4890h getEndpointUIDBytes() {
            Object obj = this.endpointUID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.endpointUID_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
        public AbstractC4890h getOutputDeviceUIDBytes() {
            Object obj = this.outputDeviceUID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.outputDeviceUID_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
        public boolean hasCapabilities() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
        public boolean hasEndpointUID() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
        public boolean hasOutputDeviceUID() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRVolumeMessageProto.internal_static_VolumeControlCapabilitiesDidChangeMessageProtobuf_fieldAccessorTable;
            fVar.c(VolumeControlCapabilitiesDidChangeMessageProtobuf.class, Builder.class);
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

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.endpointUID_ = "";
            this.outputDeviceUID_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public VolumeControlCapabilitiesDidChangeMessageProtobuf build() {
            VolumeControlCapabilitiesDidChangeMessageProtobuf volumeControlCapabilitiesDidChangeMessageProtobufBuildPartial = buildPartial();
            if (volumeControlCapabilitiesDidChangeMessageProtobufBuildPartial.isInitialized()) {
                return volumeControlCapabilitiesDidChangeMessageProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) volumeControlCapabilitiesDidChangeMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public VolumeControlCapabilitiesDidChangeMessageProtobuf buildPartial() {
            VolumeControlCapabilitiesDidChangeMessageProtobuf volumeControlCapabilitiesDidChangeMessageProtobuf = new VolumeControlCapabilitiesDidChangeMessageProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(volumeControlCapabilitiesDidChangeMessageProtobuf);
            }
            onBuilt();
            return volumeControlCapabilitiesDidChangeMessageProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public VolumeControlCapabilitiesDidChangeMessageProtobuf getDefaultInstanceForType() {
            return VolumeControlCapabilitiesDidChangeMessageProtobuf.getDefaultInstance();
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
            this.capabilities_ = null;
            C0<VolumeControlAvailabilityProtobuf, VolumeControlAvailabilityProtobuf.Builder, VolumeControlAvailabilityProtobufOrBuilder> c10 = this.capabilitiesBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.capabilitiesBuilder_ = null;
            }
            this.endpointUID_ = "";
            this.outputDeviceUID_ = "";
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.endpointUID_ = "";
            this.outputDeviceUID_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof VolumeControlCapabilitiesDidChangeMessageProtobuf) {
                return mergeFrom((VolumeControlCapabilitiesDidChangeMessageProtobuf) interfaceC4883d0);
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

        public Builder mergeFrom(VolumeControlCapabilitiesDidChangeMessageProtobuf volumeControlCapabilitiesDidChangeMessageProtobuf) {
            if (volumeControlCapabilitiesDidChangeMessageProtobuf == VolumeControlCapabilitiesDidChangeMessageProtobuf.getDefaultInstance()) {
                return this;
            }
            if (volumeControlCapabilitiesDidChangeMessageProtobuf.hasCapabilities()) {
                mergeCapabilities(volumeControlCapabilitiesDidChangeMessageProtobuf.getCapabilities());
            }
            if (volumeControlCapabilitiesDidChangeMessageProtobuf.hasEndpointUID()) {
                this.endpointUID_ = volumeControlCapabilitiesDidChangeMessageProtobuf.endpointUID_;
                this.bitField0_ |= 2;
                onChanged();
            }
            if (volumeControlCapabilitiesDidChangeMessageProtobuf.hasOutputDeviceUID()) {
                this.outputDeviceUID_ = volumeControlCapabilitiesDidChangeMessageProtobuf.outputDeviceUID_;
                this.bitField0_ |= 4;
                onChanged();
            }
            mo30mergeUnknownFields(volumeControlCapabilitiesDidChangeMessageProtobuf.getUnknownFields());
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
                                abstractC4892i.w(getCapabilitiesFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 1;
                            } else if (iF == 26) {
                                this.endpointUID_ = abstractC4892i.m();
                                this.bitField0_ |= 2;
                            } else if (iF != 34) {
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

    public /* synthetic */ VolumeControlCapabilitiesDidChangeMessageProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static VolumeControlCapabilitiesDidChangeMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRVolumeMessageProto.internal_static_VolumeControlCapabilitiesDidChangeMessageProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static VolumeControlCapabilitiesDidChangeMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (VolumeControlCapabilitiesDidChangeMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static VolumeControlCapabilitiesDidChangeMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<VolumeControlCapabilitiesDidChangeMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VolumeControlCapabilitiesDidChangeMessageProtobuf)) {
            return super.equals(obj);
        }
        VolumeControlCapabilitiesDidChangeMessageProtobuf volumeControlCapabilitiesDidChangeMessageProtobuf = (VolumeControlCapabilitiesDidChangeMessageProtobuf) obj;
        if (hasCapabilities() != volumeControlCapabilitiesDidChangeMessageProtobuf.hasCapabilities()) {
            return false;
        }
        if ((hasCapabilities() && !getCapabilities().equals(volumeControlCapabilitiesDidChangeMessageProtobuf.getCapabilities())) || hasEndpointUID() != volumeControlCapabilitiesDidChangeMessageProtobuf.hasEndpointUID()) {
            return false;
        }
        if ((!hasEndpointUID() || getEndpointUID().equals(volumeControlCapabilitiesDidChangeMessageProtobuf.getEndpointUID())) && hasOutputDeviceUID() == volumeControlCapabilitiesDidChangeMessageProtobuf.hasOutputDeviceUID()) {
            return (!hasOutputDeviceUID() || getOutputDeviceUID().equals(volumeControlCapabilitiesDidChangeMessageProtobuf.getOutputDeviceUID())) && getUnknownFields().equals(volumeControlCapabilitiesDidChangeMessageProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
    public VolumeControlAvailabilityProtobuf getCapabilities() {
        VolumeControlAvailabilityProtobuf volumeControlAvailabilityProtobuf = this.capabilities_;
        return volumeControlAvailabilityProtobuf == null ? VolumeControlAvailabilityProtobuf.getDefaultInstance() : volumeControlAvailabilityProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
    public VolumeControlAvailabilityProtobufOrBuilder getCapabilitiesOrBuilder() {
        VolumeControlAvailabilityProtobuf volumeControlAvailabilityProtobuf = this.capabilities_;
        return volumeControlAvailabilityProtobuf == null ? VolumeControlAvailabilityProtobuf.getDefaultInstance() : volumeControlAvailabilityProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
    public AbstractC4890h getEndpointUIDBytes() {
        Object obj = this.endpointUID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.endpointUID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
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
    public InterfaceC4912s0<VolumeControlCapabilitiesDidChangeMessageProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.bitField0_ & 1) != 0 ? AbstractC4896k.o(1, getCapabilities()) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iO += I.computeStringSize(3, this.endpointUID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iO += I.computeStringSize(4, this.outputDeviceUID_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iO;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
    public boolean hasCapabilities() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
    public boolean hasEndpointUID() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
    public boolean hasOutputDeviceUID() {
        return (this.bitField0_ & 4) != 0;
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
        if (hasEndpointUID()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getEndpointUID().hashCode();
        }
        if (hasOutputDeviceUID()) {
            iHashCode = b.a(iHashCode, 37, 4, 53) + getOutputDeviceUID().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRVolumeMessageProto.internal_static_VolumeControlCapabilitiesDidChangeMessageProtobuf_fieldAccessorTable;
        fVar.c(VolumeControlCapabilitiesDidChangeMessageProtobuf.class, Builder.class);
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
        return new VolumeControlCapabilitiesDidChangeMessageProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.J(1, getCapabilities());
        }
        if ((this.bitField0_ & 2) != 0) {
            I.writeString(abstractC4896k, 3, this.endpointUID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            I.writeString(abstractC4896k, 4, this.outputDeviceUID_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private VolumeControlCapabilitiesDidChangeMessageProtobuf(I.b<?> bVar) {
        super(bVar);
        this.endpointUID_ = "";
        this.outputDeviceUID_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(VolumeControlCapabilitiesDidChangeMessageProtobuf volumeControlCapabilitiesDidChangeMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(volumeControlCapabilitiesDidChangeMessageProtobuf);
    }

    public static VolumeControlCapabilitiesDidChangeMessageProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static VolumeControlCapabilitiesDidChangeMessageProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (VolumeControlCapabilitiesDidChangeMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static VolumeControlCapabilitiesDidChangeMessageProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public VolumeControlCapabilitiesDidChangeMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static VolumeControlCapabilitiesDidChangeMessageProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static VolumeControlCapabilitiesDidChangeMessageProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    private VolumeControlCapabilitiesDidChangeMessageProtobuf() {
        this.endpointUID_ = "";
        this.outputDeviceUID_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.endpointUID_ = "";
        this.outputDeviceUID_ = "";
    }

    public static VolumeControlCapabilitiesDidChangeMessageProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static VolumeControlCapabilitiesDidChangeMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (VolumeControlCapabilitiesDidChangeMessageProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static VolumeControlCapabilitiesDidChangeMessageProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (VolumeControlCapabilitiesDidChangeMessageProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static VolumeControlCapabilitiesDidChangeMessageProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (VolumeControlCapabilitiesDidChangeMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static VolumeControlCapabilitiesDidChangeMessageProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (VolumeControlCapabilitiesDidChangeMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
