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
public final class LyricsItemProtobuf extends I implements LyricsItemProtobufOrBuilder {
    public static final int LYRICS_FIELD_NUMBER = 1;
    public static final int TOKEN_FIELD_NUMBER = 3;
    public static final int USERPROVIDED_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private volatile Object lyrics_;
    private byte memoizedIsInitialized;
    private LyricsTokenProtobuf token_;
    private boolean userProvided_;
    private static final LyricsItemProtobuf DEFAULT_INSTANCE = new LyricsItemProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<LyricsItemProtobuf> PARSER = new AbstractC4880c<LyricsItemProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public LyricsItemProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = LyricsItemProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements LyricsItemProtobufOrBuilder {
        private int bitField0_;
        private Object lyrics_;
        private C0<LyricsTokenProtobuf, LyricsTokenProtobuf.Builder, LyricsTokenProtobufOrBuilder> tokenBuilder_;
        private LyricsTokenProtobuf token_;
        private boolean userProvided_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(LyricsItemProtobuf lyricsItemProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                lyricsItemProtobuf.lyrics_ = this.lyrics_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                lyricsItemProtobuf.userProvided_ = this.userProvided_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                C0<LyricsTokenProtobuf, LyricsTokenProtobuf.Builder, LyricsTokenProtobufOrBuilder> c10 = this.tokenBuilder_;
                lyricsItemProtobuf.token_ = c10 == null ? this.token_ : (LyricsTokenProtobuf) c10.b();
                i10 |= 4;
            }
            lyricsItemProtobuf.bitField0_ |= i10;
        }

        public static final C4908q.b getDescriptor() {
            return MRContentItemProto.internal_static_LyricsItemProtobuf_descriptor;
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

        public Builder clearLyrics() {
            this.lyrics_ = LyricsItemProtobuf.getDefaultInstance().getLyrics();
            this.bitField0_ &= -2;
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

        public Builder clearUserProvided() {
            this.bitField0_ &= -3;
            this.userProvided_ = false;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRContentItemProto.internal_static_LyricsItemProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
        public String getLyrics() {
            Object obj = this.lyrics_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.lyrics_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
        public AbstractC4890h getLyricsBytes() {
            Object obj = this.lyrics_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.lyrics_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
        public LyricsTokenProtobufOrBuilder getTokenOrBuilder() {
            C0<LyricsTokenProtobuf, LyricsTokenProtobuf.Builder, LyricsTokenProtobufOrBuilder> c10 = this.tokenBuilder_;
            if (c10 != null) {
                return (LyricsTokenProtobufOrBuilder) c10.f();
            }
            LyricsTokenProtobuf lyricsTokenProtobuf = this.token_;
            return lyricsTokenProtobuf == null ? LyricsTokenProtobuf.getDefaultInstance() : lyricsTokenProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
        public boolean getUserProvided() {
            return this.userProvided_;
        }

        @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
        public boolean hasLyrics() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
        public boolean hasToken() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
        public boolean hasUserProvided() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRContentItemProto.internal_static_LyricsItemProtobuf_fieldAccessorTable;
            fVar.c(LyricsItemProtobuf.class, Builder.class);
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

        public Builder setLyrics(String str) {
            str.getClass();
            this.lyrics_ = str;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setLyricsBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.lyrics_ = abstractC4890h;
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

        public Builder setUserProvided(boolean z10) {
            this.userProvided_ = z10;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.lyrics_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public LyricsItemProtobuf build() {
            LyricsItemProtobuf lyricsItemProtobufBuildPartial = buildPartial();
            if (lyricsItemProtobufBuildPartial.isInitialized()) {
                return lyricsItemProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) lyricsItemProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public LyricsItemProtobuf buildPartial() {
            LyricsItemProtobuf lyricsItemProtobuf = new LyricsItemProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(lyricsItemProtobuf);
            }
            onBuilt();
            return lyricsItemProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public LyricsItemProtobuf getDefaultInstanceForType() {
            return LyricsItemProtobuf.getDefaultInstance();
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
            this.lyrics_ = "";
            this.userProvided_ = false;
            this.token_ = null;
            C0<LyricsTokenProtobuf, LyricsTokenProtobuf.Builder, LyricsTokenProtobufOrBuilder> c10 = this.tokenBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.tokenBuilder_ = null;
            }
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.lyrics_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof LyricsItemProtobuf) {
                return mergeFrom((LyricsItemProtobuf) interfaceC4883d0);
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

        public Builder mergeFrom(LyricsItemProtobuf lyricsItemProtobuf) {
            if (lyricsItemProtobuf == LyricsItemProtobuf.getDefaultInstance()) {
                return this;
            }
            if (lyricsItemProtobuf.hasLyrics()) {
                this.lyrics_ = lyricsItemProtobuf.lyrics_;
                this.bitField0_ |= 1;
                onChanged();
            }
            if (lyricsItemProtobuf.hasUserProvided()) {
                setUserProvided(lyricsItemProtobuf.getUserProvided());
            }
            if (lyricsItemProtobuf.hasToken()) {
                mergeToken(lyricsItemProtobuf.getToken());
            }
            mo30mergeUnknownFields(lyricsItemProtobuf.getUnknownFields());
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
                                this.lyrics_ = abstractC4892i.m();
                                this.bitField0_ |= 1;
                            } else if (iF == 16) {
                                this.userProvided_ = abstractC4892i.l();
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

    public /* synthetic */ LyricsItemProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static LyricsItemProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRContentItemProto.internal_static_LyricsItemProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static LyricsItemProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LyricsItemProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static LyricsItemProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<LyricsItemProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LyricsItemProtobuf)) {
            return super.equals(obj);
        }
        LyricsItemProtobuf lyricsItemProtobuf = (LyricsItemProtobuf) obj;
        if (hasLyrics() != lyricsItemProtobuf.hasLyrics()) {
            return false;
        }
        if ((hasLyrics() && !getLyrics().equals(lyricsItemProtobuf.getLyrics())) || hasUserProvided() != lyricsItemProtobuf.hasUserProvided()) {
            return false;
        }
        if ((!hasUserProvided() || getUserProvided() == lyricsItemProtobuf.getUserProvided()) && hasToken() == lyricsItemProtobuf.hasToken()) {
            return (!hasToken() || getToken().equals(lyricsItemProtobuf.getToken())) && getUnknownFields().equals(lyricsItemProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
    public String getLyrics() {
        Object obj = this.lyrics_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.lyrics_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
    public AbstractC4890h getLyricsBytes() {
        Object obj = this.lyrics_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.lyrics_ = c0647hG;
        return c0647hG;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<LyricsItemProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iComputeStringSize = (this.bitField0_ & 1) != 0 ? I.computeStringSize(1, this.lyrics_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iComputeStringSize += AbstractC4896k.b(2);
        }
        if ((this.bitField0_ & 4) != 0) {
            iComputeStringSize += AbstractC4896k.o(3, getToken());
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
    public LyricsTokenProtobuf getToken() {
        LyricsTokenProtobuf lyricsTokenProtobuf = this.token_;
        return lyricsTokenProtobuf == null ? LyricsTokenProtobuf.getDefaultInstance() : lyricsTokenProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
    public LyricsTokenProtobufOrBuilder getTokenOrBuilder() {
        LyricsTokenProtobuf lyricsTokenProtobuf = this.token_;
        return lyricsTokenProtobuf == null ? LyricsTokenProtobuf.getDefaultInstance() : lyricsTokenProtobuf;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
    public boolean getUserProvided() {
        return this.userProvided_;
    }

    @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
    public boolean hasLyrics() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
    public boolean hasToken() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
    public boolean hasUserProvided() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasLyrics()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + getLyrics().hashCode();
        }
        if (hasUserProvided()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + K.b(getUserProvided());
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
        I.f fVar = MRContentItemProto.internal_static_LyricsItemProtobuf_fieldAccessorTable;
        fVar.c(LyricsItemProtobuf.class, Builder.class);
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
        return new LyricsItemProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            I.writeString(abstractC4896k, 1, this.lyrics_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC4896k.x(2, this.userProvided_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC4896k.J(3, getToken());
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private LyricsItemProtobuf(I.b<?> bVar) {
        super(bVar);
        this.lyrics_ = "";
        this.userProvided_ = false;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(LyricsItemProtobuf lyricsItemProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(lyricsItemProtobuf);
    }

    public static LyricsItemProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static LyricsItemProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (LyricsItemProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static LyricsItemProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public LyricsItemProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static LyricsItemProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static LyricsItemProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    private LyricsItemProtobuf() {
        this.lyrics_ = "";
        this.userProvided_ = false;
        this.memoizedIsInitialized = (byte) -1;
        this.lyrics_ = "";
    }

    public static LyricsItemProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static LyricsItemProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (LyricsItemProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static LyricsItemProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (LyricsItemProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static LyricsItemProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (LyricsItemProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static LyricsItemProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (LyricsItemProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
