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
public final class OriginProtobuf extends I implements OriginProtobufOrBuilder {
    public static final int DEVICEINFODEPRECATED_FIELD_NUMBER = 4;
    public static final int DISPLAYNAME_FIELD_NUMBER = 2;
    public static final int IDENTIFIER_FIELD_NUMBER = 3;
    public static final int ISLOCALLYHOSTED_FIELD_NUMBER = 5;
    public static final int TYPE_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private DeviceInfoMessageProtobuf deviceInfoDeprecated_;
    private volatile Object displayName_;
    private int identifier_;
    private boolean isLocallyHosted_;
    private byte memoizedIsInitialized;
    private int type_;
    private static final OriginProtobuf DEFAULT_INSTANCE = new OriginProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<OriginProtobuf> PARSER = new AbstractC4880c<OriginProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.OriginProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public OriginProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = OriginProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements OriginProtobufOrBuilder {
        private int bitField0_;
        private C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> deviceInfoDeprecatedBuilder_;
        private DeviceInfoMessageProtobuf deviceInfoDeprecated_;
        private Object displayName_;
        private int identifier_;
        private boolean isLocallyHosted_;
        private int type_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(OriginProtobuf originProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                originProtobuf.type_ = this.type_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                originProtobuf.displayName_ = this.displayName_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                originProtobuf.identifier_ = this.identifier_;
                i10 |= 4;
            }
            if ((i11 & 8) != 0) {
                C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c10 = this.deviceInfoDeprecatedBuilder_;
                originProtobuf.deviceInfoDeprecated_ = c10 == null ? this.deviceInfoDeprecated_ : (DeviceInfoMessageProtobuf) c10.b();
                i10 |= 8;
            }
            if ((i11 & 16) != 0) {
                originProtobuf.isLocallyHosted_ = this.isLocallyHosted_;
                i10 |= 16;
            }
            originProtobuf.bitField0_ |= i10;
        }

        public static final C4908q.b getDescriptor() {
            return MRNowPlayingPlayerPathProto.internal_static_OriginProtobuf_descriptor;
        }

        private C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> getDeviceInfoDeprecatedFieldBuilder() {
            if (this.deviceInfoDeprecatedBuilder_ == null) {
                this.deviceInfoDeprecatedBuilder_ = new C0<>(getDeviceInfoDeprecated(), getParentForChildren(), isClean());
                this.deviceInfoDeprecated_ = null;
            }
            return this.deviceInfoDeprecatedBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (I.alwaysUseFieldBuilders) {
                getDeviceInfoDeprecatedFieldBuilder();
            }
        }

        public Builder clearDeviceInfoDeprecated() {
            this.bitField0_ &= -9;
            this.deviceInfoDeprecated_ = null;
            C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c10 = this.deviceInfoDeprecatedBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.deviceInfoDeprecatedBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearDisplayName() {
            this.displayName_ = OriginProtobuf.getDefaultInstance().getDisplayName();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        public Builder clearIdentifier() {
            this.bitField0_ &= -5;
            this.identifier_ = 0;
            onChanged();
            return this;
        }

        public Builder clearIsLocallyHosted() {
            this.bitField0_ &= -17;
            this.isLocallyHosted_ = false;
            onChanged();
            return this;
        }

        public Builder clearType() {
            this.bitField0_ &= -2;
            this.type_ = 1;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRNowPlayingPlayerPathProto.internal_static_OriginProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder
        public DeviceInfoMessageProtobuf getDeviceInfoDeprecated() {
            C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c10 = this.deviceInfoDeprecatedBuilder_;
            if (c10 != null) {
                return (DeviceInfoMessageProtobuf) c10.e();
            }
            DeviceInfoMessageProtobuf deviceInfoMessageProtobuf = this.deviceInfoDeprecated_;
            return deviceInfoMessageProtobuf == null ? DeviceInfoMessageProtobuf.getDefaultInstance() : deviceInfoMessageProtobuf;
        }

        public DeviceInfoMessageProtobuf.Builder getDeviceInfoDeprecatedBuilder() {
            this.bitField0_ |= 8;
            onChanged();
            return (DeviceInfoMessageProtobuf.Builder) getDeviceInfoDeprecatedFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder
        public DeviceInfoMessageProtobufOrBuilder getDeviceInfoDeprecatedOrBuilder() {
            C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c10 = this.deviceInfoDeprecatedBuilder_;
            if (c10 != null) {
                return (DeviceInfoMessageProtobufOrBuilder) c10.f();
            }
            DeviceInfoMessageProtobuf deviceInfoMessageProtobuf = this.deviceInfoDeprecated_;
            return deviceInfoMessageProtobuf == null ? DeviceInfoMessageProtobuf.getDefaultInstance() : deviceInfoMessageProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder
        public String getDisplayName() {
            Object obj = this.displayName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.displayName_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder
        public AbstractC4890h getDisplayNameBytes() {
            Object obj = this.displayName_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.displayName_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder
        public int getIdentifier() {
            return this.identifier_;
        }

        @Override // com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder
        public boolean getIsLocallyHosted() {
            return this.isLocallyHosted_;
        }

        @Override // com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder
        public OriginType getType() {
            OriginType originTypeForNumber = OriginType.forNumber(this.type_);
            return originTypeForNumber == null ? OriginType.Local : originTypeForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder
        public boolean hasDeviceInfoDeprecated() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder
        public boolean hasDisplayName() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder
        public boolean hasIdentifier() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder
        public boolean hasIsLocallyHosted() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder
        public boolean hasType() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRNowPlayingPlayerPathProto.internal_static_OriginProtobuf_fieldAccessorTable;
            fVar.c(OriginProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeDeviceInfoDeprecated(DeviceInfoMessageProtobuf deviceInfoMessageProtobuf) {
            DeviceInfoMessageProtobuf deviceInfoMessageProtobuf2;
            C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c10 = this.deviceInfoDeprecatedBuilder_;
            if (c10 != null) {
                c10.g(deviceInfoMessageProtobuf);
            } else if ((this.bitField0_ & 8) == 0 || (deviceInfoMessageProtobuf2 = this.deviceInfoDeprecated_) == null || deviceInfoMessageProtobuf2 == DeviceInfoMessageProtobuf.getDefaultInstance()) {
                this.deviceInfoDeprecated_ = deviceInfoMessageProtobuf;
            } else {
                getDeviceInfoDeprecatedBuilder().mergeFrom(deviceInfoMessageProtobuf);
            }
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setDeviceInfoDeprecated(DeviceInfoMessageProtobuf deviceInfoMessageProtobuf) {
            C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c10 = this.deviceInfoDeprecatedBuilder_;
            if (c10 == null) {
                deviceInfoMessageProtobuf.getClass();
                this.deviceInfoDeprecated_ = deviceInfoMessageProtobuf;
            } else {
                c10.i(deviceInfoMessageProtobuf);
            }
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setDisplayName(String str) {
            str.getClass();
            this.displayName_ = str;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setDisplayNameBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.displayName_ = abstractC4890h;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setIdentifier(int i10) {
            this.identifier_ = i10;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setIsLocallyHosted(boolean z10) {
            this.isLocallyHosted_ = z10;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setType(OriginType originType) {
            originType.getClass();
            this.bitField0_ |= 1;
            this.type_ = originType.getNumber();
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.type_ = 1;
            this.displayName_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public OriginProtobuf build() {
            OriginProtobuf originProtobufBuildPartial = buildPartial();
            if (originProtobufBuildPartial.isInitialized()) {
                return originProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) originProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public OriginProtobuf buildPartial() {
            OriginProtobuf originProtobuf = new OriginProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(originProtobuf);
            }
            onBuilt();
            return originProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public OriginProtobuf getDefaultInstanceForType() {
            return OriginProtobuf.getDefaultInstance();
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
            this.type_ = 1;
            this.displayName_ = "";
            this.identifier_ = 0;
            this.deviceInfoDeprecated_ = null;
            C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c10 = this.deviceInfoDeprecatedBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.deviceInfoDeprecatedBuilder_ = null;
            }
            this.isLocallyHosted_ = false;
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.type_ = 1;
            this.displayName_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof OriginProtobuf) {
                return mergeFrom((OriginProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setDeviceInfoDeprecated(DeviceInfoMessageProtobuf.Builder builder) {
            C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c10 = this.deviceInfoDeprecatedBuilder_;
            if (c10 == null) {
                this.deviceInfoDeprecated_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder mergeFrom(OriginProtobuf originProtobuf) {
            if (originProtobuf == OriginProtobuf.getDefaultInstance()) {
                return this;
            }
            if (originProtobuf.hasType()) {
                setType(originProtobuf.getType());
            }
            if (originProtobuf.hasDisplayName()) {
                this.displayName_ = originProtobuf.displayName_;
                this.bitField0_ |= 2;
                onChanged();
            }
            if (originProtobuf.hasIdentifier()) {
                setIdentifier(originProtobuf.getIdentifier());
            }
            if (originProtobuf.hasDeviceInfoDeprecated()) {
                mergeDeviceInfoDeprecated(originProtobuf.getDeviceInfoDeprecated());
            }
            if (originProtobuf.hasIsLocallyHosted()) {
                setIsLocallyHosted(originProtobuf.getIsLocallyHosted());
            }
            mo30mergeUnknownFields(originProtobuf.getUnknownFields());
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
                                if (OriginType.forNumber(iO) == null) {
                                    mergeUnknownVarintField(1, iO);
                                } else {
                                    this.type_ = iO;
                                    this.bitField0_ |= 1;
                                }
                            } else if (iF == 18) {
                                this.displayName_ = abstractC4892i.m();
                                this.bitField0_ |= 2;
                            } else if (iF == 24) {
                                this.identifier_ = abstractC4892i.t();
                                this.bitField0_ |= 4;
                            } else if (iF == 34) {
                                abstractC4892i.w(getDeviceInfoDeprecatedFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 8;
                            } else if (iF != 40) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                this.isLocallyHosted_ = abstractC4892i.l();
                                this.bitField0_ |= 16;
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

    public /* synthetic */ OriginProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static OriginProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRNowPlayingPlayerPathProto.internal_static_OriginProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static OriginProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (OriginProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static OriginProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<OriginProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OriginProtobuf)) {
            return super.equals(obj);
        }
        OriginProtobuf originProtobuf = (OriginProtobuf) obj;
        if (hasType() != originProtobuf.hasType()) {
            return false;
        }
        if ((hasType() && this.type_ != originProtobuf.type_) || hasDisplayName() != originProtobuf.hasDisplayName()) {
            return false;
        }
        if ((hasDisplayName() && !getDisplayName().equals(originProtobuf.getDisplayName())) || hasIdentifier() != originProtobuf.hasIdentifier()) {
            return false;
        }
        if ((hasIdentifier() && getIdentifier() != originProtobuf.getIdentifier()) || hasDeviceInfoDeprecated() != originProtobuf.hasDeviceInfoDeprecated()) {
            return false;
        }
        if ((!hasDeviceInfoDeprecated() || getDeviceInfoDeprecated().equals(originProtobuf.getDeviceInfoDeprecated())) && hasIsLocallyHosted() == originProtobuf.hasIsLocallyHosted()) {
            return (!hasIsLocallyHosted() || getIsLocallyHosted() == originProtobuf.getIsLocallyHosted()) && getUnknownFields().equals(originProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder
    public DeviceInfoMessageProtobuf getDeviceInfoDeprecated() {
        DeviceInfoMessageProtobuf deviceInfoMessageProtobuf = this.deviceInfoDeprecated_;
        return deviceInfoMessageProtobuf == null ? DeviceInfoMessageProtobuf.getDefaultInstance() : deviceInfoMessageProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder
    public DeviceInfoMessageProtobufOrBuilder getDeviceInfoDeprecatedOrBuilder() {
        DeviceInfoMessageProtobuf deviceInfoMessageProtobuf = this.deviceInfoDeprecated_;
        return deviceInfoMessageProtobuf == null ? DeviceInfoMessageProtobuf.getDefaultInstance() : deviceInfoMessageProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder
    public String getDisplayName() {
        Object obj = this.displayName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.displayName_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder
    public AbstractC4890h getDisplayNameBytes() {
        Object obj = this.displayName_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.displayName_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder
    public int getIdentifier() {
        return this.identifier_;
    }

    @Override // com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder
    public boolean getIsLocallyHosted() {
        return this.isLocallyHosted_;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<OriginProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iF = (this.bitField0_ & 1) != 0 ? AbstractC4896k.f(1, this.type_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iF += I.computeStringSize(2, this.displayName_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iF += AbstractC4896k.k(3, this.identifier_);
        }
        if ((this.bitField0_ & 8) != 0) {
            iF += AbstractC4896k.o(4, getDeviceInfoDeprecated());
        }
        if ((this.bitField0_ & 16) != 0) {
            iF += AbstractC4896k.b(5);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iF;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder
    public OriginType getType() {
        OriginType originTypeForNumber = OriginType.forNumber(this.type_);
        return originTypeForNumber == null ? OriginType.Local : originTypeForNumber;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder
    public boolean hasDeviceInfoDeprecated() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder
    public boolean hasDisplayName() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder
    public boolean hasIdentifier() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder
    public boolean hasIsLocallyHosted() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder
    public boolean hasType() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasType()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + this.type_;
        }
        if (hasDisplayName()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getDisplayName().hashCode();
        }
        if (hasIdentifier()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getIdentifier();
        }
        if (hasDeviceInfoDeprecated()) {
            iHashCode = b.a(iHashCode, 37, 4, 53) + getDeviceInfoDeprecated().hashCode();
        }
        if (hasIsLocallyHosted()) {
            iHashCode = b.a(iHashCode, 37, 5, 53) + K.b(getIsLocallyHosted());
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRNowPlayingPlayerPathProto.internal_static_OriginProtobuf_fieldAccessorTable;
        fVar.c(OriginProtobuf.class, Builder.class);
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
        return new OriginProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.H(1, this.type_);
        }
        if ((this.bitField0_ & 2) != 0) {
            I.writeString(abstractC4896k, 2, this.displayName_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC4896k.H(3, this.identifier_);
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC4896k.J(4, getDeviceInfoDeprecated());
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC4896k.x(5, this.isLocallyHosted_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private OriginProtobuf(I.b<?> bVar) {
        super(bVar);
        this.type_ = 1;
        this.displayName_ = "";
        this.identifier_ = 0;
        this.isLocallyHosted_ = false;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(OriginProtobuf originProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(originProtobuf);
    }

    public static OriginProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static OriginProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (OriginProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static OriginProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public OriginProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static OriginProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static OriginProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static OriginProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static OriginProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (OriginProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    private OriginProtobuf() {
        this.type_ = 1;
        this.displayName_ = "";
        this.identifier_ = 0;
        this.isLocallyHosted_ = false;
        this.memoizedIsInitialized = (byte) -1;
        this.type_ = 1;
        this.displayName_ = "";
    }

    public static OriginProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (OriginProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static OriginProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (OriginProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static OriginProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (OriginProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
