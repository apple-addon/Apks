package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class SendCommandResultHandlerDialogProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder {
    public static final int ACTIONS_FIELD_NUMBER = 1;
    private static final com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf DEFAULT_INSTANCE = null;
    public static final int LOCALIZEDMESSAGE_FIELD_NUMBER = 3;
    public static final int LOCALIZEDTITLE_FIELD_NUMBER = 2;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf> PARSER = null;
    private static final long serialVersionUID = 0;
    private java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> actions_;
    private int bitField0_;
    private volatile java.lang.Object localizedMessage_;
    private volatile java.lang.Object localizedTitle_;
    private byte memoizedIsInitialized;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder {
        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder> actionsBuilder_;
        private java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> actions_;
        private int bitField0_;
        private java.lang.Object localizedMessage_;
        private java.lang.Object localizedTitle_;

        private Builder() {
                r1 = this;
                r1.<init>()
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.actions_ = r0
                java.lang.String r0 = ""
                r1.localizedTitle_ = r0
                r1.localizedMessage_ = r0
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
                java.util.List r1 = java.util.Collections.EMPTY_LIST
                r0.actions_ = r1
                java.lang.String r1 = ""
                r0.localizedTitle_ = r1
                r0.localizedMessage_ = r1
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r3) {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = r0 & 2
                if (r1 == 0) goto Ld
                java.lang.Object r1 = r2.localizedTitle_
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.h(r3, r1)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r0 = r0 & 4
                if (r0 == 0) goto L19
                java.lang.Object r2 = r2.localizedMessage_
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.g(r3, r2)
                r1 = r1 | 2
            L19:
                int r2 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.b(r3)
                r2 = r2 | r1
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.f(r3, r2)
                return
        }

        private void buildPartialRepeatedFields(com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder> r0 = r1.actionsBuilder_
                if (r0 != 0) goto L1e
                int r0 = r1.bitField0_
                r0 = r0 & 1
                if (r0 == 0) goto L18
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = r1.actions_
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                r1.actions_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
            L18:
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r1 = r1.actions_
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.e(r2, r1)
                return
            L1e:
                java.util.List r1 = r0.g()
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.e(r2, r1)
                return
        }

        private void ensureActionsIsMutable() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & 1
                if (r0 != 0) goto L15
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r1 = r2.actions_
                r0.<init>(r1)
                r2.actions_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 1
                r2.bitField0_ = r0
            L15:
                return
        }

        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder> getActionsFieldBuilder() {
                r5 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder> r0 = r5.actionsBuilder_
                if (r0 != 0) goto L20
                com.google.protobuf.z0 r0 = new com.google.protobuf.z0
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r1 = r5.actions_
                int r2 = r5.bitField0_
                r3 = 1
                r2 = r2 & r3
                if (r2 == 0) goto Lf
                goto L10
            Lf:
                r3 = 0
            L10:
                com.google.protobuf.I$c r2 = r5.getParentForChildren()
                boolean r4 = r5.isClean()
                r0.<init>(r1, r3, r2, r4)
                r5.actionsBuilder_ = r0
                r0 = 0
                r5.actions_ = r0
            L20:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder> r5 = r5.actionsBuilder_
                return r5
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultHandlerDialogProtobuf_descriptor
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder addActions(int r2, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder> r0 = r1.actionsBuilder_
                if (r0 != 0) goto L14
                r1.ensureActionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = r1.actions_
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r3 = r3.build()
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r3 = r3.build()
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder addActions(int r2, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder> r0 = r1.actionsBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureActionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = r1.actions_
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder addActions(com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder> r0 = r1.actionsBuilder_
                if (r0 != 0) goto L14
                r1.ensureActionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = r1.actions_
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r2 = r2.build()
                r0.add(r2)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r2 = r2.build()
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder addActions(com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder> r0 = r1.actionsBuilder_
                if (r0 != 0) goto L13
                r2.getClass()
                r1.ensureActionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = r1.actions_
                r0.add(r2)
                r1.onChanged()
                return r1
            L13:
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder addActionsBuilder() {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getActionsFieldBuilder()
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.d(r0)
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder addActionsBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getActionsFieldBuilder()
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.c(r2, r0)
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder addAllActions(java.lang.Iterable<? extends com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder> r0 = r1.actionsBuilder_
                if (r0 != 0) goto L10
                r1.ensureActionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = r1.actions_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
            L10:
                r0.b(r2)
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf
                r0.<init>(r2)
                r2.buildPartialRepeatedFields(r0)
                int r1 = r2.bitField0_
                if (r1 == 0) goto Lf
                r2.buildPartial0(r0)
            Lf:
                r2.onBuilt()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder clear() {
                r2 = this;
                super.clear()
                r0 = 0
                r2.bitField0_ = r0
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder> r0 = r2.actionsBuilder_
                if (r0 != 0) goto Lf
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r2.actions_ = r0
                goto L15
            Lf:
                r1 = 0
                r2.actions_ = r1
                r0.h()
            L15:
                int r0 = r2.bitField0_
                r0 = r0 & (-2)
                r2.bitField0_ = r0
                java.lang.String r0 = ""
                r2.localizedTitle_ = r0
                r2.localizedMessage_ = r0
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder clearActions() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder> r0 = r1.actionsBuilder_
                if (r0 != 0) goto L12
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.actions_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
            L12:
                r0.h()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder clearLocalizedMessage() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getLocalizedMessage()
                r1.localizedMessage_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder clearLocalizedTitle() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getLocalizedTitle()
                r1.localizedTitle_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf getActions(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder> r0 = r1.actionsBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r1 = r1.actions_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf) r1
                return r1
            Ld:
                r1 = 0
                com.google.protobuf.a r1 = r0.m(r2, r1)
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder getActionsBuilder(int r1) {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getActionsFieldBuilder()
                com.google.protobuf.a$a r0 = r0.k(r1)
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder) r0
                return r0
        }

        public java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder> getActionsBuilderList() {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getActionsFieldBuilder()
                com.google.protobuf.z0$a r0 = r0.l()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public int getActionsCount() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder> r0 = r1.actionsBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r1 = r1.actions_
                int r1 = r1.size()
                return r1
            Lb:
                java.util.List<MType extends com.google.protobuf.a> r1 = r0.f56488b
                int r1 = r1.size()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> getActionsList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder> r0 = r1.actionsBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r1 = r1.actions_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
            Lb:
                com.google.protobuf.z0$b r1 = r0.n()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder getActionsOrBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder> r0 = r1.actionsBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r1 = r1.actions_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder) r1
                return r1
            Ld:
                com.google.protobuf.j0 r1 = r0.o(r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public java.util.List<? extends com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder> getActionsOrBuilderList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder> r0 = r1.actionsBuilder_
                if (r0 == 0) goto L9
                com.google.protobuf.z0$c r1 = r0.p()
                return r1
            L9:
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r1 = r1.actions_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultHandlerDialogProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public java.lang.String getLocalizedMessage() {
                r2 = this;
                java.lang.Object r0 = r2.localizedMessage_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.localizedMessage_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getLocalizedMessageBytes() {
                r2 = this;
                java.lang.Object r0 = r2.localizedMessage_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.localizedMessage_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public java.lang.String getLocalizedTitle() {
                r2 = this;
                java.lang.Object r0 = r2.localizedTitle_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.localizedTitle_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getLocalizedTitleBytes() {
                r2 = this;
                java.lang.Object r0 = r2.localizedTitle_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.localizedTitle_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public boolean hasLocalizedMessage() {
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

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public boolean hasLocalizedTitle() {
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
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultHandlerDialogProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r3 = this;
                r0 = 0
                r1 = r0
            L2:
                int r2 = r3.getActionsCount()
                if (r1 >= r2) goto L16
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r2 = r3.getActions(r1)
                boolean r2 = r2.isInitialized()
                if (r2 != 0) goto L13
                return r0
            L13:
                int r1 = r1 + 1
                goto L2
            L16:
                r3 = 1
                return r3
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r3) {
                r2 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.getDefaultInstance()
                if (r3 != r0) goto L7
                return r2
            L7:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder> r0 = r2.actionsBuilder_
                if (r0 != 0) goto L3a
                java.util.List r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.a(r3)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L77
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = r2.actions_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L2a
                java.util.List r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.a(r3)
                r2.actions_ = r0
                int r0 = r2.bitField0_
                r0 = r0 & (-2)
                r2.bitField0_ = r0
                goto L36
            L2a:
                r2.ensureActionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = r2.actions_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.a(r3)
                r0.addAll(r1)
            L36:
                r2.onChanged()
                goto L77
            L3a:
                java.util.List r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.a(r3)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L77
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder> r0 = r2.actionsBuilder_
                java.util.List<MType extends com.google.protobuf.a> r0 = r0.f56488b
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L6e
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder> r0 = r2.actionsBuilder_
                r1 = 0
                r0.f56487a = r1
                r2.actionsBuilder_ = r1
                java.util.List r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.a(r3)
                r2.actions_ = r0
                int r0 = r2.bitField0_
                r0 = r0 & (-2)
                r2.bitField0_ = r0
                boolean r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.access$000()
                if (r0 == 0) goto L6b
                com.google.protobuf.z0 r1 = r2.getActionsFieldBuilder()
            L6b:
                r2.actionsBuilder_ = r1
                goto L77
            L6e:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder> r0 = r2.actionsBuilder_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.a(r3)
                r0.b(r1)
            L77:
                boolean r0 = r3.hasLocalizedTitle()
                if (r0 == 0) goto L8c
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.d(r3)
                r2.localizedTitle_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 2
                r2.bitField0_ = r0
                r2.onChanged()
            L8c:
                boolean r0 = r3.hasLocalizedMessage()
                if (r0 == 0) goto La1
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.c(r3)
                r2.localizedMessage_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 4
                r2.bitField0_ = r0
                r2.onChanged()
            La1:
                com.google.protobuf.M0 r3 = r3.getUnknownFields()
                r2.mergeUnknownFields(r3)
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r2 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf) r2
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r5, com.google.protobuf.C4919x r6) throws java.io.IOException {
                r4 = this;
                r6.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto L61
                int r1 = r5.F()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r2 = 1
                if (r1 == 0) goto L1f
                r3 = 10
                if (r1 == r3) goto L3f
                r3 = 18
                if (r1 == r3) goto L32
                r3 = 26
                if (r1 == r3) goto L25
                boolean r1 = super.parseUnknownField(r5, r6, r1)     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                if (r1 != 0) goto L4
            L1f:
                r0 = r2
                goto L4
            L21:
                r5 = move-exception
                goto L5d
            L23:
                r5 = move-exception
                goto L58
            L25:
                com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r4.localizedMessage_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r1 = r1 | 4
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                goto L4
            L32:
                com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r4.localizedTitle_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r1 = r1 | 2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                goto L4
            L3f:
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r1 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.PARSER     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                com.google.protobuf.g0 r1 = r5.v(r1, r6)     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf) r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder> r2 = r4.actionsBuilder_     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                if (r2 != 0) goto L54
                r4.ensureActionsIsMutable()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r2 = r4.actions_     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r2.add(r1)     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                goto L4
            L54:
                r2.f(r1)     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                goto L4
            L58:
                java.io.IOException r5 = r5.i()     // Catch: java.lang.Throwable -> L21
                throw r5     // Catch: java.lang.Throwable -> L21
            L5d:
                r4.onChanged()
                throw r5
            L61:
                r4.onChanged()
                return r4
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder removeActions(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder> r0 = r1.actionsBuilder_
                if (r0 != 0) goto L10
                r1.ensureActionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = r1.actions_
                r0.remove(r2)
                r1.onChanged()
                return r1
            L10:
                r0.s(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder setActions(int r2, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder> r0 = r1.actionsBuilder_
                if (r0 != 0) goto L14
                r1.ensureActionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = r1.actions_
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r3 = r3.build()
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r3 = r3.build()
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder setActions(int r2, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder> r0 = r1.actionsBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureActionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = r1.actions_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.t(r2, r3)
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder setLocalizedMessage(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.localizedMessage_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder setLocalizedMessageBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.localizedMessage_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder setLocalizedTitle(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.localizedTitle_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder setLocalizedTitleBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.localizedTitle_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.PARSER = r0
            return
    }

    private SendCommandResultHandlerDialogProtobuf() {
            r2 = this;
            r2.<init>()
            java.lang.String r0 = ""
            r2.localizedTitle_ = r0
            r2.localizedMessage_ = r0
            r1 = -1
            r2.memoizedIsInitialized = r1
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r2.actions_ = r1
            r2.localizedTitle_ = r0
            r2.localizedMessage_ = r0
            return
    }

    public /* synthetic */ SendCommandResultHandlerDialogProtobuf(com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private SendCommandResultHandlerDialogProtobuf(com.google.protobuf.I.b<?> r1) {
            r0 = this;
            r0.<init>(r1)
            java.lang.String r1 = ""
            r0.localizedTitle_ = r1
            r0.localizedMessage_ = r1
            r1 = -1
            r0.memoizedIsInitialized = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.util.List a(com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0) {
            java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = r0.actions_
            return r0
    }

    public static /* synthetic */ boolean access$000() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* bridge */ /* synthetic */ int b(com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object c(com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0) {
            java.lang.Object r0 = r0.localizedMessage_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object d(com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0) {
            java.lang.Object r0 = r0.localizedTitle_
            return r0
    }

    public static /* bridge */ /* synthetic */ void e(com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0, java.util.List r1) {
            r0.actions_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void f(com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0, int r1) {
            r0.bitField0_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void g(com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0, java.lang.Object r1) {
            r0.localizedMessage_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultHandlerDialogProtobuf_descriptor
            return r0
    }

    public static /* bridge */ /* synthetic */ void h(com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0, java.lang.Object r1) {
            r0.localizedTitle_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r1) {
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf
            if (r1 != 0) goto Ld
            boolean r4 = super.equals(r5)
            return r4
        Ld:
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r5 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf) r5
            java.util.List r1 = r4.getActionsList()
            java.util.List r2 = r5.getActionsList()
            boolean r1 = r1.equals(r2)
            r2 = 0
            if (r1 != 0) goto L1f
            return r2
        L1f:
            boolean r1 = r4.hasLocalizedTitle()
            boolean r3 = r5.hasLocalizedTitle()
            if (r1 == r3) goto L2a
            return r2
        L2a:
            boolean r1 = r4.hasLocalizedTitle()
            if (r1 == 0) goto L3f
            java.lang.String r1 = r4.getLocalizedTitle()
            java.lang.String r3 = r5.getLocalizedTitle()
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L3f
            return r2
        L3f:
            boolean r1 = r4.hasLocalizedMessage()
            boolean r3 = r5.hasLocalizedMessage()
            if (r1 == r3) goto L4a
            return r2
        L4a:
            boolean r1 = r4.hasLocalizedMessage()
            if (r1 == 0) goto L5f
            java.lang.String r1 = r4.getLocalizedMessage()
            java.lang.String r3 = r5.getLocalizedMessage()
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L5f
            return r2
        L5f:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L6e
            return r2
        L6e:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf getActions(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = r0.actions_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
    public int getActionsCount() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = r0.actions_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
    public java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> getActionsList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = r0.actions_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder getActionsOrBuilder(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = r0.actions_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
    public java.util.List<? extends com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobufOrBuilder> getActionsOrBuilderList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r0 = r0.actions_
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
    public java.lang.String getLocalizedMessage() {
            r2 = this;
            java.lang.Object r0 = r2.localizedMessage_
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
            r2.localizedMessage_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getLocalizedMessageBytes() {
            r2 = this;
            java.lang.Object r0 = r2.localizedMessage_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.localizedMessage_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
    public java.lang.String getLocalizedTitle() {
            r2 = this;
            java.lang.Object r0 = r2.localizedTitle_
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
            r2.localizedTitle_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getLocalizedTitleBytes() {
            r2 = this;
            java.lang.Object r0 = r2.localizedTitle_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.localizedTitle_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.PARSER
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
            r0 = 0
            r1 = r0
        L8:
            java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r2 = r4.actions_
            int r2 = r2.size()
            r3 = 1
            if (r0 >= r2) goto L21
            java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r2 = r4.actions_
            java.lang.Object r2 = r2.get(r0)
            com.google.protobuf.g0 r2 = (com.google.protobuf.InterfaceC4889g0) r2
            int r2 = com.google.protobuf.AbstractC4896k.o(r3, r2)
            int r1 = r1 + r2
            int r0 = r0 + 1
            goto L8
        L21:
            int r0 = r4.bitField0_
            r0 = r0 & r3
            r2 = 2
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r4.localizedTitle_
            int r0 = com.google.protobuf.I.computeStringSize(r2, r0)
            int r1 = r1 + r0
        L2e:
            int r0 = r4.bitField0_
            r0 = r0 & r2
            if (r0 == 0) goto L3b
            r0 = 3
            java.lang.Object r2 = r4.localizedMessage_
            int r0 = com.google.protobuf.I.computeStringSize(r0, r2)
            int r1 = r1 + r0
        L3b:
            com.google.protobuf.M0 r0 = r4.getUnknownFields()
            int r0 = r0.getSerializedSize()
            int r0 = r0 + r1
            r4.memoizedSize = r0
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
    public boolean hasLocalizedMessage() {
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

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
    public boolean hasLocalizedTitle() {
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
            int r1 = r4.getActionsCount()
            r2 = 53
            if (r1 <= 0) goto L27
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.util.List r1 = r4.getActionsList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L27:
            boolean r1 = r4.hasLocalizedTitle()
            if (r1 == 0) goto L3d
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getLocalizedTitle()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L3d:
            boolean r1 = r4.hasLocalizedMessage()
            if (r1 == 0) goto L53
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getLocalizedMessage()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L53:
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultHandlerDialogProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder.class
            r2.c(r0, r1)
            return r2
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final boolean isInitialized() {
            r4 = this;
            byte r0 = r4.memoizedIsInitialized
            r1 = 1
            if (r0 != r1) goto L6
            return r1
        L6:
            r2 = 0
            if (r0 != 0) goto La
            return r2
        La:
            r0 = r2
        Lb:
            int r3 = r4.getActionsCount()
            if (r0 >= r3) goto L21
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf r3 = r4.getActions(r0)
            boolean r3 = r3.isInitialized()
            if (r3 != 0) goto L1e
            r4.memoizedIsInitialized = r2
            return r2
        L1e:
            int r0 = r0 + 1
            goto Lb
        L21:
            r4.memoizedIsInitialized = r1
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r4) throws java.io.IOException {
            r3 = this;
            r0 = 0
        L1:
            java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r1 = r3.actions_
            int r1 = r1.size()
            r2 = 1
            if (r0 >= r1) goto L18
            java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogActionProtobuf> r1 = r3.actions_
            java.lang.Object r1 = r1.get(r0)
            com.google.protobuf.g0 r1 = (com.google.protobuf.InterfaceC4889g0) r1
            r4.J(r2, r1)
            int r0 = r0 + 1
            goto L1
        L18:
            int r0 = r3.bitField0_
            r0 = r0 & r2
            r1 = 2
            if (r0 == 0) goto L23
            java.lang.Object r0 = r3.localizedTitle_
            com.google.protobuf.I.writeString(r4, r1, r0)
        L23:
            int r0 = r3.bitField0_
            r0 = r0 & r1
            if (r0 == 0) goto L2e
            r0 = 3
            java.lang.Object r1 = r3.localizedMessage_
            com.google.protobuf.I.writeString(r4, r0, r1)
        L2e:
            com.google.protobuf.M0 r3 = r3.getUnknownFields()
            r3.writeTo(r4)
            return
    }
}
