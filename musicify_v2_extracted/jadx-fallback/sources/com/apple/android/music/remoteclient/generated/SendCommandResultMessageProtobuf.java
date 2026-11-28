package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class SendCommandResultMessageProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder {
    public static final int COMMANDID_FIELD_NUMBER = 4;
    public static final int COMMANDRESULT_FIELD_NUMBER = 6;
    private static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf DEFAULT_INSTANCE = null;
    public static final int HANDLERRETURNSTATUSDATA_FIELD_NUMBER = 3;
    public static final int HANDLERRETURNSTATUS_FIELD_NUMBER = 2;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf> PARSER = null;
    public static final int PLAYERPATH_FIELD_NUMBER = 5;
    public static final int SENDERROR_FIELD_NUMBER = 1;
    private static final com.google.protobuf.K.h.a<java.lang.Integer, com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus> handlerReturnStatus_converter_ = null;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private volatile java.lang.Object commandID_;
    private com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf commandResult_;
    private java.util.List<com.google.protobuf.AbstractC4890h> handlerReturnStatusData_;
    private java.util.List<java.lang.Integer> handlerReturnStatus_;
    private byte memoizedIsInitialized;
    private com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf playerPath_;
    private int sendError_;



    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder {
        private int bitField0_;
        private java.lang.Object commandID_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder, com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder> commandResultBuilder_;
        private com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf commandResult_;
        private java.util.List<com.google.protobuf.AbstractC4890h> handlerReturnStatusData_;
        private java.util.List<java.lang.Integer> handlerReturnStatus_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> playerPathBuilder_;
        private com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf playerPath_;
        private int sendError_;

        private Builder() {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.sendError_ = r0
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.handlerReturnStatus_ = r0
                r1.handlerReturnStatusData_ = r0
                java.lang.String r0 = ""
                r1.commandID_ = r0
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
                r0.handlerReturnStatus_ = r1
                r0.handlerReturnStatusData_ = r1
                java.lang.String r1 = ""
                r0.commandID_ = r1
                r0.maybeForceBuilderInitialization()
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r4) {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                int r1 = r3.sendError_
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.k(r4, r1)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 8
                if (r2 == 0) goto L19
                java.lang.Object r2 = r3.commandID_
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.f(r4, r2)
                r1 = r1 | 2
            L19:
                r2 = r0 & 16
                if (r2 == 0) goto L2f
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r2 = r3.playerPathBuilder_
                if (r2 != 0) goto L24
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2 = r3.playerPath_
                goto L2a
            L24:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf) r2
            L2a:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.j(r4, r2)
                r1 = r1 | 4
            L2f:
                r0 = r0 & 32
                if (r0 == 0) goto L45
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder> r0 = r3.commandResultBuilder_
                if (r0 != 0) goto L3a
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r3 = r3.commandResult_
                goto L40
            L3a:
                com.google.protobuf.a r3 = r0.b()
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r3 = (com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf) r3
            L40:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.g(r4, r3)
                r1 = r1 | 8
            L45:
                int r3 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.a(r4)
                r3 = r3 | r1
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.e(r4, r3)
                return
        }

        private void buildPartialRepeatedFields(com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r2) {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & 2
                if (r0 == 0) goto L14
                java.util.List<java.lang.Integer> r0 = r1.handlerReturnStatus_
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                r1.handlerReturnStatus_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
            L14:
                java.util.List<java.lang.Integer> r0 = r1.handlerReturnStatus_
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.i(r2, r0)
                int r0 = r1.bitField0_
                r0 = r0 & 4
                if (r0 == 0) goto L2d
                java.util.List<com.google.protobuf.h> r0 = r1.handlerReturnStatusData_
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                r1.handlerReturnStatusData_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
            L2d:
                java.util.List<com.google.protobuf.h> r1 = r1.handlerReturnStatusData_
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.h(r2, r1)
                return
        }

        private void ensureHandlerReturnStatusDataIsMutable() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & 4
                if (r0 != 0) goto L15
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<com.google.protobuf.h> r1 = r2.handlerReturnStatusData_
                r0.<init>(r1)
                r2.handlerReturnStatusData_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 4
                r2.bitField0_ = r0
            L15:
                return
        }

        private void ensureHandlerReturnStatusIsMutable() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & 2
                if (r0 != 0) goto L15
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<java.lang.Integer> r1 = r2.handlerReturnStatus_
                r0.<init>(r1)
                r2.handlerReturnStatus_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 2
                r2.bitField0_ = r0
            L15:
                return
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder, com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder> getCommandResultFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder> r0 = r4.commandResultBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r1 = r4.getCommandResult()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.commandResultBuilder_ = r0
                r0 = 0
                r4.commandResult_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder> r4 = r4.commandResultBuilder_
                return r4
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultMessageProtobuf_descriptor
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

        private void maybeForceBuilderInitialization() {
                r1 = this;
                boolean r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.access$000()
                if (r0 == 0) goto Lc
                r1.getPlayerPathFieldBuilder()
                r1.getCommandResultFieldBuilder()
            Lc:
                return
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder addAllHandlerReturnStatus(java.lang.Iterable<? extends com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus> r3) {
                r2 = this;
                r2.ensureHandlerReturnStatusIsMutable()
                java.util.Iterator r3 = r3.iterator()
            L7:
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L21
                java.lang.Object r0 = r3.next()
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus) r0
                java.util.List<java.lang.Integer> r1 = r2.handlerReturnStatus_
                int r0 = r0.getNumber()
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                r1.add(r0)
                goto L7
            L21:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder addAllHandlerReturnStatusData(java.lang.Iterable<? extends com.google.protobuf.AbstractC4890h> r2) {
                r1 = this;
                r1.ensureHandlerReturnStatusDataIsMutable()
                java.util.List<com.google.protobuf.h> r0 = r1.handlerReturnStatusData_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder addHandlerReturnStatus(com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus r2) {
                r1 = this;
                r2.getClass()
                r1.ensureHandlerReturnStatusIsMutable()
                java.util.List<java.lang.Integer> r0 = r1.handlerReturnStatus_
                int r2 = r2.getNumber()
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                r0.add(r2)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder addHandlerReturnStatusData(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.ensureHandlerReturnStatusDataIsMutable()
                java.util.List<com.google.protobuf.h> r0 = r1.handlerReturnStatusData_
                r0.add(r2)
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf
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
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder clear() {
                r2 = this;
                super.clear()
                r0 = 0
                r2.bitField0_ = r0
                r2.sendError_ = r0
                java.util.List r1 = java.util.Collections.EMPTY_LIST
                r2.handlerReturnStatus_ = r1
                r2.bitField0_ = r0
                r2.handlerReturnStatusData_ = r1
                java.lang.String r0 = ""
                r2.commandID_ = r0
                r0 = 0
                r2.playerPath_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r1 = r2.playerPathBuilder_
                if (r1 == 0) goto L1f
                r1.f55632a = r0
                r2.playerPathBuilder_ = r0
            L1f:
                r2.commandResult_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder> r1 = r2.commandResultBuilder_
                if (r1 == 0) goto L29
                r1.f55632a = r0
                r2.commandResultBuilder_ = r0
            L29:
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder clearCommandID() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getCommandID()
                r1.commandID_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-9)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder clearCommandResult() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-33)
                r2.bitField0_ = r0
                r0 = 0
                r2.commandResult_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder> r1 = r2.commandResultBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.commandResultBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder clearHandlerReturnStatus() {
                r1 = this;
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.handlerReturnStatus_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder clearHandlerReturnStatusData() {
                r1 = this;
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.handlerReturnStatusData_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder clearPlayerPath() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-17)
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

        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder clearSendError() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r0 = 0
                r1.sendError_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public java.lang.String getCommandID() {
                r2 = this;
                java.lang.Object r0 = r2.commandID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.commandID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getCommandIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.commandID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.commandID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf getCommandResult() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder> r0 = r1.commandResultBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r1 = r1.commandResult_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r1 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder getCommandResultBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 32
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getCommandResultFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder getCommandResultOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder> r0 = r1.commandResultBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r1 = r1.commandResult_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r1 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultMessageProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus getHandlerReturnStatus(int r2) {
                r1 = this;
                com.google.protobuf.K$h$a r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.l()
                java.util.List<java.lang.Integer> r1 = r1.handlerReturnStatus_
                java.lang.Object r1 = r1.get(r2)
                java.lang.Integer r1 = (java.lang.Integer) r1
                java.lang.Object r1 = r0.convert(r1)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public int getHandlerReturnStatusCount() {
                r0 = this;
                java.util.List<java.lang.Integer> r0 = r0.handlerReturnStatus_
                int r0 = r0.size()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getHandlerReturnStatusData(int r1) {
                r0 = this;
                java.util.List<com.google.protobuf.h> r0 = r0.handlerReturnStatusData_
                java.lang.Object r0 = r0.get(r1)
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public int getHandlerReturnStatusDataCount() {
                r0 = this;
                java.util.List<com.google.protobuf.h> r0 = r0.handlerReturnStatusData_
                int r0 = r0.size()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public java.util.List<com.google.protobuf.AbstractC4890h> getHandlerReturnStatusDataList() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & 4
                if (r0 == 0) goto Ld
                java.util.List<com.google.protobuf.h> r1 = r1.handlerReturnStatusData_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
            Ld:
                java.util.List<com.google.protobuf.h> r1 = r1.handlerReturnStatusData_
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus> getHandlerReturnStatusList() {
                r2 = this;
                com.google.protobuf.K$h r0 = new com.google.protobuf.K$h
                java.util.List<java.lang.Integer> r2 = r2.handlerReturnStatus_
                com.google.protobuf.K$h$a r1 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.l()
                r0.<init>(r2, r1)
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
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
                r0 = r0 | 16
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getPlayerPathFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError getSendError() {
                r0 = this;
                int r0 = r0.sendError_
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_None
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public boolean hasCommandID() {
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

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public boolean hasCommandResult() {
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

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public boolean hasPlayerPath() {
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

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
        public boolean hasSendError() {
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
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultMessageProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r1 = this;
                boolean r0 = r1.hasCommandResult()
                if (r0 == 0) goto L12
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r1 = r1.getCommandResult()
                boolean r1 = r1.isInitialized()
                if (r1 != 0) goto L12
                r1 = 0
                return r1
            L12:
                r1 = 1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder mergeCommandResult(com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder> r0 = r2.commandResultBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 32
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0 = r2.commandResult_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r1 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder r0 = r2.getCommandResultBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.commandResult_ = r3
                goto L22
            L1f:
                r0.g(r3)
            L22:
                int r3 = r2.bitField0_
                r3 = r3 | 32
                r2.bitField0_ = r3
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r3) {
                r2 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.getDefaultInstance()
                if (r3 != r0) goto L7
                return r2
            L7:
                boolean r0 = r3.hasSendError()
                if (r0 == 0) goto L14
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = r3.getSendError()
                r2.setSendError(r0)
            L14:
                java.util.List r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.d(r3)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L42
                java.util.List<java.lang.Integer> r0 = r2.handlerReturnStatus_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L33
                java.util.List r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.d(r3)
                r2.handlerReturnStatus_ = r0
                int r0 = r2.bitField0_
                r0 = r0 & (-3)
                r2.bitField0_ = r0
                goto L3f
            L33:
                r2.ensureHandlerReturnStatusIsMutable()
                java.util.List<java.lang.Integer> r0 = r2.handlerReturnStatus_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.d(r3)
                r0.addAll(r1)
            L3f:
                r2.onChanged()
            L42:
                java.util.List r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.c(r3)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L70
                java.util.List<com.google.protobuf.h> r0 = r2.handlerReturnStatusData_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L61
                java.util.List r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.c(r3)
                r2.handlerReturnStatusData_ = r0
                int r0 = r2.bitField0_
                r0 = r0 & (-5)
                r2.bitField0_ = r0
                goto L6d
            L61:
                r2.ensureHandlerReturnStatusDataIsMutable()
                java.util.List<com.google.protobuf.h> r0 = r2.handlerReturnStatusData_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.c(r3)
                r0.addAll(r1)
            L6d:
                r2.onChanged()
            L70:
                boolean r0 = r3.hasCommandID()
                if (r0 == 0) goto L85
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.b(r3)
                r2.commandID_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 8
                r2.bitField0_ = r0
                r2.onChanged()
            L85:
                boolean r0 = r3.hasPlayerPath()
                if (r0 == 0) goto L92
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r3.getPlayerPath()
                r2.mergePlayerPath(r0)
            L92:
                boolean r0 = r3.hasCommandResult()
                if (r0 == 0) goto L9f
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0 = r3.getCommandResult()
                r2.mergeCommandResult(r0)
            L9f:
                com.google.protobuf.M0 r3 = r3.getUnknownFields()
                r2.mergeUnknownFields(r3)
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r2 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf) r2
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r8, com.google.protobuf.C4919x r9) throws java.io.IOException {
                r7 = this;
                r9.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto Le0
                int r1 = r8.F()     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                r2 = 1
                if (r1 == 0) goto L30
                r3 = 8
                if (r1 == r3) goto Lbf
                r4 = 2
                r5 = 16
                if (r1 == r5) goto La2
                r6 = 18
                if (r1 == r6) goto L74
                r4 = 26
                if (r1 == r4) goto L67
                r4 = 34
                if (r1 == r4) goto L5b
                r3 = 42
                if (r1 == r3) goto L4a
                r3 = 50
                if (r1 == r3) goto L38
                boolean r1 = super.parseUnknownField(r8, r9, r1)     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                if (r1 != 0) goto L4
            L30:
                r0 = r2
                goto L4
            L32:
                r8 = move-exception
                goto Ldc
            L35:
                r8 = move-exception
                goto Ld7
            L38:
                com.google.protobuf.C0 r1 = r7.getCommandResultFieldBuilder()     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                r8.w(r1, r9)     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                int r1 = r7.bitField0_     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                r1 = r1 | 32
                r7.bitField0_ = r1     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                goto L4
            L4a:
                com.google.protobuf.C0 r1 = r7.getPlayerPathFieldBuilder()     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                r8.w(r1, r9)     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                int r1 = r7.bitField0_     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                r1 = r1 | r5
                r7.bitField0_ = r1     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                goto L4
            L5b:
                com.google.protobuf.h$h r1 = r8.m()     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                r7.commandID_ = r1     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                int r1 = r7.bitField0_     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                r1 = r1 | r3
                r7.bitField0_ = r1     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                goto L4
            L67:
                com.google.protobuf.h$h r1 = r8.m()     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                r7.ensureHandlerReturnStatusDataIsMutable()     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                java.util.List<com.google.protobuf.h> r2 = r7.handlerReturnStatusData_     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                r2.add(r1)     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                goto L4
            L74:
                int r1 = r8.x()     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                int r1 = r8.k(r1)     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
            L7c:
                int r2 = r8.e()     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                if (r2 <= 0) goto L9d
                int r2 = r8.o()     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r3 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.forNumber(r2)     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                if (r3 != 0) goto L90
                r7.mergeUnknownVarintField(r4, r2)     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                goto L7c
            L90:
                r7.ensureHandlerReturnStatusIsMutable()     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                java.util.List<java.lang.Integer> r3 = r7.handlerReturnStatus_     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                r3.add(r2)     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                goto L7c
            L9d:
                r8.j(r1)     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                goto L4
            La2:
                int r1 = r8.o()     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r2 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.forNumber(r1)     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                if (r2 != 0) goto Lb1
                r7.mergeUnknownVarintField(r4, r1)     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                goto L4
            Lb1:
                r7.ensureHandlerReturnStatusIsMutable()     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                java.util.List<java.lang.Integer> r2 = r7.handlerReturnStatus_     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                r2.add(r1)     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                goto L4
            Lbf:
                int r1 = r8.o()     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r3 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.forNumber(r1)     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                if (r3 != 0) goto Lce
                r7.mergeUnknownVarintField(r2, r1)     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                goto L4
            Lce:
                r7.sendError_ = r1     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                int r1 = r7.bitField0_     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                r1 = r1 | r2
                r7.bitField0_ = r1     // Catch: java.lang.Throwable -> L32 com.google.protobuf.L -> L35
                goto L4
            Ld7:
                java.io.IOException r8 = r8.i()     // Catch: java.lang.Throwable -> L32
                throw r8     // Catch: java.lang.Throwable -> L32
            Ldc:
                r7.onChanged()
                throw r8
            Le0:
                r7.onChanged()
                return r7
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder mergePlayerPath(com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r2.playerPathBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 16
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
                r3 = r3 | 16
                r2.bitField0_ = r3
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder setCommandID(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.commandID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder setCommandIDBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.commandID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder setCommandResult(com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder> r0 = r1.commandResultBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r2 = r2.build()
                r1.commandResult_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 32
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder setCommandResult(com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder> r0 = r1.commandResultBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.commandResult_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r2 = r2 | 32
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder setHandlerReturnStatus(int r2, com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus r3) {
                r1 = this;
                r3.getClass()
                r1.ensureHandlerReturnStatusIsMutable()
                java.util.List<java.lang.Integer> r0 = r1.handlerReturnStatus_
                int r3 = r3.getNumber()
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r0.set(r2, r3)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder setHandlerReturnStatusData(int r2, com.google.protobuf.AbstractC4890h r3) {
                r1 = this;
                r3.getClass()
                r1.ensureHandlerReturnStatusDataIsMutable()
                java.util.List<com.google.protobuf.h> r0 = r1.handlerReturnStatusData_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder setPlayerPath(com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder r2) {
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
                r2 = r2 | 16
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder setPlayerPath(com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2) {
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
                r2 = r2 | 16
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder setSendError(com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError r2) {
                r1 = this;
                r2.getClass()
                int r0 = r1.bitField0_
                r0 = r0 | 1
                r1.bitField0_ = r0
                int r2 = r2.getNumber()
                r1.sendError_ = r2
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum CommandHandlerStatus extends java.lang.Enum<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus> implements com.google.protobuf.K.c {
        private static final /* synthetic */ com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus[] $VALUES = null;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus CommandHandlerStatus_AuthenticationFailure = null;
        public static final int CommandHandlerStatus_AuthenticationFailure_VALUE = 401;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus CommandHandlerStatus_CannotModifyQueueWithPlaybackTokenItems = null;
        public static final int CommandHandlerStatus_CannotModifyQueueWithPlaybackTokenItems_VALUE = 109;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus CommandHandlerStatus_CommandFailed = null;
        public static final int CommandHandlerStatus_CommandFailed_VALUE = 2;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus CommandHandlerStatus_DeviceNotFound = null;
        public static final int CommandHandlerStatus_DeviceNotFound_VALUE = 20;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus CommandHandlerStatus_InsertionPositionNotSpecified = null;
        public static final int CommandHandlerStatus_InsertionPositionNotSpecified_VALUE = 105;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus CommandHandlerStatus_InvalidInsertionPosition = null;
        public static final int CommandHandlerStatus_InvalidInsertionPosition_VALUE = 106;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus CommandHandlerStatus_MediaServicesUnavailable = null;
        public static final int CommandHandlerStatus_MediaServicesUnavailable_VALUE = 501;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus CommandHandlerStatus_NoActionableNowPlayingItem = null;
        public static final int CommandHandlerStatus_NoActionableNowPlayingItem_VALUE = 10;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus CommandHandlerStatus_NoSuchContent = null;
        public static final int CommandHandlerStatus_NoSuchContent_VALUE = 1;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus CommandHandlerStatus_QueueIsUserCurated = null;
        public static final int CommandHandlerStatus_QueueIsUserCurated_VALUE = 101;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus CommandHandlerStatus_RequestParametersOutOfBounds = null;
        public static final int CommandHandlerStatus_RequestParametersOutOfBounds_VALUE = 107;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus CommandHandlerStatus_SkipAdProhibited = null;
        public static final int CommandHandlerStatus_SkipAdProhibited_VALUE = 100;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus CommandHandlerStatus_SkipLimitReached = null;
        public static final int CommandHandlerStatus_SkipLimitReached_VALUE = 108;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus CommandHandlerStatus_SubscriptionRequiredForSharedQueue = null;
        public static final int CommandHandlerStatus_SubscriptionRequiredForSharedQueue_VALUE = 104;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus CommandHandlerStatus_Success = null;
        public static final int CommandHandlerStatus_Success_VALUE = 0;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus CommandHandlerStatus_UIKitLegacy = null;
        public static final int CommandHandlerStatus_UIKitLegacy_VALUE = 3;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus CommandHandlerStatus_UserModifiedQueueDisable = null;
        public static final int CommandHandlerStatus_UserModifiedQueueDisable_VALUE = 102;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus CommandHandlerStatus_UserQueueModificationNotSupportedForCurrentItem = null;
        public static final int CommandHandlerStatus_UserQueueModificationNotSupportedForCurrentItem_VALUE = 103;
        private static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus[] VALUES = null;
        private static final com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus> internalValueMap = null;
        private final int value;


        private static /* synthetic */ com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus[] $values() {
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r1 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_Success
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r2 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_NoSuchContent
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r3 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_CommandFailed
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r4 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_NoActionableNowPlayingItem
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r5 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_DeviceNotFound
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r6 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_UIKitLegacy
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r7 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_SkipAdProhibited
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r8 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_QueueIsUserCurated
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r9 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_UserModifiedQueueDisable
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r10 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_UserQueueModificationNotSupportedForCurrentItem
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r11 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_SubscriptionRequiredForSharedQueue
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r12 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_InsertionPositionNotSpecified
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r13 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_InvalidInsertionPosition
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r14 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_RequestParametersOutOfBounds
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r15 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_SkipLimitReached
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r16 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_CannotModifyQueueWithPlaybackTokenItems
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r17 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_AuthenticationFailure
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r18 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_MediaServicesUnavailable
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus[] r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18}
                return r0
        }

        static {
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus
                java.lang.String r1 = "CommandHandlerStatus_Success"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_Success = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus
                java.lang.String r1 = "CommandHandlerStatus_NoSuchContent"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_NoSuchContent = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus
                java.lang.String r1 = "CommandHandlerStatus_CommandFailed"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_CommandFailed = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus
                java.lang.String r1 = "CommandHandlerStatus_NoActionableNowPlayingItem"
                r2 = 3
                r3 = 10
                r0.<init>(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_NoActionableNowPlayingItem = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus
                r1 = 4
                r4 = 20
                java.lang.String r5 = "CommandHandlerStatus_DeviceNotFound"
                r0.<init>(r5, r1, r4)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_DeviceNotFound = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus
                java.lang.String r1 = "CommandHandlerStatus_UIKitLegacy"
                r4 = 5
                r0.<init>(r1, r4, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_UIKitLegacy = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus
                r1 = 6
                r2 = 100
                java.lang.String r4 = "CommandHandlerStatus_SkipAdProhibited"
                r0.<init>(r4, r1, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_SkipAdProhibited = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus
                r1 = 7
                r2 = 101(0x65, float:1.42E-43)
                java.lang.String r4 = "CommandHandlerStatus_QueueIsUserCurated"
                r0.<init>(r4, r1, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_QueueIsUserCurated = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus
                r1 = 8
                r2 = 102(0x66, float:1.43E-43)
                java.lang.String r4 = "CommandHandlerStatus_UserModifiedQueueDisable"
                r0.<init>(r4, r1, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_UserModifiedQueueDisable = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus
                r1 = 9
                r2 = 103(0x67, float:1.44E-43)
                java.lang.String r4 = "CommandHandlerStatus_UserQueueModificationNotSupportedForCurrentItem"
                r0.<init>(r4, r1, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_UserQueueModificationNotSupportedForCurrentItem = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus
                java.lang.String r1 = "CommandHandlerStatus_SubscriptionRequiredForSharedQueue"
                r2 = 104(0x68, float:1.46E-43)
                r0.<init>(r1, r3, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_SubscriptionRequiredForSharedQueue = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus
                r1 = 11
                r2 = 105(0x69, float:1.47E-43)
                java.lang.String r3 = "CommandHandlerStatus_InsertionPositionNotSpecified"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_InsertionPositionNotSpecified = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus
                r1 = 12
                r2 = 106(0x6a, float:1.49E-43)
                java.lang.String r3 = "CommandHandlerStatus_InvalidInsertionPosition"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_InvalidInsertionPosition = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus
                r1 = 13
                r2 = 107(0x6b, float:1.5E-43)
                java.lang.String r3 = "CommandHandlerStatus_RequestParametersOutOfBounds"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_RequestParametersOutOfBounds = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus
                r1 = 14
                r2 = 108(0x6c, float:1.51E-43)
                java.lang.String r3 = "CommandHandlerStatus_SkipLimitReached"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_SkipLimitReached = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus
                r1 = 15
                r2 = 109(0x6d, float:1.53E-43)
                java.lang.String r3 = "CommandHandlerStatus_CannotModifyQueueWithPlaybackTokenItems"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_CannotModifyQueueWithPlaybackTokenItems = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus
                r1 = 16
                r2 = 401(0x191, float:5.62E-43)
                java.lang.String r3 = "CommandHandlerStatus_AuthenticationFailure"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_AuthenticationFailure = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus
                r1 = 17
                r2 = 501(0x1f5, float:7.02E-43)
                java.lang.String r3 = "CommandHandlerStatus_MediaServicesUnavailable"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_MediaServicesUnavailable = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus[] r0 = $values()
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.$VALUES = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus$1 r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus$1
                r0.<init>()
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.internalValueMap = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus[] r0 = values()
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.VALUES = r0
                return
        }

        private CommandHandlerStatus(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus forNumber(int r1) {
                if (r1 == 0) goto L53
                r0 = 1
                if (r1 == r0) goto L50
                r0 = 2
                if (r1 == r0) goto L4d
                r0 = 3
                if (r1 == r0) goto L4a
                r0 = 10
                if (r1 == r0) goto L47
                r0 = 20
                if (r1 == r0) goto L44
                r0 = 401(0x191, float:5.62E-43)
                if (r1 == r0) goto L41
                r0 = 501(0x1f5, float:7.02E-43)
                if (r1 == r0) goto L3e
                switch(r1) {
                    case 100: goto L3b;
                    case 101: goto L38;
                    case 102: goto L35;
                    case 103: goto L32;
                    case 104: goto L2f;
                    case 105: goto L2c;
                    case 106: goto L29;
                    case 107: goto L26;
                    case 108: goto L23;
                    case 109: goto L20;
                    default: goto L1e;
                }
            L1e:
                r1 = 0
                return r1
            L20:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r1 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_CannotModifyQueueWithPlaybackTokenItems
                return r1
            L23:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r1 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_SkipLimitReached
                return r1
            L26:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r1 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_RequestParametersOutOfBounds
                return r1
            L29:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r1 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_InvalidInsertionPosition
                return r1
            L2c:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r1 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_InsertionPositionNotSpecified
                return r1
            L2f:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r1 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_SubscriptionRequiredForSharedQueue
                return r1
            L32:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r1 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_UserQueueModificationNotSupportedForCurrentItem
                return r1
            L35:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r1 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_UserModifiedQueueDisable
                return r1
            L38:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r1 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_QueueIsUserCurated
                return r1
            L3b:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r1 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_SkipAdProhibited
                return r1
            L3e:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r1 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_MediaServicesUnavailable
                return r1
            L41:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r1 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_AuthenticationFailure
                return r1
            L44:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r1 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_DeviceNotFound
                return r1
            L47:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r1 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_NoActionableNowPlayingItem
                return r1
            L4a:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r1 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_UIKitLegacy
                return r1
            L4d:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r1 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_CommandFailed
                return r1
            L50:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r1 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_NoSuchContent
                return r1
            L53:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r1 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.CommandHandlerStatus_Success
                return r1
        }

        public static final com.google.protobuf.C4908q.e getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.getDescriptor()
                java.util.List r0 = r0.r()
                r1 = 1
                java.lang.Object r0 = r0.get(r1)
                com.google.protobuf.q$e r0 = (com.google.protobuf.C4908q.e) r0
                return r0
        }

        public static com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus> internalGetValueMap() {
                com.google.protobuf.K$d<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.internalValueMap
                return r0
        }

        @java.lang.Deprecated
        public static com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus valueOf(int r0) {
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r0 = forNumber(r0)
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus valueOf(com.google.protobuf.C4908q.f r2) {
                com.google.protobuf.q$e r0 = r2.f56416d
                com.google.protobuf.q$e r1 = getDescriptor()
                if (r0 != r1) goto Lf
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus[] r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.VALUES
                int r2 = r2.f56413a
                r2 = r0[r2]
                return r2
            Lf:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "EnumValueDescriptor is not for this type."
                r2.<init>(r0)
                throw r2
        }

        public static com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus[] values() {
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus[] r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus[] r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus[]) r0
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

    /* JADX INFO: compiled from: MusicApp */
    public static final enum SendError extends java.lang.Enum<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError> implements com.google.protobuf.K.c {
        private static final /* synthetic */ com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError[] $VALUES = null;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError SendError_ApplicationNotFound = null;
        public static final int SendError_ApplicationNotFound_VALUE = 1;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError SendError_ApplicationNotInstalled = null;
        public static final int SendError_ApplicationNotInstalled_VALUE = 9;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError SendError_ConnectionFailed = null;
        public static final int SendError_ConnectionFailed_VALUE = 2;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError SendError_CouldNotLaunchApplication = null;
        public static final int SendError_CouldNotLaunchApplication_VALUE = 4;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError SendError_Ignored = null;
        public static final int SendError_Ignored_VALUE = 3;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError SendError_InvalidOptions = null;
        public static final int SendError_InvalidOptions_VALUE = 7;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError SendError_NoCommandHandlers = null;
        public static final int SendError_NoCommandHandlers_VALUE = 8;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError SendError_None = null;
        public static final int SendError_None_VALUE = 0;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError SendError_NotSupported = null;
        public static final int SendError_NotSupported_VALUE = 10;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError SendError_OriginDoesNotExist = null;
        public static final int SendError_OriginDoesNotExist_VALUE = 6;
        public static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError SendError_TimedOut = null;
        public static final int SendError_TimedOut_VALUE = 5;
        private static final com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError[] VALUES = null;
        private static final com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError> internalValueMap = null;
        private final int value;


        private static /* synthetic */ com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError[] $values() {
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_None
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r1 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_ApplicationNotFound
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r2 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_ConnectionFailed
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r3 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_Ignored
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r4 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_CouldNotLaunchApplication
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r5 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_TimedOut
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r6 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_OriginDoesNotExist
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r7 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_InvalidOptions
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r8 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_NoCommandHandlers
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r9 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_ApplicationNotInstalled
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r10 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_NotSupported
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError[] r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10}
                return r0
        }

        static {
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError
                java.lang.String r1 = "SendError_None"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_None = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError
                java.lang.String r1 = "SendError_ApplicationNotFound"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_ApplicationNotFound = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError
                java.lang.String r1 = "SendError_ConnectionFailed"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_ConnectionFailed = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError
                java.lang.String r1 = "SendError_Ignored"
                r2 = 3
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_Ignored = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError
                java.lang.String r1 = "SendError_CouldNotLaunchApplication"
                r2 = 4
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_CouldNotLaunchApplication = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError
                java.lang.String r1 = "SendError_TimedOut"
                r2 = 5
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_TimedOut = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError
                java.lang.String r1 = "SendError_OriginDoesNotExist"
                r2 = 6
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_OriginDoesNotExist = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError
                java.lang.String r1 = "SendError_InvalidOptions"
                r2 = 7
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_InvalidOptions = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError
                java.lang.String r1 = "SendError_NoCommandHandlers"
                r2 = 8
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_NoCommandHandlers = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError
                java.lang.String r1 = "SendError_ApplicationNotInstalled"
                r2 = 9
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_ApplicationNotInstalled = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError
                java.lang.String r1 = "SendError_NotSupported"
                r2 = 10
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_NotSupported = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError[] r0 = $values()
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.$VALUES = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError$1 r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError$1
                r0.<init>()
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.internalValueMap = r0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError[] r0 = values()
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.VALUES = r0
                return
        }

        private SendError(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError forNumber(int r0) {
                switch(r0) {
                    case 0: goto L23;
                    case 1: goto L20;
                    case 2: goto L1d;
                    case 3: goto L1a;
                    case 4: goto L17;
                    case 5: goto L14;
                    case 6: goto L11;
                    case 7: goto Le;
                    case 8: goto Lb;
                    case 9: goto L8;
                    case 10: goto L5;
                    default: goto L3;
                }
            L3:
                r0 = 0
                return r0
            L5:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_NotSupported
                return r0
            L8:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_ApplicationNotInstalled
                return r0
            Lb:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_NoCommandHandlers
                return r0
            Le:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_InvalidOptions
                return r0
            L11:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_OriginDoesNotExist
                return r0
            L14:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_TimedOut
                return r0
            L17:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_CouldNotLaunchApplication
                return r0
            L1a:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_Ignored
                return r0
            L1d:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_ConnectionFailed
                return r0
            L20:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_ApplicationNotFound
                return r0
            L23:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_None
                return r0
        }

        public static final com.google.protobuf.C4908q.e getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.getDescriptor()
                java.util.List r0 = r0.r()
                r1 = 0
                java.lang.Object r0 = r0.get(r1)
                com.google.protobuf.q$e r0 = (com.google.protobuf.C4908q.e) r0
                return r0
        }

        public static com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError> internalGetValueMap() {
                com.google.protobuf.K$d<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.internalValueMap
                return r0
        }

        @java.lang.Deprecated
        public static com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError valueOf(int r0) {
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = forNumber(r0)
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError valueOf(com.google.protobuf.C4908q.f r2) {
                com.google.protobuf.q$e r0 = r2.f56416d
                com.google.protobuf.q$e r1 = getDescriptor()
                if (r0 != r1) goto Lf
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError[] r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.VALUES
                int r2 = r2.f56413a
                r2 = r0[r2]
                return r2
            Lf:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "EnumValueDescriptor is not for this type."
                r2.<init>(r0)
                throw r2
        }

        public static com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError[] values() {
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError[] r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError[] r0 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError[]) r0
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
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.handlerReturnStatus_converter_ = r0
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$2 r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$2
            r0.<init>()
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.PARSER = r0
            return
    }

    private SendCommandResultMessageProtobuf() {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.sendError_ = r0
            java.lang.String r1 = ""
            r3.commandID_ = r1
            r2 = -1
            r3.memoizedIsInitialized = r2
            r3.sendError_ = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r3.handlerReturnStatus_ = r0
            r3.handlerReturnStatusData_ = r0
            r3.commandID_ = r1
            return
    }

    public /* synthetic */ SendCommandResultMessageProtobuf(com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private SendCommandResultMessageProtobuf(com.google.protobuf.I.b<?> r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 0
            r0.sendError_ = r1
            java.lang.String r1 = ""
            r0.commandID_ = r1
            r1 = -1
            r0.memoizedIsInitialized = r1
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* synthetic */ boolean access$000() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object b(com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0) {
            java.lang.Object r0 = r0.commandID_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.util.List c(com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0) {
            java.util.List<com.google.protobuf.h> r0 = r0.handlerReturnStatusData_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.util.List d(com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0) {
            java.util.List<java.lang.Integer> r0 = r0.handlerReturnStatus_
            return r0
    }

    public static /* bridge */ /* synthetic */ void e(com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0, int r1) {
            r0.bitField0_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void f(com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0, java.lang.Object r1) {
            r0.commandID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void g(com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0, com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r1) {
            r0.commandResult_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultMessageProtobuf_descriptor
            return r0
    }

    public static /* bridge */ /* synthetic */ void h(com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0, java.util.List r1) {
            r0.handlerReturnStatusData_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void i(com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0, java.util.List r1) {
            r0.handlerReturnStatus_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void j(com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1) {
            r0.playerPath_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void k(com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0, int r1) {
            r0.sendError_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ com.google.protobuf.K.h.a l() {
            com.google.protobuf.K$h$a<java.lang.Integer, com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.handlerReturnStatus_converter_
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r1) {
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf
            if (r1 != 0) goto Ld
            boolean r4 = super.equals(r5)
            return r4
        Ld:
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r5 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf) r5
            boolean r1 = r4.hasSendError()
            boolean r2 = r5.hasSendError()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r4.hasSendError()
            if (r1 == 0) goto L28
            int r1 = r4.sendError_
            int r2 = r5.sendError_
            if (r1 == r2) goto L28
            return r3
        L28:
            java.util.List<java.lang.Integer> r1 = r4.handlerReturnStatus_
            java.util.List<java.lang.Integer> r2 = r5.handlerReturnStatus_
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L33
            return r3
        L33:
            java.util.List r1 = r4.getHandlerReturnStatusDataList()
            java.util.List r2 = r5.getHandlerReturnStatusDataList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L42
            return r3
        L42:
            boolean r1 = r4.hasCommandID()
            boolean r2 = r5.hasCommandID()
            if (r1 == r2) goto L4d
            return r3
        L4d:
            boolean r1 = r4.hasCommandID()
            if (r1 == 0) goto L62
            java.lang.String r1 = r4.getCommandID()
            java.lang.String r2 = r5.getCommandID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L62
            return r3
        L62:
            boolean r1 = r4.hasPlayerPath()
            boolean r2 = r5.hasPlayerPath()
            if (r1 == r2) goto L6d
            return r3
        L6d:
            boolean r1 = r4.hasPlayerPath()
            if (r1 == 0) goto L82
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = r4.getPlayerPath()
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2 = r5.getPlayerPath()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L82
            return r3
        L82:
            boolean r1 = r4.hasCommandResult()
            boolean r2 = r5.hasCommandResult()
            if (r1 == r2) goto L8d
            return r3
        L8d:
            boolean r1 = r4.hasCommandResult()
            if (r1 == 0) goto La2
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r1 = r4.getCommandResult()
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r2 = r5.getCommandResult()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto La2
            return r3
        La2:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto Lb1
            return r3
        Lb1:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public java.lang.String getCommandID() {
            r2 = this;
            java.lang.Object r0 = r2.commandID_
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
            r2.commandID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getCommandIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.commandID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.commandID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf getCommandResult() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0 = r0.commandResult_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder getCommandResultOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0 = r0.commandResult_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus getHandlerReturnStatus(int r2) {
            r1 = this;
            com.google.protobuf.K$h$a<java.lang.Integer, com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.handlerReturnStatus_converter_
            java.util.List<java.lang.Integer> r1 = r1.handlerReturnStatus_
            java.lang.Object r1 = r1.get(r2)
            java.lang.Integer r1 = (java.lang.Integer) r1
            java.lang.Object r1 = r0.convert(r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus) r1
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public int getHandlerReturnStatusCount() {
            r0 = this;
            java.util.List<java.lang.Integer> r0 = r0.handlerReturnStatus_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getHandlerReturnStatusData(int r1) {
            r0 = this;
            java.util.List<com.google.protobuf.h> r0 = r0.handlerReturnStatusData_
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public int getHandlerReturnStatusDataCount() {
            r0 = this;
            java.util.List<com.google.protobuf.h> r0 = r0.handlerReturnStatusData_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public java.util.List<com.google.protobuf.AbstractC4890h> getHandlerReturnStatusDataList() {
            r0 = this;
            java.util.List<com.google.protobuf.h> r0 = r0.handlerReturnStatusData_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus> getHandlerReturnStatusList() {
            r2 = this;
            com.google.protobuf.K$h r0 = new com.google.protobuf.K$h
            java.util.List<java.lang.Integer> r2 = r2.handlerReturnStatus_
            com.google.protobuf.K$h$a<java.lang.Integer, com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$CommandHandlerStatus> r1 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.handlerReturnStatus_converter_
            r0.<init>(r2, r1)
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.PARSER
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf getPlayerPath() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r0.playerPath_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r0.playerPath_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError getSendError() {
            r0 = this;
            int r0 = r0.sendError_
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$SendError r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError.SendError_None
        La:
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
            r5 = this;
            int r0 = r5.memoizedSize
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            int r0 = r5.bitField0_
            r1 = 1
            r0 = r0 & r1
            r2 = 0
            if (r0 == 0) goto L14
            int r0 = r5.sendError_
            int r0 = com.google.protobuf.AbstractC4896k.f(r1, r0)
            goto L15
        L14:
            r0 = r2
        L15:
            r1 = r2
            r3 = r1
        L17:
            java.util.List<java.lang.Integer> r4 = r5.handlerReturnStatus_
            int r4 = r4.size()
            if (r1 >= r4) goto L33
            java.util.List<java.lang.Integer> r4 = r5.handlerReturnStatus_
            java.lang.Object r4 = r4.get(r1)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            int r4 = com.google.protobuf.AbstractC4896k.l(r4)
            int r3 = r3 + r4
            int r1 = r1 + 1
            goto L17
        L33:
            int r0 = r0 + r3
            java.util.List<java.lang.Integer> r1 = r5.handlerReturnStatus_
            int r1 = r1.size()
            int r1 = r1 + r0
            r0 = r2
        L3c:
            java.util.List<com.google.protobuf.h> r3 = r5.handlerReturnStatusData_
            int r3 = r3.size()
            if (r2 >= r3) goto L54
            java.util.List<com.google.protobuf.h> r3 = r5.handlerReturnStatusData_
            java.lang.Object r3 = r3.get(r2)
            com.google.protobuf.h r3 = (com.google.protobuf.AbstractC4890h) r3
            int r3 = com.google.protobuf.AbstractC4896k.d(r3)
            int r0 = r0 + r3
            int r2 = r2 + 1
            goto L3c
        L54:
            int r1 = r1 + r0
            java.util.List r0 = r5.getHandlerReturnStatusDataList()
            int r0 = r0.size()
            int r0 = r0 + r1
            int r1 = r5.bitField0_
            r1 = r1 & 2
            r2 = 4
            if (r1 == 0) goto L6c
            java.lang.Object r1 = r5.commandID_
            int r1 = com.google.protobuf.I.computeStringSize(r2, r1)
            int r0 = r0 + r1
        L6c:
            int r1 = r5.bitField0_
            r1 = r1 & r2
            if (r1 == 0) goto L7b
            r1 = 5
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2 = r5.getPlayerPath()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r2)
            int r0 = r0 + r1
        L7b:
            int r1 = r5.bitField0_
            r1 = r1 & 8
            if (r1 == 0) goto L8b
            r1 = 6
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r2 = r5.getCommandResult()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r2)
            int r0 = r0 + r1
        L8b:
            com.google.protobuf.M0 r1 = r5.getUnknownFields()
            int r1 = r1.getSerializedSize()
            int r1 = r1 + r0
            r5.memoizedSize = r1
            return r1
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public boolean hasCommandID() {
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

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public boolean hasCommandResult() {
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

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public boolean hasPlayerPath() {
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

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder
    public boolean hasSendError() {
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
            boolean r1 = r4.hasSendError()
            r2 = 53
            if (r1 == 0) goto L21
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r4.sendError_
            int r0 = r0 + r1
        L21:
            int r1 = r4.getHandlerReturnStatusCount()
            if (r1 <= 0) goto L35
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.util.List<java.lang.Integer> r1 = r4.handlerReturnStatus_
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L35:
            int r1 = r4.getHandlerReturnStatusDataCount()
            if (r1 <= 0) goto L4b
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.util.List r1 = r4.getHandlerReturnStatusDataList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L4b:
            boolean r1 = r4.hasCommandID()
            if (r1 == 0) goto L61
            r1 = 37
            r3 = 4
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getCommandID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L61:
            boolean r1 = r4.hasPlayerPath()
            if (r1 == 0) goto L77
            r1 = 37
            r3 = 5
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = r4.getPlayerPath()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L77:
            boolean r1 = r4.hasCommandResult()
            if (r1 == 0) goto L8d
            r1 = 37
            r3 = 6
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r1 = r4.getCommandResult()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L8d:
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultMessageProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder.class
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
            boolean r0 = r3.hasCommandResult()
            if (r0 == 0) goto L1d
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r0 = r3.getCommandResult()
            boolean r0 = r0.isInitialized()
            if (r0 != 0) goto L1d
            r3.memoizedIsInitialized = r2
            return r2
        L1d:
            r3.memoizedIsInitialized = r1
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r5) throws java.io.IOException {
            r4 = this;
            int r0 = r4.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            int r0 = r4.sendError_
            r5.H(r1, r0)
        Lb:
            r0 = 0
            r1 = r0
        Ld:
            java.util.List<java.lang.Integer> r2 = r4.handlerReturnStatus_
            int r2 = r2.size()
            r3 = 2
            if (r1 >= r2) goto L28
            java.util.List<java.lang.Integer> r2 = r4.handlerReturnStatus_
            java.lang.Object r2 = r2.get(r1)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r5.H(r3, r2)
            int r1 = r1 + 1
            goto Ld
        L28:
            java.util.List<com.google.protobuf.h> r1 = r4.handlerReturnStatusData_
            int r1 = r1.size()
            if (r0 >= r1) goto L3f
            java.util.List<com.google.protobuf.h> r1 = r4.handlerReturnStatusData_
            java.lang.Object r1 = r1.get(r0)
            com.google.protobuf.h r1 = (com.google.protobuf.AbstractC4890h) r1
            r2 = 3
            r5.z(r2, r1)
            int r0 = r0 + 1
            goto L28
        L3f:
            int r0 = r4.bitField0_
            r0 = r0 & r3
            r1 = 4
            if (r0 == 0) goto L4a
            java.lang.Object r0 = r4.commandID_
            com.google.protobuf.I.writeString(r5, r1, r0)
        L4a:
            int r0 = r4.bitField0_
            r0 = r0 & r1
            if (r0 == 0) goto L57
            r0 = 5
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = r4.getPlayerPath()
            r5.J(r0, r1)
        L57:
            int r0 = r4.bitField0_
            r0 = r0 & 8
            if (r0 == 0) goto L65
            r0 = 6
            com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf r1 = r4.getCommandResult()
            r5.J(r0, r1)
        L65:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            r4.writeTo(r5)
            return
    }
}
