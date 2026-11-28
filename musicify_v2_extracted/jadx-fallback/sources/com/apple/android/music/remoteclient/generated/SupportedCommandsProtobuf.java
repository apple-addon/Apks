package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class SupportedCommandsProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder {
    private static final com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf DEFAULT_INSTANCE = null;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf> PARSER = null;
    public static final int SUPPORTEDCOMMAND_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private byte memoizedIsInitialized;
    private java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> supportedCommand_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder {
        private int bitField0_;
        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder, com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder> supportedCommandBuilder_;
        private java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> supportedCommand_;

        private Builder() {
                r1 = this;
                r1.<init>()
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.supportedCommand_ = r0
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
                r0.supportedCommand_ = r1
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r1) {
                r0 = this;
                return
        }

        private void buildPartialRepeatedFields(com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder> r0 = r1.supportedCommandBuilder_
                if (r0 != 0) goto L1e
                int r0 = r1.bitField0_
                r0 = r0 & 1
                if (r0 == 0) goto L18
                java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = r1.supportedCommand_
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                r1.supportedCommand_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
            L18:
                java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r1 = r1.supportedCommand_
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.b(r2, r1)
                return
            L1e:
                java.util.List r1 = r0.g()
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.b(r2, r1)
                return
        }

        private void ensureSupportedCommandIsMutable() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & 1
                if (r0 != 0) goto L15
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r1 = r2.supportedCommand_
                r0.<init>(r1)
                r2.supportedCommand_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 1
                r2.bitField0_ = r0
            L15:
                return
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRSupportedCommandsProto.internal_static_SupportedCommandsProtobuf_descriptor
                return r0
        }

        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder, com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder> getSupportedCommandFieldBuilder() {
                r5 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder> r0 = r5.supportedCommandBuilder_
                if (r0 != 0) goto L20
                com.google.protobuf.z0 r0 = new com.google.protobuf.z0
                java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r1 = r5.supportedCommand_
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
                r5.supportedCommandBuilder_ = r0
                r0 = 0
                r5.supportedCommand_ = r0
            L20:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder> r5 = r5.supportedCommandBuilder_
                return r5
        }

        public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder addAllSupportedCommand(java.lang.Iterable<? extends com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder> r0 = r1.supportedCommandBuilder_
                if (r0 != 0) goto L10
                r1.ensureSupportedCommandIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = r1.supportedCommand_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
            L10:
                r0.b(r2)
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder addSupportedCommand(int r2, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder> r0 = r1.supportedCommandBuilder_
                if (r0 != 0) goto L14
                r1.ensureSupportedCommandIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = r1.supportedCommand_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r3 = r3.build()
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r3 = r3.build()
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder addSupportedCommand(int r2, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder> r0 = r1.supportedCommandBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureSupportedCommandIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = r1.supportedCommand_
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder addSupportedCommand(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder> r0 = r1.supportedCommandBuilder_
                if (r0 != 0) goto L14
                r1.ensureSupportedCommandIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = r1.supportedCommand_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r2 = r2.build()
                r0.add(r2)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r2 = r2.build()
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder addSupportedCommand(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder> r0 = r1.supportedCommandBuilder_
                if (r0 != 0) goto L13
                r2.getClass()
                r1.ensureSupportedCommandIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = r1.supportedCommand_
                r0.add(r2)
                r1.onChanged()
                return r1
            L13:
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder addSupportedCommandBuilder() {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getSupportedCommandFieldBuilder()
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.d(r0)
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder addSupportedCommandBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getSupportedCommandFieldBuilder()
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.c(r2, r0)
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder) r1
                return r1
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r0 = new com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf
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
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder clear() {
                r2 = this;
                super.clear()
                r0 = 0
                r2.bitField0_ = r0
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder> r0 = r2.supportedCommandBuilder_
                if (r0 != 0) goto Lf
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r2.supportedCommand_ = r0
                goto L15
            Lf:
                r1 = 0
                r2.supportedCommand_ = r1
                r0.h()
            L15:
                int r0 = r2.bitField0_
                r0 = r0 & (-2)
                r2.bitField0_ = r0
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder clearSupportedCommand() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder> r0 = r1.supportedCommandBuilder_
                if (r0 != 0) goto L12
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.supportedCommand_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
            L12:
                r0.h()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r0 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRSupportedCommandsProto.internal_static_SupportedCommandsProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf getSupportedCommand(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder> r0 = r1.supportedCommandBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r1 = r1.supportedCommand_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r1 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobuf) r1
                return r1
            Ld:
                r1 = 0
                com.google.protobuf.a r1 = r0.m(r2, r1)
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r1 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder getSupportedCommandBuilder(int r1) {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getSupportedCommandFieldBuilder()
                com.google.protobuf.a$a r0 = r0.k(r1)
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder) r0
                return r0
        }

        public java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder> getSupportedCommandBuilderList() {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getSupportedCommandFieldBuilder()
                com.google.protobuf.z0$a r0 = r0.l()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder
        public int getSupportedCommandCount() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder> r0 = r1.supportedCommandBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r1 = r1.supportedCommand_
                int r1 = r1.size()
                return r1
            Lb:
                java.util.List<MType extends com.google.protobuf.a> r1 = r0.f56488b
                int r1 = r1.size()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder
        public java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> getSupportedCommandList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder> r0 = r1.supportedCommandBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r1 = r1.supportedCommand_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
            Lb:
                com.google.protobuf.z0$b r1 = r0.n()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder getSupportedCommandOrBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder> r0 = r1.supportedCommandBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r1 = r1.supportedCommand_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder) r1
                return r1
            Ld:
                com.google.protobuf.j0 r1 = r0.o(r2)
                com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder
        public java.util.List<? extends com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder> getSupportedCommandOrBuilderList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder> r0 = r1.supportedCommandBuilder_
                if (r0 == 0) goto L9
                com.google.protobuf.z0$c r1 = r0.p()
                return r1
            L9:
                java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r1 = r1.supportedCommand_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
        }

        @Override // com.google.protobuf.I.b
        public com.google.protobuf.I.f internalGetFieldAccessorTable() {
                r2 = this;
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRSupportedCommandsProto.internal_static_SupportedCommandsProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf> r0 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r3 = this;
                r0 = 0
                r1 = r0
            L2:
                int r2 = r3.getSupportedCommandCount()
                if (r1 >= r2) goto L16
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r2 = r3.getSupportedCommand(r1)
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

        public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r3) {
                r2 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r0 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.getDefaultInstance()
                if (r3 != r0) goto L7
                return r2
            L7:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder> r0 = r2.supportedCommandBuilder_
                if (r0 != 0) goto L3a
                java.util.List r0 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.a(r3)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L77
                java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = r2.supportedCommand_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L2a
                java.util.List r0 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.a(r3)
                r2.supportedCommand_ = r0
                int r0 = r2.bitField0_
                r0 = r0 & (-2)
                r2.bitField0_ = r0
                goto L36
            L2a:
                r2.ensureSupportedCommandIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = r2.supportedCommand_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.a(r3)
                r0.addAll(r1)
            L36:
                r2.onChanged()
                goto L77
            L3a:
                java.util.List r0 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.a(r3)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L77
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder> r0 = r2.supportedCommandBuilder_
                java.util.List<MType extends com.google.protobuf.a> r0 = r0.f56488b
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L6e
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder> r0 = r2.supportedCommandBuilder_
                r1 = 0
                r0.f56487a = r1
                r2.supportedCommandBuilder_ = r1
                java.util.List r0 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.a(r3)
                r2.supportedCommand_ = r0
                int r0 = r2.bitField0_
                r0 = r0 & (-2)
                r2.bitField0_ = r0
                boolean r0 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.access$000()
                if (r0 == 0) goto L6b
                com.google.protobuf.z0 r1 = r2.getSupportedCommandFieldBuilder()
            L6b:
                r2.supportedCommandBuilder_ = r1
                goto L77
            L6e:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder> r0 = r2.supportedCommandBuilder_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.a(r3)
                r0.b(r1)
            L77:
                com.google.protobuf.M0 r3 = r3.getUnknownFields()
                r2.mergeUnknownFields(r3)
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r2 = (com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf) r2
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r5, com.google.protobuf.C4919x r6) throws java.io.IOException {
                r4 = this;
                r6.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto L3f
                int r1 = r5.F()     // Catch: java.lang.Throwable -> L19 com.google.protobuf.L -> L1b
                r2 = 1
                if (r1 == 0) goto L17
                r3 = 10
                if (r1 == r3) goto L1d
                boolean r1 = super.parseUnknownField(r5, r6, r1)     // Catch: java.lang.Throwable -> L19 com.google.protobuf.L -> L1b
                if (r1 != 0) goto L4
            L17:
                r0 = r2
                goto L4
            L19:
                r5 = move-exception
                goto L3b
            L1b:
                r5 = move-exception
                goto L36
            L1d:
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r1 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.PARSER     // Catch: java.lang.Throwable -> L19 com.google.protobuf.L -> L1b
                com.google.protobuf.g0 r1 = r5.v(r1, r6)     // Catch: java.lang.Throwable -> L19 com.google.protobuf.L -> L1b
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r1 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobuf) r1     // Catch: java.lang.Throwable -> L19 com.google.protobuf.L -> L1b
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder> r2 = r4.supportedCommandBuilder_     // Catch: java.lang.Throwable -> L19 com.google.protobuf.L -> L1b
                if (r2 != 0) goto L32
                r4.ensureSupportedCommandIsMutable()     // Catch: java.lang.Throwable -> L19 com.google.protobuf.L -> L1b
                java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r2 = r4.supportedCommand_     // Catch: java.lang.Throwable -> L19 com.google.protobuf.L -> L1b
                r2.add(r1)     // Catch: java.lang.Throwable -> L19 com.google.protobuf.L -> L1b
                goto L4
            L32:
                r2.f(r1)     // Catch: java.lang.Throwable -> L19 com.google.protobuf.L -> L1b
                goto L4
            L36:
                java.io.IOException r5 = r5.i()     // Catch: java.lang.Throwable -> L19
                throw r5     // Catch: java.lang.Throwable -> L19
            L3b:
                r4.onChanged()
                throw r5
            L3f:
                r4.onChanged()
                return r4
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder removeSupportedCommand(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder> r0 = r1.supportedCommandBuilder_
                if (r0 != 0) goto L10
                r1.ensureSupportedCommandIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = r1.supportedCommand_
                r0.remove(r2)
                r1.onChanged()
                return r1
            L10:
                r0.s(r2)
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder setSupportedCommand(int r2, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder> r0 = r1.supportedCommandBuilder_
                if (r0 != 0) goto L14
                r1.ensureSupportedCommandIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = r1.supportedCommand_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r3 = r3.build()
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r3 = r3.build()
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder setSupportedCommand(int r2, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder> r0 = r1.supportedCommandBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureSupportedCommandIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = r1.supportedCommand_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.t(r2, r3)
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r0 = new com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.PARSER = r0
            return
    }

    private SupportedCommandsProtobuf() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.memoizedIsInitialized = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.supportedCommand_ = r0
            return
    }

    public /* synthetic */ SupportedCommandsProtobuf(com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private SupportedCommandsProtobuf(com.google.protobuf.I.b<?> r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = -1
            r0.memoizedIsInitialized = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.util.List a(com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r0) {
            java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = r0.supportedCommand_
            return r0
    }

    public static /* synthetic */ boolean access$000() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* bridge */ /* synthetic */ void b(com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r0, java.util.List r1) {
            r0.supportedCommand_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r0 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRSupportedCommandsProto.internal_static_SupportedCommandsProtobuf_descriptor
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r0 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r1) {
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r0 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf> r0 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r1 = (com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf> r0 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r1 = (com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf> r0 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r1 = (com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf> r0 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r1 = (com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf> r0 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r1 = (com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf> r0 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r1 = (com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf> r0 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r1 = (com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf> r0 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r1 = (com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf> r0 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r1 = (com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf> r0 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r1 = (com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf> r0 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r1 = (com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf> r0 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r1 = (com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf> r0 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r4 != r3) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf
            if (r1 != 0) goto Ld
            boolean r3 = super.equals(r4)
            return r3
        Ld:
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r4 = (com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf) r4
            java.util.List r1 = r3.getSupportedCommandList()
            java.util.List r2 = r4.getSupportedCommandList()
            boolean r1 = r1.equals(r2)
            r2 = 0
            if (r1 != 0) goto L1f
            return r2
        L1f:
            com.google.protobuf.M0 r3 = r3.getUnknownFields()
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L2e
            return r2
        L2e:
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r0 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf> r0 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.PARSER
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
            java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r2 = r4.supportedCommand_
            int r2 = r2.size()
            if (r0 >= r2) goto L21
            java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r2 = r4.supportedCommand_
            java.lang.Object r2 = r2.get(r0)
            com.google.protobuf.g0 r2 = (com.google.protobuf.InterfaceC4889g0) r2
            r3 = 1
            int r2 = com.google.protobuf.AbstractC4896k.o(r3, r2)
            int r1 = r1 + r2
            int r0 = r0 + 1
            goto L8
        L21:
            com.google.protobuf.M0 r0 = r4.getUnknownFields()
            int r0 = r0.getSerializedSize()
            int r0 = r0 + r1
            r4.memoizedSize = r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf getSupportedCommand(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = r0.supportedCommand_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobuf) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder
    public int getSupportedCommandCount() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = r0.supportedCommand_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder
    public java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> getSupportedCommandList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = r0.supportedCommand_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder getSupportedCommandOrBuilder(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = r0.supportedCommand_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder r0 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder
    public java.util.List<? extends com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder> getSupportedCommandOrBuilderList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = r0.supportedCommand_
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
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
            int r1 = r4.getSupportedCommandCount()
            if (r1 <= 0) goto L27
            r1 = 37
            r2 = 1
            r3 = 53
            int r0 = H4.b.a(r0, r1, r2, r3)
            java.util.List r1 = r4.getSupportedCommandList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L27:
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRSupportedCommandsProto.internal_static_SupportedCommandsProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf> r0 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder.class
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
            int r3 = r4.getSupportedCommandCount()
            if (r0 >= r3) goto L21
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r3 = r4.getSupportedCommand(r0)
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
    public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r0 = new com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r0 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r4) throws java.io.IOException {
            r3 = this;
            r0 = 0
        L1:
            java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r1 = r3.supportedCommand_
            int r1 = r1.size()
            if (r0 >= r1) goto L18
            java.util.List<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r1 = r3.supportedCommand_
            java.lang.Object r1 = r1.get(r0)
            com.google.protobuf.g0 r1 = (com.google.protobuf.InterfaceC4889g0) r1
            r2 = 1
            r4.J(r2, r1)
            int r0 = r0 + 1
            goto L1
        L18:
            com.google.protobuf.M0 r3 = r3.getUnknownFields()
            r3.writeTo(r4)
            return
    }
}
