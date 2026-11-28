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
public final class AdjustVolumeMessageProtobuf extends I implements AdjustVolumeMessageProtobufOrBuilder {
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
    public static final InterfaceC4912s0<AdjustVolumeMessageProtobuf> PARSER = new AbstractC4880c<AdjustVolumeMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public AdjustVolumeMessageProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = AdjustVolumeMessageProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements AdjustVolumeMessageProtobufOrBuilder {
        private int adjustment_;
        private int bitField0_;
        private C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> detailsBuilder_;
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
                C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c10 = this.detailsBuilder_;
                adjustVolumeMessageProtobuf.details_ = c10 == null ? this.details_ : (RequestDetailsProtobuf) c10.b();
                i10 |= 4;
            }
            adjustVolumeMessageProtobuf.bitField0_ |= i10;
        }

        public static final C4908q.b getDescriptor() {
            return MRVolumeMessageProto.internal_static_AdjustVolumeMessageProtobuf_descriptor;
        }

        private C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> getDetailsFieldBuilder() {
            if (this.detailsBuilder_ == null) {
                this.detailsBuilder_ = new C0<>(getDetails(), getParentForChildren(), isClean());
                this.details_ = null;
            }
            return this.detailsBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (I.alwaysUseFieldBuilders) {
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
            C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c10 = this.detailsBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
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

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRVolumeMessageProto.internal_static_AdjustVolumeMessageProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public RequestDetailsProtobuf getDetails() {
            C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c10 = this.detailsBuilder_;
            if (c10 != null) {
                return (RequestDetailsProtobuf) c10.e();
            }
            RequestDetailsProtobuf requestDetailsProtobuf = this.details_;
            return requestDetailsProtobuf == null ? RequestDetailsProtobuf.getDefaultInstance() : requestDetailsProtobuf;
        }

        public RequestDetailsProtobuf.Builder getDetailsBuilder() {
            this.bitField0_ |= 4;
            onChanged();
            return (RequestDetailsProtobuf.Builder) getDetailsFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public RequestDetailsProtobufOrBuilder getDetailsOrBuilder() {
            C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c10 = this.detailsBuilder_;
            if (c10 != null) {
                return (RequestDetailsProtobufOrBuilder) c10.f();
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
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.outputDeviceUID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public AbstractC4890h getOutputDeviceUIDBytes() {
            Object obj = this.outputDeviceUID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.outputDeviceUID_ = c0647hG;
            return c0647hG;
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

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRVolumeMessageProto.internal_static_AdjustVolumeMessageProtobuf_fieldAccessorTable;
            fVar.c(AdjustVolumeMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeDetails(RequestDetailsProtobuf requestDetailsProtobuf) {
            RequestDetailsProtobuf requestDetailsProtobuf2;
            C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c10 = this.detailsBuilder_;
            if (c10 != null) {
                c10.g(requestDetailsProtobuf);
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
            C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c10 = this.detailsBuilder_;
            if (c10 == null) {
                requestDetailsProtobuf.getClass();
                this.details_ = requestDetailsProtobuf;
            } else {
                c10.i(requestDetailsProtobuf);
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
            this.adjustment_ = 1;
            this.outputDeviceUID_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public AdjustVolumeMessageProtobuf build() {
            AdjustVolumeMessageProtobuf adjustVolumeMessageProtobufBuildPartial = buildPartial();
            if (adjustVolumeMessageProtobufBuildPartial.isInitialized()) {
                return adjustVolumeMessageProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) adjustVolumeMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public AdjustVolumeMessageProtobuf buildPartial() {
            AdjustVolumeMessageProtobuf adjustVolumeMessageProtobuf = new AdjustVolumeMessageProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(adjustVolumeMessageProtobuf);
            }
            onBuilt();
            return adjustVolumeMessageProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public AdjustVolumeMessageProtobuf getDefaultInstanceForType() {
            return AdjustVolumeMessageProtobuf.getDefaultInstance();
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
            this.adjustment_ = 1;
            this.outputDeviceUID_ = "";
            this.details_ = null;
            C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c10 = this.detailsBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.detailsBuilder_ = null;
            }
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.adjustment_ = 1;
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
            if (interfaceC4883d0 instanceof AdjustVolumeMessageProtobuf) {
                return mergeFrom((AdjustVolumeMessageProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setDetails(RequestDetailsProtobuf.Builder builder) {
            C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c10 = this.detailsBuilder_;
            if (c10 == null) {
                this.details_ = builder.build();
            } else {
                c10.i(builder.build());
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
            mo30mergeUnknownFields(adjustVolumeMessageProtobuf.getUnknownFields());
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
                                int iO = abstractC4892i.o();
                                if (VolumeAdjustment.forNumber(iO) == null) {
                                    mergeUnknownVarintField(1, iO);
                                } else {
                                    this.adjustment_ = iO;
                                    this.bitField0_ |= 1;
                                }
                            } else if (iF == 18) {
                                this.outputDeviceUID_ = abstractC4892i.m();
                                this.bitField0_ |= 2;
                            } else if (iF != 26) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                abstractC4892i.w(getDetailsFieldBuilder().d(), c4919x);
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

    /* JADX INFO: compiled from: MusicApp */
    public enum VolumeAdjustment implements K.c {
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
        private static final K.d<VolumeAdjustment> internalValueMap = new K.d<VolumeAdjustment>() { // from class: com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobuf.VolumeAdjustment.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public VolumeAdjustment m32findValueByNumber(int i10) {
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

        public static final C4908q.e getDescriptor() {
            return AdjustVolumeMessageProtobuf.getDescriptor().r().get(0);
        }

        public static K.d<VolumeAdjustment> internalGetValueMap() {
            return internalValueMap;
        }

        public final C4908q.e getDescriptorForType() {
            return getDescriptor();
        }

        @Override // com.google.protobuf.K.c
        public final int getNumber() {
            return this.value;
        }

        public final C4908q.f getValueDescriptor() {
            return getDescriptor().q().get(ordinal());
        }

        @Deprecated
        public static VolumeAdjustment valueOf(int i10) {
            return forNumber(i10);
        }

        public static VolumeAdjustment valueOf(C4908q.f fVar) {
            if (fVar.f56416d == getDescriptor()) {
                return VALUES[fVar.f56413a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public /* synthetic */ AdjustVolumeMessageProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static AdjustVolumeMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRVolumeMessageProto.internal_static_AdjustVolumeMessageProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static AdjustVolumeMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (AdjustVolumeMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static AdjustVolumeMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<AdjustVolumeMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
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
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.outputDeviceUID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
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
    public InterfaceC4912s0<AdjustVolumeMessageProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iF = (this.bitField0_ & 1) != 0 ? AbstractC4896k.f(1, this.adjustment_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iF += I.computeStringSize(2, this.outputDeviceUID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iF += AbstractC4896k.o(3, getDetails());
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iF;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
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

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasAdjustment()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + this.adjustment_;
        }
        if (hasOutputDeviceUID()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getOutputDeviceUID().hashCode();
        }
        if (hasDetails()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getDetails().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRVolumeMessageProto.internal_static_AdjustVolumeMessageProtobuf_fieldAccessorTable;
        fVar.c(AdjustVolumeMessageProtobuf.class, Builder.class);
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
        return new AdjustVolumeMessageProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.H(1, this.adjustment_);
        }
        if ((this.bitField0_ & 2) != 0) {
            I.writeString(abstractC4896k, 2, this.outputDeviceUID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC4896k.J(3, getDetails());
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private AdjustVolumeMessageProtobuf(I.b<?> bVar) {
        super(bVar);
        this.adjustment_ = 1;
        this.outputDeviceUID_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(AdjustVolumeMessageProtobuf adjustVolumeMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(adjustVolumeMessageProtobuf);
    }

    public static AdjustVolumeMessageProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static AdjustVolumeMessageProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (AdjustVolumeMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static AdjustVolumeMessageProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public AdjustVolumeMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static AdjustVolumeMessageProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static AdjustVolumeMessageProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    private AdjustVolumeMessageProtobuf() {
        this.adjustment_ = 1;
        this.outputDeviceUID_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.adjustment_ = 1;
        this.outputDeviceUID_ = "";
    }

    public static AdjustVolumeMessageProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static AdjustVolumeMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (AdjustVolumeMessageProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static AdjustVolumeMessageProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (AdjustVolumeMessageProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static AdjustVolumeMessageProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (AdjustVolumeMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static AdjustVolumeMessageProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (AdjustVolumeMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
