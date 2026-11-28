package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17979c;
import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.AbstractC17991i;
import com.google.protobuf.AbstractC17995k;
import com.google.protobuf.C17934C0;
import com.google.protobuf.C17949K;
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
public final class VolumeControlCapabilitiesDidChangeMessageProtobuf extends AbstractC17945I implements VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder {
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
    public static final InterfaceC18012s0<VolumeControlCapabilitiesDidChangeMessageProtobuf> PARSER = new AbstractC17979c<VolumeControlCapabilitiesDidChangeMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public VolumeControlCapabilitiesDidChangeMessageProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = VolumeControlCapabilitiesDidChangeMessageProtobuf.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder {
        private int bitField0_;
        private C17934C0<VolumeControlAvailabilityProtobuf, VolumeControlAvailabilityProtobuf.Builder, VolumeControlAvailabilityProtobufOrBuilder> capabilitiesBuilder_;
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
                C17934C0<VolumeControlAvailabilityProtobuf, VolumeControlAvailabilityProtobuf.Builder, VolumeControlAvailabilityProtobufOrBuilder> c17934c0 = this.capabilitiesBuilder_;
                volumeControlCapabilitiesDidChangeMessageProtobuf.capabilities_ = c17934c0 == null ? this.capabilities_ : (VolumeControlAvailabilityProtobuf) c17934c0.m23146b();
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

        private C17934C0<VolumeControlAvailabilityProtobuf, VolumeControlAvailabilityProtobuf.Builder, VolumeControlAvailabilityProtobufOrBuilder> getCapabilitiesFieldBuilder() {
            if (this.capabilitiesBuilder_ == null) {
                this.capabilitiesBuilder_ = new C17934C0<>(getCapabilities(), getParentForChildren(), isClean());
                this.capabilities_ = null;
            }
            return this.capabilitiesBuilder_;
        }

        public static final C18007q.b getDescriptor() {
            return MRVolumeMessageProto.f49672x84980261;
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

        @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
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
            return MRVolumeMessageProto.f49672x84980261;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
        public String getEndpointUID() {
            Object obj = this.endpointUID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.endpointUID_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
        public AbstractC17989h getEndpointUIDBytes() {
            Object obj = this.endpointUID_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.endpointUID_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
        public String getOutputDeviceUID() {
            Object obj = this.outputDeviceUID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.outputDeviceUID_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
        public AbstractC17989h getOutputDeviceUIDBytes() {
            Object obj = this.outputDeviceUID_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.outputDeviceUID_ = hVarM23436g;
            return hVarM23436g;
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

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRVolumeMessageProto.f49673x46d337df;
            fVar.m23256c(VolumeControlCapabilitiesDidChangeMessageProtobuf.class, Builder.class);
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

        public Builder setEndpointUID(String str) {
            str.getClass();
            this.endpointUID_ = str;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setEndpointUIDBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.endpointUID_ = abstractC17989h;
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

        public Builder setOutputDeviceUIDBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.outputDeviceUID_ = abstractC17989h;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.endpointUID_ = "";
            this.outputDeviceUID_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public VolumeControlCapabilitiesDidChangeMessageProtobuf build() {
            VolumeControlCapabilitiesDidChangeMessageProtobuf volumeControlCapabilitiesDidChangeMessageProtobufBuildPartial = buildPartial();
            if (volumeControlCapabilitiesDidChangeMessageProtobufBuildPartial.isInitialized()) {
                return volumeControlCapabilitiesDidChangeMessageProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) volumeControlCapabilitiesDidChangeMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public VolumeControlCapabilitiesDidChangeMessageProtobuf buildPartial() {
            VolumeControlCapabilitiesDidChangeMessageProtobuf volumeControlCapabilitiesDidChangeMessageProtobuf = new VolumeControlCapabilitiesDidChangeMessageProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(volumeControlCapabilitiesDidChangeMessageProtobuf);
            }
            onBuilt();
            return volumeControlCapabilitiesDidChangeMessageProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public VolumeControlCapabilitiesDidChangeMessageProtobuf getDefaultInstanceForType() {
            return VolumeControlCapabilitiesDidChangeMessageProtobuf.getDefaultInstance();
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
            this.endpointUID_ = "";
            this.outputDeviceUID_ = "";
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.endpointUID_ = "";
            this.outputDeviceUID_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof VolumeControlCapabilitiesDidChangeMessageProtobuf) {
                return mergeFrom((VolumeControlCapabilitiesDidChangeMessageProtobuf) interfaceC17982d0);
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
            mo32335mergeUnknownFields(volumeControlCapabilitiesDidChangeMessageProtobuf.getUnknownFields());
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
                                abstractC17991i.mo23483w(getCapabilitiesFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 1;
                            } else if (iMo23461F == 26) {
                                this.endpointUID_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 2;
                            } else if (iMo23461F != 34) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                this.outputDeviceUID_ = abstractC17991i.mo23473m();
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

    public /* synthetic */ VolumeControlCapabilitiesDidChangeMessageProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static VolumeControlCapabilitiesDidChangeMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRVolumeMessageProto.f49672x84980261;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static VolumeControlCapabilitiesDidChangeMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (VolumeControlCapabilitiesDidChangeMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static VolumeControlCapabilitiesDidChangeMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<VolumeControlCapabilitiesDidChangeMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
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
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.endpointUID_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
    public AbstractC17989h getEndpointUIDBytes() {
        Object obj = this.endpointUID_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.endpointUID_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
    public String getOutputDeviceUID() {
        Object obj = this.outputDeviceUID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.outputDeviceUID_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
    public AbstractC17989h getOutputDeviceUIDBytes() {
        Object obj = this.outputDeviceUID_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.outputDeviceUID_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<VolumeControlCapabilitiesDidChangeMessageProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23572o = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23572o(1, getCapabilities()) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM23572o += AbstractC17945I.computeStringSize(3, this.endpointUID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iM23572o += AbstractC17945I.computeStringSize(4, this.outputDeviceUID_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iM23572o;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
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
        if (hasEndpointUID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getEndpointUID().hashCode();
        }
        if (hasOutputDeviceUID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + getOutputDeviceUID().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRVolumeMessageProto.f49673x46d337df;
        fVar.m23256c(VolumeControlCapabilitiesDidChangeMessageProtobuf.class, Builder.class);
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
        return new VolumeControlCapabilitiesDidChangeMessageProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23588J(1, getCapabilities());
        }
        if ((this.bitField0_ & 2) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 3, this.endpointUID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 4, this.outputDeviceUID_);
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private VolumeControlCapabilitiesDidChangeMessageProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.endpointUID_ = "";
        this.outputDeviceUID_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(VolumeControlCapabilitiesDidChangeMessageProtobuf volumeControlCapabilitiesDidChangeMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(volumeControlCapabilitiesDidChangeMessageProtobuf);
    }

    public static VolumeControlCapabilitiesDidChangeMessageProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static VolumeControlCapabilitiesDidChangeMessageProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (VolumeControlCapabilitiesDidChangeMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static VolumeControlCapabilitiesDidChangeMessageProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public VolumeControlCapabilitiesDidChangeMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static VolumeControlCapabilitiesDidChangeMessageProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static VolumeControlCapabilitiesDidChangeMessageProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    private VolumeControlCapabilitiesDidChangeMessageProtobuf() {
        this.endpointUID_ = "";
        this.outputDeviceUID_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.endpointUID_ = "";
        this.outputDeviceUID_ = "";
    }

    public static VolumeControlCapabilitiesDidChangeMessageProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static VolumeControlCapabilitiesDidChangeMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (VolumeControlCapabilitiesDidChangeMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static VolumeControlCapabilitiesDidChangeMessageProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (VolumeControlCapabilitiesDidChangeMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static VolumeControlCapabilitiesDidChangeMessageProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (VolumeControlCapabilitiesDidChangeMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static VolumeControlCapabilitiesDidChangeMessageProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (VolumeControlCapabilitiesDidChangeMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
