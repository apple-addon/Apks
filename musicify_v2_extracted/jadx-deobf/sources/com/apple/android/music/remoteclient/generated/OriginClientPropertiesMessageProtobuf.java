package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17979c;
import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.AbstractC17991i;
import com.google.protobuf.AbstractC17995k;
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
public final class OriginClientPropertiesMessageProtobuf extends AbstractC17945I implements OriginClientPropertiesMessageProtobufOrBuilder {
    public static final int DEVICEPLAYBACKSESSIONID_FIELD_NUMBER = 2;
    public static final int LASTPLAYINGTIMESTAMP_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private volatile Object devicePlaybackSessionID_;
    private double lastPlayingTimestamp_;
    private byte memoizedIsInitialized;
    private static final OriginClientPropertiesMessageProtobuf DEFAULT_INSTANCE = new OriginClientPropertiesMessageProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<OriginClientPropertiesMessageProtobuf> PARSER = new AbstractC17979c<OriginClientPropertiesMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public OriginClientPropertiesMessageProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = OriginClientPropertiesMessageProtobuf.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements OriginClientPropertiesMessageProtobufOrBuilder {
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

        public static final C18007q.b getDescriptor() {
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

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MROriginClientPropertiesMessageProto.internal_static_OriginClientPropertiesMessageProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobufOrBuilder
        public String getDevicePlaybackSessionID() {
            Object obj = this.devicePlaybackSessionID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.devicePlaybackSessionID_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobufOrBuilder
        public AbstractC17989h getDevicePlaybackSessionIDBytes() {
            Object obj = this.devicePlaybackSessionID_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.devicePlaybackSessionID_ = hVarM23436g;
            return hVarM23436g;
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

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MROriginClientPropertiesMessageProto.f49638xef0438ad;
            fVar.m23256c(OriginClientPropertiesMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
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

        public Builder setDevicePlaybackSessionIDBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.devicePlaybackSessionID_ = abstractC17989h;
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

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.devicePlaybackSessionID_ = "";
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public OriginClientPropertiesMessageProtobuf build() {
            OriginClientPropertiesMessageProtobuf originClientPropertiesMessageProtobufBuildPartial = buildPartial();
            if (originClientPropertiesMessageProtobufBuildPartial.isInitialized()) {
                return originClientPropertiesMessageProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) originClientPropertiesMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public OriginClientPropertiesMessageProtobuf buildPartial() {
            OriginClientPropertiesMessageProtobuf originClientPropertiesMessageProtobuf = new OriginClientPropertiesMessageProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(originClientPropertiesMessageProtobuf);
            }
            onBuilt();
            return originClientPropertiesMessageProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public OriginClientPropertiesMessageProtobuf getDefaultInstanceForType() {
            return OriginClientPropertiesMessageProtobuf.getDefaultInstance();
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

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.devicePlaybackSessionID_ = "";
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: clear */
        public Builder mo32332clear() {
            super.mo32332clear();
            this.bitField0_ = 0;
            this.lastPlayingTimestamp_ = 0.0d;
            this.devicePlaybackSessionID_ = "";
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof OriginClientPropertiesMessageProtobuf) {
                return mergeFrom((OriginClientPropertiesMessageProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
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
            mo32335mergeUnknownFields(originClientPropertiesMessageProtobuf.getUnknownFields());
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
                            if (iMo23461F == 9) {
                                this.lastPlayingTimestamp_ = abstractC17991i.mo23474n();
                                this.bitField0_ |= 1;
                            } else if (iMo23461F != 18) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                this.devicePlaybackSessionID_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 2;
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

    public /* synthetic */ OriginClientPropertiesMessageProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static OriginClientPropertiesMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MROriginClientPropertiesMessageProto.internal_static_OriginClientPropertiesMessageProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static OriginClientPropertiesMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (OriginClientPropertiesMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static OriginClientPropertiesMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<OriginClientPropertiesMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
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
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.devicePlaybackSessionID_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobufOrBuilder
    public AbstractC17989h getDevicePlaybackSessionIDBytes() {
        Object obj = this.devicePlaybackSessionID_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.devicePlaybackSessionID_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobufOrBuilder
    public double getLastPlayingTimestamp() {
        return this.lastPlayingTimestamp_;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<OriginClientPropertiesMessageProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23562e = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23562e(1) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM23562e += AbstractC17945I.computeStringSize(2, this.devicePlaybackSessionID_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iM23562e;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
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

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasLastPlayingTimestamp()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + C17949K.m23278c(Double.doubleToLongBits(getLastPlayingTimestamp()));
        }
        if (hasDevicePlaybackSessionID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getDevicePlaybackSessionID().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MROriginClientPropertiesMessageProto.f49638xef0438ad;
        fVar.m23256c(OriginClientPropertiesMessageProtobuf.class, Builder.class);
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
        return new OriginClientPropertiesMessageProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.m23580B(1, this.lastPlayingTimestamp_);
        }
        if ((this.bitField0_ & 2) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 2, this.devicePlaybackSessionID_);
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private OriginClientPropertiesMessageProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.lastPlayingTimestamp_ = 0.0d;
        this.devicePlaybackSessionID_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(OriginClientPropertiesMessageProtobuf originClientPropertiesMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(originClientPropertiesMessageProtobuf);
    }

    public static OriginClientPropertiesMessageProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static OriginClientPropertiesMessageProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (OriginClientPropertiesMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static OriginClientPropertiesMessageProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public OriginClientPropertiesMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static OriginClientPropertiesMessageProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static OriginClientPropertiesMessageProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    private OriginClientPropertiesMessageProtobuf() {
        this.lastPlayingTimestamp_ = 0.0d;
        this.devicePlaybackSessionID_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.devicePlaybackSessionID_ = "";
    }

    public static OriginClientPropertiesMessageProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static OriginClientPropertiesMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (OriginClientPropertiesMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static OriginClientPropertiesMessageProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (OriginClientPropertiesMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static OriginClientPropertiesMessageProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (OriginClientPropertiesMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static OriginClientPropertiesMessageProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (OriginClientPropertiesMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
