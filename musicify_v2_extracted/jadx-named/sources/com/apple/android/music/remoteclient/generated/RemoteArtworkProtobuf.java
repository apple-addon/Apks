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
public final class RemoteArtworkProtobuf extends AbstractC17945I implements RemoteArtworkProtobufOrBuilder {
    public static final int ARTWORKURLSTRING_FIELD_NUMBER = 2;
    public static final int ARTWORKURLTEMPLATEDATA_FIELD_NUMBER = 3;
    private static final RemoteArtworkProtobuf DEFAULT_INSTANCE = new RemoteArtworkProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<RemoteArtworkProtobuf> PARSER = new AbstractC17979c<RemoteArtworkProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public RemoteArtworkProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = RemoteArtworkProtobuf.newBuilder();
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
    public static final int TYPE_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private volatile Object artworkURLString_;
    private AbstractC17989h artworkURLTemplateData_;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private volatile Object type_;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends AbstractC17945I.b<Builder> implements RemoteArtworkProtobufOrBuilder {
        private Object artworkURLString_;
        private AbstractC17989h artworkURLTemplateData_;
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

        public static final C18007q.b getDescriptor() {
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
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.artworkURLString_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder
        public AbstractC17989h getArtworkURLStringBytes() {
            Object obj = this.artworkURLString_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.artworkURLString_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder
        public AbstractC17989h getArtworkURLTemplateData() {
            return this.artworkURLTemplateData_;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRArtworkProto.internal_static_RemoteArtworkProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder
        public String getType() {
            Object obj = this.type_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.type_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder
        public AbstractC17989h getTypeBytes() {
            Object obj = this.type_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.type_ = hVarM23436g;
            return hVarM23436g;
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

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRArtworkProto.internal_static_RemoteArtworkProtobuf_fieldAccessorTable;
            fVar.m23256c(RemoteArtworkProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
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

        public Builder setArtworkURLStringBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.artworkURLString_ = abstractC17989h;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setArtworkURLTemplateData(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.artworkURLTemplateData_ = abstractC17989h;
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

        public Builder setTypeBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.type_ = abstractC17989h;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.type_ = "";
            this.artworkURLString_ = "";
            this.artworkURLTemplateData_ = AbstractC17989h.f57332b;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public RemoteArtworkProtobuf build() {
            RemoteArtworkProtobuf remoteArtworkProtobufBuildPartial = buildPartial();
            if (remoteArtworkProtobufBuildPartial.isInitialized()) {
                return remoteArtworkProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) remoteArtworkProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public RemoteArtworkProtobuf buildPartial() {
            RemoteArtworkProtobuf remoteArtworkProtobuf = new RemoteArtworkProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(remoteArtworkProtobuf);
            }
            onBuilt();
            return remoteArtworkProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public RemoteArtworkProtobuf getDefaultInstanceForType() {
            return RemoteArtworkProtobuf.getDefaultInstance();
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
            this.type_ = "";
            this.artworkURLString_ = "";
            this.artworkURLTemplateData_ = AbstractC17989h.f57332b;
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.type_ = "";
            this.artworkURLString_ = "";
            this.artworkURLTemplateData_ = AbstractC17989h.f57332b;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof RemoteArtworkProtobuf) {
                return mergeFrom((RemoteArtworkProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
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
            mo32335mergeUnknownFields(remoteArtworkProtobuf.getUnknownFields());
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
                                this.type_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 1;
                            } else if (iMo23461F == 18) {
                                this.artworkURLString_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 2;
                            } else if (iMo23461F != 26) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                this.artworkURLTemplateData_ = abstractC17991i.mo23473m();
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

    public /* synthetic */ RemoteArtworkProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static RemoteArtworkProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRArtworkProto.internal_static_RemoteArtworkProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static RemoteArtworkProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (RemoteArtworkProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static RemoteArtworkProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<RemoteArtworkProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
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
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.artworkURLString_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder
    public AbstractC17989h getArtworkURLStringBytes() {
        Object obj = this.artworkURLString_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.artworkURLString_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder
    public AbstractC17989h getArtworkURLTemplateData() {
        return this.artworkURLTemplateData_;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<RemoteArtworkProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iComputeStringSize = (this.bitField0_ & 1) != 0 ? AbstractC17945I.computeStringSize(1, this.type_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iComputeStringSize += AbstractC17945I.computeStringSize(2, this.artworkURLString_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iComputeStringSize += AbstractC17995k.m23560c(3, this.artworkURLTemplateData_);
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
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.type_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder
    public AbstractC17989h getTypeBytes() {
        Object obj = this.type_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.type_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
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

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasType()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getType().hashCode();
        }
        if (hasArtworkURLString()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getArtworkURLString().hashCode();
        }
        if (hasArtworkURLTemplateData()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getArtworkURLTemplateData().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRArtworkProto.internal_static_RemoteArtworkProtobuf_fieldAccessorTable;
        fVar.m23256c(RemoteArtworkProtobuf.class, Builder.class);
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
        return new RemoteArtworkProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 1, this.type_);
        }
        if ((this.bitField0_ & 2) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 2, this.artworkURLString_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC17995k.mo23604z(3, this.artworkURLTemplateData_);
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private RemoteArtworkProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.type_ = "";
        this.artworkURLString_ = "";
        this.artworkURLTemplateData_ = AbstractC17989h.f57332b;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(RemoteArtworkProtobuf remoteArtworkProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(remoteArtworkProtobuf);
    }

    public static RemoteArtworkProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static RemoteArtworkProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (RemoteArtworkProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static RemoteArtworkProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public RemoteArtworkProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static RemoteArtworkProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static RemoteArtworkProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static RemoteArtworkProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    private RemoteArtworkProtobuf() {
        this.type_ = "";
        this.artworkURLString_ = "";
        AbstractC17989h.h hVar = AbstractC17989h.f57332b;
        this.artworkURLTemplateData_ = hVar;
        this.memoizedIsInitialized = (byte) -1;
        this.type_ = "";
        this.artworkURLString_ = "";
        this.artworkURLTemplateData_ = hVar;
    }

    public static RemoteArtworkProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (RemoteArtworkProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static RemoteArtworkProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (RemoteArtworkProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static RemoteArtworkProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (RemoteArtworkProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static RemoteArtworkProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (RemoteArtworkProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
