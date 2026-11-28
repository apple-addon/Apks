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
import com.google.protobuf.K;
import com.google.protobuf.K0;
import com.google.protobuf.L;
import com.google.protobuf.M0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class SendCommandResultHandlerDialogActionProtobuf extends I implements SendCommandResultHandlerDialogActionProtobufOrBuilder {
    public static final int EVENT_FIELD_NUMBER = 3;
    public static final int TITLE_FIELD_NUMBER = 2;
    public static final int TYPE_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private SendCommandMessageProtobuf event_;
    private byte memoizedIsInitialized;
    private volatile Object title_;
    private int type_;
    private static final SendCommandResultHandlerDialogActionProtobuf DEFAULT_INSTANCE = new SendCommandResultHandlerDialogActionProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<SendCommandResultHandlerDialogActionProtobuf> PARSER = new AbstractC4880c<SendCommandResultHandlerDialogActionProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public SendCommandResultHandlerDialogActionProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = SendCommandResultHandlerDialogActionProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements SendCommandResultHandlerDialogActionProtobufOrBuilder {
        private int bitField0_;
        private C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> eventBuilder_;
        private SendCommandMessageProtobuf event_;
        private Object title_;
        private int type_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(SendCommandResultHandlerDialogActionProtobuf sendCommandResultHandlerDialogActionProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                sendCommandResultHandlerDialogActionProtobuf.type_ = this.type_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                sendCommandResultHandlerDialogActionProtobuf.title_ = this.title_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c10 = this.eventBuilder_;
                sendCommandResultHandlerDialogActionProtobuf.event_ = c10 == null ? this.event_ : (SendCommandMessageProtobuf) c10.b();
                i10 |= 4;
            }
            sendCommandResultHandlerDialogActionProtobuf.bitField0_ |= i10;
        }

        public static final C4908q.b getDescriptor() {
            return MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultHandlerDialogActionProtobuf_descriptor;
        }

        private C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> getEventFieldBuilder() {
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
            this.bitField0_ &= -5;
            this.event_ = null;
            C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c10 = this.eventBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.eventBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearTitle() {
            this.title_ = SendCommandResultHandlerDialogActionProtobuf.getDefaultInstance().getTitle();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        public Builder clearType() {
            this.bitField0_ &= -2;
            this.type_ = 0;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultHandlerDialogActionProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
        public SendCommandMessageProtobuf getEvent() {
            C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c10 = this.eventBuilder_;
            if (c10 != null) {
                return (SendCommandMessageProtobuf) c10.e();
            }
            SendCommandMessageProtobuf sendCommandMessageProtobuf = this.event_;
            return sendCommandMessageProtobuf == null ? SendCommandMessageProtobuf.getDefaultInstance() : sendCommandMessageProtobuf;
        }

        public SendCommandMessageProtobuf.Builder getEventBuilder() {
            this.bitField0_ |= 4;
            onChanged();
            return (SendCommandMessageProtobuf.Builder) getEventFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
        public SendCommandMessageProtobufOrBuilder getEventOrBuilder() {
            C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c10 = this.eventBuilder_;
            if (c10 != null) {
                return (SendCommandMessageProtobufOrBuilder) c10.f();
            }
            SendCommandMessageProtobuf sendCommandMessageProtobuf = this.event_;
            return sendCommandMessageProtobuf == null ? SendCommandMessageProtobuf.getDefaultInstance() : sendCommandMessageProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
        public String getTitle() {
            Object obj = this.title_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.title_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
        public AbstractC4890h getTitleBytes() {
            Object obj = this.title_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.title_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
        public SendCommandResultHandlerDialogActionType getType() {
            SendCommandResultHandlerDialogActionType sendCommandResultHandlerDialogActionTypeForNumber = SendCommandResultHandlerDialogActionType.forNumber(this.type_);
            return sendCommandResultHandlerDialogActionTypeForNumber == null ? SendCommandResultHandlerDialogActionType.SendCommandResultHandlerDialogActionType_Default : sendCommandResultHandlerDialogActionTypeForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
        public boolean hasEvent() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
        public boolean hasTitle() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
        public boolean hasType() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultHandlerDialogActionProtobuf_fieldAccessorTable;
            fVar.c(SendCommandResultHandlerDialogActionProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            if (hasType() && hasTitle()) {
                return !hasEvent() || getEvent().isInitialized();
            }
            return false;
        }

        public Builder mergeEvent(SendCommandMessageProtobuf sendCommandMessageProtobuf) {
            SendCommandMessageProtobuf sendCommandMessageProtobuf2;
            C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c10 = this.eventBuilder_;
            if (c10 != null) {
                c10.g(sendCommandMessageProtobuf);
            } else if ((this.bitField0_ & 4) == 0 || (sendCommandMessageProtobuf2 = this.event_) == null || sendCommandMessageProtobuf2 == SendCommandMessageProtobuf.getDefaultInstance()) {
                this.event_ = sendCommandMessageProtobuf;
            } else {
                getEventBuilder().mergeFrom(sendCommandMessageProtobuf);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setEvent(SendCommandMessageProtobuf sendCommandMessageProtobuf) {
            C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c10 = this.eventBuilder_;
            if (c10 == null) {
                sendCommandMessageProtobuf.getClass();
                this.event_ = sendCommandMessageProtobuf;
            } else {
                c10.i(sendCommandMessageProtobuf);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setTitle(String str) {
            str.getClass();
            this.title_ = str;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setTitleBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.title_ = abstractC4890h;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setType(SendCommandResultHandlerDialogActionType sendCommandResultHandlerDialogActionType) {
            sendCommandResultHandlerDialogActionType.getClass();
            this.bitField0_ |= 1;
            this.type_ = sendCommandResultHandlerDialogActionType.getNumber();
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.type_ = 0;
            this.title_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public SendCommandResultHandlerDialogActionProtobuf build() {
            SendCommandResultHandlerDialogActionProtobuf sendCommandResultHandlerDialogActionProtobufBuildPartial = buildPartial();
            if (sendCommandResultHandlerDialogActionProtobufBuildPartial.isInitialized()) {
                return sendCommandResultHandlerDialogActionProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) sendCommandResultHandlerDialogActionProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public SendCommandResultHandlerDialogActionProtobuf buildPartial() {
            SendCommandResultHandlerDialogActionProtobuf sendCommandResultHandlerDialogActionProtobuf = new SendCommandResultHandlerDialogActionProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(sendCommandResultHandlerDialogActionProtobuf);
            }
            onBuilt();
            return sendCommandResultHandlerDialogActionProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public SendCommandResultHandlerDialogActionProtobuf getDefaultInstanceForType() {
            return SendCommandResultHandlerDialogActionProtobuf.getDefaultInstance();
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
            this.type_ = 0;
            this.title_ = "";
            this.event_ = null;
            C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c10 = this.eventBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.eventBuilder_ = null;
            }
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.type_ = 0;
            this.title_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof SendCommandResultHandlerDialogActionProtobuf) {
                return mergeFrom((SendCommandResultHandlerDialogActionProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setEvent(SendCommandMessageProtobuf.Builder builder) {
            C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c10 = this.eventBuilder_;
            if (c10 == null) {
                this.event_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder mergeFrom(SendCommandResultHandlerDialogActionProtobuf sendCommandResultHandlerDialogActionProtobuf) {
            if (sendCommandResultHandlerDialogActionProtobuf == SendCommandResultHandlerDialogActionProtobuf.getDefaultInstance()) {
                return this;
            }
            if (sendCommandResultHandlerDialogActionProtobuf.hasType()) {
                setType(sendCommandResultHandlerDialogActionProtobuf.getType());
            }
            if (sendCommandResultHandlerDialogActionProtobuf.hasTitle()) {
                this.title_ = sendCommandResultHandlerDialogActionProtobuf.title_;
                this.bitField0_ |= 2;
                onChanged();
            }
            if (sendCommandResultHandlerDialogActionProtobuf.hasEvent()) {
                mergeEvent(sendCommandResultHandlerDialogActionProtobuf.getEvent());
            }
            mo30mergeUnknownFields(sendCommandResultHandlerDialogActionProtobuf.getUnknownFields());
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
                            if (iF == 8) {
                                int iO = abstractC4892i.o();
                                if (SendCommandResultHandlerDialogActionType.forNumber(iO) == null) {
                                    mergeUnknownVarintField(1, iO);
                                } else {
                                    this.type_ = iO;
                                    this.bitField0_ |= 1;
                                }
                            } else if (iF == 18) {
                                this.title_ = abstractC4892i.m();
                                this.bitField0_ |= 2;
                            } else if (iF != 26) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                abstractC4892i.w(getEventFieldBuilder().d(), c4919x);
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

    /* JADX INFO: compiled from: MusicApp */
    public enum SendCommandResultHandlerDialogActionType implements K.c {
        SendCommandResultHandlerDialogActionType_Default(0),
        SendCommandResultHandlerDialogActionType_Cancel(1),
        SendCommandResultHandlerDialogActionType_Destructive(2);

        public static final int SendCommandResultHandlerDialogActionType_Cancel_VALUE = 1;
        public static final int SendCommandResultHandlerDialogActionType_Default_VALUE = 0;
        public static final int SendCommandResultHandlerDialogActionType_Destructive_VALUE = 2;
        private final int value;
        private static final K.d<SendCommandResultHandlerDialogActionType> internalValueMap = new K.d<SendCommandResultHandlerDialogActionType>() { // from class: com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public SendCommandResultHandlerDialogActionType m121findValueByNumber(int i10) {
                return SendCommandResultHandlerDialogActionType.forNumber(i10);
            }
        };
        private static final SendCommandResultHandlerDialogActionType[] VALUES = values();

        SendCommandResultHandlerDialogActionType(int i10) {
            this.value = i10;
        }

        public static SendCommandResultHandlerDialogActionType forNumber(int i10) {
            if (i10 == 0) {
                return SendCommandResultHandlerDialogActionType_Default;
            }
            if (i10 == 1) {
                return SendCommandResultHandlerDialogActionType_Cancel;
            }
            if (i10 != 2) {
                return null;
            }
            return SendCommandResultHandlerDialogActionType_Destructive;
        }

        public static final C4908q.e getDescriptor() {
            return SendCommandResultHandlerDialogActionProtobuf.getDescriptor().r().get(0);
        }

        public static K.d<SendCommandResultHandlerDialogActionType> internalGetValueMap() {
            return internalValueMap;
        }

        public final C4908q.e getDescriptorForType() {
            return getDescriptor();
        }

        @Override // com.google.protobuf.K.c
        public final int getNumber() {
            return this.value;
        }

        public final C4908q.f getValueDescriptor() {
            return getDescriptor().q().get(ordinal());
        }

        @Deprecated
        public static SendCommandResultHandlerDialogActionType valueOf(int i10) {
            return forNumber(i10);
        }

        public static SendCommandResultHandlerDialogActionType valueOf(C4908q.f fVar) {
            if (fVar.f56416d == getDescriptor()) {
                return VALUES[fVar.f56413a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public /* synthetic */ SendCommandResultHandlerDialogActionProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static SendCommandResultHandlerDialogActionProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultHandlerDialogActionProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static SendCommandResultHandlerDialogActionProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SendCommandResultHandlerDialogActionProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SendCommandResultHandlerDialogActionProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<SendCommandResultHandlerDialogActionProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SendCommandResultHandlerDialogActionProtobuf)) {
            return super.equals(obj);
        }
        SendCommandResultHandlerDialogActionProtobuf sendCommandResultHandlerDialogActionProtobuf = (SendCommandResultHandlerDialogActionProtobuf) obj;
        if (hasType() != sendCommandResultHandlerDialogActionProtobuf.hasType()) {
            return false;
        }
        if ((hasType() && this.type_ != sendCommandResultHandlerDialogActionProtobuf.type_) || hasTitle() != sendCommandResultHandlerDialogActionProtobuf.hasTitle()) {
            return false;
        }
        if ((!hasTitle() || getTitle().equals(sendCommandResultHandlerDialogActionProtobuf.getTitle())) && hasEvent() == sendCommandResultHandlerDialogActionProtobuf.hasEvent()) {
            return (!hasEvent() || getEvent().equals(sendCommandResultHandlerDialogActionProtobuf.getEvent())) && getUnknownFields().equals(sendCommandResultHandlerDialogActionProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
    public SendCommandMessageProtobuf getEvent() {
        SendCommandMessageProtobuf sendCommandMessageProtobuf = this.event_;
        return sendCommandMessageProtobuf == null ? SendCommandMessageProtobuf.getDefaultInstance() : sendCommandMessageProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
    public SendCommandMessageProtobufOrBuilder getEventOrBuilder() {
        SendCommandMessageProtobuf sendCommandMessageProtobuf = this.event_;
        return sendCommandMessageProtobuf == null ? SendCommandMessageProtobuf.getDefaultInstance() : sendCommandMessageProtobuf;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<SendCommandResultHandlerDialogActionProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iF = (this.bitField0_ & 1) != 0 ? AbstractC4896k.f(1, this.type_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iF += I.computeStringSize(2, this.title_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iF += AbstractC4896k.o(3, getEvent());
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iF;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
    public String getTitle() {
        Object obj = this.title_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.title_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
    public AbstractC4890h getTitleBytes() {
        Object obj = this.title_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.title_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
    public SendCommandResultHandlerDialogActionType getType() {
        SendCommandResultHandlerDialogActionType sendCommandResultHandlerDialogActionTypeForNumber = SendCommandResultHandlerDialogActionType.forNumber(this.type_);
        return sendCommandResultHandlerDialogActionTypeForNumber == null ? SendCommandResultHandlerDialogActionType.SendCommandResultHandlerDialogActionType_Default : sendCommandResultHandlerDialogActionTypeForNumber;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
    public boolean hasEvent() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
    public boolean hasTitle() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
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
            iHashCode = b.a(iHashCode, 37, 1, 53) + this.type_;
        }
        if (hasTitle()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getTitle().hashCode();
        }
        if (hasEvent()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getEvent().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultHandlerDialogActionProtobuf_fieldAccessorTable;
        fVar.c(SendCommandResultHandlerDialogActionProtobuf.class, Builder.class);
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
        if (!hasType()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }
        if (!hasTitle()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }
        if (!hasEvent() || getEvent().isInitialized()) {
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }
        this.memoizedIsInitialized = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.I
    public Object newInstance(I.g gVar) {
        return new SendCommandResultHandlerDialogActionProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.H(1, this.type_);
        }
        if ((this.bitField0_ & 2) != 0) {
            I.writeString(abstractC4896k, 2, this.title_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC4896k.J(3, getEvent());
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private SendCommandResultHandlerDialogActionProtobuf(I.b<?> bVar) {
        super(bVar);
        this.type_ = 0;
        this.title_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(SendCommandResultHandlerDialogActionProtobuf sendCommandResultHandlerDialogActionProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(sendCommandResultHandlerDialogActionProtobuf);
    }

    public static SendCommandResultHandlerDialogActionProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static SendCommandResultHandlerDialogActionProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (SendCommandResultHandlerDialogActionProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static SendCommandResultHandlerDialogActionProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public SendCommandResultHandlerDialogActionProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static SendCommandResultHandlerDialogActionProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static SendCommandResultHandlerDialogActionProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    private SendCommandResultHandlerDialogActionProtobuf() {
        this.type_ = 0;
        this.title_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.type_ = 0;
        this.title_ = "";
    }

    public static SendCommandResultHandlerDialogActionProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static SendCommandResultHandlerDialogActionProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (SendCommandResultHandlerDialogActionProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static SendCommandResultHandlerDialogActionProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (SendCommandResultHandlerDialogActionProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static SendCommandResultHandlerDialogActionProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (SendCommandResultHandlerDialogActionProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static SendCommandResultHandlerDialogActionProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (SendCommandResultHandlerDialogActionProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
