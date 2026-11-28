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
public final class AdjustVolumeMessageProtobuf extends AbstractC17945I implements AdjustVolumeMessageProtobufOrBuilder {
    public static final int ADJUSTMENT_FIELD_NUMBER = 1;
    public static final int DETAILS_FIELD_NUMBER = 3;
    public static final int OUTPUTDEVICEUID_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private int adjustment_;
    private int bitField0_;
    private RequestDetailsProtobuf details_;
    private byte memoizedIsInitialized;
    private volatile Object outputDeviceUID_;
    private static final AdjustVolumeMessageProtobuf DEFAULT_INSTANCE = new AdjustVolumeMessageProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<AdjustVolumeMessageProtobuf> PARSER = new AbstractC17979c<AdjustVolumeMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public AdjustVolumeMessageProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = AdjustVolumeMessageProtobuf.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements AdjustVolumeMessageProtobufOrBuilder {
        private int adjustment_;
        private int bitField0_;
        private C17934C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> detailsBuilder_;
        private RequestDetailsProtobuf details_;
        private Object outputDeviceUID_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(AdjustVolumeMessageProtobuf adjustVolumeMessageProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                adjustVolumeMessageProtobuf.adjustment_ = this.adjustment_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                adjustVolumeMessageProtobuf.outputDeviceUID_ = this.outputDeviceUID_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                C17934C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c17934c0 = this.detailsBuilder_;
                adjustVolumeMessageProtobuf.details_ = c17934c0 == null ? this.details_ : (RequestDetailsProtobuf) c17934c0.m23146b();
                i10 |= 4;
            }
            adjustVolumeMessageProtobuf.bitField0_ |= i10;
        }

        public static final C18007q.b getDescriptor() {
            return MRVolumeMessageProto.internal_static_AdjustVolumeMessageProtobuf_descriptor;
        }

        private C17934C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> getDetailsFieldBuilder() {
            if (this.detailsBuilder_ == null) {
                this.detailsBuilder_ = new C17934C0<>(getDetails(), getParentForChildren(), isClean());
                this.details_ = null;
            }
            return this.detailsBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (AbstractC17945I.alwaysUseFieldBuilders) {
                getDetailsFieldBuilder();
            }
        }

        public Builder clearAdjustment() {
            this.bitField0_ &= -2;
            this.adjustment_ = 1;
            onChanged();
            return this;
        }

        public Builder clearDetails() {
            this.bitField0_ &= -5;
            this.details_ = null;
            C17934C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c17934c0 = this.detailsBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.detailsBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearOutputDeviceUID() {
            this.outputDeviceUID_ = AdjustVolumeMessageProtobuf.getDefaultInstance().getOutputDeviceUID();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public VolumeAdjustment getAdjustment() {
            VolumeAdjustment volumeAdjustmentForNumber = VolumeAdjustment.forNumber(this.adjustment_);
            return volumeAdjustmentForNumber == null ? VolumeAdjustment.VolumeAdjustment_IncrementSmall : volumeAdjustmentForNumber;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRVolumeMessageProto.internal_static_AdjustVolumeMessageProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public RequestDetailsProtobuf getDetails() {
            C17934C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c17934c0 = this.detailsBuilder_;
            if (c17934c0 != null) {
                return (RequestDetailsProtobuf) c17934c0.m23149e();
            }
            RequestDetailsProtobuf requestDetailsProtobuf = this.details_;
            return requestDetailsProtobuf == null ? RequestDetailsProtobuf.getDefaultInstance() : requestDetailsProtobuf;
        }

        public RequestDetailsProtobuf.Builder getDetailsBuilder() {
            this.bitField0_ |= 4;
            onChanged();
            return (RequestDetailsProtobuf.Builder) getDetailsFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public RequestDetailsProtobufOrBuilder getDetailsOrBuilder() {
            C17934C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c17934c0 = this.detailsBuilder_;
            if (c17934c0 != null) {
                return (RequestDetailsProtobufOrBuilder) c17934c0.m23150f();
            }
            RequestDetailsProtobuf requestDetailsProtobuf = this.details_;
            return requestDetailsProtobuf == null ? RequestDetailsProtobuf.getDefaultInstance() : requestDetailsProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public AbstractC17989h getOutputDeviceUIDBytes() {
            Object obj = this.outputDeviceUID_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.outputDeviceUID_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public boolean hasAdjustment() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public boolean hasDetails() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public boolean hasOutputDeviceUID() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRVolumeMessageProto.internal_static_AdjustVolumeMessageProtobuf_fieldAccessorTable;
            fVar.m23256c(AdjustVolumeMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeDetails(RequestDetailsProtobuf requestDetailsProtobuf) {
            RequestDetailsProtobuf requestDetailsProtobuf2;
            C17934C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c17934c0 = this.detailsBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(requestDetailsProtobuf);
            } else if ((this.bitField0_ & 4) == 0 || (requestDetailsProtobuf2 = this.details_) == null || requestDetailsProtobuf2 == RequestDetailsProtobuf.getDefaultInstance()) {
                this.details_ = requestDetailsProtobuf;
            } else {
                getDetailsBuilder().mergeFrom(requestDetailsProtobuf);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setAdjustment(VolumeAdjustment volumeAdjustment) {
            volumeAdjustment.getClass();
            this.bitField0_ |= 1;
            this.adjustment_ = volumeAdjustment.getNumber();
            onChanged();
            return this;
        }

        public Builder setDetails(RequestDetailsProtobuf requestDetailsProtobuf) {
            C17934C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c17934c0 = this.detailsBuilder_;
            if (c17934c0 == null) {
                requestDetailsProtobuf.getClass();
                this.details_ = requestDetailsProtobuf;
            } else {
                c17934c0.m23153i(requestDetailsProtobuf);
            }
            this.bitField0_ |= 4;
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

        public Builder setOutputDeviceUIDBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.outputDeviceUID_ = abstractC17989h;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.adjustment_ = 1;
            this.outputDeviceUID_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public AdjustVolumeMessageProtobuf build() {
            AdjustVolumeMessageProtobuf adjustVolumeMessageProtobufBuildPartial = buildPartial();
            if (adjustVolumeMessageProtobufBuildPartial.isInitialized()) {
                return adjustVolumeMessageProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) adjustVolumeMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public AdjustVolumeMessageProtobuf buildPartial() {
            AdjustVolumeMessageProtobuf adjustVolumeMessageProtobuf = new AdjustVolumeMessageProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(adjustVolumeMessageProtobuf);
            }
            onBuilt();
            return adjustVolumeMessageProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public AdjustVolumeMessageProtobuf getDefaultInstanceForType() {
            return AdjustVolumeMessageProtobuf.getDefaultInstance();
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
            this.adjustment_ = 1;
            this.outputDeviceUID_ = "";
            this.details_ = null;
            C17934C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c17934c0 = this.detailsBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.detailsBuilder_ = null;
            }
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.adjustment_ = 1;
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
            if (interfaceC17982d0 instanceof AdjustVolumeMessageProtobuf) {
                return mergeFrom((AdjustVolumeMessageProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setDetails(RequestDetailsProtobuf.Builder builder) {
            C17934C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c17934c0 = this.detailsBuilder_;
            if (c17934c0 == null) {
                this.details_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder mergeFrom(AdjustVolumeMessageProtobuf adjustVolumeMessageProtobuf) {
            if (adjustVolumeMessageProtobuf == AdjustVolumeMessageProtobuf.getDefaultInstance()) {
                return this;
            }
            if (adjustVolumeMessageProtobuf.hasAdjustment()) {
                setAdjustment(adjustVolumeMessageProtobuf.getAdjustment());
            }
            if (adjustVolumeMessageProtobuf.hasOutputDeviceUID()) {
                this.outputDeviceUID_ = adjustVolumeMessageProtobuf.outputDeviceUID_;
                this.bitField0_ |= 2;
                onChanged();
            }
            if (adjustVolumeMessageProtobuf.hasDetails()) {
                mergeDetails(adjustVolumeMessageProtobuf.getDetails());
            }
            mo32335mergeUnknownFields(adjustVolumeMessageProtobuf.getUnknownFields());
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
                            if (iMo23461F == 8) {
                                int iMo23475o = abstractC17991i.mo23475o();
                                if (VolumeAdjustment.forNumber(iMo23475o) == null) {
                                    mergeUnknownVarintField(1, iMo23475o);
                                } else {
                                    this.adjustment_ = iMo23475o;
                                    this.bitField0_ |= 1;
                                }
                            } else if (iMo23461F == 18) {
                                this.outputDeviceUID_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 2;
                            } else if (iMo23461F != 26) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                abstractC17991i.mo23483w(getDetailsFieldBuilder().m23148d(), c18021x);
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

    /* JADX INFO: compiled from: MusicApp */
    public enum VolumeAdjustment implements C17949K.c {
        VolumeAdjustment_IncrementSmall(1),
        VolumeAdjustment_IncrementMedium(2),
        VolumeAdjustment_IncrementLarge(3),
        VolumeAdjustment_DecrementSmall(4),
        VolumeAdjustment_DecrementMedium(5),
        VolumeAdjustment_DecrementLarge(6);

        public static final int VolumeAdjustment_DecrementLarge_VALUE = 6;
        public static final int VolumeAdjustment_DecrementMedium_VALUE = 5;
        public static final int VolumeAdjustment_DecrementSmall_VALUE = 4;
        public static final int VolumeAdjustment_IncrementLarge_VALUE = 3;
        public static final int VolumeAdjustment_IncrementMedium_VALUE = 2;
        public static final int VolumeAdjustment_IncrementSmall_VALUE = 1;
        private final int value;
        private static final C17949K.d<VolumeAdjustment> internalValueMap = new C17949K.d<VolumeAdjustment>() { // from class: com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobuf.VolumeAdjustment.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public VolumeAdjustment m32337findValueByNumber(int i10) {
                return VolumeAdjustment.forNumber(i10);
            }
        };
        private static final VolumeAdjustment[] VALUES = values();

        VolumeAdjustment(int i10) {
            this.value = i10;
        }

        public static VolumeAdjustment forNumber(int i10) {
            switch (i10) {
                case 1:
                    return VolumeAdjustment_IncrementSmall;
                case 2:
                    return VolumeAdjustment_IncrementMedium;
                case 3:
                    return VolumeAdjustment_IncrementLarge;
                case 4:
                    return VolumeAdjustment_DecrementSmall;
                case 5:
                    return VolumeAdjustment_DecrementMedium;
                case 6:
                    return VolumeAdjustment_DecrementLarge;
                default:
                    return null;
            }
        }

        public static final C18007q.e getDescriptor() {
            return AdjustVolumeMessageProtobuf.getDescriptor().m23947r().get(0);
        }

        public static C17949K.d<VolumeAdjustment> internalGetValueMap() {
            return internalValueMap;
        }

        public final C18007q.e getDescriptorForType() {
            return getDescriptor();
        }

        @Override // com.google.protobuf.C17949K.c
        public final int getNumber() {
            return this.value;
        }

        public final C18007q.f getValueDescriptor() {
            return getDescriptor().m23958q().get(ordinal());
        }

        @Deprecated
        public static VolumeAdjustment valueOf(int i10) {
            return forNumber(i10);
        }

        public static VolumeAdjustment valueOf(C18007q.f fVar) {
            if (fVar.f57912d == getDescriptor()) {
                return VALUES[fVar.f57909a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public /* synthetic */ AdjustVolumeMessageProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static AdjustVolumeMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRVolumeMessageProto.internal_static_AdjustVolumeMessageProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static AdjustVolumeMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (AdjustVolumeMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static AdjustVolumeMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<AdjustVolumeMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AdjustVolumeMessageProtobuf)) {
            return super.equals(obj);
        }
        AdjustVolumeMessageProtobuf adjustVolumeMessageProtobuf = (AdjustVolumeMessageProtobuf) obj;
        if (hasAdjustment() != adjustVolumeMessageProtobuf.hasAdjustment()) {
            return false;
        }
        if ((hasAdjustment() && this.adjustment_ != adjustVolumeMessageProtobuf.adjustment_) || hasOutputDeviceUID() != adjustVolumeMessageProtobuf.hasOutputDeviceUID()) {
            return false;
        }
        if ((!hasOutputDeviceUID() || getOutputDeviceUID().equals(adjustVolumeMessageProtobuf.getOutputDeviceUID())) && hasDetails() == adjustVolumeMessageProtobuf.hasDetails()) {
            return (!hasDetails() || getDetails().equals(adjustVolumeMessageProtobuf.getDetails())) && getUnknownFields().equals(adjustVolumeMessageProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public VolumeAdjustment getAdjustment() {
        VolumeAdjustment volumeAdjustmentForNumber = VolumeAdjustment.forNumber(this.adjustment_);
        return volumeAdjustmentForNumber == null ? VolumeAdjustment.VolumeAdjustment_IncrementSmall : volumeAdjustmentForNumber;
    }

    @Override // com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public RequestDetailsProtobuf getDetails() {
        RequestDetailsProtobuf requestDetailsProtobuf = this.details_;
        return requestDetailsProtobuf == null ? RequestDetailsProtobuf.getDefaultInstance() : requestDetailsProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public RequestDetailsProtobufOrBuilder getDetailsOrBuilder() {
        RequestDetailsProtobuf requestDetailsProtobuf = this.details_;
        return requestDetailsProtobuf == null ? RequestDetailsProtobuf.getDefaultInstance() : requestDetailsProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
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
    public InterfaceC18012s0<AdjustVolumeMessageProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23563f = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23563f(1, this.adjustment_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM23563f += AbstractC17945I.computeStringSize(2, this.outputDeviceUID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iM23563f += AbstractC17995k.m23572o(3, getDetails());
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iM23563f;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public boolean hasAdjustment() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public boolean hasDetails() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public boolean hasOutputDeviceUID() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasAdjustment()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + this.adjustment_;
        }
        if (hasOutputDeviceUID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getOutputDeviceUID().hashCode();
        }
        if (hasDetails()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getDetails().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRVolumeMessageProto.internal_static_AdjustVolumeMessageProtobuf_fieldAccessorTable;
        fVar.m23256c(AdjustVolumeMessageProtobuf.class, Builder.class);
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
        return new AdjustVolumeMessageProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23586H(1, this.adjustment_);
        }
        if ((this.bitField0_ & 2) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 2, this.outputDeviceUID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC17995k.mo23588J(3, getDetails());
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private AdjustVolumeMessageProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.adjustment_ = 1;
        this.outputDeviceUID_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(AdjustVolumeMessageProtobuf adjustVolumeMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(adjustVolumeMessageProtobuf);
    }

    public static AdjustVolumeMessageProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static AdjustVolumeMessageProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (AdjustVolumeMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static AdjustVolumeMessageProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public AdjustVolumeMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static AdjustVolumeMessageProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static AdjustVolumeMessageProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    private AdjustVolumeMessageProtobuf() {
        this.adjustment_ = 1;
        this.outputDeviceUID_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.adjustment_ = 1;
        this.outputDeviceUID_ = "";
    }

    public static AdjustVolumeMessageProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static AdjustVolumeMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (AdjustVolumeMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static AdjustVolumeMessageProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (AdjustVolumeMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static AdjustVolumeMessageProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (AdjustVolumeMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static AdjustVolumeMessageProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (AdjustVolumeMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
