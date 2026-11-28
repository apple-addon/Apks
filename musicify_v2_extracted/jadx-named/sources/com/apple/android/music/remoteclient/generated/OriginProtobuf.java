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
public final class OriginProtobuf extends AbstractC17945I implements OriginProtobufOrBuilder {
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
    public static final InterfaceC18012s0<OriginProtobuf> PARSER = new AbstractC17979c<OriginProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.OriginProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public OriginProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = OriginProtobuf.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements OriginProtobufOrBuilder {
        private int bitField0_;
        private C17934C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> deviceInfoDeprecatedBuilder_;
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
                C17934C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c17934c0 = this.deviceInfoDeprecatedBuilder_;
                originProtobuf.deviceInfoDeprecated_ = c17934c0 == null ? this.deviceInfoDeprecated_ : (DeviceInfoMessageProtobuf) c17934c0.m23146b();
                i10 |= 8;
            }
            if ((i11 & 16) != 0) {
                originProtobuf.isLocallyHosted_ = this.isLocallyHosted_;
                i10 |= 16;
            }
            originProtobuf.bitField0_ |= i10;
        }

        public static final C18007q.b getDescriptor() {
            return MRNowPlayingPlayerPathProto.internal_static_OriginProtobuf_descriptor;
        }

        private C17934C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> getDeviceInfoDeprecatedFieldBuilder() {
            if (this.deviceInfoDeprecatedBuilder_ == null) {
                this.deviceInfoDeprecatedBuilder_ = new C17934C0<>(getDeviceInfoDeprecated(), getParentForChildren(), isClean());
                this.deviceInfoDeprecated_ = null;
            }
            return this.deviceInfoDeprecatedBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (AbstractC17945I.alwaysUseFieldBuilders) {
                getDeviceInfoDeprecatedFieldBuilder();
            }
        }

        public Builder clearDeviceInfoDeprecated() {
            this.bitField0_ &= -9;
            this.deviceInfoDeprecated_ = null;
            C17934C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c17934c0 = this.deviceInfoDeprecatedBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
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

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRNowPlayingPlayerPathProto.internal_static_OriginProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder
        public DeviceInfoMessageProtobuf getDeviceInfoDeprecated() {
            C17934C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c17934c0 = this.deviceInfoDeprecatedBuilder_;
            if (c17934c0 != null) {
                return (DeviceInfoMessageProtobuf) c17934c0.m23149e();
            }
            DeviceInfoMessageProtobuf deviceInfoMessageProtobuf = this.deviceInfoDeprecated_;
            return deviceInfoMessageProtobuf == null ? DeviceInfoMessageProtobuf.getDefaultInstance() : deviceInfoMessageProtobuf;
        }

        public DeviceInfoMessageProtobuf.Builder getDeviceInfoDeprecatedBuilder() {
            this.bitField0_ |= 8;
            onChanged();
            return (DeviceInfoMessageProtobuf.Builder) getDeviceInfoDeprecatedFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder
        public DeviceInfoMessageProtobufOrBuilder getDeviceInfoDeprecatedOrBuilder() {
            C17934C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c17934c0 = this.deviceInfoDeprecatedBuilder_;
            if (c17934c0 != null) {
                return (DeviceInfoMessageProtobufOrBuilder) c17934c0.m23150f();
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
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.displayName_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder
        public AbstractC17989h getDisplayNameBytes() {
            Object obj = this.displayName_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.displayName_ = hVarM23436g;
            return hVarM23436g;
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

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRNowPlayingPlayerPathProto.internal_static_OriginProtobuf_fieldAccessorTable;
            fVar.m23256c(OriginProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeDeviceInfoDeprecated(DeviceInfoMessageProtobuf deviceInfoMessageProtobuf) {
            DeviceInfoMessageProtobuf deviceInfoMessageProtobuf2;
            C17934C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c17934c0 = this.deviceInfoDeprecatedBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(deviceInfoMessageProtobuf);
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
            C17934C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c17934c0 = this.deviceInfoDeprecatedBuilder_;
            if (c17934c0 == null) {
                deviceInfoMessageProtobuf.getClass();
                this.deviceInfoDeprecated_ = deviceInfoMessageProtobuf;
            } else {
                c17934c0.m23153i(deviceInfoMessageProtobuf);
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

        public Builder setDisplayNameBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.displayName_ = abstractC17989h;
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

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.type_ = 1;
            this.displayName_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public OriginProtobuf build() {
            OriginProtobuf originProtobufBuildPartial = buildPartial();
            if (originProtobufBuildPartial.isInitialized()) {
                return originProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) originProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public OriginProtobuf buildPartial() {
            OriginProtobuf originProtobuf = new OriginProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(originProtobuf);
            }
            onBuilt();
            return originProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public OriginProtobuf getDefaultInstanceForType() {
            return OriginProtobuf.getDefaultInstance();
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
            this.type_ = 1;
            this.displayName_ = "";
            this.identifier_ = 0;
            this.deviceInfoDeprecated_ = null;
            C17934C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c17934c0 = this.deviceInfoDeprecatedBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.deviceInfoDeprecatedBuilder_ = null;
            }
            this.isLocallyHosted_ = false;
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.type_ = 1;
            this.displayName_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof OriginProtobuf) {
                return mergeFrom((OriginProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setDeviceInfoDeprecated(DeviceInfoMessageProtobuf.Builder builder) {
            C17934C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c17934c0 = this.deviceInfoDeprecatedBuilder_;
            if (c17934c0 == null) {
                this.deviceInfoDeprecated_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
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
            mo32335mergeUnknownFields(originProtobuf.getUnknownFields());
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
                                if (OriginType.forNumber(iMo23475o) == null) {
                                    mergeUnknownVarintField(1, iMo23475o);
                                } else {
                                    this.type_ = iMo23475o;
                                    this.bitField0_ |= 1;
                                }
                            } else if (iMo23461F == 18) {
                                this.displayName_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 2;
                            } else if (iMo23461F == 24) {
                                this.identifier_ = abstractC17991i.mo23480t();
                                this.bitField0_ |= 4;
                            } else if (iMo23461F == 34) {
                                abstractC17991i.mo23483w(getDeviceInfoDeprecatedFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 8;
                            } else if (iMo23461F != 40) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                this.isLocallyHosted_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 16;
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

    public /* synthetic */ OriginProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static OriginProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRNowPlayingPlayerPathProto.internal_static_OriginProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static OriginProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (OriginProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static OriginProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<OriginProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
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
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.displayName_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder
    public AbstractC17989h getDisplayNameBytes() {
        Object obj = this.displayName_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.displayName_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder
    public int getIdentifier() {
        return this.identifier_;
    }

    @Override // com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder
    public boolean getIsLocallyHosted() {
        return this.isLocallyHosted_;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<OriginProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23563f = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23563f(1, this.type_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM23563f += AbstractC17945I.computeStringSize(2, this.displayName_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iM23563f += AbstractC17995k.m23568k(3, this.identifier_);
        }
        if ((this.bitField0_ & 8) != 0) {
            iM23563f += AbstractC17995k.m23572o(4, getDeviceInfoDeprecated());
        }
        if ((this.bitField0_ & 16) != 0) {
            iM23563f += AbstractC17995k.m23559b(5);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iM23563f;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder
    public OriginType getType() {
        OriginType originTypeForNumber = OriginType.forNumber(this.type_);
        return originTypeForNumber == null ? OriginType.Local : originTypeForNumber;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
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

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasType()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + this.type_;
        }
        if (hasDisplayName()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getDisplayName().hashCode();
        }
        if (hasIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getIdentifier();
        }
        if (hasDeviceInfoDeprecated()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + getDeviceInfoDeprecated().hashCode();
        }
        if (hasIsLocallyHosted()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 5, 53) + C17949K.m23277b(getIsLocallyHosted());
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRNowPlayingPlayerPathProto.internal_static_OriginProtobuf_fieldAccessorTable;
        fVar.m23256c(OriginProtobuf.class, Builder.class);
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
        return new OriginProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23586H(1, this.type_);
        }
        if ((this.bitField0_ & 2) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 2, this.displayName_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC17995k.mo23586H(3, this.identifier_);
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC17995k.mo23588J(4, getDeviceInfoDeprecated());
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC17995k.mo23602x(5, this.isLocallyHosted_);
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private OriginProtobuf(AbstractC17945I.b<?> bVar) {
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

    public static OriginProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static OriginProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (OriginProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static OriginProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public OriginProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static OriginProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static OriginProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static OriginProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static OriginProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (OriginProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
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

    public static OriginProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (OriginProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static OriginProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (OriginProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static OriginProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (OriginProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
