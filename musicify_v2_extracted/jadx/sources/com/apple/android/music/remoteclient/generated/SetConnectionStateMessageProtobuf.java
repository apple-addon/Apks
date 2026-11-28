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
import com.google.protobuf.K0;
import com.google.protobuf.L;
import com.google.protobuf.M0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class SetConnectionStateMessageProtobuf extends I implements SetConnectionStateMessageProtobufOrBuilder {
    private static final SetConnectionStateMessageProtobuf DEFAULT_INSTANCE = new SetConnectionStateMessageProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<SetConnectionStateMessageProtobuf> PARSER = new AbstractC4880c<SetConnectionStateMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public SetConnectionStateMessageProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = SetConnectionStateMessageProtobuf.newBuilder();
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
    public static final int STATE_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private int state_;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends I.b<Builder> implements SetConnectionStateMessageProtobufOrBuilder {
        private int bitField0_;
        private int state_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(SetConnectionStateMessageProtobuf setConnectionStateMessageProtobuf) {
            int i10 = 1;
            if ((this.bitField0_ & 1) != 0) {
                setConnectionStateMessageProtobuf.state_ = this.state_;
            } else {
                i10 = 0;
            }
            setConnectionStateMessageProtobuf.bitField0_ |= i10;
        }

        public static final C4908q.b getDescriptor() {
            return MRSetStateMessageProto.internal_static_SetConnectionStateMessageProtobuf_descriptor;
        }

        public Builder clearState() {
            this.bitField0_ &= -2;
            this.state_ = 0;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRSetStateMessageProto.internal_static_SetConnectionStateMessageProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufOrBuilder
        public ConnectionStateProtobuf getState() {
            ConnectionStateProtobuf connectionStateProtobufForNumber = ConnectionStateProtobuf.forNumber(this.state_);
            return connectionStateProtobufForNumber == null ? ConnectionStateProtobuf.ConnectionStateProtobuf_None : connectionStateProtobufForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufOrBuilder
        public boolean hasState() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRSetStateMessageProto.internal_static_SetConnectionStateMessageProtobuf_fieldAccessorTable;
            fVar.c(SetConnectionStateMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setState(ConnectionStateProtobuf connectionStateProtobuf) {
            connectionStateProtobuf.getClass();
            this.bitField0_ |= 1;
            this.state_ = connectionStateProtobuf.getNumber();
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.state_ = 0;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public SetConnectionStateMessageProtobuf build() {
            SetConnectionStateMessageProtobuf setConnectionStateMessageProtobufBuildPartial = buildPartial();
            if (setConnectionStateMessageProtobufBuildPartial.isInitialized()) {
                return setConnectionStateMessageProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) setConnectionStateMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public SetConnectionStateMessageProtobuf buildPartial() {
            SetConnectionStateMessageProtobuf setConnectionStateMessageProtobuf = new SetConnectionStateMessageProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(setConnectionStateMessageProtobuf);
            }
            onBuilt();
            return setConnectionStateMessageProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public SetConnectionStateMessageProtobuf getDefaultInstanceForType() {
            return SetConnectionStateMessageProtobuf.getDefaultInstance();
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
            this.state_ = 0;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public Builder mo27clear() {
            super.mo27clear();
            this.bitField0_ = 0;
            this.state_ = 0;
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof SetConnectionStateMessageProtobuf) {
                return mergeFrom((SetConnectionStateMessageProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder mergeFrom(SetConnectionStateMessageProtobuf setConnectionStateMessageProtobuf) {
            if (setConnectionStateMessageProtobuf == SetConnectionStateMessageProtobuf.getDefaultInstance()) {
                return this;
            }
            if (setConnectionStateMessageProtobuf.hasState()) {
                setState(setConnectionStateMessageProtobuf.getState());
            }
            mo30mergeUnknownFields(setConnectionStateMessageProtobuf.getUnknownFields());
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
                                int iO = abstractC4892i.o();
                                if (ConnectionStateProtobuf.forNumber(iO) == null) {
                                    mergeUnknownVarintField(1, iO);
                                } else {
                                    this.state_ = iO;
                                    this.bitField0_ |= 1;
                                }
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

    public /* synthetic */ SetConnectionStateMessageProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static SetConnectionStateMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRSetStateMessageProto.internal_static_SetConnectionStateMessageProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static SetConnectionStateMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SetConnectionStateMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SetConnectionStateMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<SetConnectionStateMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SetConnectionStateMessageProtobuf)) {
            return super.equals(obj);
        }
        SetConnectionStateMessageProtobuf setConnectionStateMessageProtobuf = (SetConnectionStateMessageProtobuf) obj;
        if (hasState() != setConnectionStateMessageProtobuf.hasState()) {
            return false;
        }
        return (!hasState() || this.state_ == setConnectionStateMessageProtobuf.state_) && getUnknownFields().equals(setConnectionStateMessageProtobuf.getUnknownFields());
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<SetConnectionStateMessageProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int serializedSize = getUnknownFields().getSerializedSize() + ((this.bitField0_ & 1) != 0 ? AbstractC4896k.f(1, this.state_) : 0);
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufOrBuilder
    public ConnectionStateProtobuf getState() {
        ConnectionStateProtobuf connectionStateProtobufForNumber = ConnectionStateProtobuf.forNumber(this.state_);
        return connectionStateProtobufForNumber == null ? ConnectionStateProtobuf.ConnectionStateProtobuf_None : connectionStateProtobufForNumber;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufOrBuilder
    public boolean hasState() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasState()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + this.state_;
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRSetStateMessageProto.internal_static_SetConnectionStateMessageProtobuf_fieldAccessorTable;
        fVar.c(SetConnectionStateMessageProtobuf.class, Builder.class);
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
        return new SetConnectionStateMessageProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.H(1, this.state_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private SetConnectionStateMessageProtobuf(I.b<?> bVar) {
        super(bVar);
        this.state_ = 0;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(SetConnectionStateMessageProtobuf setConnectionStateMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(setConnectionStateMessageProtobuf);
    }

    public static SetConnectionStateMessageProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static SetConnectionStateMessageProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (SetConnectionStateMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static SetConnectionStateMessageProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public SetConnectionStateMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static SetConnectionStateMessageProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    private SetConnectionStateMessageProtobuf() {
        this.memoizedIsInitialized = (byte) -1;
        this.state_ = 0;
    }

    public static SetConnectionStateMessageProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static SetConnectionStateMessageProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static SetConnectionStateMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (SetConnectionStateMessageProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static SetConnectionStateMessageProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (SetConnectionStateMessageProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static SetConnectionStateMessageProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (SetConnectionStateMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static SetConnectionStateMessageProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (SetConnectionStateMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
