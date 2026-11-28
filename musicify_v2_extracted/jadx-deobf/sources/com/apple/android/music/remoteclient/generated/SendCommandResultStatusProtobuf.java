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
public final class SendCommandResultStatusProtobuf extends AbstractC17945I implements SendCommandResultStatusProtobufOrBuilder {
    public static final int CUSTOMDATATYPE_FIELD_NUMBER = 6;
    public static final int CUSTOMDATA_FIELD_NUMBER = 5;
    public static final int DIALOG_FIELD_NUMBER = 3;
    public static final int ERROR_FIELD_NUMBER = 4;
    public static final int STATUSCODE_FIELD_NUMBER = 1;
    public static final int TYPE_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private volatile Object customDataType_;
    private AbstractC17989h customData_;
    private SendCommandResultHandlerDialogProtobuf dialog_;
    private ErrorProtobuf error_;
    private byte memoizedIsInitialized;
    private int statusCode_;
    private int type_;
    private static final SendCommandResultStatusProtobuf DEFAULT_INSTANCE = new SendCommandResultStatusProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<SendCommandResultStatusProtobuf> PARSER = new AbstractC17979c<SendCommandResultStatusProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public SendCommandResultStatusProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = SendCommandResultStatusProtobuf.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements SendCommandResultStatusProtobufOrBuilder {
        private int bitField0_;
        private Object customDataType_;
        private AbstractC17989h customData_;
        private C17934C0<SendCommandResultHandlerDialogProtobuf, SendCommandResultHandlerDialogProtobuf.Builder, SendCommandResultHandlerDialogProtobufOrBuilder> dialogBuilder_;
        private SendCommandResultHandlerDialogProtobuf dialog_;
        private C17934C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> errorBuilder_;
        private ErrorProtobuf error_;
        private int statusCode_;
        private int type_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(SendCommandResultStatusProtobuf sendCommandResultStatusProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                sendCommandResultStatusProtobuf.statusCode_ = this.statusCode_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                sendCommandResultStatusProtobuf.type_ = this.type_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                C17934C0<SendCommandResultHandlerDialogProtobuf, SendCommandResultHandlerDialogProtobuf.Builder, SendCommandResultHandlerDialogProtobufOrBuilder> c17934c0 = this.dialogBuilder_;
                sendCommandResultStatusProtobuf.dialog_ = c17934c0 == null ? this.dialog_ : (SendCommandResultHandlerDialogProtobuf) c17934c0.m23146b();
                i10 |= 4;
            }
            if ((i11 & 8) != 0) {
                C17934C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c17934c1 = this.errorBuilder_;
                sendCommandResultStatusProtobuf.error_ = c17934c1 == null ? this.error_ : (ErrorProtobuf) c17934c1.m23146b();
                i10 |= 8;
            }
            if ((i11 & 16) != 0) {
                sendCommandResultStatusProtobuf.customData_ = this.customData_;
                i10 |= 16;
            }
            if ((i11 & 32) != 0) {
                sendCommandResultStatusProtobuf.customDataType_ = this.customDataType_;
                i10 |= 32;
            }
            sendCommandResultStatusProtobuf.bitField0_ |= i10;
        }

        public static final C18007q.b getDescriptor() {
            return MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultStatusProtobuf_descriptor;
        }

        private C17934C0<SendCommandResultHandlerDialogProtobuf, SendCommandResultHandlerDialogProtobuf.Builder, SendCommandResultHandlerDialogProtobufOrBuilder> getDialogFieldBuilder() {
            if (this.dialogBuilder_ == null) {
                this.dialogBuilder_ = new C17934C0<>(getDialog(), getParentForChildren(), isClean());
                this.dialog_ = null;
            }
            return this.dialogBuilder_;
        }

        private C17934C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> getErrorFieldBuilder() {
            if (this.errorBuilder_ == null) {
                this.errorBuilder_ = new C17934C0<>(getError(), getParentForChildren(), isClean());
                this.error_ = null;
            }
            return this.errorBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (AbstractC17945I.alwaysUseFieldBuilders) {
                getDialogFieldBuilder();
                getErrorFieldBuilder();
            }
        }

        public Builder clearCustomData() {
            this.bitField0_ &= -17;
            this.customData_ = SendCommandResultStatusProtobuf.getDefaultInstance().getCustomData();
            onChanged();
            return this;
        }

        public Builder clearCustomDataType() {
            this.customDataType_ = SendCommandResultStatusProtobuf.getDefaultInstance().getCustomDataType();
            this.bitField0_ &= -33;
            onChanged();
            return this;
        }

        public Builder clearDialog() {
            this.bitField0_ &= -5;
            this.dialog_ = null;
            C17934C0<SendCommandResultHandlerDialogProtobuf, SendCommandResultHandlerDialogProtobuf.Builder, SendCommandResultHandlerDialogProtobufOrBuilder> c17934c0 = this.dialogBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.dialogBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearError() {
            this.bitField0_ &= -9;
            this.error_ = null;
            C17934C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c17934c0 = this.errorBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.errorBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearStatusCode() {
            this.bitField0_ &= -2;
            this.statusCode_ = 0;
            onChanged();
            return this;
        }

        public Builder clearType() {
            this.bitField0_ &= -3;
            this.type_ = 0;
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public AbstractC17989h getCustomData() {
            return this.customData_;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public String getCustomDataType() {
            Object obj = this.customDataType_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.customDataType_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public AbstractC17989h getCustomDataTypeBytes() {
            Object obj = this.customDataType_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.customDataType_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultStatusProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public SendCommandResultHandlerDialogProtobuf getDialog() {
            C17934C0<SendCommandResultHandlerDialogProtobuf, SendCommandResultHandlerDialogProtobuf.Builder, SendCommandResultHandlerDialogProtobufOrBuilder> c17934c0 = this.dialogBuilder_;
            if (c17934c0 != null) {
                return (SendCommandResultHandlerDialogProtobuf) c17934c0.m23149e();
            }
            SendCommandResultHandlerDialogProtobuf sendCommandResultHandlerDialogProtobuf = this.dialog_;
            return sendCommandResultHandlerDialogProtobuf == null ? SendCommandResultHandlerDialogProtobuf.getDefaultInstance() : sendCommandResultHandlerDialogProtobuf;
        }

        public SendCommandResultHandlerDialogProtobuf.Builder getDialogBuilder() {
            this.bitField0_ |= 4;
            onChanged();
            return (SendCommandResultHandlerDialogProtobuf.Builder) getDialogFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public SendCommandResultHandlerDialogProtobufOrBuilder getDialogOrBuilder() {
            C17934C0<SendCommandResultHandlerDialogProtobuf, SendCommandResultHandlerDialogProtobuf.Builder, SendCommandResultHandlerDialogProtobufOrBuilder> c17934c0 = this.dialogBuilder_;
            if (c17934c0 != null) {
                return (SendCommandResultHandlerDialogProtobufOrBuilder) c17934c0.m23150f();
            }
            SendCommandResultHandlerDialogProtobuf sendCommandResultHandlerDialogProtobuf = this.dialog_;
            return sendCommandResultHandlerDialogProtobuf == null ? SendCommandResultHandlerDialogProtobuf.getDefaultInstance() : sendCommandResultHandlerDialogProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public ErrorProtobuf getError() {
            C17934C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c17934c0 = this.errorBuilder_;
            if (c17934c0 != null) {
                return (ErrorProtobuf) c17934c0.m23149e();
            }
            ErrorProtobuf errorProtobuf = this.error_;
            return errorProtobuf == null ? ErrorProtobuf.getDefaultInstance() : errorProtobuf;
        }

        public ErrorProtobuf.Builder getErrorBuilder() {
            this.bitField0_ |= 8;
            onChanged();
            return (ErrorProtobuf.Builder) getErrorFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public ErrorProtobufOrBuilder getErrorOrBuilder() {
            C17934C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c17934c0 = this.errorBuilder_;
            if (c17934c0 != null) {
                return (ErrorProtobufOrBuilder) c17934c0.m23150f();
            }
            ErrorProtobuf errorProtobuf = this.error_;
            return errorProtobuf == null ? ErrorProtobuf.getDefaultInstance() : errorProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public SendCommandResultMessageProtobuf.CommandHandlerStatus getStatusCode() {
            SendCommandResultMessageProtobuf.CommandHandlerStatus commandHandlerStatusForNumber = SendCommandResultMessageProtobuf.CommandHandlerStatus.forNumber(this.statusCode_);
            return commandHandlerStatusForNumber == null ? SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_Success : commandHandlerStatusForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public SendCommandResultType getType() {
            SendCommandResultType sendCommandResultTypeForNumber = SendCommandResultType.forNumber(this.type_);
            return sendCommandResultTypeForNumber == null ? SendCommandResultType.SendCommandResultType_Unknown : sendCommandResultTypeForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public boolean hasCustomData() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public boolean hasCustomDataType() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public boolean hasDialog() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public boolean hasError() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public boolean hasStatusCode() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public boolean hasType() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRSendCommandResultMessageProtobuf.f49658xfa02269e;
            fVar.m23256c(SendCommandResultStatusProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return !hasDialog() || getDialog().isInitialized();
        }

        public Builder mergeDialog(SendCommandResultHandlerDialogProtobuf sendCommandResultHandlerDialogProtobuf) {
            SendCommandResultHandlerDialogProtobuf sendCommandResultHandlerDialogProtobuf2;
            C17934C0<SendCommandResultHandlerDialogProtobuf, SendCommandResultHandlerDialogProtobuf.Builder, SendCommandResultHandlerDialogProtobufOrBuilder> c17934c0 = this.dialogBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(sendCommandResultHandlerDialogProtobuf);
            } else if ((this.bitField0_ & 4) == 0 || (sendCommandResultHandlerDialogProtobuf2 = this.dialog_) == null || sendCommandResultHandlerDialogProtobuf2 == SendCommandResultHandlerDialogProtobuf.getDefaultInstance()) {
                this.dialog_ = sendCommandResultHandlerDialogProtobuf;
            } else {
                getDialogBuilder().mergeFrom(sendCommandResultHandlerDialogProtobuf);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder mergeError(ErrorProtobuf errorProtobuf) {
            ErrorProtobuf errorProtobuf2;
            C17934C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c17934c0 = this.errorBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(errorProtobuf);
            } else if ((this.bitField0_ & 8) == 0 || (errorProtobuf2 = this.error_) == null || errorProtobuf2 == ErrorProtobuf.getDefaultInstance()) {
                this.error_ = errorProtobuf;
            } else {
                getErrorBuilder().mergeFrom(errorProtobuf);
            }
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setCustomData(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.customData_ = abstractC17989h;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setCustomDataType(String str) {
            str.getClass();
            this.customDataType_ = str;
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setCustomDataTypeBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.customDataType_ = abstractC17989h;
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setDialog(SendCommandResultHandlerDialogProtobuf sendCommandResultHandlerDialogProtobuf) {
            C17934C0<SendCommandResultHandlerDialogProtobuf, SendCommandResultHandlerDialogProtobuf.Builder, SendCommandResultHandlerDialogProtobufOrBuilder> c17934c0 = this.dialogBuilder_;
            if (c17934c0 == null) {
                sendCommandResultHandlerDialogProtobuf.getClass();
                this.dialog_ = sendCommandResultHandlerDialogProtobuf;
            } else {
                c17934c0.m23153i(sendCommandResultHandlerDialogProtobuf);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setError(ErrorProtobuf errorProtobuf) {
            C17934C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c17934c0 = this.errorBuilder_;
            if (c17934c0 == null) {
                errorProtobuf.getClass();
                this.error_ = errorProtobuf;
            } else {
                c17934c0.m23153i(errorProtobuf);
            }
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setStatusCode(SendCommandResultMessageProtobuf.CommandHandlerStatus commandHandlerStatus) {
            commandHandlerStatus.getClass();
            this.bitField0_ |= 1;
            this.statusCode_ = commandHandlerStatus.getNumber();
            onChanged();
            return this;
        }

        public Builder setType(SendCommandResultType sendCommandResultType) {
            sendCommandResultType.getClass();
            this.bitField0_ |= 2;
            this.type_ = sendCommandResultType.getNumber();
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.statusCode_ = 0;
            this.type_ = 0;
            this.customData_ = AbstractC17989h.f57332b;
            this.customDataType_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public SendCommandResultStatusProtobuf build() {
            SendCommandResultStatusProtobuf sendCommandResultStatusProtobufBuildPartial = buildPartial();
            if (sendCommandResultStatusProtobufBuildPartial.isInitialized()) {
                return sendCommandResultStatusProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) sendCommandResultStatusProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public SendCommandResultStatusProtobuf buildPartial() {
            SendCommandResultStatusProtobuf sendCommandResultStatusProtobuf = new SendCommandResultStatusProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(sendCommandResultStatusProtobuf);
            }
            onBuilt();
            return sendCommandResultStatusProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public SendCommandResultStatusProtobuf getDefaultInstanceForType() {
            return SendCommandResultStatusProtobuf.getDefaultInstance();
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
            this.statusCode_ = 0;
            this.type_ = 0;
            this.dialog_ = null;
            C17934C0<SendCommandResultHandlerDialogProtobuf, SendCommandResultHandlerDialogProtobuf.Builder, SendCommandResultHandlerDialogProtobufOrBuilder> c17934c0 = this.dialogBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.dialogBuilder_ = null;
            }
            this.error_ = null;
            C17934C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c17934c1 = this.errorBuilder_;
            if (c17934c1 != null) {
                c17934c1.f57109a = null;
                this.errorBuilder_ = null;
            }
            this.customData_ = AbstractC17989h.f57332b;
            this.customDataType_ = "";
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof SendCommandResultStatusProtobuf) {
                return mergeFrom((SendCommandResultStatusProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setDialog(SendCommandResultHandlerDialogProtobuf.Builder builder) {
            C17934C0<SendCommandResultHandlerDialogProtobuf, SendCommandResultHandlerDialogProtobuf.Builder, SendCommandResultHandlerDialogProtobufOrBuilder> c17934c0 = this.dialogBuilder_;
            if (c17934c0 == null) {
                this.dialog_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setError(ErrorProtobuf.Builder builder) {
            C17934C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c17934c0 = this.errorBuilder_;
            if (c17934c0 == null) {
                this.error_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.statusCode_ = 0;
            this.type_ = 0;
            this.customData_ = AbstractC17989h.f57332b;
            this.customDataType_ = "";
            maybeForceBuilderInitialization();
        }

        public Builder mergeFrom(SendCommandResultStatusProtobuf sendCommandResultStatusProtobuf) {
            if (sendCommandResultStatusProtobuf == SendCommandResultStatusProtobuf.getDefaultInstance()) {
                return this;
            }
            if (sendCommandResultStatusProtobuf.hasStatusCode()) {
                setStatusCode(sendCommandResultStatusProtobuf.getStatusCode());
            }
            if (sendCommandResultStatusProtobuf.hasType()) {
                setType(sendCommandResultStatusProtobuf.getType());
            }
            if (sendCommandResultStatusProtobuf.hasDialog()) {
                mergeDialog(sendCommandResultStatusProtobuf.getDialog());
            }
            if (sendCommandResultStatusProtobuf.hasError()) {
                mergeError(sendCommandResultStatusProtobuf.getError());
            }
            if (sendCommandResultStatusProtobuf.hasCustomData()) {
                setCustomData(sendCommandResultStatusProtobuf.getCustomData());
            }
            if (sendCommandResultStatusProtobuf.hasCustomDataType()) {
                this.customDataType_ = sendCommandResultStatusProtobuf.customDataType_;
                this.bitField0_ |= 32;
                onChanged();
            }
            mo32335mergeUnknownFields(sendCommandResultStatusProtobuf.getUnknownFields());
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
                                if (SendCommandResultMessageProtobuf.CommandHandlerStatus.forNumber(iMo23475o) == null) {
                                    mergeUnknownVarintField(1, iMo23475o);
                                } else {
                                    this.statusCode_ = iMo23475o;
                                    this.bitField0_ |= 1;
                                }
                            } else if (iMo23461F == 16) {
                                int iMo23475o2 = abstractC17991i.mo23475o();
                                if (SendCommandResultType.forNumber(iMo23475o2) == null) {
                                    mergeUnknownVarintField(2, iMo23475o2);
                                } else {
                                    this.type_ = iMo23475o2;
                                    this.bitField0_ |= 2;
                                }
                            } else if (iMo23461F == 26) {
                                abstractC17991i.mo23483w(getDialogFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 4;
                            } else if (iMo23461F == 34) {
                                abstractC17991i.mo23483w(getErrorFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 8;
                            } else if (iMo23461F == 42) {
                                this.customData_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 16;
                            } else if (iMo23461F != 50) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                this.customDataType_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 32;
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
    public enum SendCommandResultType implements C17949K.c {
        SendCommandResultType_Unknown(0),
        SendCommandResultType_Dialog(1),
        SendCommandResultType_Error(2),
        SendCommandResultType_Custom(999);

        public static final int SendCommandResultType_Custom_VALUE = 999;
        public static final int SendCommandResultType_Dialog_VALUE = 1;
        public static final int SendCommandResultType_Error_VALUE = 2;
        public static final int SendCommandResultType_Unknown_VALUE = 0;
        private final int value;
        private static final C17949K.d<SendCommandResultType> internalValueMap = new C17949K.d<SendCommandResultType>() { // from class: com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public SendCommandResultType m32433findValueByNumber(int i10) {
                return SendCommandResultType.forNumber(i10);
            }
        };
        private static final SendCommandResultType[] VALUES = values();

        SendCommandResultType(int i10) {
            this.value = i10;
        }

        public static SendCommandResultType forNumber(int i10) {
            if (i10 == 0) {
                return SendCommandResultType_Unknown;
            }
            if (i10 == 1) {
                return SendCommandResultType_Dialog;
            }
            if (i10 == 2) {
                return SendCommandResultType_Error;
            }
            if (i10 != 999) {
                return null;
            }
            return SendCommandResultType_Custom;
        }

        public static final C18007q.e getDescriptor() {
            return SendCommandResultStatusProtobuf.getDescriptor().m23947r().get(0);
        }

        public static C17949K.d<SendCommandResultType> internalGetValueMap() {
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
        public static SendCommandResultType valueOf(int i10) {
            return forNumber(i10);
        }

        public static SendCommandResultType valueOf(C18007q.f fVar) {
            if (fVar.f57912d == getDescriptor()) {
                return VALUES[fVar.f57909a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public /* synthetic */ SendCommandResultStatusProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static SendCommandResultStatusProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultStatusProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static SendCommandResultStatusProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SendCommandResultStatusProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SendCommandResultStatusProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<SendCommandResultStatusProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SendCommandResultStatusProtobuf)) {
            return super.equals(obj);
        }
        SendCommandResultStatusProtobuf sendCommandResultStatusProtobuf = (SendCommandResultStatusProtobuf) obj;
        if (hasStatusCode() != sendCommandResultStatusProtobuf.hasStatusCode()) {
            return false;
        }
        if ((hasStatusCode() && this.statusCode_ != sendCommandResultStatusProtobuf.statusCode_) || hasType() != sendCommandResultStatusProtobuf.hasType()) {
            return false;
        }
        if ((hasType() && this.type_ != sendCommandResultStatusProtobuf.type_) || hasDialog() != sendCommandResultStatusProtobuf.hasDialog()) {
            return false;
        }
        if ((hasDialog() && !getDialog().equals(sendCommandResultStatusProtobuf.getDialog())) || hasError() != sendCommandResultStatusProtobuf.hasError()) {
            return false;
        }
        if ((hasError() && !getError().equals(sendCommandResultStatusProtobuf.getError())) || hasCustomData() != sendCommandResultStatusProtobuf.hasCustomData()) {
            return false;
        }
        if ((!hasCustomData() || getCustomData().equals(sendCommandResultStatusProtobuf.getCustomData())) && hasCustomDataType() == sendCommandResultStatusProtobuf.hasCustomDataType()) {
            return (!hasCustomDataType() || getCustomDataType().equals(sendCommandResultStatusProtobuf.getCustomDataType())) && getUnknownFields().equals(sendCommandResultStatusProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public AbstractC17989h getCustomData() {
        return this.customData_;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public String getCustomDataType() {
        Object obj = this.customDataType_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.customDataType_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public AbstractC17989h getCustomDataTypeBytes() {
        Object obj = this.customDataType_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.customDataType_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public SendCommandResultHandlerDialogProtobuf getDialog() {
        SendCommandResultHandlerDialogProtobuf sendCommandResultHandlerDialogProtobuf = this.dialog_;
        return sendCommandResultHandlerDialogProtobuf == null ? SendCommandResultHandlerDialogProtobuf.getDefaultInstance() : sendCommandResultHandlerDialogProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public SendCommandResultHandlerDialogProtobufOrBuilder getDialogOrBuilder() {
        SendCommandResultHandlerDialogProtobuf sendCommandResultHandlerDialogProtobuf = this.dialog_;
        return sendCommandResultHandlerDialogProtobuf == null ? SendCommandResultHandlerDialogProtobuf.getDefaultInstance() : sendCommandResultHandlerDialogProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public ErrorProtobuf getError() {
        ErrorProtobuf errorProtobuf = this.error_;
        return errorProtobuf == null ? ErrorProtobuf.getDefaultInstance() : errorProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public ErrorProtobufOrBuilder getErrorOrBuilder() {
        ErrorProtobuf errorProtobuf = this.error_;
        return errorProtobuf == null ? ErrorProtobuf.getDefaultInstance() : errorProtobuf;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<SendCommandResultStatusProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23563f = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23563f(1, this.statusCode_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM23563f += AbstractC17995k.m23563f(2, this.type_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iM23563f += AbstractC17995k.m23572o(3, getDialog());
        }
        if ((this.bitField0_ & 8) != 0) {
            iM23563f += AbstractC17995k.m23572o(4, getError());
        }
        if ((this.bitField0_ & 16) != 0) {
            iM23563f += AbstractC17995k.m23560c(5, this.customData_);
        }
        if ((this.bitField0_ & 32) != 0) {
            iM23563f += AbstractC17945I.computeStringSize(6, this.customDataType_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iM23563f;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public SendCommandResultMessageProtobuf.CommandHandlerStatus getStatusCode() {
        SendCommandResultMessageProtobuf.CommandHandlerStatus commandHandlerStatusForNumber = SendCommandResultMessageProtobuf.CommandHandlerStatus.forNumber(this.statusCode_);
        return commandHandlerStatusForNumber == null ? SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_Success : commandHandlerStatusForNumber;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public SendCommandResultType getType() {
        SendCommandResultType sendCommandResultTypeForNumber = SendCommandResultType.forNumber(this.type_);
        return sendCommandResultTypeForNumber == null ? SendCommandResultType.SendCommandResultType_Unknown : sendCommandResultTypeForNumber;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public boolean hasCustomData() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public boolean hasCustomDataType() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public boolean hasDialog() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public boolean hasError() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public boolean hasStatusCode() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public boolean hasType() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasStatusCode()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + this.statusCode_;
        }
        if (hasType()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + this.type_;
        }
        if (hasDialog()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getDialog().hashCode();
        }
        if (hasError()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + getError().hashCode();
        }
        if (hasCustomData()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 5, 53) + getCustomData().hashCode();
        }
        if (hasCustomDataType()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 6, 53) + getCustomDataType().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRSendCommandResultMessageProtobuf.f49658xfa02269e;
        fVar.m23256c(SendCommandResultStatusProtobuf.class, Builder.class);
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
        if (!hasDialog() || getDialog().isInitialized()) {
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }
        this.memoizedIsInitialized = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Object newInstance(AbstractC17945I.g gVar) {
        return new SendCommandResultStatusProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23586H(1, this.statusCode_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC17995k.mo23586H(2, this.type_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC17995k.mo23588J(3, getDialog());
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC17995k.mo23588J(4, getError());
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC17995k.mo23604z(5, this.customData_);
        }
        if ((this.bitField0_ & 32) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 6, this.customDataType_);
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private SendCommandResultStatusProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.statusCode_ = 0;
        this.type_ = 0;
        this.customData_ = AbstractC17989h.f57332b;
        this.customDataType_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(SendCommandResultStatusProtobuf sendCommandResultStatusProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(sendCommandResultStatusProtobuf);
    }

    public static SendCommandResultStatusProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static SendCommandResultStatusProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (SendCommandResultStatusProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static SendCommandResultStatusProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public SendCommandResultStatusProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static SendCommandResultStatusProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static SendCommandResultStatusProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static SendCommandResultStatusProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static SendCommandResultStatusProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (SendCommandResultStatusProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    private SendCommandResultStatusProtobuf() {
        this.statusCode_ = 0;
        this.type_ = 0;
        AbstractC17989h.h hVar = AbstractC17989h.f57332b;
        this.customData_ = hVar;
        this.customDataType_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.statusCode_ = 0;
        this.type_ = 0;
        this.customData_ = hVar;
        this.customDataType_ = "";
    }

    public static SendCommandResultStatusProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (SendCommandResultStatusProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static SendCommandResultStatusProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (SendCommandResultStatusProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static SendCommandResultStatusProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (SendCommandResultStatusProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
