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
public final class SendCommandResultStatusProtobuf extends I implements SendCommandResultStatusProtobufOrBuilder {
    public static final int CUSTOMDATATYPE_FIELD_NUMBER = 6;
    public static final int CUSTOMDATA_FIELD_NUMBER = 5;
    public static final int DIALOG_FIELD_NUMBER = 3;
    public static final int ERROR_FIELD_NUMBER = 4;
    public static final int STATUSCODE_FIELD_NUMBER = 1;
    public static final int TYPE_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private volatile Object customDataType_;
    private AbstractC4890h customData_;
    private SendCommandResultHandlerDialogProtobuf dialog_;
    private ErrorProtobuf error_;
    private byte memoizedIsInitialized;
    private int statusCode_;
    private int type_;
    private static final SendCommandResultStatusProtobuf DEFAULT_INSTANCE = new SendCommandResultStatusProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<SendCommandResultStatusProtobuf> PARSER = new AbstractC4880c<SendCommandResultStatusProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public SendCommandResultStatusProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = SendCommandResultStatusProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements SendCommandResultStatusProtobufOrBuilder {
        private int bitField0_;
        private Object customDataType_;
        private AbstractC4890h customData_;
        private C0<SendCommandResultHandlerDialogProtobuf, SendCommandResultHandlerDialogProtobuf.Builder, SendCommandResultHandlerDialogProtobufOrBuilder> dialogBuilder_;
        private SendCommandResultHandlerDialogProtobuf dialog_;
        private C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> errorBuilder_;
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
                C0<SendCommandResultHandlerDialogProtobuf, SendCommandResultHandlerDialogProtobuf.Builder, SendCommandResultHandlerDialogProtobufOrBuilder> c10 = this.dialogBuilder_;
                sendCommandResultStatusProtobuf.dialog_ = c10 == null ? this.dialog_ : (SendCommandResultHandlerDialogProtobuf) c10.b();
                i10 |= 4;
            }
            if ((i11 & 8) != 0) {
                C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c11 = this.errorBuilder_;
                sendCommandResultStatusProtobuf.error_ = c11 == null ? this.error_ : (ErrorProtobuf) c11.b();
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

        public static final C4908q.b getDescriptor() {
            return MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultStatusProtobuf_descriptor;
        }

        private C0<SendCommandResultHandlerDialogProtobuf, SendCommandResultHandlerDialogProtobuf.Builder, SendCommandResultHandlerDialogProtobufOrBuilder> getDialogFieldBuilder() {
            if (this.dialogBuilder_ == null) {
                this.dialogBuilder_ = new C0<>(getDialog(), getParentForChildren(), isClean());
                this.dialog_ = null;
            }
            return this.dialogBuilder_;
        }

        private C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> getErrorFieldBuilder() {
            if (this.errorBuilder_ == null) {
                this.errorBuilder_ = new C0<>(getError(), getParentForChildren(), isClean());
                this.error_ = null;
            }
            return this.errorBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (I.alwaysUseFieldBuilders) {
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
            C0<SendCommandResultHandlerDialogProtobuf, SendCommandResultHandlerDialogProtobuf.Builder, SendCommandResultHandlerDialogProtobufOrBuilder> c10 = this.dialogBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.dialogBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearError() {
            this.bitField0_ &= -9;
            this.error_ = null;
            C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c10 = this.errorBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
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
        public AbstractC4890h getCustomData() {
            return this.customData_;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public String getCustomDataType() {
            Object obj = this.customDataType_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.customDataType_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public AbstractC4890h getCustomDataTypeBytes() {
            Object obj = this.customDataType_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.customDataType_ = c0647hG;
            return c0647hG;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultStatusProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public SendCommandResultHandlerDialogProtobuf getDialog() {
            C0<SendCommandResultHandlerDialogProtobuf, SendCommandResultHandlerDialogProtobuf.Builder, SendCommandResultHandlerDialogProtobufOrBuilder> c10 = this.dialogBuilder_;
            if (c10 != null) {
                return (SendCommandResultHandlerDialogProtobuf) c10.e();
            }
            SendCommandResultHandlerDialogProtobuf sendCommandResultHandlerDialogProtobuf = this.dialog_;
            return sendCommandResultHandlerDialogProtobuf == null ? SendCommandResultHandlerDialogProtobuf.getDefaultInstance() : sendCommandResultHandlerDialogProtobuf;
        }

        public SendCommandResultHandlerDialogProtobuf.Builder getDialogBuilder() {
            this.bitField0_ |= 4;
            onChanged();
            return (SendCommandResultHandlerDialogProtobuf.Builder) getDialogFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public SendCommandResultHandlerDialogProtobufOrBuilder getDialogOrBuilder() {
            C0<SendCommandResultHandlerDialogProtobuf, SendCommandResultHandlerDialogProtobuf.Builder, SendCommandResultHandlerDialogProtobufOrBuilder> c10 = this.dialogBuilder_;
            if (c10 != null) {
                return (SendCommandResultHandlerDialogProtobufOrBuilder) c10.f();
            }
            SendCommandResultHandlerDialogProtobuf sendCommandResultHandlerDialogProtobuf = this.dialog_;
            return sendCommandResultHandlerDialogProtobuf == null ? SendCommandResultHandlerDialogProtobuf.getDefaultInstance() : sendCommandResultHandlerDialogProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public ErrorProtobuf getError() {
            C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c10 = this.errorBuilder_;
            if (c10 != null) {
                return (ErrorProtobuf) c10.e();
            }
            ErrorProtobuf errorProtobuf = this.error_;
            return errorProtobuf == null ? ErrorProtobuf.getDefaultInstance() : errorProtobuf;
        }

        public ErrorProtobuf.Builder getErrorBuilder() {
            this.bitField0_ |= 8;
            onChanged();
            return (ErrorProtobuf.Builder) getErrorFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public ErrorProtobufOrBuilder getErrorOrBuilder() {
            C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c10 = this.errorBuilder_;
            if (c10 != null) {
                return (ErrorProtobufOrBuilder) c10.f();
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

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultStatusProtobuf_fieldAccessorTable;
            fVar.c(SendCommandResultStatusProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return !hasDialog() || getDialog().isInitialized();
        }

        public Builder mergeDialog(SendCommandResultHandlerDialogProtobuf sendCommandResultHandlerDialogProtobuf) {
            SendCommandResultHandlerDialogProtobuf sendCommandResultHandlerDialogProtobuf2;
            C0<SendCommandResultHandlerDialogProtobuf, SendCommandResultHandlerDialogProtobuf.Builder, SendCommandResultHandlerDialogProtobufOrBuilder> c10 = this.dialogBuilder_;
            if (c10 != null) {
                c10.g(sendCommandResultHandlerDialogProtobuf);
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
            C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c10 = this.errorBuilder_;
            if (c10 != null) {
                c10.g(errorProtobuf);
            } else if ((this.bitField0_ & 8) == 0 || (errorProtobuf2 = this.error_) == null || errorProtobuf2 == ErrorProtobuf.getDefaultInstance()) {
                this.error_ = errorProtobuf;
            } else {
                getErrorBuilder().mergeFrom(errorProtobuf);
            }
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setCustomData(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.customData_ = abstractC4890h;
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

        public Builder setCustomDataTypeBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.customDataType_ = abstractC4890h;
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setDialog(SendCommandResultHandlerDialogProtobuf sendCommandResultHandlerDialogProtobuf) {
            C0<SendCommandResultHandlerDialogProtobuf, SendCommandResultHandlerDialogProtobuf.Builder, SendCommandResultHandlerDialogProtobufOrBuilder> c10 = this.dialogBuilder_;
            if (c10 == null) {
                sendCommandResultHandlerDialogProtobuf.getClass();
                this.dialog_ = sendCommandResultHandlerDialogProtobuf;
            } else {
                c10.i(sendCommandResultHandlerDialogProtobuf);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setError(ErrorProtobuf errorProtobuf) {
            C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c10 = this.errorBuilder_;
            if (c10 == null) {
                errorProtobuf.getClass();
                this.error_ = errorProtobuf;
            } else {
                c10.i(errorProtobuf);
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

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.statusCode_ = 0;
            this.type_ = 0;
            this.customData_ = AbstractC4890h.f55854b;
            this.customDataType_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public SendCommandResultStatusProtobuf build() {
            SendCommandResultStatusProtobuf sendCommandResultStatusProtobufBuildPartial = buildPartial();
            if (sendCommandResultStatusProtobufBuildPartial.isInitialized()) {
                return sendCommandResultStatusProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) sendCommandResultStatusProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public SendCommandResultStatusProtobuf buildPartial() {
            SendCommandResultStatusProtobuf sendCommandResultStatusProtobuf = new SendCommandResultStatusProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(sendCommandResultStatusProtobuf);
            }
            onBuilt();
            return sendCommandResultStatusProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public SendCommandResultStatusProtobuf getDefaultInstanceForType() {
            return SendCommandResultStatusProtobuf.getDefaultInstance();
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
            this.statusCode_ = 0;
            this.type_ = 0;
            this.dialog_ = null;
            C0<SendCommandResultHandlerDialogProtobuf, SendCommandResultHandlerDialogProtobuf.Builder, SendCommandResultHandlerDialogProtobufOrBuilder> c10 = this.dialogBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.dialogBuilder_ = null;
            }
            this.error_ = null;
            C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c11 = this.errorBuilder_;
            if (c11 != null) {
                c11.f55632a = null;
                this.errorBuilder_ = null;
            }
            this.customData_ = AbstractC4890h.f55854b;
            this.customDataType_ = "";
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof SendCommandResultStatusProtobuf) {
                return mergeFrom((SendCommandResultStatusProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setDialog(SendCommandResultHandlerDialogProtobuf.Builder builder) {
            C0<SendCommandResultHandlerDialogProtobuf, SendCommandResultHandlerDialogProtobuf.Builder, SendCommandResultHandlerDialogProtobufOrBuilder> c10 = this.dialogBuilder_;
            if (c10 == null) {
                this.dialog_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setError(ErrorProtobuf.Builder builder) {
            C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c10 = this.errorBuilder_;
            if (c10 == null) {
                this.error_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.statusCode_ = 0;
            this.type_ = 0;
            this.customData_ = AbstractC4890h.f55854b;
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
            mo30mergeUnknownFields(sendCommandResultStatusProtobuf.getUnknownFields());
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
                                if (SendCommandResultMessageProtobuf.CommandHandlerStatus.forNumber(iO) == null) {
                                    mergeUnknownVarintField(1, iO);
                                } else {
                                    this.statusCode_ = iO;
                                    this.bitField0_ |= 1;
                                }
                            } else if (iF == 16) {
                                int iO2 = abstractC4892i.o();
                                if (SendCommandResultType.forNumber(iO2) == null) {
                                    mergeUnknownVarintField(2, iO2);
                                } else {
                                    this.type_ = iO2;
                                    this.bitField0_ |= 2;
                                }
                            } else if (iF == 26) {
                                abstractC4892i.w(getDialogFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 4;
                            } else if (iF == 34) {
                                abstractC4892i.w(getErrorFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 8;
                            } else if (iF == 42) {
                                this.customData_ = abstractC4892i.m();
                                this.bitField0_ |= 16;
                            } else if (iF != 50) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                this.customDataType_ = abstractC4892i.m();
                                this.bitField0_ |= 32;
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
    public enum SendCommandResultType implements K.c {
        SendCommandResultType_Unknown(0),
        SendCommandResultType_Dialog(1),
        SendCommandResultType_Error(2),
        SendCommandResultType_Custom(999);

        public static final int SendCommandResultType_Custom_VALUE = 999;
        public static final int SendCommandResultType_Dialog_VALUE = 1;
        public static final int SendCommandResultType_Error_VALUE = 2;
        public static final int SendCommandResultType_Unknown_VALUE = 0;
        private final int value;
        private static final K.d<SendCommandResultType> internalValueMap = new K.d<SendCommandResultType>() { // from class: com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public SendCommandResultType m128findValueByNumber(int i10) {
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

        public static final C4908q.e getDescriptor() {
            return SendCommandResultStatusProtobuf.getDescriptor().r().get(0);
        }

        public static K.d<SendCommandResultType> internalGetValueMap() {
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
        public static SendCommandResultType valueOf(int i10) {
            return forNumber(i10);
        }

        public static SendCommandResultType valueOf(C4908q.f fVar) {
            if (fVar.f56416d == getDescriptor()) {
                return VALUES[fVar.f56413a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public /* synthetic */ SendCommandResultStatusProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static SendCommandResultStatusProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultStatusProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static SendCommandResultStatusProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SendCommandResultStatusProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SendCommandResultStatusProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<SendCommandResultStatusProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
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
    public AbstractC4890h getCustomData() {
        return this.customData_;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public String getCustomDataType() {
        Object obj = this.customDataType_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.customDataType_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public AbstractC4890h getCustomDataTypeBytes() {
        Object obj = this.customDataType_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.customDataType_ = c0647hG;
        return c0647hG;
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

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<SendCommandResultStatusProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iF = (this.bitField0_ & 1) != 0 ? AbstractC4896k.f(1, this.statusCode_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iF += AbstractC4896k.f(2, this.type_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iF += AbstractC4896k.o(3, getDialog());
        }
        if ((this.bitField0_ & 8) != 0) {
            iF += AbstractC4896k.o(4, getError());
        }
        if ((this.bitField0_ & 16) != 0) {
            iF += AbstractC4896k.c(5, this.customData_);
        }
        if ((this.bitField0_ & 32) != 0) {
            iF += I.computeStringSize(6, this.customDataType_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iF;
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

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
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

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasStatusCode()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + this.statusCode_;
        }
        if (hasType()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + this.type_;
        }
        if (hasDialog()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getDialog().hashCode();
        }
        if (hasError()) {
            iHashCode = b.a(iHashCode, 37, 4, 53) + getError().hashCode();
        }
        if (hasCustomData()) {
            iHashCode = b.a(iHashCode, 37, 5, 53) + getCustomData().hashCode();
        }
        if (hasCustomDataType()) {
            iHashCode = b.a(iHashCode, 37, 6, 53) + getCustomDataType().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultStatusProtobuf_fieldAccessorTable;
        fVar.c(SendCommandResultStatusProtobuf.class, Builder.class);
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
        if (!hasDialog() || getDialog().isInitialized()) {
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }
        this.memoizedIsInitialized = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.I
    public Object newInstance(I.g gVar) {
        return new SendCommandResultStatusProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.H(1, this.statusCode_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC4896k.H(2, this.type_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC4896k.J(3, getDialog());
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC4896k.J(4, getError());
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC4896k.z(5, this.customData_);
        }
        if ((this.bitField0_ & 32) != 0) {
            I.writeString(abstractC4896k, 6, this.customDataType_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private SendCommandResultStatusProtobuf(I.b<?> bVar) {
        super(bVar);
        this.statusCode_ = 0;
        this.type_ = 0;
        this.customData_ = AbstractC4890h.f55854b;
        this.customDataType_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(SendCommandResultStatusProtobuf sendCommandResultStatusProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(sendCommandResultStatusProtobuf);
    }

    public static SendCommandResultStatusProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static SendCommandResultStatusProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (SendCommandResultStatusProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static SendCommandResultStatusProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public SendCommandResultStatusProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static SendCommandResultStatusProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static SendCommandResultStatusProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static SendCommandResultStatusProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static SendCommandResultStatusProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (SendCommandResultStatusProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    private SendCommandResultStatusProtobuf() {
        this.statusCode_ = 0;
        this.type_ = 0;
        AbstractC4890h.C0647h c0647h = AbstractC4890h.f55854b;
        this.customData_ = c0647h;
        this.customDataType_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.statusCode_ = 0;
        this.type_ = 0;
        this.customData_ = c0647h;
        this.customDataType_ = "";
    }

    public static SendCommandResultStatusProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (SendCommandResultStatusProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static SendCommandResultStatusProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (SendCommandResultStatusProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static SendCommandResultStatusProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (SendCommandResultStatusProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
