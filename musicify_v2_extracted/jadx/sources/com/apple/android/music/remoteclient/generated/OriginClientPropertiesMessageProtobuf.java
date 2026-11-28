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
public final class OriginClientPropertiesMessageProtobuf extends I implements OriginClientPropertiesMessageProtobufOrBuilder {
    public static final int DEVICEPLAYBACKSESSIONID_FIELD_NUMBER = 2;
    public static final int LASTPLAYINGTIMESTAMP_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private volatile Object devicePlaybackSessionID_;
    private double lastPlayingTimestamp_;
    private byte memoizedIsInitialized;
    private static final OriginClientPropertiesMessageProtobuf DEFAULT_INSTANCE = new OriginClientPropertiesMessageProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<OriginClientPropertiesMessageProtobuf> PARSER = new AbstractC4880c<OriginClientPropertiesMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public OriginClientPropertiesMessageProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = OriginClientPropertiesMessageProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements OriginClientPropertiesMessageProtobufOrBuilder {
        private int bitField0_;
        private Object devicePlaybackSessionID_;
        private double lastPlayingTimestamp_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(OriginClientPropertiesMessageProtobuf originClientPropertiesMessageProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                originClientPropertiesMessageProtobuf.lastPlayingTimestamp_ = this.lastPlayingTimestamp_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                originClientPropertiesMessageProtobuf.devicePlaybackSessionID_ = this.devicePlaybackSessionID_;
                i10 |= 2;
            }
            originClientPropertiesMessageProtobuf.bitField0_ |= i10;
        }

        public static final C4908q.b getDescriptor() {
            return MROriginClientPropertiesMessageProto.internal_static_OriginClientPropertiesMessageProtobuf_descriptor;
        }

        public Builder clearDevicePlaybackSessionID() {
            this.devicePlaybackSessionID_ = OriginClientPropertiesMessageProtobuf.getDefaultInstance().getDevicePlaybackSessionID();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        public Builder clearLastPlayingTimestamp() {
            this.bitField0_ &= -2;
            this.lastPlayingTimestamp_ = 0.0d;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MROriginClientPropertiesMessageProto.internal_static_OriginClientPropertiesMessageProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobufOrBuilder
        public String getDevicePlaybackSessionID() {
            Object obj = this.devicePlaybackSessionID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.devicePlaybackSessionID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobufOrBuilder
        public AbstractC4890h getDevicePlaybackSessionIDBytes() {
            Object obj = this.devicePlaybackSessionID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.devicePlaybackSessionID_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobufOrBuilder
        public double getLastPlayingTimestamp() {
            return this.lastPlayingTimestamp_;
        }

        @Override // com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobufOrBuilder
        public boolean hasDevicePlaybackSessionID() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobufOrBuilder
        public boolean hasLastPlayingTimestamp() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MROriginClientPropertiesMessageProto.internal_static_OriginClientPropertiesMessageProtobuf_fieldAccessorTable;
            fVar.c(OriginClientPropertiesMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setDevicePlaybackSessionID(String str) {
            str.getClass();
            this.devicePlaybackSessionID_ = str;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setDevicePlaybackSessionIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.devicePlaybackSessionID_ = abstractC4890h;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setLastPlayingTimestamp(double d10) {
            this.lastPlayingTimestamp_ = d10;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.devicePlaybackSessionID_ = "";
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public OriginClientPropertiesMessageProtobuf build() {
            OriginClientPropertiesMessageProtobuf originClientPropertiesMessageProtobufBuildPartial = buildPartial();
            if (originClientPropertiesMessageProtobufBuildPartial.isInitialized()) {
                return originClientPropertiesMessageProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) originClientPropertiesMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public OriginClientPropertiesMessageProtobuf buildPartial() {
            OriginClientPropertiesMessageProtobuf originClientPropertiesMessageProtobuf = new OriginClientPropertiesMessageProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(originClientPropertiesMessageProtobuf);
            }
            onBuilt();
            return originClientPropertiesMessageProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public OriginClientPropertiesMessageProtobuf getDefaultInstanceForType() {
            return OriginClientPropertiesMessageProtobuf.getDefaultInstance();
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
            this.devicePlaybackSessionID_ = "";
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public Builder mo27clear() {
            super.mo27clear();
            this.bitField0_ = 0;
            this.lastPlayingTimestamp_ = 0.0d;
            this.devicePlaybackSessionID_ = "";
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof OriginClientPropertiesMessageProtobuf) {
                return mergeFrom((OriginClientPropertiesMessageProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder mergeFrom(OriginClientPropertiesMessageProtobuf originClientPropertiesMessageProtobuf) {
            if (originClientPropertiesMessageProtobuf == OriginClientPropertiesMessageProtobuf.getDefaultInstance()) {
                return this;
            }
            if (originClientPropertiesMessageProtobuf.hasLastPlayingTimestamp()) {
                setLastPlayingTimestamp(originClientPropertiesMessageProtobuf.getLastPlayingTimestamp());
            }
            if (originClientPropertiesMessageProtobuf.hasDevicePlaybackSessionID()) {
                this.devicePlaybackSessionID_ = originClientPropertiesMessageProtobuf.devicePlaybackSessionID_;
                this.bitField0_ |= 2;
                onChanged();
            }
            mo30mergeUnknownFields(originClientPropertiesMessageProtobuf.getUnknownFields());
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
                            if (iF == 9) {
                                this.lastPlayingTimestamp_ = abstractC4892i.n();
                                this.bitField0_ |= 1;
                            } else if (iF != 18) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                this.devicePlaybackSessionID_ = abstractC4892i.m();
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

    public /* synthetic */ OriginClientPropertiesMessageProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static OriginClientPropertiesMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MROriginClientPropertiesMessageProto.internal_static_OriginClientPropertiesMessageProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static OriginClientPropertiesMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (OriginClientPropertiesMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static OriginClientPropertiesMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<OriginClientPropertiesMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OriginClientPropertiesMessageProtobuf)) {
            return super.equals(obj);
        }
        OriginClientPropertiesMessageProtobuf originClientPropertiesMessageProtobuf = (OriginClientPropertiesMessageProtobuf) obj;
        if (hasLastPlayingTimestamp() != originClientPropertiesMessageProtobuf.hasLastPlayingTimestamp()) {
            return false;
        }
        if ((!hasLastPlayingTimestamp() || Double.doubleToLongBits(getLastPlayingTimestamp()) == Double.doubleToLongBits(originClientPropertiesMessageProtobuf.getLastPlayingTimestamp())) && hasDevicePlaybackSessionID() == originClientPropertiesMessageProtobuf.hasDevicePlaybackSessionID()) {
            return (!hasDevicePlaybackSessionID() || getDevicePlaybackSessionID().equals(originClientPropertiesMessageProtobuf.getDevicePlaybackSessionID())) && getUnknownFields().equals(originClientPropertiesMessageProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobufOrBuilder
    public String getDevicePlaybackSessionID() {
        Object obj = this.devicePlaybackSessionID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.devicePlaybackSessionID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobufOrBuilder
    public AbstractC4890h getDevicePlaybackSessionIDBytes() {
        Object obj = this.devicePlaybackSessionID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.devicePlaybackSessionID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobufOrBuilder
    public double getLastPlayingTimestamp() {
        return this.lastPlayingTimestamp_;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<OriginClientPropertiesMessageProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iE = (this.bitField0_ & 1) != 0 ? AbstractC4896k.e(1) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iE += I.computeStringSize(2, this.devicePlaybackSessionID_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iE;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobufOrBuilder
    public boolean hasDevicePlaybackSessionID() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobufOrBuilder
    public boolean hasLastPlayingTimestamp() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasLastPlayingTimestamp()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + K.c(Double.doubleToLongBits(getLastPlayingTimestamp()));
        }
        if (hasDevicePlaybackSessionID()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getDevicePlaybackSessionID().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MROriginClientPropertiesMessageProto.internal_static_OriginClientPropertiesMessageProtobuf_fieldAccessorTable;
        fVar.c(OriginClientPropertiesMessageProtobuf.class, Builder.class);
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
        return new OriginClientPropertiesMessageProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.B(1, this.lastPlayingTimestamp_);
        }
        if ((this.bitField0_ & 2) != 0) {
            I.writeString(abstractC4896k, 2, this.devicePlaybackSessionID_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private OriginClientPropertiesMessageProtobuf(I.b<?> bVar) {
        super(bVar);
        this.lastPlayingTimestamp_ = 0.0d;
        this.devicePlaybackSessionID_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(OriginClientPropertiesMessageProtobuf originClientPropertiesMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(originClientPropertiesMessageProtobuf);
    }

    public static OriginClientPropertiesMessageProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static OriginClientPropertiesMessageProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (OriginClientPropertiesMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static OriginClientPropertiesMessageProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public OriginClientPropertiesMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static OriginClientPropertiesMessageProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static OriginClientPropertiesMessageProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    private OriginClientPropertiesMessageProtobuf() {
        this.lastPlayingTimestamp_ = 0.0d;
        this.devicePlaybackSessionID_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.devicePlaybackSessionID_ = "";
    }

    public static OriginClientPropertiesMessageProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static OriginClientPropertiesMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (OriginClientPropertiesMessageProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static OriginClientPropertiesMessageProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (OriginClientPropertiesMessageProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static OriginClientPropertiesMessageProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (OriginClientPropertiesMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static OriginClientPropertiesMessageProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (OriginClientPropertiesMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
