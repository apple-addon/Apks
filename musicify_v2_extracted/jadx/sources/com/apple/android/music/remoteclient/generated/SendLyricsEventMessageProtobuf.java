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
import com.google.protobuf.K0;
import com.google.protobuf.L;
import com.google.protobuf.M0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class SendLyricsEventMessageProtobuf extends I implements SendLyricsEventMessageProtobufOrBuilder {
    public static final int EVENT_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private LyricsEventProtobuf event_;
    private byte memoizedIsInitialized;
    private static final SendLyricsEventMessageProtobuf DEFAULT_INSTANCE = new SendLyricsEventMessageProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<SendLyricsEventMessageProtobuf> PARSER = new AbstractC4880c<SendLyricsEventMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.SendLyricsEventMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public SendLyricsEventMessageProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = SendLyricsEventMessageProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements SendLyricsEventMessageProtobufOrBuilder {
        private int bitField0_;
        private C0<LyricsEventProtobuf, LyricsEventProtobuf.Builder, LyricsEventProtobufOrBuilder> eventBuilder_;
        private LyricsEventProtobuf event_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(SendLyricsEventMessageProtobuf sendLyricsEventMessageProtobuf) {
            int i10 = 1;
            if ((this.bitField0_ & 1) != 0) {
                C0<LyricsEventProtobuf, LyricsEventProtobuf.Builder, LyricsEventProtobufOrBuilder> c10 = this.eventBuilder_;
                sendLyricsEventMessageProtobuf.event_ = c10 == null ? this.event_ : (LyricsEventProtobuf) c10.b();
            } else {
                i10 = 0;
            }
            sendLyricsEventMessageProtobuf.bitField0_ |= i10;
        }

        public static final C4908q.b getDescriptor() {
            return MRContentItemProto.internal_static_SendLyricsEventMessageProtobuf_descriptor;
        }

        private C0<LyricsEventProtobuf, LyricsEventProtobuf.Builder, LyricsEventProtobufOrBuilder> getEventFieldBuilder() {
            if (this.eventBuilder_ == null) {
                this.eventBuilder_ = new C0<>(getEvent(), getParentForChildren(), isClean());
                this.event_ = null;
            }
            return this.eventBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (I.alwaysUseFieldBuilders) {
                getEventFieldBuilder();
            }
        }

        public Builder clearEvent() {
            this.bitField0_ &= -2;
            this.event_ = null;
            C0<LyricsEventProtobuf, LyricsEventProtobuf.Builder, LyricsEventProtobufOrBuilder> c10 = this.eventBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.eventBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRContentItemProto.internal_static_SendLyricsEventMessageProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendLyricsEventMessageProtobufOrBuilder
        public LyricsEventProtobuf getEvent() {
            C0<LyricsEventProtobuf, LyricsEventProtobuf.Builder, LyricsEventProtobufOrBuilder> c10 = this.eventBuilder_;
            if (c10 != null) {
                return (LyricsEventProtobuf) c10.e();
            }
            LyricsEventProtobuf lyricsEventProtobuf = this.event_;
            return lyricsEventProtobuf == null ? LyricsEventProtobuf.getDefaultInstance() : lyricsEventProtobuf;
        }

        public LyricsEventProtobuf.Builder getEventBuilder() {
            this.bitField0_ |= 1;
            onChanged();
            return (LyricsEventProtobuf.Builder) getEventFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SendLyricsEventMessageProtobufOrBuilder
        public LyricsEventProtobufOrBuilder getEventOrBuilder() {
            C0<LyricsEventProtobuf, LyricsEventProtobuf.Builder, LyricsEventProtobufOrBuilder> c10 = this.eventBuilder_;
            if (c10 != null) {
                return (LyricsEventProtobufOrBuilder) c10.f();
            }
            LyricsEventProtobuf lyricsEventProtobuf = this.event_;
            return lyricsEventProtobuf == null ? LyricsEventProtobuf.getDefaultInstance() : lyricsEventProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendLyricsEventMessageProtobufOrBuilder
        public boolean hasEvent() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRContentItemProto.internal_static_SendLyricsEventMessageProtobuf_fieldAccessorTable;
            fVar.c(SendLyricsEventMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeEvent(LyricsEventProtobuf lyricsEventProtobuf) {
            LyricsEventProtobuf lyricsEventProtobuf2;
            C0<LyricsEventProtobuf, LyricsEventProtobuf.Builder, LyricsEventProtobufOrBuilder> c10 = this.eventBuilder_;
            if (c10 != null) {
                c10.g(lyricsEventProtobuf);
            } else if ((this.bitField0_ & 1) == 0 || (lyricsEventProtobuf2 = this.event_) == null || lyricsEventProtobuf2 == LyricsEventProtobuf.getDefaultInstance()) {
                this.event_ = lyricsEventProtobuf;
            } else {
                getEventBuilder().mergeFrom(lyricsEventProtobuf);
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setEvent(LyricsEventProtobuf lyricsEventProtobuf) {
            C0<LyricsEventProtobuf, LyricsEventProtobuf.Builder, LyricsEventProtobufOrBuilder> c10 = this.eventBuilder_;
            if (c10 == null) {
                lyricsEventProtobuf.getClass();
                this.event_ = lyricsEventProtobuf;
            } else {
                c10.i(lyricsEventProtobuf);
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public SendLyricsEventMessageProtobuf build() {
            SendLyricsEventMessageProtobuf sendLyricsEventMessageProtobufBuildPartial = buildPartial();
            if (sendLyricsEventMessageProtobufBuildPartial.isInitialized()) {
                return sendLyricsEventMessageProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) sendLyricsEventMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public SendLyricsEventMessageProtobuf buildPartial() {
            SendLyricsEventMessageProtobuf sendLyricsEventMessageProtobuf = new SendLyricsEventMessageProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(sendLyricsEventMessageProtobuf);
            }
            onBuilt();
            return sendLyricsEventMessageProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public SendLyricsEventMessageProtobuf getDefaultInstanceForType() {
            return SendLyricsEventMessageProtobuf.getDefaultInstance();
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
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public Builder mo27clear() {
            super.mo27clear();
            this.bitField0_ = 0;
            this.event_ = null;
            C0<LyricsEventProtobuf, LyricsEventProtobuf.Builder, LyricsEventProtobufOrBuilder> c10 = this.eventBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.eventBuilder_ = null;
            }
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof SendLyricsEventMessageProtobuf) {
                return mergeFrom((SendLyricsEventMessageProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setEvent(LyricsEventProtobuf.Builder builder) {
            C0<LyricsEventProtobuf, LyricsEventProtobuf.Builder, LyricsEventProtobufOrBuilder> c10 = this.eventBuilder_;
            if (c10 == null) {
                this.event_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder mergeFrom(SendLyricsEventMessageProtobuf sendLyricsEventMessageProtobuf) {
            if (sendLyricsEventMessageProtobuf == SendLyricsEventMessageProtobuf.getDefaultInstance()) {
                return this;
            }
            if (sendLyricsEventMessageProtobuf.hasEvent()) {
                mergeEvent(sendLyricsEventMessageProtobuf.getEvent());
            }
            mo30mergeUnknownFields(sendLyricsEventMessageProtobuf.getUnknownFields());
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
                            if (iF != 10) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                abstractC4892i.w(getEventFieldBuilder().d(), c4919x);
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

    public /* synthetic */ SendLyricsEventMessageProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static SendLyricsEventMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRContentItemProto.internal_static_SendLyricsEventMessageProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static SendLyricsEventMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SendLyricsEventMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SendLyricsEventMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<SendLyricsEventMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SendLyricsEventMessageProtobuf)) {
            return super.equals(obj);
        }
        SendLyricsEventMessageProtobuf sendLyricsEventMessageProtobuf = (SendLyricsEventMessageProtobuf) obj;
        if (hasEvent() != sendLyricsEventMessageProtobuf.hasEvent()) {
            return false;
        }
        return (!hasEvent() || getEvent().equals(sendLyricsEventMessageProtobuf.getEvent())) && getUnknownFields().equals(sendLyricsEventMessageProtobuf.getUnknownFields());
    }

    @Override // com.apple.android.music.remoteclient.generated.SendLyricsEventMessageProtobufOrBuilder
    public LyricsEventProtobuf getEvent() {
        LyricsEventProtobuf lyricsEventProtobuf = this.event_;
        return lyricsEventProtobuf == null ? LyricsEventProtobuf.getDefaultInstance() : lyricsEventProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendLyricsEventMessageProtobufOrBuilder
    public LyricsEventProtobufOrBuilder getEventOrBuilder() {
        LyricsEventProtobuf lyricsEventProtobuf = this.event_;
        return lyricsEventProtobuf == null ? LyricsEventProtobuf.getDefaultInstance() : lyricsEventProtobuf;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<SendLyricsEventMessageProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int serializedSize = getUnknownFields().getSerializedSize() + ((this.bitField0_ & 1) != 0 ? AbstractC4896k.o(1, getEvent()) : 0);
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendLyricsEventMessageProtobufOrBuilder
    public boolean hasEvent() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasEvent()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + getEvent().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRContentItemProto.internal_static_SendLyricsEventMessageProtobuf_fieldAccessorTable;
        fVar.c(SendLyricsEventMessageProtobuf.class, Builder.class);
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
        return new SendLyricsEventMessageProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.J(1, getEvent());
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private SendLyricsEventMessageProtobuf(I.b<?> bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(SendLyricsEventMessageProtobuf sendLyricsEventMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(sendLyricsEventMessageProtobuf);
    }

    public static SendLyricsEventMessageProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static SendLyricsEventMessageProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (SendLyricsEventMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static SendLyricsEventMessageProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public SendLyricsEventMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    private SendLyricsEventMessageProtobuf() {
        this.memoizedIsInitialized = (byte) -1;
    }

    public static SendLyricsEventMessageProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static SendLyricsEventMessageProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static SendLyricsEventMessageProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static SendLyricsEventMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (SendLyricsEventMessageProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static SendLyricsEventMessageProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (SendLyricsEventMessageProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static SendLyricsEventMessageProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (SendLyricsEventMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static SendLyricsEventMessageProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (SendLyricsEventMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
