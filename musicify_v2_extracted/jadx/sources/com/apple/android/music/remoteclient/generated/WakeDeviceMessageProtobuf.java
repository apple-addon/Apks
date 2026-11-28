package com.apple.android.music.remoteclient.generated;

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
public final class WakeDeviceMessageProtobuf extends I implements WakeDeviceMessageProtobufOrBuilder {
    private static final WakeDeviceMessageProtobuf DEFAULT_INSTANCE = new WakeDeviceMessageProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<WakeDeviceMessageProtobuf> PARSER = new AbstractC4880c<WakeDeviceMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.WakeDeviceMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public WakeDeviceMessageProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = WakeDeviceMessageProtobuf.newBuilder();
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
    private static final long serialVersionUID = 0;
    private byte memoizedIsInitialized;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends I.b<Builder> implements WakeDeviceMessageProtobufOrBuilder {
        public /* synthetic */ Builder(int i10) {
            this();
        }

        public static final C4908q.b getDescriptor() {
            return MRSetStateMessageProto.internal_static_WakeDeviceMessageProtobuf_descriptor;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRSetStateMessageProto.internal_static_WakeDeviceMessageProtobuf_descriptor;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRSetStateMessageProto.internal_static_WakeDeviceMessageProtobuf_fieldAccessorTable;
            fVar.c(WakeDeviceMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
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
        public WakeDeviceMessageProtobuf build() {
            WakeDeviceMessageProtobuf wakeDeviceMessageProtobufBuildPartial = buildPartial();
            if (wakeDeviceMessageProtobufBuildPartial.isInitialized()) {
                return wakeDeviceMessageProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) wakeDeviceMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public WakeDeviceMessageProtobuf buildPartial() {
            WakeDeviceMessageProtobuf wakeDeviceMessageProtobuf = new WakeDeviceMessageProtobuf(this);
            onBuilt();
            return wakeDeviceMessageProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public WakeDeviceMessageProtobuf getDefaultInstanceForType() {
            return WakeDeviceMessageProtobuf.getDefaultInstance();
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
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof WakeDeviceMessageProtobuf) {
                return mergeFrom((WakeDeviceMessageProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder mergeFrom(WakeDeviceMessageProtobuf wakeDeviceMessageProtobuf) {
            if (wakeDeviceMessageProtobuf == WakeDeviceMessageProtobuf.getDefaultInstance()) {
                return this;
            }
            mo30mergeUnknownFields(wakeDeviceMessageProtobuf.getUnknownFields());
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
                        if (iF == 0 || !super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                            z10 = true;
                        }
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

    public /* synthetic */ WakeDeviceMessageProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static WakeDeviceMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRSetStateMessageProto.internal_static_WakeDeviceMessageProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static WakeDeviceMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WakeDeviceMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static WakeDeviceMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<WakeDeviceMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof WakeDeviceMessageProtobuf) {
            return getUnknownFields().equals(((WakeDeviceMessageProtobuf) obj).getUnknownFields());
        }
        return super.equals(obj);
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<WakeDeviceMessageProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int serializedSize = getUnknownFields().getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getUnknownFields().hashCode() + ((getDescriptor().hashCode() + 779) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRSetStateMessageProto.internal_static_WakeDeviceMessageProtobuf_fieldAccessorTable;
        fVar.c(WakeDeviceMessageProtobuf.class, Builder.class);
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
        return new WakeDeviceMessageProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        getUnknownFields().writeTo(abstractC4896k);
    }

    private WakeDeviceMessageProtobuf(I.b<?> bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(WakeDeviceMessageProtobuf wakeDeviceMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(wakeDeviceMessageProtobuf);
    }

    public static WakeDeviceMessageProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static WakeDeviceMessageProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (WakeDeviceMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static WakeDeviceMessageProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public WakeDeviceMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    private WakeDeviceMessageProtobuf() {
        this.memoizedIsInitialized = (byte) -1;
    }

    public static WakeDeviceMessageProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static WakeDeviceMessageProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static WakeDeviceMessageProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static WakeDeviceMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (WakeDeviceMessageProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static WakeDeviceMessageProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (WakeDeviceMessageProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static WakeDeviceMessageProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (WakeDeviceMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static WakeDeviceMessageProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (WakeDeviceMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
