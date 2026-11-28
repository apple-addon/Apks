package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17979c;
import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.AbstractC17991i;
import com.google.protobuf.AbstractC17995k;
import com.google.protobuf.C17934C0;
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
public final class SendCommandResultHandlerDialogActionProtobuf extends AbstractC17945I implements SendCommandResultHandlerDialogActionProtobufOrBuilder {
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
    public static final InterfaceC18012s0<SendCommandResultHandlerDialogActionProtobuf> PARSER = new AbstractC17979c<SendCommandResultHandlerDialogActionProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public SendCommandResultHandlerDialogActionProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = SendCommandResultHandlerDialogActionProtobuf.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements SendCommandResultHandlerDialogActionProtobufOrBuilder {
        private int bitField0_;
        private C17934C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> eventBuilder_;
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
                C17934C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c17934c0 = this.eventBuilder_;
                sendCommandResultHandlerDialogActionProtobuf.event_ = c17934c0 == null ? this.event_ : (SendCommandMessageProtobuf) c17934c0.m23146b();
                i10 |= 4;
            }
            sendCommandResultHandlerDialogActionProtobuf.bitField0_ |= i10;
        }

        public static final C18007q.b getDescriptor() {
            return MRSendCommandResultMessageProtobuf.f49653x32bb950c;
        }

        private C17934C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> getEventFieldBuilder() {
            if (this.eventBuilder_ == null) {
                this.eventBuilder_ = new C17934C0<>(getEvent(), getParentForChildren(), isClean());
                this.event_ = null;
            }
            return this.eventBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (AbstractC17945I.alwaysUseFieldBuilders) {
                getEventFieldBuilder();
            }
        }

        public Builder clearEvent() {
            this.bitField0_ &= -5;
            this.event_ = null;
            C17934C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c17934c0 = this.eventBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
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

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRSendCommandResultMessageProtobuf.f49653x32bb950c;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
        public SendCommandMessageProtobuf getEvent() {
            C17934C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c17934c0 = this.eventBuilder_;
            if (c17934c0 != null) {
                return (SendCommandMessageProtobuf) c17934c0.m23149e();
            }
            SendCommandMessageProtobuf sendCommandMessageProtobuf = this.event_;
            return sendCommandMessageProtobuf == null ? SendCommandMessageProtobuf.getDefaultInstance() : sendCommandMessageProtobuf;
        }

        public SendCommandMessageProtobuf.Builder getEventBuilder() {
            this.bitField0_ |= 4;
            onChanged();
            return (SendCommandMessageProtobuf.Builder) getEventFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
        public SendCommandMessageProtobufOrBuilder getEventOrBuilder() {
            C17934C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c17934c0 = this.eventBuilder_;
            if (c17934c0 != null) {
                return (SendCommandMessageProtobufOrBuilder) c17934c0.m23150f();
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
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.title_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
        public AbstractC17989h getTitleBytes() {
            Object obj = this.title_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.title_ = hVarM23436g;
            return hVarM23436g;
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

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRSendCommandResultMessageProtobuf.f49654x32faef8a;
            fVar.m23256c(SendCommandResultHandlerDialogActionProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            if (hasType() && hasTitle()) {
                return !hasEvent() || getEvent().isInitialized();
            }
            return false;
        }

        public Builder mergeEvent(SendCommandMessageProtobuf sendCommandMessageProtobuf) {
            SendCommandMessageProtobuf sendCommandMessageProtobuf2;
            C17934C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c17934c0 = this.eventBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(sendCommandMessageProtobuf);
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
            C17934C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c17934c0 = this.eventBuilder_;
            if (c17934c0 == null) {
                sendCommandMessageProtobuf.getClass();
                this.event_ = sendCommandMessageProtobuf;
            } else {
                c17934c0.m23153i(sendCommandMessageProtobuf);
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

        public Builder setTitleBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.title_ = abstractC17989h;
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

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.type_ = 0;
            this.title_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public SendCommandResultHandlerDialogActionProtobuf build() {
            SendCommandResultHandlerDialogActionProtobuf sendCommandResultHandlerDialogActionProtobufBuildPartial = buildPartial();
            if (sendCommandResultHandlerDialogActionProtobufBuildPartial.isInitialized()) {
                return sendCommandResultHandlerDialogActionProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) sendCommandResultHandlerDialogActionProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public SendCommandResultHandlerDialogActionProtobuf buildPartial() {
            SendCommandResultHandlerDialogActionProtobuf sendCommandResultHandlerDialogActionProtobuf = new SendCommandResultHandlerDialogActionProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(sendCommandResultHandlerDialogActionProtobuf);
            }
            onBuilt();
            return sendCommandResultHandlerDialogActionProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public SendCommandResultHandlerDialogActionProtobuf getDefaultInstanceForType() {
            return SendCommandResultHandlerDialogActionProtobuf.getDefaultInstance();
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
            this.type_ = 0;
            this.title_ = "";
            this.event_ = null;
            C17934C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c17934c0 = this.eventBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.eventBuilder_ = null;
            }
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.type_ = 0;
            this.title_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof SendCommandResultHandlerDialogActionProtobuf) {
                return mergeFrom((SendCommandResultHandlerDialogActionProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setEvent(SendCommandMessageProtobuf.Builder builder) {
            C17934C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c17934c0 = this.eventBuilder_;
            if (c17934c0 == null) {
                this.event_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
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
            mo32335mergeUnknownFields(sendCommandResultHandlerDialogActionProtobuf.getUnknownFields());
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
                                int iMo23475o = abstractC17991i.mo23475o();
                                if (SendCommandResultHandlerDialogActionType.forNumber(iMo23475o) == null) {
                                    mergeUnknownVarintField(1, iMo23475o);
                                } else {
                                    this.type_ = iMo23475o;
                                    this.bitField0_ |= 1;
                                }
                            } else if (iMo23461F == 18) {
                                this.title_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 2;
                            } else if (iMo23461F != 26) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                abstractC17991i.mo23483w(getEventFieldBuilder().m23148d(), c18021x);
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

    /* JADX INFO: compiled from: MusicApp */
    public enum SendCommandResultHandlerDialogActionType implements C17949K.c {
        SendCommandResultHandlerDialogActionType_Default(0),
        SendCommandResultHandlerDialogActionType_Cancel(1),
        SendCommandResultHandlerDialogActionType_Destructive(2);

        public static final int SendCommandResultHandlerDialogActionType_Cancel_VALUE = 1;
        public static final int SendCommandResultHandlerDialogActionType_Default_VALUE = 0;
        public static final int SendCommandResultHandlerDialogActionType_Destructive_VALUE = 2;
        private final int value;
        private static final C17949K.d<SendCommandResultHandlerDialogActionType> internalValueMap = new C17949K.d<SendCommandResultHandlerDialogActionType>() { // from class: com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public SendCommandResultHandlerDialogActionType m32426findValueByNumber(int i10) {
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

        public static final C18007q.e getDescriptor() {
            return SendCommandResultHandlerDialogActionProtobuf.getDescriptor().m23947r().get(0);
        }

        public static C17949K.d<SendCommandResultHandlerDialogActionType> internalGetValueMap() {
            return internalValueMap;
        }

        public final C18007q.e getDescriptorForType() {
            return getDescriptor();
        }

        @Override // com.google.protobuf.C17949K.c
        public final int getNumber() {
            return this.value;
        }

        public final C18007q.f getValueDescriptor() {
            return getDescriptor().m23958q().get(ordinal());
        }

        @Deprecated
        public static SendCommandResultHandlerDialogActionType valueOf(int i10) {
            return forNumber(i10);
        }

        public static SendCommandResultHandlerDialogActionType valueOf(C18007q.f fVar) {
            if (fVar.f57912d == getDescriptor()) {
                return VALUES[fVar.f57909a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public /* synthetic */ SendCommandResultHandlerDialogActionProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static SendCommandResultHandlerDialogActionProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRSendCommandResultMessageProtobuf.f49653x32bb950c;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static SendCommandResultHandlerDialogActionProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SendCommandResultHandlerDialogActionProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SendCommandResultHandlerDialogActionProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<SendCommandResultHandlerDialogActionProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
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

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<SendCommandResultHandlerDialogActionProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23563f = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23563f(1, this.type_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM23563f += AbstractC17945I.computeStringSize(2, this.title_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iM23563f += AbstractC17995k.m23572o(3, getEvent());
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iM23563f;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
    public String getTitle() {
        Object obj = this.title_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.title_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
    public AbstractC17989h getTitleBytes() {
        Object obj = this.title_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.title_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
    public SendCommandResultHandlerDialogActionType getType() {
        SendCommandResultHandlerDialogActionType sendCommandResultHandlerDialogActionTypeForNumber = SendCommandResultHandlerDialogActionType.forNumber(this.type_);
        return sendCommandResultHandlerDialogActionTypeForNumber == null ? SendCommandResultHandlerDialogActionType.SendCommandResultHandlerDialogActionType_Default : sendCommandResultHandlerDialogActionTypeForNumber;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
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

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasType()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + this.type_;
        }
        if (hasTitle()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getTitle().hashCode();
        }
        if (hasEvent()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getEvent().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRSendCommandResultMessageProtobuf.f49654x32faef8a;
        fVar.m23256c(SendCommandResultHandlerDialogActionProtobuf.class, Builder.class);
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

    @Override // com.google.protobuf.AbstractC17945I
    public Object newInstance(AbstractC17945I.g gVar) {
        return new SendCommandResultHandlerDialogActionProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23586H(1, this.type_);
        }
        if ((this.bitField0_ & 2) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 2, this.title_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC17995k.mo23588J(3, getEvent());
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private SendCommandResultHandlerDialogActionProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.type_ = 0;
        this.title_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(SendCommandResultHandlerDialogActionProtobuf sendCommandResultHandlerDialogActionProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(sendCommandResultHandlerDialogActionProtobuf);
    }

    public static SendCommandResultHandlerDialogActionProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static SendCommandResultHandlerDialogActionProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (SendCommandResultHandlerDialogActionProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static SendCommandResultHandlerDialogActionProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public SendCommandResultHandlerDialogActionProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static SendCommandResultHandlerDialogActionProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static SendCommandResultHandlerDialogActionProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    private SendCommandResultHandlerDialogActionProtobuf() {
        this.type_ = 0;
        this.title_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.type_ = 0;
        this.title_ = "";
    }

    public static SendCommandResultHandlerDialogActionProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static SendCommandResultHandlerDialogActionProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (SendCommandResultHandlerDialogActionProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static SendCommandResultHandlerDialogActionProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (SendCommandResultHandlerDialogActionProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static SendCommandResultHandlerDialogActionProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (SendCommandResultHandlerDialogActionProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static SendCommandResultHandlerDialogActionProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (SendCommandResultHandlerDialogActionProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
