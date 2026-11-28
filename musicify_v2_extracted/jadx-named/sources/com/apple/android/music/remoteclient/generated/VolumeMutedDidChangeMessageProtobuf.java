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
public final class VolumeMutedDidChangeMessageProtobuf extends AbstractC17945I implements VolumeMutedDidChangeMessageProtobufOrBuilder {
    public static final int ISMUTED_FIELD_NUMBER = 1;
    public static final int OUTPUTDEVICEUID_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private boolean isMuted_;
    private byte memoizedIsInitialized;
    private volatile Object outputDeviceUID_;
    private static final VolumeMutedDidChangeMessageProtobuf DEFAULT_INSTANCE = new VolumeMutedDidChangeMessageProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<VolumeMutedDidChangeMessageProtobuf> PARSER = new AbstractC17979c<VolumeMutedDidChangeMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.VolumeMutedDidChangeMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public VolumeMutedDidChangeMessageProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = VolumeMutedDidChangeMessageProtobuf.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements VolumeMutedDidChangeMessageProtobufOrBuilder {
        private int bitField0_;
        private boolean isMuted_;
        private Object outputDeviceUID_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(VolumeMutedDidChangeMessageProtobuf volumeMutedDidChangeMessageProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                volumeMutedDidChangeMessageProtobuf.isMuted_ = this.isMuted_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                volumeMutedDidChangeMessageProtobuf.outputDeviceUID_ = this.outputDeviceUID_;
                i10 |= 2;
            }
            volumeMutedDidChangeMessageProtobuf.bitField0_ |= i10;
        }

        public static final C18007q.b getDescriptor() {
            return MRVolumeMessageProto.internal_static_VolumeMutedDidChangeMessageProtobuf_descriptor;
        }

        public Builder clearIsMuted() {
            this.bitField0_ &= -2;
            this.isMuted_ = false;
            onChanged();
            return this;
        }

        public Builder clearOutputDeviceUID() {
            this.outputDeviceUID_ = VolumeMutedDidChangeMessageProtobuf.getDefaultInstance().getOutputDeviceUID();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRVolumeMessageProto.internal_static_VolumeMutedDidChangeMessageProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeMutedDidChangeMessageProtobufOrBuilder
        public boolean getIsMuted() {
            return this.isMuted_;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeMutedDidChangeMessageProtobufOrBuilder
        public String getOutputDeviceUID() {
            Object obj = this.outputDeviceUID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.outputDeviceUID_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeMutedDidChangeMessageProtobufOrBuilder
        public AbstractC17989h getOutputDeviceUIDBytes() {
            Object obj = this.outputDeviceUID_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.outputDeviceUID_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeMutedDidChangeMessageProtobufOrBuilder
        public boolean hasIsMuted() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeMutedDidChangeMessageProtobufOrBuilder
        public boolean hasOutputDeviceUID() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRVolumeMessageProto.f49675xce02fce7;
            fVar.m23256c(VolumeMutedDidChangeMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setIsMuted(boolean z10) {
            this.isMuted_ = z10;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setOutputDeviceUID(String str) {
            str.getClass();
            this.outputDeviceUID_ = str;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setOutputDeviceUIDBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.outputDeviceUID_ = abstractC17989h;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.outputDeviceUID_ = "";
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public VolumeMutedDidChangeMessageProtobuf build() {
            VolumeMutedDidChangeMessageProtobuf volumeMutedDidChangeMessageProtobufBuildPartial = buildPartial();
            if (volumeMutedDidChangeMessageProtobufBuildPartial.isInitialized()) {
                return volumeMutedDidChangeMessageProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) volumeMutedDidChangeMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public VolumeMutedDidChangeMessageProtobuf buildPartial() {
            VolumeMutedDidChangeMessageProtobuf volumeMutedDidChangeMessageProtobuf = new VolumeMutedDidChangeMessageProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(volumeMutedDidChangeMessageProtobuf);
            }
            onBuilt();
            return volumeMutedDidChangeMessageProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public VolumeMutedDidChangeMessageProtobuf getDefaultInstanceForType() {
            return VolumeMutedDidChangeMessageProtobuf.getDefaultInstance();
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
            this.outputDeviceUID_ = "";
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: clear */
        public Builder mo32332clear() {
            super.mo32332clear();
            this.bitField0_ = 0;
            this.isMuted_ = false;
            this.outputDeviceUID_ = "";
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof VolumeMutedDidChangeMessageProtobuf) {
                return mergeFrom((VolumeMutedDidChangeMessageProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder mergeFrom(VolumeMutedDidChangeMessageProtobuf volumeMutedDidChangeMessageProtobuf) {
            if (volumeMutedDidChangeMessageProtobuf == VolumeMutedDidChangeMessageProtobuf.getDefaultInstance()) {
                return this;
            }
            if (volumeMutedDidChangeMessageProtobuf.hasIsMuted()) {
                setIsMuted(volumeMutedDidChangeMessageProtobuf.getIsMuted());
            }
            if (volumeMutedDidChangeMessageProtobuf.hasOutputDeviceUID()) {
                this.outputDeviceUID_ = volumeMutedDidChangeMessageProtobuf.outputDeviceUID_;
                this.bitField0_ |= 2;
                onChanged();
            }
            mo32335mergeUnknownFields(volumeMutedDidChangeMessageProtobuf.getUnknownFields());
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
                                this.isMuted_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 1;
                            } else if (iMo23461F != 18) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                this.outputDeviceUID_ = abstractC17991i.mo23473m();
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

    public /* synthetic */ VolumeMutedDidChangeMessageProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static VolumeMutedDidChangeMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRVolumeMessageProto.internal_static_VolumeMutedDidChangeMessageProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static VolumeMutedDidChangeMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (VolumeMutedDidChangeMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static VolumeMutedDidChangeMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<VolumeMutedDidChangeMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VolumeMutedDidChangeMessageProtobuf)) {
            return super.equals(obj);
        }
        VolumeMutedDidChangeMessageProtobuf volumeMutedDidChangeMessageProtobuf = (VolumeMutedDidChangeMessageProtobuf) obj;
        if (hasIsMuted() != volumeMutedDidChangeMessageProtobuf.hasIsMuted()) {
            return false;
        }
        if ((!hasIsMuted() || getIsMuted() == volumeMutedDidChangeMessageProtobuf.getIsMuted()) && hasOutputDeviceUID() == volumeMutedDidChangeMessageProtobuf.hasOutputDeviceUID()) {
            return (!hasOutputDeviceUID() || getOutputDeviceUID().equals(volumeMutedDidChangeMessageProtobuf.getOutputDeviceUID())) && getUnknownFields().equals(volumeMutedDidChangeMessageProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeMutedDidChangeMessageProtobufOrBuilder
    public boolean getIsMuted() {
        return this.isMuted_;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeMutedDidChangeMessageProtobufOrBuilder
    public String getOutputDeviceUID() {
        Object obj = this.outputDeviceUID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.outputDeviceUID_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeMutedDidChangeMessageProtobufOrBuilder
    public AbstractC17989h getOutputDeviceUIDBytes() {
        Object obj = this.outputDeviceUID_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.outputDeviceUID_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<VolumeMutedDidChangeMessageProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23559b = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23559b(1) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM23559b += AbstractC17945I.computeStringSize(2, this.outputDeviceUID_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iM23559b;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeMutedDidChangeMessageProtobufOrBuilder
    public boolean hasIsMuted() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeMutedDidChangeMessageProtobufOrBuilder
    public boolean hasOutputDeviceUID() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasIsMuted()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + C17949K.m23277b(getIsMuted());
        }
        if (hasOutputDeviceUID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getOutputDeviceUID().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRVolumeMessageProto.f49675xce02fce7;
        fVar.m23256c(VolumeMutedDidChangeMessageProtobuf.class, Builder.class);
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
        return new VolumeMutedDidChangeMessageProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23602x(1, this.isMuted_);
        }
        if ((this.bitField0_ & 2) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 2, this.outputDeviceUID_);
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private VolumeMutedDidChangeMessageProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.isMuted_ = false;
        this.outputDeviceUID_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(VolumeMutedDidChangeMessageProtobuf volumeMutedDidChangeMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(volumeMutedDidChangeMessageProtobuf);
    }

    public static VolumeMutedDidChangeMessageProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static VolumeMutedDidChangeMessageProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (VolumeMutedDidChangeMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static VolumeMutedDidChangeMessageProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public VolumeMutedDidChangeMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static VolumeMutedDidChangeMessageProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static VolumeMutedDidChangeMessageProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    private VolumeMutedDidChangeMessageProtobuf() {
        this.isMuted_ = false;
        this.outputDeviceUID_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.outputDeviceUID_ = "";
    }

    public static VolumeMutedDidChangeMessageProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static VolumeMutedDidChangeMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (VolumeMutedDidChangeMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static VolumeMutedDidChangeMessageProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (VolumeMutedDidChangeMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static VolumeMutedDidChangeMessageProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (VolumeMutedDidChangeMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static VolumeMutedDidChangeMessageProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (VolumeMutedDidChangeMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
