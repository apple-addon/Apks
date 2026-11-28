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
public final class LyricsItemProtobuf extends AbstractC17945I implements LyricsItemProtobufOrBuilder {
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
    public static final InterfaceC18012s0<LyricsItemProtobuf> PARSER = new AbstractC17979c<LyricsItemProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public LyricsItemProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = LyricsItemProtobuf.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements LyricsItemProtobufOrBuilder {
        private int bitField0_;
        private Object lyrics_;
        private C17934C0<LyricsTokenProtobuf, LyricsTokenProtobuf.Builder, LyricsTokenProtobufOrBuilder> tokenBuilder_;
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
                C17934C0<LyricsTokenProtobuf, LyricsTokenProtobuf.Builder, LyricsTokenProtobufOrBuilder> c17934c0 = this.tokenBuilder_;
                lyricsItemProtobuf.token_ = c17934c0 == null ? this.token_ : (LyricsTokenProtobuf) c17934c0.m23146b();
                i10 |= 4;
            }
            lyricsItemProtobuf.bitField0_ |= i10;
        }

        public static final C18007q.b getDescriptor() {
            return MRContentItemProto.internal_static_LyricsItemProtobuf_descriptor;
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

        public Builder clearLyrics() {
            this.lyrics_ = LyricsItemProtobuf.getDefaultInstance().getLyrics();
            this.bitField0_ &= -2;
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

        public Builder clearUserProvided() {
            this.bitField0_ &= -3;
            this.userProvided_ = false;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRContentItemProto.internal_static_LyricsItemProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
        public String getLyrics() {
            Object obj = this.lyrics_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.lyrics_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
        public AbstractC17989h getLyricsBytes() {
            Object obj = this.lyrics_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.lyrics_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
        public LyricsTokenProtobufOrBuilder getTokenOrBuilder() {
            C17934C0<LyricsTokenProtobuf, LyricsTokenProtobuf.Builder, LyricsTokenProtobufOrBuilder> c17934c0 = this.tokenBuilder_;
            if (c17934c0 != null) {
                return (LyricsTokenProtobufOrBuilder) c17934c0.m23150f();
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

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRContentItemProto.internal_static_LyricsItemProtobuf_fieldAccessorTable;
            fVar.m23256c(LyricsItemProtobuf.class, Builder.class);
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

        public Builder setLyrics(String str) {
            str.getClass();
            this.lyrics_ = str;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setLyricsBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.lyrics_ = abstractC17989h;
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

        public Builder setUserProvided(boolean z10) {
            this.userProvided_ = z10;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.lyrics_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public LyricsItemProtobuf build() {
            LyricsItemProtobuf lyricsItemProtobufBuildPartial = buildPartial();
            if (lyricsItemProtobufBuildPartial.isInitialized()) {
                return lyricsItemProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) lyricsItemProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public LyricsItemProtobuf buildPartial() {
            LyricsItemProtobuf lyricsItemProtobuf = new LyricsItemProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(lyricsItemProtobuf);
            }
            onBuilt();
            return lyricsItemProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public LyricsItemProtobuf getDefaultInstanceForType() {
            return LyricsItemProtobuf.getDefaultInstance();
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
            this.lyrics_ = "";
            this.userProvided_ = false;
            this.token_ = null;
            C17934C0<LyricsTokenProtobuf, LyricsTokenProtobuf.Builder, LyricsTokenProtobufOrBuilder> c17934c0 = this.tokenBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.tokenBuilder_ = null;
            }
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.lyrics_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof LyricsItemProtobuf) {
                return mergeFrom((LyricsItemProtobuf) interfaceC17982d0);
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
            mo32335mergeUnknownFields(lyricsItemProtobuf.getUnknownFields());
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
                                this.lyrics_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 1;
                            } else if (iMo23461F == 16) {
                                this.userProvided_ = abstractC17991i.mo23472l();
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

    public /* synthetic */ LyricsItemProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static LyricsItemProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRContentItemProto.internal_static_LyricsItemProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static LyricsItemProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LyricsItemProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static LyricsItemProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<LyricsItemProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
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
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.lyrics_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
    public AbstractC17989h getLyricsBytes() {
        Object obj = this.lyrics_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.lyrics_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<LyricsItemProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iComputeStringSize = (this.bitField0_ & 1) != 0 ? AbstractC17945I.computeStringSize(1, this.lyrics_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iComputeStringSize += AbstractC17995k.m23559b(2);
        }
        if ((this.bitField0_ & 4) != 0) {
            iComputeStringSize += AbstractC17995k.m23572o(3, getToken());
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

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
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

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasLyrics()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getLyrics().hashCode();
        }
        if (hasUserProvided()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + C17949K.m23277b(getUserProvided());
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
        AbstractC17945I.f fVar = MRContentItemProto.internal_static_LyricsItemProtobuf_fieldAccessorTable;
        fVar.m23256c(LyricsItemProtobuf.class, Builder.class);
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
        return new LyricsItemProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 1, this.lyrics_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC17995k.mo23602x(2, this.userProvided_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC17995k.mo23588J(3, getToken());
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private LyricsItemProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.lyrics_ = "";
        this.userProvided_ = false;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(LyricsItemProtobuf lyricsItemProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(lyricsItemProtobuf);
    }

    public static LyricsItemProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static LyricsItemProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (LyricsItemProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static LyricsItemProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public LyricsItemProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static LyricsItemProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static LyricsItemProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    private LyricsItemProtobuf() {
        this.lyrics_ = "";
        this.userProvided_ = false;
        this.memoizedIsInitialized = (byte) -1;
        this.lyrics_ = "";
    }

    public static LyricsItemProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static LyricsItemProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (LyricsItemProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static LyricsItemProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (LyricsItemProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static LyricsItemProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (LyricsItemProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static LyricsItemProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (LyricsItemProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
