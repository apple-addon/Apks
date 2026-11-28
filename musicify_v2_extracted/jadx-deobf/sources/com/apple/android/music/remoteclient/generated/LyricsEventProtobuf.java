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
public final class LyricsEventProtobuf extends AbstractC17945I implements LyricsEventProtobufOrBuilder {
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
    public static final InterfaceC18012s0<LyricsEventProtobuf> PARSER = new AbstractC17979c<LyricsEventProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.LyricsEventProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public LyricsEventProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = LyricsEventProtobuf.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements LyricsEventProtobufOrBuilder {
        private int bitField0_;
        private double endTime_;
        private double startTime_;
        private C17934C0<LyricsTokenProtobuf, LyricsTokenProtobuf.Builder, LyricsTokenProtobufOrBuilder> tokenBuilder_;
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
                C17934C0<LyricsTokenProtobuf, LyricsTokenProtobuf.Builder, LyricsTokenProtobufOrBuilder> c17934c0 = this.tokenBuilder_;
                lyricsEventProtobuf.token_ = c17934c0 == null ? this.token_ : (LyricsTokenProtobuf) c17934c0.m23146b();
                i10 |= 4;
            }
            lyricsEventProtobuf.bitField0_ |= i10;
        }

        public static final C18007q.b getDescriptor() {
            return MRContentItemProto.internal_static_LyricsEventProtobuf_descriptor;
        }

        private C17934C0<LyricsTokenProtobuf, LyricsTokenProtobuf.Builder, LyricsTokenProtobufOrBuilder> getTokenFieldBuilder() {
            if (this.tokenBuilder_ == null) {
                this.tokenBuilder_ = new C17934C0<>(getToken(), getParentForChildren(), isClean());
                this.token_ = null;
            }
            return this.tokenBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (AbstractC17945I.alwaysUseFieldBuilders) {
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
            C17934C0<LyricsTokenProtobuf, LyricsTokenProtobuf.Builder, LyricsTokenProtobufOrBuilder> c17934c0 = this.tokenBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.tokenBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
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
            C17934C0<LyricsTokenProtobuf, LyricsTokenProtobuf.Builder, LyricsTokenProtobufOrBuilder> c17934c0 = this.tokenBuilder_;
            if (c17934c0 != null) {
                return (LyricsTokenProtobuf) c17934c0.m23149e();
            }
            LyricsTokenProtobuf lyricsTokenProtobuf = this.token_;
            return lyricsTokenProtobuf == null ? LyricsTokenProtobuf.getDefaultInstance() : lyricsTokenProtobuf;
        }

        public LyricsTokenProtobuf.Builder getTokenBuilder() {
            this.bitField0_ |= 4;
            onChanged();
            return (LyricsTokenProtobuf.Builder) getTokenFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.LyricsEventProtobufOrBuilder
        public LyricsTokenProtobufOrBuilder getTokenOrBuilder() {
            C17934C0<LyricsTokenProtobuf, LyricsTokenProtobuf.Builder, LyricsTokenProtobufOrBuilder> c17934c0 = this.tokenBuilder_;
            if (c17934c0 != null) {
                return (LyricsTokenProtobufOrBuilder) c17934c0.m23150f();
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

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRContentItemProto.internal_static_LyricsEventProtobuf_fieldAccessorTable;
            fVar.m23256c(LyricsEventProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeToken(LyricsTokenProtobuf lyricsTokenProtobuf) {
            LyricsTokenProtobuf lyricsTokenProtobuf2;
            C17934C0<LyricsTokenProtobuf, LyricsTokenProtobuf.Builder, LyricsTokenProtobufOrBuilder> c17934c0 = this.tokenBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(lyricsTokenProtobuf);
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
            C17934C0<LyricsTokenProtobuf, LyricsTokenProtobuf.Builder, LyricsTokenProtobufOrBuilder> c17934c0 = this.tokenBuilder_;
            if (c17934c0 == null) {
                lyricsTokenProtobuf.getClass();
                this.token_ = lyricsTokenProtobuf;
            } else {
                c17934c0.m23153i(lyricsTokenProtobuf);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public LyricsEventProtobuf build() {
            LyricsEventProtobuf lyricsEventProtobufBuildPartial = buildPartial();
            if (lyricsEventProtobufBuildPartial.isInitialized()) {
                return lyricsEventProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) lyricsEventProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public LyricsEventProtobuf buildPartial() {
            LyricsEventProtobuf lyricsEventProtobuf = new LyricsEventProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(lyricsEventProtobuf);
            }
            onBuilt();
            return lyricsEventProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public LyricsEventProtobuf getDefaultInstanceForType() {
            return LyricsEventProtobuf.getDefaultInstance();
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
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: clear */
        public Builder mo32332clear() {
            super.mo32332clear();
            this.bitField0_ = 0;
            this.startTime_ = 0.0d;
            this.endTime_ = 0.0d;
            this.token_ = null;
            C17934C0<LyricsTokenProtobuf, LyricsTokenProtobuf.Builder, LyricsTokenProtobufOrBuilder> c17934c0 = this.tokenBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.tokenBuilder_ = null;
            }
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof LyricsEventProtobuf) {
                return mergeFrom((LyricsEventProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setToken(LyricsTokenProtobuf.Builder builder) {
            C17934C0<LyricsTokenProtobuf, LyricsTokenProtobuf.Builder, LyricsTokenProtobufOrBuilder> c17934c0 = this.tokenBuilder_;
            if (c17934c0 == null) {
                this.token_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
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
            mo32335mergeUnknownFields(lyricsEventProtobuf.getUnknownFields());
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
                                this.startTime_ = abstractC17991i.mo23474n();
                                this.bitField0_ |= 1;
                            } else if (iMo23461F == 17) {
                                this.endTime_ = abstractC17991i.mo23474n();
                                this.bitField0_ |= 2;
                            } else if (iMo23461F != 26) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                abstractC17991i.mo23483w(getTokenFieldBuilder().m23148d(), c18021x);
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

    public /* synthetic */ LyricsEventProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static LyricsEventProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRContentItemProto.internal_static_LyricsEventProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static LyricsEventProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LyricsEventProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static LyricsEventProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<LyricsEventProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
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

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<LyricsEventProtobuf> getParserForType() {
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
            iM23562e += AbstractC17995k.m23562e(2);
        }
        if ((this.bitField0_ & 4) != 0) {
            iM23562e += AbstractC17995k.m23572o(3, getToken());
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iM23562e;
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

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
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

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasStartTime()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + C17949K.m23278c(Double.doubleToLongBits(getStartTime()));
        }
        if (hasEndTime()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + C17949K.m23278c(Double.doubleToLongBits(getEndTime()));
        }
        if (hasToken()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getToken().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRContentItemProto.internal_static_LyricsEventProtobuf_fieldAccessorTable;
        fVar.m23256c(LyricsEventProtobuf.class, Builder.class);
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
        return new LyricsEventProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.m23580B(1, this.startTime_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC17995k.m23580B(2, this.endTime_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC17995k.mo23588J(3, getToken());
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private LyricsEventProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.startTime_ = 0.0d;
        this.endTime_ = 0.0d;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(LyricsEventProtobuf lyricsEventProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(lyricsEventProtobuf);
    }

    public static LyricsEventProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static LyricsEventProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (LyricsEventProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static LyricsEventProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public LyricsEventProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static LyricsEventProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static LyricsEventProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    private LyricsEventProtobuf() {
        this.startTime_ = 0.0d;
        this.endTime_ = 0.0d;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static LyricsEventProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static LyricsEventProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (LyricsEventProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static LyricsEventProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (LyricsEventProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static LyricsEventProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (LyricsEventProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static LyricsEventProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (LyricsEventProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
