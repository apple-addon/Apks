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
public final class LyricsTokenProtobuf extends I implements LyricsTokenProtobufOrBuilder {
    public static final int IDENTIFIER_FIELD_NUMBER = 1;
    public static final int USERDATA_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private volatile Object identifier_;
    private byte memoizedIsInitialized;
    private AbstractC4890h userData_;
    private static final LyricsTokenProtobuf DEFAULT_INSTANCE = new LyricsTokenProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<LyricsTokenProtobuf> PARSER = new AbstractC4880c<LyricsTokenProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public LyricsTokenProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = LyricsTokenProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements LyricsTokenProtobufOrBuilder {
        private int bitField0_;
        private Object identifier_;
        private AbstractC4890h userData_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(LyricsTokenProtobuf lyricsTokenProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                lyricsTokenProtobuf.identifier_ = this.identifier_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                lyricsTokenProtobuf.userData_ = this.userData_;
                i10 |= 2;
            }
            lyricsTokenProtobuf.bitField0_ |= i10;
        }

        public static final C4908q.b getDescriptor() {
            return MRContentItemProto.internal_static_LyricsTokenProtobuf_descriptor;
        }

        public Builder clearIdentifier() {
            this.identifier_ = LyricsTokenProtobuf.getDefaultInstance().getIdentifier();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearUserData() {
            this.bitField0_ &= -3;
            this.userData_ = LyricsTokenProtobuf.getDefaultInstance().getUserData();
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRContentItemProto.internal_static_LyricsTokenProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.LyricsTokenProtobufOrBuilder
        public String getIdentifier() {
            Object obj = this.identifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.identifier_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.LyricsTokenProtobufOrBuilder
        public AbstractC4890h getIdentifierBytes() {
            Object obj = this.identifier_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.identifier_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.LyricsTokenProtobufOrBuilder
        public AbstractC4890h getUserData() {
            return this.userData_;
        }

        @Override // com.apple.android.music.remoteclient.generated.LyricsTokenProtobufOrBuilder
        public boolean hasIdentifier() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.LyricsTokenProtobufOrBuilder
        public boolean hasUserData() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRContentItemProto.internal_static_LyricsTokenProtobuf_fieldAccessorTable;
            fVar.c(LyricsTokenProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setIdentifier(String str) {
            str.getClass();
            this.identifier_ = str;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setIdentifierBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.identifier_ = abstractC4890h;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setUserData(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.userData_ = abstractC4890h;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.identifier_ = "";
            this.userData_ = AbstractC4890h.f55854b;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public LyricsTokenProtobuf build() {
            LyricsTokenProtobuf lyricsTokenProtobufBuildPartial = buildPartial();
            if (lyricsTokenProtobufBuildPartial.isInitialized()) {
                return lyricsTokenProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) lyricsTokenProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public LyricsTokenProtobuf buildPartial() {
            LyricsTokenProtobuf lyricsTokenProtobuf = new LyricsTokenProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(lyricsTokenProtobuf);
            }
            onBuilt();
            return lyricsTokenProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public LyricsTokenProtobuf getDefaultInstanceForType() {
            return LyricsTokenProtobuf.getDefaultInstance();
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
            this.identifier_ = "";
            this.userData_ = AbstractC4890h.f55854b;
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.identifier_ = "";
            this.userData_ = AbstractC4890h.f55854b;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof LyricsTokenProtobuf) {
                return mergeFrom((LyricsTokenProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder mergeFrom(LyricsTokenProtobuf lyricsTokenProtobuf) {
            if (lyricsTokenProtobuf == LyricsTokenProtobuf.getDefaultInstance()) {
                return this;
            }
            if (lyricsTokenProtobuf.hasIdentifier()) {
                this.identifier_ = lyricsTokenProtobuf.identifier_;
                this.bitField0_ |= 1;
                onChanged();
            }
            if (lyricsTokenProtobuf.hasUserData()) {
                setUserData(lyricsTokenProtobuf.getUserData());
            }
            mo30mergeUnknownFields(lyricsTokenProtobuf.getUnknownFields());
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
                                this.identifier_ = abstractC4892i.m();
                                this.bitField0_ |= 1;
                            } else if (iF != 18) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                this.userData_ = abstractC4892i.m();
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

    public /* synthetic */ LyricsTokenProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static LyricsTokenProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRContentItemProto.internal_static_LyricsTokenProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static LyricsTokenProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LyricsTokenProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static LyricsTokenProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<LyricsTokenProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LyricsTokenProtobuf)) {
            return super.equals(obj);
        }
        LyricsTokenProtobuf lyricsTokenProtobuf = (LyricsTokenProtobuf) obj;
        if (hasIdentifier() != lyricsTokenProtobuf.hasIdentifier()) {
            return false;
        }
        if ((!hasIdentifier() || getIdentifier().equals(lyricsTokenProtobuf.getIdentifier())) && hasUserData() == lyricsTokenProtobuf.hasUserData()) {
            return (!hasUserData() || getUserData().equals(lyricsTokenProtobuf.getUserData())) && getUnknownFields().equals(lyricsTokenProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.LyricsTokenProtobufOrBuilder
    public String getIdentifier() {
        Object obj = this.identifier_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.identifier_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.LyricsTokenProtobufOrBuilder
    public AbstractC4890h getIdentifierBytes() {
        Object obj = this.identifier_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.identifier_ = c0647hG;
        return c0647hG;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<LyricsTokenProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iComputeStringSize = (this.bitField0_ & 1) != 0 ? I.computeStringSize(1, this.identifier_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iComputeStringSize += AbstractC4896k.c(2, this.userData_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.LyricsTokenProtobufOrBuilder
    public AbstractC4890h getUserData() {
        return this.userData_;
    }

    @Override // com.apple.android.music.remoteclient.generated.LyricsTokenProtobufOrBuilder
    public boolean hasIdentifier() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.LyricsTokenProtobufOrBuilder
    public boolean hasUserData() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasIdentifier()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + getIdentifier().hashCode();
        }
        if (hasUserData()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getUserData().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRContentItemProto.internal_static_LyricsTokenProtobuf_fieldAccessorTable;
        fVar.c(LyricsTokenProtobuf.class, Builder.class);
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
        return new LyricsTokenProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            I.writeString(abstractC4896k, 1, this.identifier_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC4896k.z(2, this.userData_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private LyricsTokenProtobuf(I.b<?> bVar) {
        super(bVar);
        this.identifier_ = "";
        this.userData_ = AbstractC4890h.f55854b;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(LyricsTokenProtobuf lyricsTokenProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(lyricsTokenProtobuf);
    }

    public static LyricsTokenProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static LyricsTokenProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (LyricsTokenProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static LyricsTokenProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public LyricsTokenProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static LyricsTokenProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static LyricsTokenProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    private LyricsTokenProtobuf() {
        this.identifier_ = "";
        AbstractC4890h.C0647h c0647h = AbstractC4890h.f55854b;
        this.userData_ = c0647h;
        this.memoizedIsInitialized = (byte) -1;
        this.identifier_ = "";
        this.userData_ = c0647h;
    }

    public static LyricsTokenProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static LyricsTokenProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (LyricsTokenProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static LyricsTokenProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (LyricsTokenProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static LyricsTokenProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (LyricsTokenProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static LyricsTokenProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (LyricsTokenProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
