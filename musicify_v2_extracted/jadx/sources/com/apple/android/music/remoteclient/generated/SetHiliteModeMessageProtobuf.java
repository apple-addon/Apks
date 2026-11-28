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
public final class SetHiliteModeMessageProtobuf extends I implements SetHiliteModeMessageProtobufOrBuilder {
    public static final int HILITEMODE_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private boolean hiliteMode_;
    private byte memoizedIsInitialized;
    private static final SetHiliteModeMessageProtobuf DEFAULT_INSTANCE = new SetHiliteModeMessageProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<SetHiliteModeMessageProtobuf> PARSER = new AbstractC4880c<SetHiliteModeMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.SetHiliteModeMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public SetHiliteModeMessageProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = SetHiliteModeMessageProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements SetHiliteModeMessageProtobufOrBuilder {
        private int bitField0_;
        private boolean hiliteMode_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(SetHiliteModeMessageProtobuf setHiliteModeMessageProtobuf) {
            int i10 = 1;
            if ((this.bitField0_ & 1) != 0) {
                setHiliteModeMessageProtobuf.hiliteMode_ = this.hiliteMode_;
            } else {
                i10 = 0;
            }
            setHiliteModeMessageProtobuf.bitField0_ |= i10;
        }

        public static final C4908q.b getDescriptor() {
            return MRSetStateMessageProto.internal_static_SetHiliteModeMessageProtobuf_descriptor;
        }

        public Builder clearHiliteMode() {
            this.bitField0_ &= -2;
            this.hiliteMode_ = false;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRSetStateMessageProto.internal_static_SetHiliteModeMessageProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetHiliteModeMessageProtobufOrBuilder
        public boolean getHiliteMode() {
            return this.hiliteMode_;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetHiliteModeMessageProtobufOrBuilder
        public boolean hasHiliteMode() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRSetStateMessageProto.internal_static_SetHiliteModeMessageProtobuf_fieldAccessorTable;
            fVar.c(SetHiliteModeMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setHiliteMode(boolean z10) {
            this.hiliteMode_ = z10;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public SetHiliteModeMessageProtobuf build() {
            SetHiliteModeMessageProtobuf setHiliteModeMessageProtobufBuildPartial = buildPartial();
            if (setHiliteModeMessageProtobufBuildPartial.isInitialized()) {
                return setHiliteModeMessageProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) setHiliteModeMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public SetHiliteModeMessageProtobuf buildPartial() {
            SetHiliteModeMessageProtobuf setHiliteModeMessageProtobuf = new SetHiliteModeMessageProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(setHiliteModeMessageProtobuf);
            }
            onBuilt();
            return setHiliteModeMessageProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public SetHiliteModeMessageProtobuf getDefaultInstanceForType() {
            return SetHiliteModeMessageProtobuf.getDefaultInstance();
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

        private Builder(I.c cVar) {
            super(cVar);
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
            this.hiliteMode_ = false;
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof SetHiliteModeMessageProtobuf) {
                return mergeFrom((SetHiliteModeMessageProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder mergeFrom(SetHiliteModeMessageProtobuf setHiliteModeMessageProtobuf) {
            if (setHiliteModeMessageProtobuf == SetHiliteModeMessageProtobuf.getDefaultInstance()) {
                return this;
            }
            if (setHiliteModeMessageProtobuf.hasHiliteMode()) {
                setHiliteMode(setHiliteModeMessageProtobuf.getHiliteMode());
            }
            mo30mergeUnknownFields(setHiliteModeMessageProtobuf.getUnknownFields());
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
                            if (iF != 8) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                this.hiliteMode_ = abstractC4892i.l();
                                this.bitField0_ |= 1;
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

    public /* synthetic */ SetHiliteModeMessageProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static SetHiliteModeMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRSetStateMessageProto.internal_static_SetHiliteModeMessageProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static SetHiliteModeMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SetHiliteModeMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SetHiliteModeMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<SetHiliteModeMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SetHiliteModeMessageProtobuf)) {
            return super.equals(obj);
        }
        SetHiliteModeMessageProtobuf setHiliteModeMessageProtobuf = (SetHiliteModeMessageProtobuf) obj;
        if (hasHiliteMode() != setHiliteModeMessageProtobuf.hasHiliteMode()) {
            return false;
        }
        return (!hasHiliteMode() || getHiliteMode() == setHiliteModeMessageProtobuf.getHiliteMode()) && getUnknownFields().equals(setHiliteModeMessageProtobuf.getUnknownFields());
    }

    @Override // com.apple.android.music.remoteclient.generated.SetHiliteModeMessageProtobufOrBuilder
    public boolean getHiliteMode() {
        return this.hiliteMode_;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<SetHiliteModeMessageProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int serializedSize = getUnknownFields().getSerializedSize() + ((this.bitField0_ & 1) != 0 ? AbstractC4896k.b(1) : 0);
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetHiliteModeMessageProtobufOrBuilder
    public boolean hasHiliteMode() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasHiliteMode()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + K.b(getHiliteMode());
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRSetStateMessageProto.internal_static_SetHiliteModeMessageProtobuf_fieldAccessorTable;
        fVar.c(SetHiliteModeMessageProtobuf.class, Builder.class);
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
        return new SetHiliteModeMessageProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.x(1, this.hiliteMode_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private SetHiliteModeMessageProtobuf(I.b<?> bVar) {
        super(bVar);
        this.hiliteMode_ = false;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(SetHiliteModeMessageProtobuf setHiliteModeMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(setHiliteModeMessageProtobuf);
    }

    public static SetHiliteModeMessageProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static SetHiliteModeMessageProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (SetHiliteModeMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static SetHiliteModeMessageProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public SetHiliteModeMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static SetHiliteModeMessageProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    private SetHiliteModeMessageProtobuf() {
        this.hiliteMode_ = false;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static SetHiliteModeMessageProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static SetHiliteModeMessageProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static SetHiliteModeMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (SetHiliteModeMessageProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static SetHiliteModeMessageProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (SetHiliteModeMessageProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static SetHiliteModeMessageProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (SetHiliteModeMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static SetHiliteModeMessageProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (SetHiliteModeMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
