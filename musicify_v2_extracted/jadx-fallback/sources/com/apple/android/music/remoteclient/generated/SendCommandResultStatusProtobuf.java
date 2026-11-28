package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class SendCommandResultStatusProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder {
    public static final int CUSTOMDATATYPE_FIELD_NUMBER = 6;
    public static final int CUSTOMDATA_FIELD_NUMBER = 5;
    private static final com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf DEFAULT_INSTANCE = null;
    public static final int DIALOG_FIELD_NUMBER = 3;
    public static final int ERROR_FIELD_NUMBER = 4;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> PARSER = null;
    public static final int STATUSCODE_FIELD_NUMBER = 1;
    public static final int TYPE_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private volatile java.lang.Object customDataType_;
    private com.google.protobuf.AbstractC4890h customData_;
    private com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf dialog_;
    private com.apple.android.music.remoteclient.generated.ErrorProtobuf error_;
    private byte memoizedIsInitialized;
    private int statusCode_;
    private int type_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder {
        private int bitField0_;
        private java.lang.Object customDataType_;
        private com.google.protobuf.AbstractC4890h customData_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder> dialogBuilder_;
        private com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf dialog_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> errorBuilder_;
        private com.apple.android.music.remoteclient.generated.ErrorProtobuf error_;
        private int statusCode_;
        private int type_;

        private Builder() {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.statusCode_ = r0
                r1.type_ = r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.f55854b
                r1.customData_ = r0
                java.lang.String r0 = ""
                r1.customDataType_ = r0
                r1.maybeForceBuilderInitialization()
                return
        }

        public /* synthetic */ Builder(int r1) {
                r0 = this;
                r0.<init>()
                return
        }

        private Builder(com.google.protobuf.I.c r1) {
                r0 = this;
                r0.<init>(r1)
                r1 = 0
                r0.statusCode_ = r1
                r0.type_ = r1
                com.google.protobuf.h$h r1 = com.google.protobuf.AbstractC4890h.f55854b
                r0.customData_ = r1
                java.lang.String r1 = ""
                r0.customDataType_ = r1
                r0.maybeForceBuilderInitialization()
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r4) {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                int r1 = r3.statusCode_
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.h(r1, r4)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 2
                if (r2 == 0) goto L19
                int r2 = r3.type_
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.i(r2, r4)
                r1 = r1 | 2
            L19:
                r2 = r0 & 4
                if (r2 == 0) goto L2f
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder> r2 = r3.dialogBuilder_
                if (r2 != 0) goto L24
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r2 = r3.dialog_
                goto L2a
            L24:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r2 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf) r2
            L2a:
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.f(r4, r2)
                r1 = r1 | 4
            L2f:
                r2 = r0 & 8
                if (r2 == 0) goto L45
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r2 = r3.errorBuilder_
                if (r2 != 0) goto L3a
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r2 = r3.error_
                goto L40
            L3a:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r2 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf) r2
            L40:
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.g(r4, r2)
                r1 = r1 | 8
            L45:
                r2 = r0 & 16
                if (r2 == 0) goto L50
                com.google.protobuf.h r2 = r3.customData_
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.e(r4, r2)
                r1 = r1 | 16
            L50:
                r0 = r0 & 32
                if (r0 == 0) goto L5b
                java.lang.Object r3 = r3.customDataType_
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.d(r4, r3)
                r1 = r1 | 32
            L5b:
                int r3 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.a(r4)
                r3 = r3 | r1
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.c(r3, r4)
                return
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultStatusProtobuf_descriptor
                return r0
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder> getDialogFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder> r0 = r4.dialogBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r1 = r4.getDialog()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.dialogBuilder_ = r0
                r0 = 0
                r4.dialog_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder> r4 = r4.dialogBuilder_
                return r4
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> getErrorFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r4.errorBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = r4.getError()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.errorBuilder_ = r0
                r0 = 0
                r4.error_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r4 = r4.errorBuilder_
                return r4
        }

        private void maybeForceBuilderInitialization() {
                r1 = this;
                boolean r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.access$000()
                if (r0 == 0) goto Lc
                r1.getDialogFieldBuilder()
                r1.getErrorFieldBuilder()
            Lc:
                return
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r1 = r1.buildPartial()
                boolean r0 = r1.isInitialized()
                if (r0 == 0) goto Lb
                return r1
            Lb:
                com.google.protobuf.K0 r1 = com.google.protobuf.AbstractC4876a.AbstractC0645a.newUninitializedMessageException(r1)
                throw r1
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf
                r0.<init>(r2)
                int r1 = r2.bitField0_
                if (r1 == 0) goto Lc
                r2.buildPartial0(r0)
            Lc:
                r2.onBuilt()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder clear() {
                r2 = this;
                super.clear()
                r0 = 0
                r2.bitField0_ = r0
                r2.statusCode_ = r0
                r2.type_ = r0
                r0 = 0
                r2.dialog_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder> r1 = r2.dialogBuilder_
                if (r1 == 0) goto L15
                r1.f55632a = r0
                r2.dialogBuilder_ = r0
            L15:
                r2.error_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r1 = r2.errorBuilder_
                if (r1 == 0) goto L1f
                r1.f55632a = r0
                r2.errorBuilder_ = r0
            L1f:
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.f55854b
                r2.customData_ = r0
                java.lang.String r0 = ""
                r2.customDataType_ = r0
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder clearCustomData() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-17)
                r1.bitField0_ = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.getDefaultInstance()
                com.google.protobuf.h r0 = r0.getCustomData()
                r1.customData_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder clearCustomDataType() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getCustomDataType()
                r1.customDataType_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-33)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder clearDialog() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-5)
                r2.bitField0_ = r0
                r0 = 0
                r2.dialog_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder> r1 = r2.dialogBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.dialogBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder clearError() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-9)
                r2.bitField0_ = r0
                r0 = 0
                r2.error_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r1 = r2.errorBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.errorBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder clearStatusCode() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r0 = 0
                r1.statusCode_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder clearType() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
                r0 = 0
                r1.type_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getCustomData() {
                r0 = this;
                com.google.protobuf.h r0 = r0.customData_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public java.lang.String getCustomDataType() {
                r2 = this;
                java.lang.Object r0 = r2.customDataType_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.customDataType_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getCustomDataTypeBytes() {
                r2 = this;
                java.lang.Object r0 = r2.customDataType_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.customDataType_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultStatusProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf getDialog() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder> r0 = r1.dialogBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r1 = r1.dialog_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r1 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder getDialogBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 4
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getDialogFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder getDialogOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder> r0 = r1.dialogBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r1 = r1.dialog_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r1 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.ErrorProtobuf getError() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r1.errorBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = r1.error_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder getErrorBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 8
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getErrorFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder getErrorOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r1.errorBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = r1.error_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus getStatusCode() {
                r0 = this;
                int r0 = r0.statusCode_
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_Success
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType getType() {
                r0 = this;
                int r0 = r0.type_
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType.SendCommandResultType_Unknown
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public boolean hasCustomData() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 16
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public boolean hasCustomDataType() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 32
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public boolean hasDialog() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 4
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public boolean hasError() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 8
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public boolean hasStatusCode() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 1
                r1 = r1 & r0
                if (r1 == 0) goto L7
                return r0
            L7:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
        public boolean hasType() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 2
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public com.google.protobuf.I.f internalGetFieldAccessorTable() {
                r2 = this;
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultStatusProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r1 = this;
                boolean r0 = r1.hasDialog()
                if (r0 == 0) goto L12
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r1 = r1.getDialog()
                boolean r1 = r1.isInitialized()
                if (r1 != 0) goto L12
                r1 = 0
                return r1
            L12:
                r1 = 1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder mergeDialog(com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder> r0 = r2.dialogBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 4
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0 = r2.dialog_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r1 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r2.getDialogBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.dialog_ = r3
                goto L22
            L1f:
                r0.g(r3)
            L22:
                int r3 = r2.bitField0_
                r3 = r3 | 4
                r2.bitField0_ = r3
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder mergeError(com.apple.android.music.remoteclient.generated.ErrorProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r2.errorBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 8
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = r2.error_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r2.getErrorBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.error_ = r3
                goto L22
            L1f:
                r0.g(r3)
            L22:
                int r3 = r2.bitField0_
                r3 = r3 | 8
                r2.bitField0_ = r3
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r2) {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.getDefaultInstance()
                if (r2 != r0) goto L7
                return r1
            L7:
                boolean r0 = r2.hasStatusCode()
                if (r0 == 0) goto L14
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r0 = r2.getStatusCode()
                r1.setStatusCode(r0)
            L14:
                boolean r0 = r2.hasType()
                if (r0 == 0) goto L21
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType r0 = r2.getType()
                r1.setType(r0)
            L21:
                boolean r0 = r2.hasDialog()
                if (r0 == 0) goto L2e
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0 = r2.getDialog()
                r1.mergeDialog(r0)
            L2e:
                boolean r0 = r2.hasError()
                if (r0 == 0) goto L3b
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = r2.getError()
                r1.mergeError(r0)
            L3b:
                boolean r0 = r2.hasCustomData()
                if (r0 == 0) goto L48
                com.google.protobuf.h r0 = r2.getCustomData()
                r1.setCustomData(r0)
            L48:
                boolean r0 = r2.hasCustomDataType()
                if (r0 == 0) goto L5d
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.b(r2)
                r1.customDataType_ = r0
                int r0 = r1.bitField0_
                r0 = r0 | 32
                r1.bitField0_ = r0
                r1.onChanged()
            L5d:
                com.google.protobuf.M0 r2 = r2.getUnknownFields()
                r1.mergeUnknownFields(r2)
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r2 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf) r2
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r7, com.google.protobuf.C4919x r8) throws java.io.IOException {
                r6 = this;
                r8.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto La7
                int r1 = r7.F()     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                r2 = 1
                if (r1 == 0) goto L2b
                r3 = 8
                if (r1 == r3) goto L86
                r4 = 16
                if (r1 == r4) goto L6e
                r5 = 26
                if (r1 == r5) goto L5c
                r5 = 34
                if (r1 == r5) goto L4b
                r3 = 42
                if (r1 == r3) goto L3f
                r3 = 50
                if (r1 == r3) goto L32
                boolean r1 = super.parseUnknownField(r7, r8, r1)     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                if (r1 != 0) goto L4
            L2b:
                r0 = r2
                goto L4
            L2d:
                r7 = move-exception
                goto La3
            L30:
                r7 = move-exception
                goto L9e
            L32:
                com.google.protobuf.h$h r1 = r7.m()     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                r6.customDataType_ = r1     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                r1 = r1 | 32
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                goto L4
            L3f:
                com.google.protobuf.h$h r1 = r7.m()     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                r6.customData_ = r1     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                r1 = r1 | r4
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                goto L4
            L4b:
                com.google.protobuf.C0 r1 = r6.getErrorFieldBuilder()     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                r7.w(r1, r8)     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                r1 = r1 | r3
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                goto L4
            L5c:
                com.google.protobuf.C0 r1 = r6.getDialogFieldBuilder()     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                r7.w(r1, r8)     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                r1 = r1 | 4
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                goto L4
            L6e:
                int r1 = r7.o()     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType r2 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType.forNumber(r1)     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                r3 = 2
                if (r2 != 0) goto L7d
                r6.mergeUnknownVarintField(r3, r1)     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                goto L4
            L7d:
                r6.type_ = r1     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                r1 = r1 | r3
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                goto L4
            L86:
                int r1 = r7.o()     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r3 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.forNumber(r1)     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                if (r3 != 0) goto L95
                r6.mergeUnknownVarintField(r2, r1)     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                goto L4
            L95:
                r6.statusCode_ = r1     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                r1 = r1 | r2
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L30
                goto L4
            L9e:
                java.io.IOException r7 = r7.i()     // Catch: java.lang.Throwable -> L2d
                throw r7     // Catch: java.lang.Throwable -> L2d
            La3:
                r6.onChanged()
                throw r7
            La7:
                r6.onChanged()
                return r6
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder setCustomData(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.customData_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder setCustomDataType(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.customDataType_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 32
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder setCustomDataTypeBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.customDataType_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 32
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder setDialog(com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder> r0 = r1.dialogBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r2 = r2.build()
                r1.dialog_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 4
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder setDialog(com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder> r0 = r1.dialogBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.dialog_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r2 = r2 | 4
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder setError(com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r1.errorBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r2 = r2.build()
                r1.error_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 8
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder setError(com.apple.android.music.remoteclient.generated.ErrorProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r1.errorBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.error_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r2 = r2 | 8
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder setStatusCode(com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus r2) {
                r1 = this;
                r2.getClass()
                int r0 = r1.bitField0_
                r0 = r0 | 1
                r1.bitField0_ = r0
                int r2 = r2.getNumber()
                r1.statusCode_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder setType(com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType r2) {
                r1 = this;
                r2.getClass()
                int r0 = r1.bitField0_
                r0 = r0 | 2
                r1.bitField0_ = r0
                int r2 = r2.getNumber()
                r1.type_ = r2
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum SendCommandResultType extends java.lang.Enum<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType> implements com.google.protobuf.K.c {
        private static final /* synthetic */ com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType[] $VALUES = null;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType SendCommandResultType_Custom = null;
        public static final int SendCommandResultType_Custom_VALUE = 999;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType SendCommandResultType_Dialog = null;
        public static final int SendCommandResultType_Dialog_VALUE = 1;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType SendCommandResultType_Error = null;
        public static final int SendCommandResultType_Error_VALUE = 2;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType SendCommandResultType_Unknown = null;
        public static final int SendCommandResultType_Unknown_VALUE = 0;
        private static final com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType[] VALUES = null;
        private static final com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType> internalValueMap = null;
        private final int value;


        private static /* synthetic */ com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType[] $values() {
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType.SendCommandResultType_Unknown
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType r1 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType.SendCommandResultType_Dialog
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType r2 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType.SendCommandResultType_Error
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType r3 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType.SendCommandResultType_Custom
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType[] r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType[]{r0, r1, r2, r3}
                return r0
        }

        static {
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType
                java.lang.String r1 = "SendCommandResultType_Unknown"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType.SendCommandResultType_Unknown = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType
                java.lang.String r1 = "SendCommandResultType_Dialog"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType.SendCommandResultType_Dialog = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType
                java.lang.String r1 = "SendCommandResultType_Error"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType.SendCommandResultType_Error = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType
                r1 = 3
                r2 = 999(0x3e7, float:1.4E-42)
                java.lang.String r3 = "SendCommandResultType_Custom"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType.SendCommandResultType_Custom = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType[] r0 = $values()
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType.$VALUES = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType$1 r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType$1
                r0.<init>()
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType.internalValueMap = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType[] r0 = values()
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType.VALUES = r0
                return
        }

        private SendCommandResultType(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType forNumber(int r1) {
                if (r1 == 0) goto L17
                r0 = 1
                if (r1 == r0) goto L14
                r0 = 2
                if (r1 == r0) goto L11
                r0 = 999(0x3e7, float:1.4E-42)
                if (r1 == r0) goto Le
                r1 = 0
                return r1
            Le:
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType r1 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType.SendCommandResultType_Custom
                return r1
            L11:
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType r1 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType.SendCommandResultType_Error
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType r1 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType.SendCommandResultType_Dialog
                return r1
            L17:
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType r1 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType.SendCommandResultType_Unknown
                return r1
        }

        public static final com.google.protobuf.C4908q.e getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.getDescriptor()
                java.util.List r0 = r0.r()
                r1 = 0
                java.lang.Object r0 = r0.get(r1)
                com.google.protobuf.q$e r0 = (com.google.protobuf.C4908q.e) r0
                return r0
        }

        public static com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType> internalGetValueMap() {
                com.google.protobuf.K$d<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType.internalValueMap
                return r0
        }

        @java.lang.Deprecated
        public static com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType valueOf(int r0) {
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType r0 = forNumber(r0)
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType valueOf(com.google.protobuf.C4908q.f r2) {
                com.google.protobuf.q$e r0 = r2.f56416d
                com.google.protobuf.q$e r1 = getDescriptor()
                if (r0 != r1) goto Lf
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType[] r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType.VALUES
                int r2 = r2.f56413a
                r2 = r0[r2]
                return r2
            Lf:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "EnumValueDescriptor is not for this type."
                r2.<init>(r0)
                throw r2
        }

        public static com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType[] values() {
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType[] r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType[] r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType[]) r0
                return r0
        }

        public final com.google.protobuf.C4908q.e getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$e r0 = getDescriptor()
                return r0
        }

        @Override // com.google.protobuf.K.c
        public final int getNumber() {
                r0 = this;
                int r0 = r0.value
                return r0
        }

        public final com.google.protobuf.C4908q.f getValueDescriptor() {
                r1 = this;
                com.google.protobuf.q$e r0 = getDescriptor()
                java.util.List r0 = r0.q()
                int r1 = r1.ordinal()
                java.lang.Object r1 = r0.get(r1)
                com.google.protobuf.q$f r1 = (com.google.protobuf.C4908q.f) r1
                return r1
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.PARSER = r0
            return
    }

    private SendCommandResultStatusProtobuf() {
            r4 = this;
            r4.<init>()
            r0 = 0
            r4.statusCode_ = r0
            r4.type_ = r0
            com.google.protobuf.h$h r1 = com.google.protobuf.AbstractC4890h.f55854b
            r4.customData_ = r1
            java.lang.String r2 = ""
            r4.customDataType_ = r2
            r3 = -1
            r4.memoizedIsInitialized = r3
            r4.statusCode_ = r0
            r4.type_ = r0
            r4.customData_ = r1
            r4.customDataType_ = r2
            return
    }

    public /* synthetic */ SendCommandResultStatusProtobuf(com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private SendCommandResultStatusProtobuf(com.google.protobuf.I.b<?> r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 0
            r0.statusCode_ = r1
            r0.type_ = r1
            com.google.protobuf.h$h r1 = com.google.protobuf.AbstractC4890h.f55854b
            r0.customData_ = r1
            java.lang.String r1 = ""
            r0.customDataType_ = r1
            r1 = -1
            r0.memoizedIsInitialized = r1
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* synthetic */ boolean access$000() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object b(com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r0) {
            java.lang.Object r0 = r0.customDataType_
            return r0
    }

    public static /* bridge */ /* synthetic */ void c(int r0, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r1) {
            r1.bitField0_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void d(com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r0, java.lang.Object r1) {
            r0.customDataType_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void e(com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r0, com.google.protobuf.AbstractC4890h r1) {
            r0.customData_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void f(com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r0, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r1) {
            r0.dialog_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void g(com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r0, com.apple.android.music.remoteclient.generated.ErrorProtobuf r1) {
            r0.error_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultStatusProtobuf_descriptor
            return r0
    }

    public static /* bridge */ /* synthetic */ void h(int r0, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r1) {
            r1.statusCode_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void i(int r0, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r1) {
            r1.type_ = r0
            return
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r1) {
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf
            if (r1 != 0) goto Ld
            boolean r4 = super.equals(r5)
            return r4
        Ld:
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r5 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf) r5
            boolean r1 = r4.hasStatusCode()
            boolean r2 = r5.hasStatusCode()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r4.hasStatusCode()
            if (r1 == 0) goto L28
            int r1 = r4.statusCode_
            int r2 = r5.statusCode_
            if (r1 == r2) goto L28
            return r3
        L28:
            boolean r1 = r4.hasType()
            boolean r2 = r5.hasType()
            if (r1 == r2) goto L33
            return r3
        L33:
            boolean r1 = r4.hasType()
            if (r1 == 0) goto L40
            int r1 = r4.type_
            int r2 = r5.type_
            if (r1 == r2) goto L40
            return r3
        L40:
            boolean r1 = r4.hasDialog()
            boolean r2 = r5.hasDialog()
            if (r1 == r2) goto L4b
            return r3
        L4b:
            boolean r1 = r4.hasDialog()
            if (r1 == 0) goto L60
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r1 = r4.getDialog()
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r2 = r5.getDialog()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L60
            return r3
        L60:
            boolean r1 = r4.hasError()
            boolean r2 = r5.hasError()
            if (r1 == r2) goto L6b
            return r3
        L6b:
            boolean r1 = r4.hasError()
            if (r1 == 0) goto L80
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = r4.getError()
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r2 = r5.getError()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L80
            return r3
        L80:
            boolean r1 = r4.hasCustomData()
            boolean r2 = r5.hasCustomData()
            if (r1 == r2) goto L8b
            return r3
        L8b:
            boolean r1 = r4.hasCustomData()
            if (r1 == 0) goto La0
            com.google.protobuf.h r1 = r4.getCustomData()
            com.google.protobuf.h r2 = r5.getCustomData()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto La0
            return r3
        La0:
            boolean r1 = r4.hasCustomDataType()
            boolean r2 = r5.hasCustomDataType()
            if (r1 == r2) goto Lab
            return r3
        Lab:
            boolean r1 = r4.hasCustomDataType()
            if (r1 == 0) goto Lc0
            java.lang.String r1 = r4.getCustomDataType()
            java.lang.String r2 = r5.getCustomDataType()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Lc0
            return r3
        Lc0:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto Lcf
            return r3
        Lcf:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getCustomData() {
            r0 = this;
            com.google.protobuf.h r0 = r0.customData_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public java.lang.String getCustomDataType() {
            r2 = this;
            java.lang.Object r0 = r2.customDataType_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.customDataType_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getCustomDataTypeBytes() {
            r2 = this;
            java.lang.Object r0 = r2.customDataType_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.customDataType_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf getDialog() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0 = r0.dialog_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder getDialogOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0 = r0.dialog_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.ErrorProtobuf getError() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = r0.error_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder getErrorOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = r0.error_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
            r4 = this;
            int r0 = r4.memoizedSize
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            int r0 = r4.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto L13
            int r0 = r4.statusCode_
            int r0 = com.google.protobuf.AbstractC4896k.f(r1, r0)
            goto L14
        L13:
            r0 = 0
        L14:
            int r1 = r4.bitField0_
            r2 = 2
            r1 = r1 & r2
            if (r1 == 0) goto L21
            int r1 = r4.type_
            int r1 = com.google.protobuf.AbstractC4896k.f(r2, r1)
            int r0 = r0 + r1
        L21:
            int r1 = r4.bitField0_
            r2 = 4
            r1 = r1 & r2
            if (r1 == 0) goto L31
            r1 = 3
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r3 = r4.getDialog()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r3)
            int r0 = r0 + r1
        L31:
            int r1 = r4.bitField0_
            r1 = r1 & 8
            if (r1 == 0) goto L40
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = r4.getError()
            int r1 = com.google.protobuf.AbstractC4896k.o(r2, r1)
            int r0 = r0 + r1
        L40:
            int r1 = r4.bitField0_
            r1 = r1 & 16
            if (r1 == 0) goto L4e
            r1 = 5
            com.google.protobuf.h r2 = r4.customData_
            int r1 = com.google.protobuf.AbstractC4896k.c(r1, r2)
            int r0 = r0 + r1
        L4e:
            int r1 = r4.bitField0_
            r1 = r1 & 32
            if (r1 == 0) goto L5c
            r1 = 6
            java.lang.Object r2 = r4.customDataType_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r2)
            int r0 = r0 + r1
        L5c:
            com.google.protobuf.M0 r1 = r4.getUnknownFields()
            int r1 = r1.getSerializedSize()
            int r1 = r1 + r0
            r4.memoizedSize = r1
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus getStatusCode() {
            r0 = this;
            int r0 = r0.statusCode_
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_Success
        La:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType getType() {
            r0 = this;
            int r0 = r0.type_
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$SendCommandResultType r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.SendCommandResultType.SendCommandResultType_Unknown
        La:
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public boolean hasCustomData() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 16
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public boolean hasCustomDataType() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 32
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public boolean hasDialog() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 4
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public boolean hasError() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 8
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public boolean hasStatusCode() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 1
            r1 = r1 & r0
            if (r1 == 0) goto L7
            return r0
        L7:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder
    public boolean hasType() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 2
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
            r4 = this;
            int r0 = r4.memoizedHashCode
            if (r0 == 0) goto L5
            return r0
        L5:
            com.google.protobuf.q$b r0 = getDescriptor()
            int r0 = r0.hashCode()
            int r0 = r0 + 779
            boolean r1 = r4.hasStatusCode()
            r2 = 53
            if (r1 == 0) goto L21
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r4.statusCode_
            int r0 = r0 + r1
        L21:
            boolean r1 = r4.hasType()
            if (r1 == 0) goto L31
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r4.type_
            int r0 = r0 + r1
        L31:
            boolean r1 = r4.hasDialog()
            if (r1 == 0) goto L47
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r1 = r4.getDialog()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L47:
            boolean r1 = r4.hasError()
            if (r1 == 0) goto L5d
            r1 = 37
            r3 = 4
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = r4.getError()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L5d:
            boolean r1 = r4.hasCustomData()
            if (r1 == 0) goto L73
            r1 = 37
            r3 = 5
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.google.protobuf.h r1 = r4.getCustomData()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L73:
            boolean r1 = r4.hasCustomDataType()
            if (r1 == 0) goto L89
            r1 = 37
            r3 = 6
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getCustomDataType()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L89:
            int r0 = r0 * 29
            com.google.protobuf.M0 r1 = r4.getUnknownFields()
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            r4.memoizedHashCode = r1
            return r1
    }

    @Override // com.google.protobuf.I
    public com.google.protobuf.I.f internalGetFieldAccessorTable() {
            r2 = this;
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultStatusProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder.class
            r2.c(r0, r1)
            return r2
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final boolean isInitialized() {
            r3 = this;
            byte r0 = r3.memoizedIsInitialized
            r1 = 1
            if (r0 != r1) goto L6
            return r1
        L6:
            r2 = 0
            if (r0 != 0) goto La
            return r2
        La:
            boolean r0 = r3.hasDialog()
            if (r0 == 0) goto L1d
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0 = r3.getDialog()
            boolean r0 = r0.isInitialized()
            if (r0 != 0) goto L1d
            r3.memoizedIsInitialized = r2
            return r2
        L1d:
            r3.memoizedIsInitialized = r1
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r4) throws java.io.IOException {
            r3 = this;
            int r0 = r3.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            int r0 = r3.statusCode_
            r4.H(r1, r0)
        Lb:
            int r0 = r3.bitField0_
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L16
            int r0 = r3.type_
            r4.H(r1, r0)
        L16:
            int r0 = r3.bitField0_
            r1 = 4
            r0 = r0 & r1
            if (r0 == 0) goto L24
            r0 = 3
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r2 = r3.getDialog()
            r4.J(r0, r2)
        L24:
            int r0 = r3.bitField0_
            r0 = r0 & 8
            if (r0 == 0) goto L31
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = r3.getError()
            r4.J(r1, r0)
        L31:
            int r0 = r3.bitField0_
            r0 = r0 & 16
            if (r0 == 0) goto L3d
            r0 = 5
            com.google.protobuf.h r1 = r3.customData_
            r4.z(r0, r1)
        L3d:
            int r0 = r3.bitField0_
            r0 = r0 & 32
            if (r0 == 0) goto L49
            r0 = 6
            java.lang.Object r1 = r3.customDataType_
            com.google.protobuf.I.writeString(r4, r0, r1)
        L49:
            com.google.protobuf.M0 r3 = r3.getUnknownFields()
            r3.writeTo(r4)
            return
    }
}
