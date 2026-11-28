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
public final class VolumeControlAvailabilityProtobuf extends AbstractC17945I implements VolumeControlAvailabilityProtobufOrBuilder {
    private static final VolumeControlAvailabilityProtobuf DEFAULT_INSTANCE = new VolumeControlAvailabilityProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<VolumeControlAvailabilityProtobuf> PARSER = new AbstractC17979c<VolumeControlAvailabilityProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public VolumeControlAvailabilityProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = VolumeControlAvailabilityProtobuf.newBuilder();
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
    public static final int VOLUMECAPABILITIES_FIELD_NUMBER = 2;
    public static final int VOLUMECONTROLAVAILABLE_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private int volumeCapabilities_;
    private boolean volumeControlAvailable_;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends AbstractC17945I.b<Builder> implements VolumeControlAvailabilityProtobufOrBuilder {
        private int bitField0_;
        private int volumeCapabilities_;
        private boolean volumeControlAvailable_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(VolumeControlAvailabilityProtobuf volumeControlAvailabilityProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                volumeControlAvailabilityProtobuf.volumeControlAvailable_ = this.volumeControlAvailable_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                volumeControlAvailabilityProtobuf.volumeCapabilities_ = this.volumeCapabilities_;
                i10 |= 2;
            }
            volumeControlAvailabilityProtobuf.bitField0_ |= i10;
        }

        public static final C18007q.b getDescriptor() {
            return MRVolumeMessageProto.internal_static_VolumeControlAvailabilityProtobuf_descriptor;
        }

        public Builder clearVolumeCapabilities() {
            this.bitField0_ &= -3;
            this.volumeCapabilities_ = 0;
            onChanged();
            return this;
        }

        public Builder clearVolumeControlAvailable() {
            this.bitField0_ &= -2;
            this.volumeControlAvailable_ = false;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRVolumeMessageProto.internal_static_VolumeControlAvailabilityProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder
        public int getVolumeCapabilities() {
            return this.volumeCapabilities_;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder
        public boolean getVolumeControlAvailable() {
            return this.volumeControlAvailable_;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder
        public boolean hasVolumeCapabilities() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder
        public boolean hasVolumeControlAvailable() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRVolumeMessageProto.f49671x25dec232;
            fVar.m23256c(VolumeControlAvailabilityProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setVolumeCapabilities(int i10) {
            this.volumeCapabilities_ = i10;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setVolumeControlAvailable(boolean z10) {
            this.volumeControlAvailable_ = z10;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public VolumeControlAvailabilityProtobuf build() {
            VolumeControlAvailabilityProtobuf volumeControlAvailabilityProtobufBuildPartial = buildPartial();
            if (volumeControlAvailabilityProtobufBuildPartial.isInitialized()) {
                return volumeControlAvailabilityProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) volumeControlAvailabilityProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public VolumeControlAvailabilityProtobuf buildPartial() {
            VolumeControlAvailabilityProtobuf volumeControlAvailabilityProtobuf = new VolumeControlAvailabilityProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(volumeControlAvailabilityProtobuf);
            }
            onBuilt();
            return volumeControlAvailabilityProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public VolumeControlAvailabilityProtobuf getDefaultInstanceForType() {
            return VolumeControlAvailabilityProtobuf.getDefaultInstance();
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

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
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
            this.volumeControlAvailable_ = false;
            this.volumeCapabilities_ = 0;
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof VolumeControlAvailabilityProtobuf) {
                return mergeFrom((VolumeControlAvailabilityProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder mergeFrom(VolumeControlAvailabilityProtobuf volumeControlAvailabilityProtobuf) {
            if (volumeControlAvailabilityProtobuf == VolumeControlAvailabilityProtobuf.getDefaultInstance()) {
                return this;
            }
            if (volumeControlAvailabilityProtobuf.hasVolumeControlAvailable()) {
                setVolumeControlAvailable(volumeControlAvailabilityProtobuf.getVolumeControlAvailable());
            }
            if (volumeControlAvailabilityProtobuf.hasVolumeCapabilities()) {
                setVolumeCapabilities(volumeControlAvailabilityProtobuf.getVolumeCapabilities());
            }
            mo32335mergeUnknownFields(volumeControlAvailabilityProtobuf.getUnknownFields());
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
                                this.volumeControlAvailable_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 1;
                            } else if (iMo23461F != 16) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                this.volumeCapabilities_ = abstractC17991i.mo23480t();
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

    public /* synthetic */ VolumeControlAvailabilityProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static VolumeControlAvailabilityProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRVolumeMessageProto.internal_static_VolumeControlAvailabilityProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static VolumeControlAvailabilityProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (VolumeControlAvailabilityProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static VolumeControlAvailabilityProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<VolumeControlAvailabilityProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VolumeControlAvailabilityProtobuf)) {
            return super.equals(obj);
        }
        VolumeControlAvailabilityProtobuf volumeControlAvailabilityProtobuf = (VolumeControlAvailabilityProtobuf) obj;
        if (hasVolumeControlAvailable() != volumeControlAvailabilityProtobuf.hasVolumeControlAvailable()) {
            return false;
        }
        if ((!hasVolumeControlAvailable() || getVolumeControlAvailable() == volumeControlAvailabilityProtobuf.getVolumeControlAvailable()) && hasVolumeCapabilities() == volumeControlAvailabilityProtobuf.hasVolumeCapabilities()) {
            return (!hasVolumeCapabilities() || getVolumeCapabilities() == volumeControlAvailabilityProtobuf.getVolumeCapabilities()) && getUnknownFields().equals(volumeControlAvailabilityProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<VolumeControlAvailabilityProtobuf> getParserForType() {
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
            iM23559b += AbstractC17995k.m23568k(2, this.volumeCapabilities_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iM23559b;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder
    public int getVolumeCapabilities() {
        return this.volumeCapabilities_;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder
    public boolean getVolumeControlAvailable() {
        return this.volumeControlAvailable_;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder
    public boolean hasVolumeCapabilities() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder
    public boolean hasVolumeControlAvailable() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasVolumeControlAvailable()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + C17949K.m23277b(getVolumeControlAvailable());
        }
        if (hasVolumeCapabilities()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getVolumeCapabilities();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRVolumeMessageProto.f49671x25dec232;
        fVar.m23256c(VolumeControlAvailabilityProtobuf.class, Builder.class);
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
        return new VolumeControlAvailabilityProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23602x(1, this.volumeControlAvailable_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC17995k.mo23586H(2, this.volumeCapabilities_);
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private VolumeControlAvailabilityProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.volumeControlAvailable_ = false;
        this.volumeCapabilities_ = 0;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(VolumeControlAvailabilityProtobuf volumeControlAvailabilityProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(volumeControlAvailabilityProtobuf);
    }

    public static VolumeControlAvailabilityProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static VolumeControlAvailabilityProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (VolumeControlAvailabilityProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static VolumeControlAvailabilityProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public VolumeControlAvailabilityProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static VolumeControlAvailabilityProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static VolumeControlAvailabilityProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    private VolumeControlAvailabilityProtobuf() {
        this.volumeControlAvailable_ = false;
        this.volumeCapabilities_ = 0;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static VolumeControlAvailabilityProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static VolumeControlAvailabilityProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (VolumeControlAvailabilityProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static VolumeControlAvailabilityProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (VolumeControlAvailabilityProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static VolumeControlAvailabilityProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (VolumeControlAvailabilityProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static VolumeControlAvailabilityProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (VolumeControlAvailabilityProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
