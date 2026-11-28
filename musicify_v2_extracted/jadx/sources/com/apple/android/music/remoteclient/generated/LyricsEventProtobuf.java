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
public final class LyricsEventProtobuf extends I implements LyricsEventProtobufOrBuilder {
    public static final int ENDTIME_FIELD_NUMBER = 2;
    public static final int STARTTIME_FIELD_NUMBER = 1;
    public static final int TOKEN_FIELD_NUMBER = 3;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private double endTime_;
    private byte memoizedIsInitialized;
    private double startTime_;
    private LyricsTokenProtobuf token_;
    private static final LyricsEventProtobuf DEFAULT_INSTANCE = new LyricsEventProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<LyricsEventProtobuf> PARSER = new AbstractC4880c<LyricsEventProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.LyricsEventProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public LyricsEventProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = LyricsEventProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements LyricsEventProtobufOrBuilder {
        private int bitField0_;
        private double endTime_;
        private double startTime_;
        private C0<LyricsTokenProtobuf, LyricsTokenProtobuf.Builder, LyricsTokenProtobufOrBuilder> tokenBuilder_;
        private LyricsTokenProtobuf token_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(LyricsEventProtobuf lyricsEventProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                lyricsEventProtobuf.startTime_ = this.startTime_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                lyricsEventProtobuf.endTime_ = this.endTime_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                C0<LyricsTokenProtobuf, LyricsTokenProtobuf.Builder, LyricsTokenProtobufOrBuilder> c10 = this.tokenBuilder_;
                lyricsEventProtobuf.token_ = c10 == null ? this.token_ : (LyricsTokenProtobuf) c10.b();
                i10 |= 4;
            }
            lyricsEventProtobuf.bitField0_ |= i10;
        }

        public static final C4908q.b getDescriptor() {
            return MRContentItemProto.internal_static_LyricsEventProtobuf_descriptor;
        }

        private C0<LyricsTokenProtobuf, LyricsTokenProtobuf.Builder, LyricsTokenProtobufOrBuilder> getTokenFieldBuilder() {
            if (this.tokenBuilder_ == null) {
                this.tokenBuilder_ = new C0<>(getToken(), getParentForChildren(), isClean());
                this.token_ = null;
            }
            return this.tokenBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (I.alwaysUseFieldBuilders) {
                getTokenFieldBuilder();
            }
        }

        public Builder clearEndTime() {
            this.bitField0_ &= -3;
            this.endTime_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearStartTime() {
            this.bitField0_ &= -2;
            this.startTime_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearToken() {
            this.bitField0_ &= -5;
            this.token_ = null;
            C0<LyricsTokenProtobuf, LyricsTokenProtobuf.Builder, LyricsTokenProtobufOrBuilder> c10 = this.tokenBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.tokenBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRContentItemProto.internal_static_LyricsEventProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.LyricsEventProtobufOrBuilder
        public double getEndTime() {
            return this.endTime_;
        }

        @Override // com.apple.android.music.remoteclient.generated.LyricsEventProtobufOrBuilder
        public double getStartTime() {
            return this.startTime_;
        }

        @Override // com.apple.android.music.remoteclient.generated.LyricsEventProtobufOrBuilder
        public LyricsTokenProtobuf getToken() {
            C0<LyricsTokenProtobuf, LyricsTokenProtobuf.Builder, LyricsTokenProtobufOrBuilder> c10 = this.tokenBuilder_;
            if (c10 != null) {
                return (LyricsTokenProtobuf) c10.e();
            }
            LyricsTokenProtobuf lyricsTokenProtobuf = this.token_;
            return lyricsTokenProtobuf == null ? LyricsTokenProtobuf.getDefaultInstance() : lyricsTokenProtobuf;
        }

        public LyricsTokenProtobuf.Builder getTokenBuilder() {
            this.bitField0_ |= 4;
            onChanged();
            return (LyricsTokenProtobuf.Builder) getTokenFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.LyricsEventProtobufOrBuilder
        public LyricsTokenProtobufOrBuilder getTokenOrBuilder() {
            C0<LyricsTokenProtobuf, LyricsTokenProtobuf.Builder, LyricsTokenProtobufOrBuilder> c10 = this.tokenBuilder_;
            if (c10 != null) {
                return (LyricsTokenProtobufOrBuilder) c10.f();
            }
            LyricsTokenProtobuf lyricsTokenProtobuf = this.token_;
            return lyricsTokenProtobuf == null ? LyricsTokenProtobuf.getDefaultInstance() : lyricsTokenProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.LyricsEventProtobufOrBuilder
        public boolean hasEndTime() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.LyricsEventProtobufOrBuilder
        public boolean hasStartTime() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.LyricsEventProtobufOrBuilder
        public boolean hasToken() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRContentItemProto.internal_static_LyricsEventProtobuf_fieldAccessorTable;
            fVar.c(LyricsEventProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeToken(LyricsTokenProtobuf lyricsTokenProtobuf) {
            LyricsTokenProtobuf lyricsTokenProtobuf2;
            C0<LyricsTokenProtobuf, LyricsTokenProtobuf.Builder, LyricsTokenProtobufOrBuilder> c10 = this.tokenBuilder_;
            if (c10 != null) {
                c10.g(lyricsTokenProtobuf);
            } else if ((this.bitField0_ & 4) == 0 || (lyricsTokenProtobuf2 = this.token_) == null || lyricsTokenProtobuf2 == LyricsTokenProtobuf.getDefaultInstance()) {
                this.token_ = lyricsTokenProtobuf;
            } else {
                getTokenBuilder().mergeFrom(lyricsTokenProtobuf);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setEndTime(double d10) {
            this.endTime_ = d10;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setStartTime(double d10) {
            this.startTime_ = d10;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setToken(LyricsTokenProtobuf lyricsTokenProtobuf) {
            C0<LyricsTokenProtobuf, LyricsTokenProtobuf.Builder, LyricsTokenProtobufOrBuilder> c10 = this.tokenBuilder_;
            if (c10 == null) {
                lyricsTokenProtobuf.getClass();
                this.token_ = lyricsTokenProtobuf;
            } else {
                c10.i(lyricsTokenProtobuf);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public LyricsEventProtobuf build() {
            LyricsEventProtobuf lyricsEventProtobufBuildPartial = buildPartial();
            if (lyricsEventProtobufBuildPartial.isInitialized()) {
                return lyricsEventProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) lyricsEventProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public LyricsEventProtobuf buildPartial() {
            LyricsEventProtobuf lyricsEventProtobuf = new LyricsEventProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(lyricsEventProtobuf);
            }
            onBuilt();
            return lyricsEventProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public LyricsEventProtobuf getDefaultInstanceForType() {
            return LyricsEventProtobuf.getDefaultInstance();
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
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public Builder mo27clear() {
            super.mo27clear();
            this.bitField0_ = 0;
            this.startTime_ = 0.0d;
            this.endTime_ = 0.0d;
            this.token_ = null;
            C0<LyricsTokenProtobuf, LyricsTokenProtobuf.Builder, LyricsTokenProtobufOrBuilder> c10 = this.tokenBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.tokenBuilder_ = null;
            }
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof LyricsEventProtobuf) {
                return mergeFrom((LyricsEventProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setToken(LyricsTokenProtobuf.Builder builder) {
            C0<LyricsTokenProtobuf, LyricsTokenProtobuf.Builder, LyricsTokenProtobufOrBuilder> c10 = this.tokenBuilder_;
            if (c10 == null) {
                this.token_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder mergeFrom(LyricsEventProtobuf lyricsEventProtobuf) {
            if (lyricsEventProtobuf == LyricsEventProtobuf.getDefaultInstance()) {
                return this;
            }
            if (lyricsEventProtobuf.hasStartTime()) {
                setStartTime(lyricsEventProtobuf.getStartTime());
            }
            if (lyricsEventProtobuf.hasEndTime()) {
                setEndTime(lyricsEventProtobuf.getEndTime());
            }
            if (lyricsEventProtobuf.hasToken()) {
                mergeToken(lyricsEventProtobuf.getToken());
            }
            mo30mergeUnknownFields(lyricsEventProtobuf.getUnknownFields());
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
                                this.startTime_ = abstractC4892i.n();
                                this.bitField0_ |= 1;
                            } else if (iF == 17) {
                                this.endTime_ = abstractC4892i.n();
                                this.bitField0_ |= 2;
                            } else if (iF != 26) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                abstractC4892i.w(getTokenFieldBuilder().d(), c4919x);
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

    public /* synthetic */ LyricsEventProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static LyricsEventProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRContentItemProto.internal_static_LyricsEventProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static LyricsEventProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LyricsEventProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static LyricsEventProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<LyricsEventProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LyricsEventProtobuf)) {
            return super.equals(obj);
        }
        LyricsEventProtobuf lyricsEventProtobuf = (LyricsEventProtobuf) obj;
        if (hasStartTime() != lyricsEventProtobuf.hasStartTime()) {
            return false;
        }
        if ((hasStartTime() && Double.doubleToLongBits(getStartTime()) != Double.doubleToLongBits(lyricsEventProtobuf.getStartTime())) || hasEndTime() != lyricsEventProtobuf.hasEndTime()) {
            return false;
        }
        if ((!hasEndTime() || Double.doubleToLongBits(getEndTime()) == Double.doubleToLongBits(lyricsEventProtobuf.getEndTime())) && hasToken() == lyricsEventProtobuf.hasToken()) {
            return (!hasToken() || getToken().equals(lyricsEventProtobuf.getToken())) && getUnknownFields().equals(lyricsEventProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.LyricsEventProtobufOrBuilder
    public double getEndTime() {
        return this.endTime_;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<LyricsEventProtobuf> getParserForType() {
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
            iE += AbstractC4896k.e(2);
        }
        if ((this.bitField0_ & 4) != 0) {
            iE += AbstractC4896k.o(3, getToken());
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iE;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.LyricsEventProtobufOrBuilder
    public double getStartTime() {
        return this.startTime_;
    }

    @Override // com.apple.android.music.remoteclient.generated.LyricsEventProtobufOrBuilder
    public LyricsTokenProtobuf getToken() {
        LyricsTokenProtobuf lyricsTokenProtobuf = this.token_;
        return lyricsTokenProtobuf == null ? LyricsTokenProtobuf.getDefaultInstance() : lyricsTokenProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.LyricsEventProtobufOrBuilder
    public LyricsTokenProtobufOrBuilder getTokenOrBuilder() {
        LyricsTokenProtobuf lyricsTokenProtobuf = this.token_;
        return lyricsTokenProtobuf == null ? LyricsTokenProtobuf.getDefaultInstance() : lyricsTokenProtobuf;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.LyricsEventProtobufOrBuilder
    public boolean hasEndTime() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.LyricsEventProtobufOrBuilder
    public boolean hasStartTime() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.LyricsEventProtobufOrBuilder
    public boolean hasToken() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasStartTime()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + K.c(Double.doubleToLongBits(getStartTime()));
        }
        if (hasEndTime()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + K.c(Double.doubleToLongBits(getEndTime()));
        }
        if (hasToken()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getToken().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRContentItemProto.internal_static_LyricsEventProtobuf_fieldAccessorTable;
        fVar.c(LyricsEventProtobuf.class, Builder.class);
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
        return new LyricsEventProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.B(1, this.startTime_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC4896k.B(2, this.endTime_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC4896k.J(3, getToken());
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private LyricsEventProtobuf(I.b<?> bVar) {
        super(bVar);
        this.startTime_ = 0.0d;
        this.endTime_ = 0.0d;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(LyricsEventProtobuf lyricsEventProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(lyricsEventProtobuf);
    }

    public static LyricsEventProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static LyricsEventProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (LyricsEventProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static LyricsEventProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public LyricsEventProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static LyricsEventProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static LyricsEventProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    private LyricsEventProtobuf() {
        this.startTime_ = 0.0d;
        this.endTime_ = 0.0d;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static LyricsEventProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static LyricsEventProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (LyricsEventProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static LyricsEventProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (LyricsEventProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static LyricsEventProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (LyricsEventProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static LyricsEventProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (LyricsEventProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
