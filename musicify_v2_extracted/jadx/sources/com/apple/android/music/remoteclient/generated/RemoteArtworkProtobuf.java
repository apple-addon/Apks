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
public final class RemoteArtworkProtobuf extends I implements RemoteArtworkProtobufOrBuilder {
    public static final int ARTWORKURLSTRING_FIELD_NUMBER = 2;
    public static final int ARTWORKURLTEMPLATEDATA_FIELD_NUMBER = 3;
    private static final RemoteArtworkProtobuf DEFAULT_INSTANCE = new RemoteArtworkProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<RemoteArtworkProtobuf> PARSER = new AbstractC4880c<RemoteArtworkProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public RemoteArtworkProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = RemoteArtworkProtobuf.newBuilder();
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
    public static final int TYPE_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private volatile Object artworkURLString_;
    private AbstractC4890h artworkURLTemplateData_;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private volatile Object type_;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends I.b<Builder> implements RemoteArtworkProtobufOrBuilder {
        private Object artworkURLString_;
        private AbstractC4890h artworkURLTemplateData_;
        private int bitField0_;
        private Object type_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(RemoteArtworkProtobuf remoteArtworkProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                remoteArtworkProtobuf.type_ = this.type_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                remoteArtworkProtobuf.artworkURLString_ = this.artworkURLString_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                remoteArtworkProtobuf.artworkURLTemplateData_ = this.artworkURLTemplateData_;
                i10 |= 4;
            }
            remoteArtworkProtobuf.bitField0_ |= i10;
        }

        public static final C4908q.b getDescriptor() {
            return MRArtworkProto.internal_static_RemoteArtworkProtobuf_descriptor;
        }

        public Builder clearArtworkURLString() {
            this.artworkURLString_ = RemoteArtworkProtobuf.getDefaultInstance().getArtworkURLString();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        public Builder clearArtworkURLTemplateData() {
            this.bitField0_ &= -5;
            this.artworkURLTemplateData_ = RemoteArtworkProtobuf.getDefaultInstance().getArtworkURLTemplateData();
            onChanged();
            return this;
        }

        public Builder clearType() {
            this.type_ = RemoteArtworkProtobuf.getDefaultInstance().getType();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder
        public String getArtworkURLString() {
            Object obj = this.artworkURLString_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.artworkURLString_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder
        public AbstractC4890h getArtworkURLStringBytes() {
            Object obj = this.artworkURLString_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.artworkURLString_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder
        public AbstractC4890h getArtworkURLTemplateData() {
            return this.artworkURLTemplateData_;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRArtworkProto.internal_static_RemoteArtworkProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder
        public String getType() {
            Object obj = this.type_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.type_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder
        public AbstractC4890h getTypeBytes() {
            Object obj = this.type_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.type_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder
        public boolean hasArtworkURLString() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder
        public boolean hasArtworkURLTemplateData() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder
        public boolean hasType() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRArtworkProto.internal_static_RemoteArtworkProtobuf_fieldAccessorTable;
            fVar.c(RemoteArtworkProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setArtworkURLString(String str) {
            str.getClass();
            this.artworkURLString_ = str;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setArtworkURLStringBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.artworkURLString_ = abstractC4890h;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setArtworkURLTemplateData(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.artworkURLTemplateData_ = abstractC4890h;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setType(String str) {
            str.getClass();
            this.type_ = str;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setTypeBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.type_ = abstractC4890h;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.type_ = "";
            this.artworkURLString_ = "";
            this.artworkURLTemplateData_ = AbstractC4890h.f55854b;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public RemoteArtworkProtobuf build() {
            RemoteArtworkProtobuf remoteArtworkProtobufBuildPartial = buildPartial();
            if (remoteArtworkProtobufBuildPartial.isInitialized()) {
                return remoteArtworkProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) remoteArtworkProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public RemoteArtworkProtobuf buildPartial() {
            RemoteArtworkProtobuf remoteArtworkProtobuf = new RemoteArtworkProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(remoteArtworkProtobuf);
            }
            onBuilt();
            return remoteArtworkProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public RemoteArtworkProtobuf getDefaultInstanceForType() {
            return RemoteArtworkProtobuf.getDefaultInstance();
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
            this.type_ = "";
            this.artworkURLString_ = "";
            this.artworkURLTemplateData_ = AbstractC4890h.f55854b;
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.type_ = "";
            this.artworkURLString_ = "";
            this.artworkURLTemplateData_ = AbstractC4890h.f55854b;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof RemoteArtworkProtobuf) {
                return mergeFrom((RemoteArtworkProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder mergeFrom(RemoteArtworkProtobuf remoteArtworkProtobuf) {
            if (remoteArtworkProtobuf == RemoteArtworkProtobuf.getDefaultInstance()) {
                return this;
            }
            if (remoteArtworkProtobuf.hasType()) {
                this.type_ = remoteArtworkProtobuf.type_;
                this.bitField0_ |= 1;
                onChanged();
            }
            if (remoteArtworkProtobuf.hasArtworkURLString()) {
                this.artworkURLString_ = remoteArtworkProtobuf.artworkURLString_;
                this.bitField0_ |= 2;
                onChanged();
            }
            if (remoteArtworkProtobuf.hasArtworkURLTemplateData()) {
                setArtworkURLTemplateData(remoteArtworkProtobuf.getArtworkURLTemplateData());
            }
            mo30mergeUnknownFields(remoteArtworkProtobuf.getUnknownFields());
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
                                this.type_ = abstractC4892i.m();
                                this.bitField0_ |= 1;
                            } else if (iF == 18) {
                                this.artworkURLString_ = abstractC4892i.m();
                                this.bitField0_ |= 2;
                            } else if (iF != 26) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                this.artworkURLTemplateData_ = abstractC4892i.m();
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

    public /* synthetic */ RemoteArtworkProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static RemoteArtworkProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRArtworkProto.internal_static_RemoteArtworkProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static RemoteArtworkProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (RemoteArtworkProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static RemoteArtworkProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<RemoteArtworkProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RemoteArtworkProtobuf)) {
            return super.equals(obj);
        }
        RemoteArtworkProtobuf remoteArtworkProtobuf = (RemoteArtworkProtobuf) obj;
        if (hasType() != remoteArtworkProtobuf.hasType()) {
            return false;
        }
        if ((hasType() && !getType().equals(remoteArtworkProtobuf.getType())) || hasArtworkURLString() != remoteArtworkProtobuf.hasArtworkURLString()) {
            return false;
        }
        if ((!hasArtworkURLString() || getArtworkURLString().equals(remoteArtworkProtobuf.getArtworkURLString())) && hasArtworkURLTemplateData() == remoteArtworkProtobuf.hasArtworkURLTemplateData()) {
            return (!hasArtworkURLTemplateData() || getArtworkURLTemplateData().equals(remoteArtworkProtobuf.getArtworkURLTemplateData())) && getUnknownFields().equals(remoteArtworkProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder
    public String getArtworkURLString() {
        Object obj = this.artworkURLString_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.artworkURLString_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder
    public AbstractC4890h getArtworkURLStringBytes() {
        Object obj = this.artworkURLString_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.artworkURLString_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder
    public AbstractC4890h getArtworkURLTemplateData() {
        return this.artworkURLTemplateData_;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<RemoteArtworkProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iComputeStringSize = (this.bitField0_ & 1) != 0 ? I.computeStringSize(1, this.type_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iComputeStringSize += I.computeStringSize(2, this.artworkURLString_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iComputeStringSize += AbstractC4896k.c(3, this.artworkURLTemplateData_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder
    public String getType() {
        Object obj = this.type_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.type_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder
    public AbstractC4890h getTypeBytes() {
        Object obj = this.type_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.type_ = c0647hG;
        return c0647hG;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder
    public boolean hasArtworkURLString() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder
    public boolean hasArtworkURLTemplateData() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder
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
            iHashCode = b.a(iHashCode, 37, 1, 53) + getType().hashCode();
        }
        if (hasArtworkURLString()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getArtworkURLString().hashCode();
        }
        if (hasArtworkURLTemplateData()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getArtworkURLTemplateData().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRArtworkProto.internal_static_RemoteArtworkProtobuf_fieldAccessorTable;
        fVar.c(RemoteArtworkProtobuf.class, Builder.class);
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
        return new RemoteArtworkProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            I.writeString(abstractC4896k, 1, this.type_);
        }
        if ((this.bitField0_ & 2) != 0) {
            I.writeString(abstractC4896k, 2, this.artworkURLString_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC4896k.z(3, this.artworkURLTemplateData_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private RemoteArtworkProtobuf(I.b<?> bVar) {
        super(bVar);
        this.type_ = "";
        this.artworkURLString_ = "";
        this.artworkURLTemplateData_ = AbstractC4890h.f55854b;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(RemoteArtworkProtobuf remoteArtworkProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(remoteArtworkProtobuf);
    }

    public static RemoteArtworkProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static RemoteArtworkProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (RemoteArtworkProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static RemoteArtworkProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public RemoteArtworkProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static RemoteArtworkProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static RemoteArtworkProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static RemoteArtworkProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    private RemoteArtworkProtobuf() {
        this.type_ = "";
        this.artworkURLString_ = "";
        AbstractC4890h.C0647h c0647h = AbstractC4890h.f55854b;
        this.artworkURLTemplateData_ = c0647h;
        this.memoizedIsInitialized = (byte) -1;
        this.type_ = "";
        this.artworkURLString_ = "";
        this.artworkURLTemplateData_ = c0647h;
    }

    public static RemoteArtworkProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (RemoteArtworkProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static RemoteArtworkProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (RemoteArtworkProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static RemoteArtworkProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (RemoteArtworkProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static RemoteArtworkProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (RemoteArtworkProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
