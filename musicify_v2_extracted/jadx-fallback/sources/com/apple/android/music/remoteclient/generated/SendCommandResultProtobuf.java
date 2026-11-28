package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class SendCommandResultProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder {
    private static final com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf DEFAULT_INSTANCE = null;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf> PARSER = null;
    public static final int PLAYERPATH_FIELD_NUMBER = 1;
    public static final int SENDERRORDESCRIPTION_FIELD_NUMBER = 4;
    public static final int SENDERROR_FIELD_NUMBER = 2;
    public static final int STATUSES_FIELD_NUMBER = 3;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf playerPath_;
    private volatile java.lang.Object sendErrorDescription_;
    private int sendError_;
    private java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> statuses_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder {
        private int bitField0_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> playerPathBuilder_;
        private com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf playerPath_;
        private java.lang.Object sendErrorDescription_;
        private int sendError_;
        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder> statusesBuilder_;
        private java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> statuses_;

        private Builder() {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.sendError_ = r0
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.statuses_ = r0
                java.lang.String r0 = ""
                r1.sendErrorDescription_ = r0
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
                r0.sendError_ = r1
                java.util.List r1 = java.util.Collections.EMPTY_LIST
                r0.statuses_ = r1
                java.lang.String r1 = ""
                r0.sendErrorDescription_ = r1
                r0.maybeForceBuilderInitialization()
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r4) {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto L18
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r1 = r3.playerPathBuilder_
                if (r1 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = r3.playerPath_
                goto L13
            Ld:
                com.google.protobuf.a r1 = r1.b()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf) r1
            L13:
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.e(r4, r1)
                r1 = 1
                goto L19
            L18:
                r1 = 0
            L19:
                r2 = r0 & 2
                if (r2 == 0) goto L24
                int r2 = r3.sendError_
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.g(r4, r2)
                r1 = r1 | 2
            L24:
                r0 = r0 & 8
                if (r0 == 0) goto L2f
                java.lang.Object r3 = r3.sendErrorDescription_
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.f(r4, r3)
                r1 = r1 | 4
            L2f:
                int r3 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.a(r4)
                r3 = r3 | r1
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.d(r4, r3)
                return
        }

        private void buildPartialRepeatedFields(com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder> r0 = r1.statusesBuilder_
                if (r0 != 0) goto L1e
                int r0 = r1.bitField0_
                r0 = r0 & 4
                if (r0 == 0) goto L18
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = r1.statuses_
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                r1.statuses_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
            L18:
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r1 = r1.statuses_
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.h(r2, r1)
                return
            L1e:
                java.util.List r1 = r0.g()
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.h(r2, r1)
                return
        }

        private void ensureStatusesIsMutable() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & 4
                if (r0 != 0) goto L15
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r1 = r2.statuses_
                r0.<init>(r1)
                r2.statuses_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 4
                r2.bitField0_ = r0
            L15:
                return
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultProtobuf_descriptor
                return r0
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> getPlayerPathFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r4.playerPathBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = r4.getPlayerPath()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.playerPathBuilder_ = r0
                r0 = 0
                r4.playerPath_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r4 = r4.playerPathBuilder_
                return r4
        }

        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder> getStatusesFieldBuilder() {
                r5 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder> r0 = r5.statusesBuilder_
                if (r0 != 0) goto L21
                com.google.protobuf.z0 r0 = new com.google.protobuf.z0
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r1 = r5.statuses_
                int r2 = r5.bitField0_
                r2 = r2 & 4
                if (r2 == 0) goto L10
                r2 = 1
                goto L11
            L10:
                r2 = 0
            L11:
                com.google.protobuf.I$c r3 = r5.getParentForChildren()
                boolean r4 = r5.isClean()
                r0.<init>(r1, r2, r3, r4)
                r5.statusesBuilder_ = r0
                r0 = 0
                r5.statuses_ = r0
            L21:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder> r5 = r5.statusesBuilder_
                return r5
        }

        private void maybeForceBuilderInitialization() {
                r1 = this;
                boolean r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.access$000()
                if (r0 == 0) goto Lc
                r1.getPlayerPathFieldBuilder()
                r1.getStatusesFieldBuilder()
            Lc:
                return
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder addAllStatuses(java.lang.Iterable<? extends com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder> r0 = r1.statusesBuilder_
                if (r0 != 0) goto L10
                r1.ensureStatusesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = r1.statuses_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
            L10:
                r0.b(r2)
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder addStatuses(int r2, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder> r0 = r1.statusesBuilder_
                if (r0 != 0) goto L14
                r1.ensureStatusesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = r1.statuses_
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r3 = r3.build()
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r3 = r3.build()
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder addStatuses(int r2, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder> r0 = r1.statusesBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureStatusesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = r1.statuses_
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder addStatuses(com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder> r0 = r1.statusesBuilder_
                if (r0 != 0) goto L14
                r1.ensureStatusesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = r1.statuses_
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r2 = r2.build()
                r0.add(r2)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r2 = r2.build()
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder addStatuses(com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder> r0 = r1.statusesBuilder_
                if (r0 != 0) goto L13
                r2.getClass()
                r1.ensureStatusesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = r1.statuses_
                r0.add(r2)
                r1.onChanged()
                return r1
            L13:
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder addStatusesBuilder() {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getStatusesFieldBuilder()
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.d(r0)
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder addStatusesBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getStatusesFieldBuilder()
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.c(r2, r0)
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder) r1
                return r1
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf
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
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder clear() {
                r3 = this;
                super.clear()
                r0 = 0
                r3.bitField0_ = r0
                r1 = 0
                r3.playerPath_ = r1
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r2 = r3.playerPathBuilder_
                if (r2 == 0) goto L11
                r2.f55632a = r1
                r3.playerPathBuilder_ = r1
            L11:
                r3.sendError_ = r0
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder> r0 = r3.statusesBuilder_
                if (r0 != 0) goto L1c
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r3.statuses_ = r0
                goto L21
            L1c:
                r3.statuses_ = r1
                r0.h()
            L21:
                int r0 = r3.bitField0_
                r0 = r0 & (-5)
                r3.bitField0_ = r0
                java.lang.String r0 = ""
                r3.sendErrorDescription_ = r0
                return r3
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder clearPlayerPath() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-2)
                r2.bitField0_ = r0
                r0 = 0
                r2.playerPath_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r1 = r2.playerPathBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.playerPathBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder clearSendError() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
                r0 = 0
                r1.sendError_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder clearSendErrorDescription() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getSendErrorDescription()
                r1.sendErrorDescription_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-9)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder clearStatuses() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder> r0 = r1.statusesBuilder_
                if (r0 != 0) goto L12
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.statuses_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
            L12:
                r0.h()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf getPlayerPath() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.playerPathBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = r1.playerPath_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder getPlayerPathBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 1
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getPlayerPathFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.playerPathBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = r1.playerPath_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError getSendError() {
                r0 = this;
                int r0 = r0.sendError_
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_None
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public java.lang.String getSendErrorDescription() {
                r2 = this;
                java.lang.Object r0 = r2.sendErrorDescription_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.sendErrorDescription_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getSendErrorDescriptionBytes() {
                r2 = this;
                java.lang.Object r0 = r2.sendErrorDescription_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.sendErrorDescription_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf getStatuses(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder> r0 = r1.statusesBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r1 = r1.statuses_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf) r1
                return r1
            Ld:
                r1 = 0
                com.google.protobuf.a r1 = r0.m(r2, r1)
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder getStatusesBuilder(int r1) {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getStatusesFieldBuilder()
                com.google.protobuf.a$a r0 = r0.k(r1)
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder) r0
                return r0
        }

        public java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder> getStatusesBuilderList() {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getStatusesFieldBuilder()
                com.google.protobuf.z0$a r0 = r0.l()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public int getStatusesCount() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder> r0 = r1.statusesBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r1 = r1.statuses_
                int r1 = r1.size()
                return r1
            Lb:
                java.util.List<MType extends com.google.protobuf.a> r1 = r0.f56488b
                int r1 = r1.size()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> getStatusesList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder> r0 = r1.statusesBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r1 = r1.statuses_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
            Lb:
                com.google.protobuf.z0$b r1 = r0.n()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder getStatusesOrBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder> r0 = r1.statusesBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r1 = r1.statuses_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder) r1
                return r1
            Ld:
                com.google.protobuf.j0 r1 = r0.o(r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public java.util.List<? extends com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder> getStatusesOrBuilderList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder> r0 = r1.statusesBuilder_
                if (r0 == 0) goto L9
                com.google.protobuf.z0$c r1 = r0.p()
                return r1
            L9:
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r1 = r1.statuses_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public boolean hasPlayerPath() {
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

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public boolean hasSendError() {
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

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public boolean hasSendErrorDescription() {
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

        @Override // com.google.protobuf.I.b
        public com.google.protobuf.I.f internalGetFieldAccessorTable() {
                r2 = this;
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r3 = this;
                r0 = 0
                r1 = r0
            L2:
                int r2 = r3.getStatusesCount()
                if (r1 >= r2) goto L16
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r2 = r3.getStatuses(r1)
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

        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r3) {
                r2 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.getDefaultInstance()
                if (r3 != r0) goto L7
                return r2
            L7:
                boolean r0 = r3.hasPlayerPath()
                if (r0 == 0) goto L14
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r3.getPlayerPath()
                r2.mergePlayerPath(r0)
            L14:
                boolean r0 = r3.hasSendError()
                if (r0 == 0) goto L21
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = r3.getSendError()
                r2.setSendError(r0)
            L21:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder> r0 = r2.statusesBuilder_
                if (r0 != 0) goto L54
                java.util.List r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.c(r3)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L91
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = r2.statuses_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L44
                java.util.List r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.c(r3)
                r2.statuses_ = r0
                int r0 = r2.bitField0_
                r0 = r0 & (-5)
                r2.bitField0_ = r0
                goto L50
            L44:
                r2.ensureStatusesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = r2.statuses_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.c(r3)
                r0.addAll(r1)
            L50:
                r2.onChanged()
                goto L91
            L54:
                java.util.List r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.c(r3)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L91
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder> r0 = r2.statusesBuilder_
                java.util.List<MType extends com.google.protobuf.a> r0 = r0.f56488b
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L88
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder> r0 = r2.statusesBuilder_
                r1 = 0
                r0.f56487a = r1
                r2.statusesBuilder_ = r1
                java.util.List r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.c(r3)
                r2.statuses_ = r0
                int r0 = r2.bitField0_
                r0 = r0 & (-5)
                r2.bitField0_ = r0
                boolean r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.access$100()
                if (r0 == 0) goto L85
                com.google.protobuf.z0 r1 = r2.getStatusesFieldBuilder()
            L85:
                r2.statusesBuilder_ = r1
                goto L91
            L88:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder> r0 = r2.statusesBuilder_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.c(r3)
                r0.b(r1)
            L91:
                boolean r0 = r3.hasSendErrorDescription()
                if (r0 == 0) goto La6
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.b(r3)
                r2.sendErrorDescription_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 8
                r2.bitField0_ = r0
                r2.onChanged()
            La6:
                com.google.protobuf.M0 r3 = r3.getUnknownFields()
                r2.mergeUnknownFields(r3)
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r2 = (com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf) r2
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r5, com.google.protobuf.C4919x r6) throws java.io.IOException {
                r4 = this;
                r6.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto L80
                int r1 = r5.F()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r2 = 1
                if (r1 == 0) goto L23
                r3 = 10
                if (r1 == r3) goto L66
                r3 = 16
                if (r1 == r3) goto L4f
                r3 = 26
                if (r1 == r3) goto L36
                r3 = 34
                if (r1 == r3) goto L29
                boolean r1 = super.parseUnknownField(r5, r6, r1)     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                if (r1 != 0) goto L4
            L23:
                r0 = r2
                goto L4
            L25:
                r5 = move-exception
                goto L7c
            L27:
                r5 = move-exception
                goto L77
            L29:
                com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r4.sendErrorDescription_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r1 = r1 | 8
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                goto L4
            L36:
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r1 = com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.PARSER     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                com.google.protobuf.g0 r1 = r5.v(r1, r6)     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf) r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder> r2 = r4.statusesBuilder_     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                if (r2 != 0) goto L4b
                r4.ensureStatusesIsMutable()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r2 = r4.statuses_     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r2.add(r1)     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                goto L4
            L4b:
                r2.f(r1)     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                goto L4
            L4f:
                int r1 = r5.o()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r2 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.forNumber(r1)     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r3 = 2
                if (r2 != 0) goto L5e
                r4.mergeUnknownVarintField(r3, r1)     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                goto L4
            L5e:
                r4.sendError_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r1 = r1 | r3
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                goto L4
            L66:
                com.google.protobuf.C0 r1 = r4.getPlayerPathFieldBuilder()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r1 = r1 | r2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                goto L4
            L77:
                java.io.IOException r5 = r5.i()     // Catch: java.lang.Throwable -> L25
                throw r5     // Catch: java.lang.Throwable -> L25
            L7c:
                r4.onChanged()
                throw r5
            L80:
                r4.onChanged()
                return r4
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder mergePlayerPath(com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r2.playerPathBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 1
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r2.playerPath_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r2.getPlayerPathBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.playerPath_ = r3
                goto L22
            L1f:
                r0.g(r3)
            L22:
                int r3 = r2.bitField0_
                r3 = r3 | 1
                r2.bitField0_ = r3
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder removeStatuses(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder> r0 = r1.statusesBuilder_
                if (r0 != 0) goto L10
                r1.ensureStatusesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = r1.statuses_
                r0.remove(r2)
                r1.onChanged()
                return r1
            L10:
                r0.s(r2)
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder setPlayerPath(com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.playerPathBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2 = r2.build()
                r1.playerPath_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 1
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder setPlayerPath(com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.playerPathBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.playerPath_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r2 = r2 | 1
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder setSendError(com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError r2) {
                r1 = this;
                r2.getClass()
                int r0 = r1.bitField0_
                r0 = r0 | 2
                r1.bitField0_ = r0
                int r2 = r2.getNumber()
                r1.sendError_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder setSendErrorDescription(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.sendErrorDescription_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder setSendErrorDescriptionBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.sendErrorDescription_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder setStatuses(int r2, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder> r0 = r1.statusesBuilder_
                if (r0 != 0) goto L14
                r1.ensureStatusesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = r1.statuses_
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r3 = r3.build()
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r3 = r3.build()
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder setStatuses(int r2, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder> r0 = r1.statusesBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureStatusesIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = r1.statuses_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.t(r2, r3)
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.PARSER = r0
            return
    }

    private SendCommandResultProtobuf() {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.sendError_ = r0
            java.lang.String r1 = ""
            r3.sendErrorDescription_ = r1
            r2 = -1
            r3.memoizedIsInitialized = r2
            r3.sendError_ = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r3.statuses_ = r0
            r3.sendErrorDescription_ = r1
            return
    }

    public /* synthetic */ SendCommandResultProtobuf(com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private SendCommandResultProtobuf(com.google.protobuf.I.b<?> r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 0
            r0.sendError_ = r1
            java.lang.String r1 = ""
            r0.sendErrorDescription_ = r1
            r1 = -1
            r0.memoizedIsInitialized = r1
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* synthetic */ boolean access$000() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* synthetic */ boolean access$100() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object b(com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0) {
            java.lang.Object r0 = r0.sendErrorDescription_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.util.List c(com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0) {
            java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = r0.statuses_
            return r0
    }

    public static /* bridge */ /* synthetic */ void d(com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0, int r1) {
            r0.bitField0_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void e(com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1) {
            r0.playerPath_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void f(com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0, java.lang.Object r1) {
            r0.sendErrorDescription_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void g(com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0, int r1) {
            r0.sendError_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultProtobuf_descriptor
            return r0
    }

    public static /* bridge */ /* synthetic */ void h(com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0, java.util.List r1) {
            r0.statuses_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r1) {
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf
            if (r1 != 0) goto Ld
            boolean r4 = super.equals(r5)
            return r4
        Ld:
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r5 = (com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf) r5
            boolean r1 = r4.hasPlayerPath()
            boolean r2 = r5.hasPlayerPath()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r4.hasPlayerPath()
            if (r1 == 0) goto L30
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = r4.getPlayerPath()
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2 = r5.getPlayerPath()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L30
            return r3
        L30:
            boolean r1 = r4.hasSendError()
            boolean r2 = r5.hasSendError()
            if (r1 == r2) goto L3b
            return r3
        L3b:
            boolean r1 = r4.hasSendError()
            if (r1 == 0) goto L48
            int r1 = r4.sendError_
            int r2 = r5.sendError_
            if (r1 == r2) goto L48
            return r3
        L48:
            java.util.List r1 = r4.getStatusesList()
            java.util.List r2 = r5.getStatusesList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L57
            return r3
        L57:
            boolean r1 = r4.hasSendErrorDescription()
            boolean r2 = r5.hasSendErrorDescription()
            if (r1 == r2) goto L62
            return r3
        L62:
            boolean r1 = r4.hasSendErrorDescription()
            if (r1 == 0) goto L77
            java.lang.String r1 = r4.getSendErrorDescription()
            java.lang.String r2 = r5.getSendErrorDescription()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L77
            return r3
        L77:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L86
            return r3
        L86:
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.PARSER
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf getPlayerPath() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r0.playerPath_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r0.playerPath_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError getSendError() {
            r0 = this;
            int r0 = r0.sendError_
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_None
        La:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
    public java.lang.String getSendErrorDescription() {
            r2 = this;
            java.lang.Object r0 = r2.sendErrorDescription_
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
            r2.sendErrorDescription_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getSendErrorDescriptionBytes() {
            r2 = this;
            java.lang.Object r0 = r2.sendErrorDescription_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.sendErrorDescription_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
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
            r2 = 0
            if (r0 == 0) goto L16
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r4.getPlayerPath()
            int r0 = com.google.protobuf.AbstractC4896k.o(r1, r0)
            goto L17
        L16:
            r0 = r2
        L17:
            int r1 = r4.bitField0_
            r3 = 2
            r1 = r1 & r3
            if (r1 == 0) goto L24
            int r1 = r4.sendError_
            int r1 = com.google.protobuf.AbstractC4896k.f(r3, r1)
            int r0 = r0 + r1
        L24:
            java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r1 = r4.statuses_
            int r1 = r1.size()
            if (r2 >= r1) goto L3d
            java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r1 = r4.statuses_
            java.lang.Object r1 = r1.get(r2)
            com.google.protobuf.g0 r1 = (com.google.protobuf.InterfaceC4889g0) r1
            r3 = 3
            int r1 = com.google.protobuf.AbstractC4896k.o(r3, r1)
            int r0 = r0 + r1
            int r2 = r2 + 1
            goto L24
        L3d:
            int r1 = r4.bitField0_
            r2 = 4
            r1 = r1 & r2
            if (r1 == 0) goto L4a
            java.lang.Object r1 = r4.sendErrorDescription_
            int r1 = com.google.protobuf.I.computeStringSize(r2, r1)
            int r0 = r0 + r1
        L4a:
            com.google.protobuf.M0 r1 = r4.getUnknownFields()
            int r1 = r1.getSerializedSize()
            int r1 = r1 + r0
            r4.memoizedSize = r1
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf getStatuses(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = r0.statuses_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
    public int getStatusesCount() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = r0.statuses_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
    public java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> getStatusesList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = r0.statuses_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder getStatusesOrBuilder(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = r0.statuses_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
    public java.util.List<? extends com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobufOrBuilder> getStatusesOrBuilderList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r0 = r0.statuses_
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
    public boolean hasPlayerPath() {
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

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
    public boolean hasSendError() {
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

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
    public boolean hasSendErrorDescription() {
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
            boolean r1 = r4.hasPlayerPath()
            r2 = 53
            if (r1 == 0) goto L27
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = r4.getPlayerPath()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L27:
            boolean r1 = r4.hasSendError()
            if (r1 == 0) goto L37
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r4.sendError_
            int r0 = r0 + r1
        L37:
            int r1 = r4.getStatusesCount()
            if (r1 <= 0) goto L4d
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.util.List r1 = r4.getStatusesList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L4d:
            boolean r1 = r4.hasSendErrorDescription()
            if (r1 == 0) goto L63
            r1 = 37
            r3 = 4
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getSendErrorDescription()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L63:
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder.class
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
            int r3 = r4.getStatusesCount()
            if (r0 >= r3) goto L21
            com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf r3 = r4.getStatuses(r0)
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
    public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r4) throws java.io.IOException {
            r3 = this;
            int r0 = r3.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Ld
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r3.getPlayerPath()
            r4.J(r1, r0)
        Ld:
            int r0 = r3.bitField0_
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L18
            int r0 = r3.sendError_
            r4.H(r1, r0)
        L18:
            r0 = 0
        L19:
            java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r1 = r3.statuses_
            int r1 = r1.size()
            if (r0 >= r1) goto L30
            java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultStatusProtobuf> r1 = r3.statuses_
            java.lang.Object r1 = r1.get(r0)
            com.google.protobuf.g0 r1 = (com.google.protobuf.InterfaceC4889g0) r1
            r2 = 3
            r4.J(r2, r1)
            int r0 = r0 + 1
            goto L19
        L30:
            int r0 = r3.bitField0_
            r1 = 4
            r0 = r0 & r1
            if (r0 == 0) goto L3b
            java.lang.Object r0 = r3.sendErrorDescription_
            com.google.protobuf.I.writeString(r4, r1, r0)
        L3b:
            com.google.protobuf.M0 r3 = r3.getUnknownFields()
            r3.writeTo(r4)
            return
    }
}
