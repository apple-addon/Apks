package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class SendCommandResultHandlerDialogActionProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder {
    private static final com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf DEFAULT_INSTANCE = null;
    public static final int EVENT_FIELD_NUMBER = 3;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> PARSER = null;
    public static final int TITLE_FIELD_NUMBER = 2;
    public static final int TYPE_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf event_;
    private byte memoizedIsInitialized;
    private volatile java.lang.Object title_;
    private int type_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder {
        private int bitField0_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder> eventBuilder_;
        private com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf event_;
        private java.lang.Object title_;
        private int type_;

        private Builder() {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.type_ = r0
                java.lang.String r0 = ""
                r1.title_ = r0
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
                r0.type_ = r1
                java.lang.String r1 = ""
                r0.title_ = r1
                r0.maybeForceBuilderInitialization()
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r4) {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                int r1 = r3.type_
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.f(r1, r4)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 2
                if (r2 == 0) goto L19
                java.lang.Object r2 = r3.title_
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.e(r4, r2)
                r1 = r1 | 2
            L19:
                r0 = r0 & 4
                if (r0 == 0) goto L2f
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder> r0 = r3.eventBuilder_
                if (r0 != 0) goto L24
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r3 = r3.event_
                goto L2a
            L24:
                com.google.protobuf.a r3 = r0.b()
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r3 = (com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf) r3
            L2a:
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.d(r4, r3)
                r1 = r1 | 4
            L2f:
                int r3 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.a(r4)
                r3 = r3 | r1
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.c(r3, r4)
                return
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultHandlerDialogActionProtobuf_descriptor
                return r0
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder> getEventFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder> r0 = r4.eventBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r1 = r4.getEvent()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.eventBuilder_ = r0
                r0 = 0
                r4.event_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder> r4 = r4.eventBuilder_
                return r4
        }

        private void maybeForceBuilderInitialization() {
                r1 = this;
                boolean r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.access$000()
                if (r0 == 0) goto L9
                r1.getEventFieldBuilder()
            L9:
                return
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf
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
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder clear() {
                r2 = this;
                super.clear()
                r0 = 0
                r2.bitField0_ = r0
                r2.type_ = r0
                java.lang.String r0 = ""
                r2.title_ = r0
                r0 = 0
                r2.event_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder> r1 = r2.eventBuilder_
                if (r1 == 0) goto L17
                r1.f55632a = r0
                r2.eventBuilder_ = r0
            L17:
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder clearEvent() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-5)
                r2.bitField0_ = r0
                r0 = 0
                r2.event_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder> r1 = r2.eventBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.eventBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder clearTitle() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getTitle()
                r1.title_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder clearType() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r0 = 0
                r1.type_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultHandlerDialogActionProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf getEvent() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder> r0 = r1.eventBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r1 = r1.event_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf.Builder getEventBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 4
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getEventFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder getEventOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder> r0 = r1.eventBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r1 = r1.event_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
        public java.lang.String getTitle() {
                r2 = this;
                java.lang.Object r0 = r2.title_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.title_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getTitleBytes() {
                r2 = this;
                java.lang.Object r0 = r2.title_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.title_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType getType() {
                r0 = this;
                int r0 = r0.type_
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType.SendCommandResultHandlerDialogActionType_Default
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
        public boolean hasEvent() {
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

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
        public boolean hasTitle() {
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

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
        public boolean hasType() {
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

        @Override // com.google.protobuf.I.b
        public com.google.protobuf.I.f internalGetFieldAccessorTable() {
                r2 = this;
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultHandlerDialogActionProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r2 = this;
                boolean r0 = r2.hasType()
                r1 = 0
                if (r0 != 0) goto L8
                return r1
            L8:
                boolean r0 = r2.hasTitle()
                if (r0 != 0) goto Lf
                return r1
            Lf:
                boolean r0 = r2.hasEvent()
                if (r0 == 0) goto L20
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r2 = r2.getEvent()
                boolean r2 = r2.isInitialized()
                if (r2 != 0) goto L20
                return r1
            L20:
                r2 = 1
                return r2
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder mergeEvent(com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder> r0 = r2.eventBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 4
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r0 = r2.event_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf$Builder r0 = r2.getEventBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.event_ = r3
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

        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r2) {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.getDefaultInstance()
                if (r2 != r0) goto L7
                return r1
            L7:
                boolean r0 = r2.hasType()
                if (r0 == 0) goto L14
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType r0 = r2.getType()
                r1.setType(r0)
            L14:
                boolean r0 = r2.hasTitle()
                if (r0 == 0) goto L29
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.b(r2)
                r1.title_ = r0
                int r0 = r1.bitField0_
                r0 = r0 | 2
                r1.bitField0_ = r0
                r1.onChanged()
            L29:
                boolean r0 = r2.hasEvent()
                if (r0 == 0) goto L36
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r0 = r2.getEvent()
                r1.mergeEvent(r0)
            L36:
                com.google.protobuf.M0 r2 = r2.getUnknownFields()
                r1.mergeUnknownFields(r2)
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r2 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf) r2
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r5, com.google.protobuf.C4919x r6) throws java.io.IOException {
                r4 = this;
                r6.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto L63
                int r1 = r5.F()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r2 = 1
                if (r1 == 0) goto L1f
                r3 = 8
                if (r1 == r3) goto L44
                r3 = 18
                if (r1 == r3) goto L37
                r3 = 26
                if (r1 == r3) goto L25
                boolean r1 = super.parseUnknownField(r5, r6, r1)     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                if (r1 != 0) goto L4
            L1f:
                r0 = r2
                goto L4
            L21:
                r5 = move-exception
                goto L5f
            L23:
                r5 = move-exception
                goto L5a
            L25:
                com.google.protobuf.C0 r1 = r4.getEventFieldBuilder()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r1 = r1 | 4
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                goto L4
            L37:
                com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r4.title_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r1 = r1 | 2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                goto L4
            L44:
                int r1 = r5.o()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType r3 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType.forNumber(r1)     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                if (r3 != 0) goto L52
                r4.mergeUnknownVarintField(r2, r1)     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                goto L4
            L52:
                r4.type_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r1 = r1 | r2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                goto L4
            L5a:
                java.io.IOException r5 = r5.i()     // Catch: java.lang.Throwable -> L21
                throw r5     // Catch: java.lang.Throwable -> L21
            L5f:
                r4.onChanged()
                throw r5
            L63:
                r4.onChanged()
                return r4
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder setEvent(com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder> r0 = r1.eventBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r2 = r2.build()
                r1.event_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 4
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder setEvent(com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder> r0 = r1.eventBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.event_ = r2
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

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder setTitle(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.title_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder setTitleBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.title_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder setType(com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType r2) {
                r1 = this;
                r2.getClass()
                int r0 = r1.bitField0_
                r0 = r0 | 1
                r1.bitField0_ = r0
                int r2 = r2.getNumber()
                r1.type_ = r2
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum SendCommandResultHandlerDialogActionType extends java.lang.Enum<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType> implements com.google.protobuf.K.c {
        private static final /* synthetic */ com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType[] $VALUES = null;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType SendCommandResultHandlerDialogActionType_Cancel = null;
        public static final int SendCommandResultHandlerDialogActionType_Cancel_VALUE = 1;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType SendCommandResultHandlerDialogActionType_Default = null;
        public static final int SendCommandResultHandlerDialogActionType_Default_VALUE = 0;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType SendCommandResultHandlerDialogActionType_Destructive = null;
        public static final int SendCommandResultHandlerDialogActionType_Destructive_VALUE = 2;
        private static final com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType[] VALUES = null;
        private static final com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType> internalValueMap = null;
        private final int value;


        private static /* synthetic */ com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType[] $values() {
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType.SendCommandResultHandlerDialogActionType_Default
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType r1 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType.SendCommandResultHandlerDialogActionType_Cancel
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType r2 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType.SendCommandResultHandlerDialogActionType_Destructive
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType[] r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType
                java.lang.String r1 = "SendCommandResultHandlerDialogActionType_Default"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType.SendCommandResultHandlerDialogActionType_Default = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType
                java.lang.String r1 = "SendCommandResultHandlerDialogActionType_Cancel"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType.SendCommandResultHandlerDialogActionType_Cancel = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType
                java.lang.String r1 = "SendCommandResultHandlerDialogActionType_Destructive"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType.SendCommandResultHandlerDialogActionType_Destructive = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType[] r0 = $values()
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType.$VALUES = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType$1 r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType$1
                r0.<init>()
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType.internalValueMap = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType[] r0 = values()
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType.VALUES = r0
                return
        }

        private SendCommandResultHandlerDialogActionType(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType forNumber(int r1) {
                if (r1 == 0) goto L10
                r0 = 1
                if (r1 == r0) goto Ld
                r0 = 2
                if (r1 == r0) goto La
                r1 = 0
                return r1
            La:
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType r1 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType.SendCommandResultHandlerDialogActionType_Destructive
                return r1
            Ld:
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType r1 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType.SendCommandResultHandlerDialogActionType_Cancel
                return r1
            L10:
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType r1 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType.SendCommandResultHandlerDialogActionType_Default
                return r1
        }

        public static final com.google.protobuf.C4908q.e getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.getDescriptor()
                java.util.List r0 = r0.r()
                r1 = 0
                java.lang.Object r0 = r0.get(r1)
                com.google.protobuf.q$e r0 = (com.google.protobuf.C4908q.e) r0
                return r0
        }

        public static com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType> internalGetValueMap() {
                com.google.protobuf.K$d<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType.internalValueMap
                return r0
        }

        @java.lang.Deprecated
        public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType valueOf(int r0) {
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType r0 = forNumber(r0)
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType valueOf(com.google.protobuf.C4908q.f r2) {
                com.google.protobuf.q$e r0 = r2.f56416d
                com.google.protobuf.q$e r1 = getDescriptor()
                if (r0 != r1) goto Lf
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType[] r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType.VALUES
                int r2 = r2.f56413a
                r2 = r0[r2]
                return r2
            Lf:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "EnumValueDescriptor is not for this type."
                r2.<init>(r0)
                throw r2
        }

        public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType[] values() {
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType[] r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType[] r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType[]) r0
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
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.PARSER = r0
            return
    }

    private SendCommandResultHandlerDialogActionProtobuf() {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.type_ = r0
            java.lang.String r1 = ""
            r3.title_ = r1
            r2 = -1
            r3.memoizedIsInitialized = r2
            r3.type_ = r0
            r3.title_ = r1
            return
    }

    public /* synthetic */ SendCommandResultHandlerDialogActionProtobuf(com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private SendCommandResultHandlerDialogActionProtobuf(com.google.protobuf.I.b<?> r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 0
            r0.type_ = r1
            java.lang.String r1 = ""
            r0.title_ = r1
            r1 = -1
            r0.memoizedIsInitialized = r1
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* synthetic */ boolean access$000() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object b(com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r0) {
            java.lang.Object r0 = r0.title_
            return r0
    }

    public static /* bridge */ /* synthetic */ void c(int r0, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r1) {
            r1.bitField0_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void d(com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r0, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r1) {
            r0.event_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void e(com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r0, java.lang.Object r1) {
            r0.title_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void f(int r0, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r1) {
            r1.type_ = r0
            return
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultHandlerDialogActionProtobuf_descriptor
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r1) {
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf
            if (r1 != 0) goto Ld
            boolean r4 = super.equals(r5)
            return r4
        Ld:
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r5 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf) r5
            boolean r1 = r4.hasType()
            boolean r2 = r5.hasType()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r4.hasType()
            if (r1 == 0) goto L28
            int r1 = r4.type_
            int r2 = r5.type_
            if (r1 == r2) goto L28
            return r3
        L28:
            boolean r1 = r4.hasTitle()
            boolean r2 = r5.hasTitle()
            if (r1 == r2) goto L33
            return r3
        L33:
            boolean r1 = r4.hasTitle()
            if (r1 == 0) goto L48
            java.lang.String r1 = r4.getTitle()
            java.lang.String r2 = r5.getTitle()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L48
            return r3
        L48:
            boolean r1 = r4.hasEvent()
            boolean r2 = r5.hasEvent()
            if (r1 == r2) goto L53
            return r3
        L53:
            boolean r1 = r4.hasEvent()
            if (r1 == 0) goto L68
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r1 = r4.getEvent()
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r2 = r5.getEvent()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L68
            return r3
        L68:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L77
            return r3
        L77:
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf getEvent() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r0 = r0.event_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder getEventOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r0 = r0.event_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
            r3 = this;
            int r0 = r3.memoizedSize
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            int r0 = r3.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto L13
            int r0 = r3.type_
            int r0 = com.google.protobuf.AbstractC4896k.f(r1, r0)
            goto L14
        L13:
            r0 = 0
        L14:
            int r1 = r3.bitField0_
            r2 = 2
            r1 = r1 & r2
            if (r1 == 0) goto L21
            java.lang.Object r1 = r3.title_
            int r1 = com.google.protobuf.I.computeStringSize(r2, r1)
            int r0 = r0 + r1
        L21:
            int r1 = r3.bitField0_
            r1 = r1 & 4
            if (r1 == 0) goto L31
            r1 = 3
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r2 = r3.getEvent()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r2)
            int r0 = r0 + r1
        L31:
            com.google.protobuf.M0 r1 = r3.getUnknownFields()
            int r1 = r1.getSerializedSize()
            int r1 = r1 + r0
            r3.memoizedSize = r1
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
    public java.lang.String getTitle() {
            r2 = this;
            java.lang.Object r0 = r2.title_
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
            r2.title_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getTitleBytes() {
            r2 = this;
            java.lang.Object r0 = r2.title_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.title_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType getType() {
            r0 = this;
            int r0 = r0.type_
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$SendCommandResultHandlerDialogActionType r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.SendCommandResultHandlerDialogActionType.SendCommandResultHandlerDialogActionType_Default
        La:
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
    public boolean hasEvent() {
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

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
    public boolean hasTitle() {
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

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder
    public boolean hasType() {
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
            boolean r1 = r4.hasType()
            r2 = 53
            if (r1 == 0) goto L21
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r4.type_
            int r0 = r0 + r1
        L21:
            boolean r1 = r4.hasTitle()
            if (r1 == 0) goto L37
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getTitle()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L37:
            boolean r1 = r4.hasEvent()
            if (r1 == 0) goto L4d
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r1 = r4.getEvent()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L4d:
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultHandlerDialogActionProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder.class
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
            boolean r0 = r3.hasType()
            if (r0 != 0) goto L13
            r3.memoizedIsInitialized = r2
            return r2
        L13:
            boolean r0 = r3.hasTitle()
            if (r0 != 0) goto L1c
            r3.memoizedIsInitialized = r2
            return r2
        L1c:
            boolean r0 = r3.hasEvent()
            if (r0 == 0) goto L2f
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r0 = r3.getEvent()
            boolean r0 = r0.isInitialized()
            if (r0 != 0) goto L2f
            r3.memoizedIsInitialized = r2
            return r2
        L2f:
            r3.memoizedIsInitialized = r1
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r3) throws java.io.IOException {
            r2 = this;
            int r0 = r2.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            int r0 = r2.type_
            r3.H(r1, r0)
        Lb:
            int r0 = r2.bitField0_
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L16
            java.lang.Object r0 = r2.title_
            com.google.protobuf.I.writeString(r3, r1, r0)
        L16:
            int r0 = r2.bitField0_
            r0 = r0 & 4
            if (r0 == 0) goto L24
            r0 = 3
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r1 = r2.getEvent()
            r3.J(r0, r1)
        L24:
            com.google.protobuf.M0 r2 = r2.getUnknownFields()
            r2.writeTo(r3)
            return
    }
}
