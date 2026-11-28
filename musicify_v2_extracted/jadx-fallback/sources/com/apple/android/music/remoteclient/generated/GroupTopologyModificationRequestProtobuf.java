package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class GroupTopologyModificationRequestProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder {
    private static final com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf DEFAULT_INSTANCE = null;
    public static final int DETAILS_FIELD_NUMBER = 1;
    public static final int FADEAUDIO_FIELD_NUMBER = 4;
    public static final int MUTEUNTILFINISHED_FIELD_NUMBER = 8;
    public static final int OUTPUTDEVICEUIDS_FIELD_NUMBER = 3;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf> PARSER = null;
    public static final int PASSWORD_FIELD_NUMBER = 5;
    public static final int SHOULDNOTPAUSEIFLASTDEVICEREMOVED_FIELD_NUMBER = 7;
    public static final int SUPPRESSERRORDIALOG_FIELD_NUMBER = 6;
    public static final int TYPE_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf details_;
    private boolean fadeAudio_;
    private byte memoizedIsInitialized;
    private boolean muteUntilFinished_;
    private com.google.protobuf.Q outputDeviceUIDs_;
    private volatile java.lang.Object password_;
    private boolean shouldNotPauseIfLastDeviceRemoved_;
    private boolean suppressErrorDialog_;
    private int type_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder {
        private int bitField0_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf, com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder, com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder> detailsBuilder_;
        private com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf details_;
        private boolean fadeAudio_;
        private boolean muteUntilFinished_;
        private com.google.protobuf.Q outputDeviceUIDs_;
        private java.lang.Object password_;
        private boolean shouldNotPauseIfLastDeviceRemoved_;
        private boolean suppressErrorDialog_;
        private int type_;

        private Builder() {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.type_ = r0
                com.google.protobuf.P r0 = com.google.protobuf.P.f55801c
                r1.outputDeviceUIDs_ = r0
                java.lang.String r0 = ""
                r1.password_ = r0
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
                com.google.protobuf.P r1 = com.google.protobuf.P.f55801c
                r0.outputDeviceUIDs_ = r1
                java.lang.String r1 = ""
                r0.password_ = r1
                r0.maybeForceBuilderInitialization()
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r4) {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto L18
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf, com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder, com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder> r1 = r3.detailsBuilder_
                if (r1 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r1 = r3.details_
                goto L13
            Ld:
                com.google.protobuf.a r1 = r1.b()
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r1 = (com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf) r1
            L13:
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.e(r4, r1)
                r1 = 1
                goto L19
            L18:
                r1 = 0
            L19:
                r2 = r0 & 2
                if (r2 == 0) goto L24
                int r2 = r3.type_
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.l(r4, r2)
                r1 = r1 | 2
            L24:
                r2 = r0 & 8
                if (r2 == 0) goto L2f
                boolean r2 = r3.fadeAudio_
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.f(r4, r2)
                r1 = r1 | 4
            L2f:
                r2 = r0 & 16
                if (r2 == 0) goto L3a
                java.lang.Object r2 = r3.password_
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.i(r4, r2)
                r1 = r1 | 8
            L3a:
                r2 = r0 & 32
                if (r2 == 0) goto L45
                boolean r2 = r3.suppressErrorDialog_
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.k(r4, r2)
                r1 = r1 | 16
            L45:
                r2 = r0 & 64
                if (r2 == 0) goto L50
                boolean r2 = r3.shouldNotPauseIfLastDeviceRemoved_
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.j(r4, r2)
                r1 = r1 | 32
            L50:
                r0 = r0 & 128(0x80, float:1.8E-43)
                if (r0 == 0) goto L5b
                boolean r3 = r3.muteUntilFinished_
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.g(r4, r3)
                r1 = r1 | 64
            L5b:
                int r3 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.a(r4)
                r3 = r3 | r1
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.d(r4, r3)
                return
        }

        private void buildPartialRepeatedFields(com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r2) {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & 4
                if (r0 == 0) goto L14
                com.google.protobuf.Q r0 = r1.outputDeviceUIDs_
                com.google.protobuf.Q r0 = r0.o()
                r1.outputDeviceUIDs_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
            L14:
                com.google.protobuf.Q r1 = r1.outputDeviceUIDs_
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.h(r2, r1)
                return
        }

        private void ensureOutputDeviceUIDsIsMutable() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & 4
                if (r0 != 0) goto L15
                com.google.protobuf.P r0 = new com.google.protobuf.P
                com.google.protobuf.Q r1 = r2.outputDeviceUIDs_
                r0.<init>(r1)
                r2.outputDeviceUIDs_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 4
                r2.bitField0_ = r0
            L15:
                return
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRRequestDetailsProto.internal_static_GroupTopologyModificationRequestProtobuf_descriptor
                return r0
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf, com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder, com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder> getDetailsFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf, com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder, com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder> r0 = r4.detailsBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r1 = r4.getDetails()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.detailsBuilder_ = r0
                r0 = 0
                r4.details_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf, com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder, com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder> r4 = r4.detailsBuilder_
                return r4
        }

        private void maybeForceBuilderInitialization() {
                r1 = this;
                boolean r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.access$000()
                if (r0 == 0) goto L9
                r1.getDetailsFieldBuilder()
            L9:
                return
        }

        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder addAllOutputDeviceUIDs(java.lang.Iterable<java.lang.String> r2) {
                r1 = this;
                r1.ensureOutputDeviceUIDsIsMutable()
                com.google.protobuf.Q r0 = r1.outputDeviceUIDs_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder addOutputDeviceUIDs(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.ensureOutputDeviceUIDsIsMutable()
                com.google.protobuf.Q r0 = r1.outputDeviceUIDs_
                r0.add(r2)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder addOutputDeviceUIDsBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.ensureOutputDeviceUIDsIsMutable()
                com.google.protobuf.Q r0 = r1.outputDeviceUIDs_
                r0.G(r2)
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r0 = new com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf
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
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder clear() {
                r3 = this;
                super.clear()
                r0 = 0
                r3.bitField0_ = r0
                r1 = 0
                r3.details_ = r1
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf, com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder, com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder> r2 = r3.detailsBuilder_
                if (r2 == 0) goto L11
                r2.f55632a = r1
                r3.detailsBuilder_ = r1
            L11:
                r3.type_ = r0
                com.google.protobuf.P r1 = com.google.protobuf.P.f55801c
                r3.outputDeviceUIDs_ = r1
                r3.bitField0_ = r0
                r3.fadeAudio_ = r0
                java.lang.String r1 = ""
                r3.password_ = r1
                r3.suppressErrorDialog_ = r0
                r3.shouldNotPauseIfLastDeviceRemoved_ = r0
                r3.muteUntilFinished_ = r0
                return r3
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder clearDetails() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-2)
                r2.bitField0_ = r0
                r0 = 0
                r2.details_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf, com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder, com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder> r1 = r2.detailsBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.detailsBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder clearFadeAudio() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-9)
                r1.bitField0_ = r0
                r0 = 0
                r1.fadeAudio_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder clearMuteUntilFinished() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-129(0xffffffffffffff7f, float:NaN))
                r1.bitField0_ = r0
                r0 = 0
                r1.muteUntilFinished_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder clearOutputDeviceUIDs() {
                r1 = this;
                com.google.protobuf.P r0 = com.google.protobuf.P.f55801c
                r1.outputDeviceUIDs_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder clearPassword() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getPassword()
                r1.password_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-17)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder clearShouldNotPauseIfLastDeviceRemoved() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-65)
                r1.bitField0_ = r0
                r0 = 0
                r1.shouldNotPauseIfLastDeviceRemoved_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder clearSuppressErrorDialog() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-33)
                r1.bitField0_ = r0
                r0 = 0
                r1.suppressErrorDialog_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder clearType() {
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
        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRRequestDetailsProto.internal_static_GroupTopologyModificationRequestProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf getDetails() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf, com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder, com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder> r0 = r1.detailsBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r1 = r1.details_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r1 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r1 = (com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder getDetailsBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 1
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getDetailsFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder getDetailsOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf, com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder, com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder> r0 = r1.detailsBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r1 = r1.details_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r1 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public boolean getFadeAudio() {
                r0 = this;
                boolean r0 = r0.fadeAudio_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public boolean getMuteUntilFinished() {
                r0 = this;
                boolean r0 = r0.muteUntilFinished_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public java.lang.String getOutputDeviceUIDs(int r1) {
                r0 = this;
                com.google.protobuf.Q r0 = r0.outputDeviceUIDs_
                java.lang.Object r0 = r0.get(r1)
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getOutputDeviceUIDsBytes(int r1) {
                r0 = this;
                com.google.protobuf.Q r0 = r0.outputDeviceUIDs_
                com.google.protobuf.h r0 = r0.t(r1)
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public int getOutputDeviceUIDsCount() {
                r0 = this;
                com.google.protobuf.Q r0 = r0.outputDeviceUIDs_
                int r0 = r0.size()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public com.google.protobuf.w0 getOutputDeviceUIDsList() {
                r0 = this;
                com.google.protobuf.Q r0 = r0.outputDeviceUIDs_
                com.google.protobuf.Q r0 = r0.o()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public /* bridge */ /* synthetic */ java.util.List getOutputDeviceUIDsList() {
                r0 = this;
                com.google.protobuf.w0 r0 = r0.getOutputDeviceUIDsList()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public java.lang.String getPassword() {
                r2 = this;
                java.lang.Object r0 = r2.password_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.password_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getPasswordBytes() {
                r2 = this;
                java.lang.Object r0 = r2.password_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.password_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public boolean getShouldNotPauseIfLastDeviceRemoved() {
                r0 = this;
                boolean r0 = r0.shouldNotPauseIfLastDeviceRemoved_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public boolean getSuppressErrorDialog() {
                r0 = this;
                boolean r0 = r0.suppressErrorDialog_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType getType() {
                r0 = this;
                int r0 = r0.type_
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType.Unknown
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public boolean hasDetails() {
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

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public boolean hasFadeAudio() {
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

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public boolean hasMuteUntilFinished() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 128(0x80, float:1.8E-43)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public boolean hasPassword() {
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

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public boolean hasShouldNotPauseIfLastDeviceRemoved() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 64
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public boolean hasSuppressErrorDialog() {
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

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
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
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRRequestDetailsProto.internal_static_GroupTopologyModificationRequestProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder mergeDetails(com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf, com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder, com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder> r0 = r2.detailsBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 1
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0 = r2.details_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r1 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r2.getDetailsBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.details_ = r3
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

        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r3) {
                r2 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.getDefaultInstance()
                if (r3 != r0) goto L7
                return r2
            L7:
                boolean r0 = r3.hasDetails()
                if (r0 == 0) goto L14
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0 = r3.getDetails()
                r2.mergeDetails(r0)
            L14:
                boolean r0 = r3.hasType()
                if (r0 == 0) goto L21
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType r0 = r3.getType()
                r2.setType(r0)
            L21:
                com.google.protobuf.Q r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.b(r3)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L4f
                com.google.protobuf.Q r0 = r2.outputDeviceUIDs_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L40
                com.google.protobuf.Q r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.b(r3)
                r2.outputDeviceUIDs_ = r0
                int r0 = r2.bitField0_
                r0 = r0 & (-5)
                r2.bitField0_ = r0
                goto L4c
            L40:
                r2.ensureOutputDeviceUIDsIsMutable()
                com.google.protobuf.Q r0 = r2.outputDeviceUIDs_
                com.google.protobuf.Q r1 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.b(r3)
                r0.addAll(r1)
            L4c:
                r2.onChanged()
            L4f:
                boolean r0 = r3.hasFadeAudio()
                if (r0 == 0) goto L5c
                boolean r0 = r3.getFadeAudio()
                r2.setFadeAudio(r0)
            L5c:
                boolean r0 = r3.hasPassword()
                if (r0 == 0) goto L71
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.c(r3)
                r2.password_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 16
                r2.bitField0_ = r0
                r2.onChanged()
            L71:
                boolean r0 = r3.hasSuppressErrorDialog()
                if (r0 == 0) goto L7e
                boolean r0 = r3.getSuppressErrorDialog()
                r2.setSuppressErrorDialog(r0)
            L7e:
                boolean r0 = r3.hasShouldNotPauseIfLastDeviceRemoved()
                if (r0 == 0) goto L8b
                boolean r0 = r3.getShouldNotPauseIfLastDeviceRemoved()
                r2.setShouldNotPauseIfLastDeviceRemoved(r0)
            L8b:
                boolean r0 = r3.hasMuteUntilFinished()
                if (r0 == 0) goto L98
                boolean r0 = r3.getMuteUntilFinished()
                r2.setMuteUntilFinished(r0)
            L98:
                com.google.protobuf.M0 r3 = r3.getUnknownFields()
                r2.mergeUnknownFields(r3)
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r2 = (com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf) r2
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r7, com.google.protobuf.C4919x r8) throws java.io.IOException {
                r6 = this;
                r8.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto Lbb
                int r1 = r7.F()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r2 = 1
                if (r1 == 0) goto L33
                r3 = 10
                if (r1 == r3) goto La0
                r3 = 16
                if (r1 == r3) goto L87
                r4 = 26
                if (r1 == r4) goto L79
                r4 = 32
                if (r1 == r4) goto L6c
                r5 = 42
                if (r1 == r5) goto L60
                r3 = 48
                if (r1 == r3) goto L54
                r3 = 56
                r4 = 64
                if (r1 == r3) goto L48
                if (r1 == r4) goto L3b
                boolean r1 = super.parseUnknownField(r7, r8, r1)     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                if (r1 != 0) goto L4
            L33:
                r0 = r2
                goto L4
            L35:
                r7 = move-exception
                goto Lb7
            L38:
                r7 = move-exception
                goto Lb2
            L3b:
                boolean r1 = r7.l()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r6.muteUntilFinished_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r1 = r1 | 128(0x80, float:1.8E-43)
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                goto L4
            L48:
                boolean r1 = r7.l()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r6.shouldNotPauseIfLastDeviceRemoved_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r1 = r1 | r4
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                goto L4
            L54:
                boolean r1 = r7.l()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r6.suppressErrorDialog_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r1 = r1 | r4
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                goto L4
            L60:
                com.google.protobuf.h$h r1 = r7.m()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r6.password_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r1 = r1 | r3
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                goto L4
            L6c:
                boolean r1 = r7.l()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r6.fadeAudio_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r1 = r1 | 8
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                goto L4
            L79:
                com.google.protobuf.h$h r1 = r7.m()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r6.ensureOutputDeviceUIDsIsMutable()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                com.google.protobuf.Q r2 = r6.outputDeviceUIDs_     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r2.G(r1)     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                goto L4
            L87:
                int r1 = r7.o()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType r2 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType.forNumber(r1)     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r3 = 2
                if (r2 != 0) goto L97
                r6.mergeUnknownVarintField(r3, r1)     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                goto L4
            L97:
                r6.type_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r1 = r1 | r3
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                goto L4
            La0:
                com.google.protobuf.C0 r1 = r6.getDetailsFieldBuilder()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r7.w(r1, r8)     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r1 = r1 | r2
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                goto L4
            Lb2:
                java.io.IOException r7 = r7.i()     // Catch: java.lang.Throwable -> L35
                throw r7     // Catch: java.lang.Throwable -> L35
            Lb7:
                r6.onChanged()
                throw r7
            Lbb:
                r6.onChanged()
                return r6
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder setDetails(com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf, com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder, com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder> r0 = r1.detailsBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r2 = r2.build()
                r1.details_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 1
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder setDetails(com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf, com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder, com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder> r0 = r1.detailsBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.details_ = r2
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

        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder setFadeAudio(boolean r1) {
                r0 = this;
                r0.fadeAudio_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder setMuteUntilFinished(boolean r1) {
                r0 = this;
                r0.muteUntilFinished_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 128(0x80, float:1.8E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder setOutputDeviceUIDs(int r2, java.lang.String r3) {
                r1 = this;
                r3.getClass()
                r1.ensureOutputDeviceUIDsIsMutable()
                com.google.protobuf.Q r0 = r1.outputDeviceUIDs_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder setPassword(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.password_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder setPasswordBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.password_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder setShouldNotPauseIfLastDeviceRemoved(boolean r1) {
                r0 = this;
                r0.shouldNotPauseIfLastDeviceRemoved_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 64
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder setSuppressErrorDialog(boolean r1) {
                r0 = this;
                r0.suppressErrorDialog_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 32
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder setType(com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType r2) {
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
        public final com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum GroupTopologyModificationRequestType extends java.lang.Enum<com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType> implements com.google.protobuf.K.c {
        private static final /* synthetic */ com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType[] $VALUES = null;
        public static final com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType Add = null;
        public static final int Add_VALUE = 1;
        public static final com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType Remove = null;
        public static final int Remove_VALUE = 2;
        public static final com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType Set = null;
        public static final int Set_VALUE = 3;
        public static final com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType Unknown = null;
        public static final int Unknown_VALUE = 0;
        private static final com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType[] VALUES = null;
        private static final com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType> internalValueMap = null;
        private final int value;


        private static /* synthetic */ com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType[] $values() {
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType.Unknown
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType r1 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType.Add
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType r2 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType.Remove
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType r3 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType.Set
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType[] r0 = new com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType[]{r0, r1, r2, r3}
                return r0
        }

        static {
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType r0 = new com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType
                java.lang.String r1 = "Unknown"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType.Unknown = r0
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType r0 = new com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType
                java.lang.String r1 = "Add"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType.Add = r0
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType r0 = new com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType
                java.lang.String r1 = "Remove"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType.Remove = r0
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType r0 = new com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType
                java.lang.String r1 = "Set"
                r2 = 3
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType.Set = r0
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType[] r0 = $values()
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType.$VALUES = r0
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType$1 r0 = new com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType$1
                r0.<init>()
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType.internalValueMap = r0
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType[] r0 = values()
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType.VALUES = r0
                return
        }

        private GroupTopologyModificationRequestType(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType forNumber(int r1) {
                if (r1 == 0) goto L16
                r0 = 1
                if (r1 == r0) goto L13
                r0 = 2
                if (r1 == r0) goto L10
                r0 = 3
                if (r1 == r0) goto Ld
                r1 = 0
                return r1
            Ld:
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType r1 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType.Set
                return r1
            L10:
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType r1 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType.Remove
                return r1
            L13:
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType r1 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType.Add
                return r1
            L16:
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType r1 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType.Unknown
                return r1
        }

        public static final com.google.protobuf.C4908q.e getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.getDescriptor()
                java.util.List r0 = r0.r()
                r1 = 0
                java.lang.Object r0 = r0.get(r1)
                com.google.protobuf.q$e r0 = (com.google.protobuf.C4908q.e) r0
                return r0
        }

        public static com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType> internalGetValueMap() {
                com.google.protobuf.K$d<com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType> r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType.internalValueMap
                return r0
        }

        @java.lang.Deprecated
        public static com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType valueOf(int r0) {
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType r0 = forNumber(r0)
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType valueOf(com.google.protobuf.C4908q.f r2) {
                com.google.protobuf.q$e r0 = r2.f56416d
                com.google.protobuf.q$e r1 = getDescriptor()
                if (r0 != r1) goto Lf
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType[] r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType.VALUES
                int r2 = r2.f56413a
                r2 = r0[r2]
                return r2
            Lf:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "EnumValueDescriptor is not for this type."
                r2.<init>(r0)
                throw r2
        }

        public static com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType> r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType r1 = (com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType[] values() {
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType[] r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType[] r0 = (com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType[]) r0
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
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r0 = new com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.PARSER = r0
            return
    }

    private GroupTopologyModificationRequestProtobuf() {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.type_ = r0
            r3.fadeAudio_ = r0
            java.lang.String r1 = ""
            r3.password_ = r1
            r3.suppressErrorDialog_ = r0
            r3.shouldNotPauseIfLastDeviceRemoved_ = r0
            r3.muteUntilFinished_ = r0
            r2 = -1
            r3.memoizedIsInitialized = r2
            r3.type_ = r0
            com.google.protobuf.P r0 = com.google.protobuf.P.f55801c
            r3.outputDeviceUIDs_ = r0
            r3.password_ = r1
            return
    }

    public /* synthetic */ GroupTopologyModificationRequestProtobuf(com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private GroupTopologyModificationRequestProtobuf(com.google.protobuf.I.b<?> r2) {
            r1 = this;
            r1.<init>(r2)
            r2 = 0
            r1.type_ = r2
            r1.fadeAudio_ = r2
            java.lang.String r0 = ""
            r1.password_ = r0
            r1.suppressErrorDialog_ = r2
            r1.shouldNotPauseIfLastDeviceRemoved_ = r2
            r1.muteUntilFinished_ = r2
            r2 = -1
            r1.memoizedIsInitialized = r2
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* synthetic */ boolean access$000() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* bridge */ /* synthetic */ com.google.protobuf.Q b(com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r0) {
            com.google.protobuf.Q r0 = r0.outputDeviceUIDs_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object c(com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r0) {
            java.lang.Object r0 = r0.password_
            return r0
    }

    public static /* bridge */ /* synthetic */ void d(com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r0, int r1) {
            r0.bitField0_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void e(com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r0, com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r1) {
            r0.details_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void f(com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r0, boolean r1) {
            r0.fadeAudio_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void g(com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r0, boolean r1) {
            r0.muteUntilFinished_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRRequestDetailsProto.internal_static_GroupTopologyModificationRequestProtobuf_descriptor
            return r0
    }

    public static /* bridge */ /* synthetic */ void h(com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r0, com.google.protobuf.Q r1) {
            r0.outputDeviceUIDs_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void i(com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r0, java.lang.Object r1) {
            r0.password_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void j(com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r0, boolean r1) {
            r0.shouldNotPauseIfLastDeviceRemoved_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void k(com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r0, boolean r1) {
            r0.suppressErrorDialog_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void l(com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r0, int r1) {
            r0.type_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r1) {
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r1 = (com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r1 = (com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r1 = (com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r1 = (com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r1 = (com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r1 = (com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r1 = (com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r1 = (com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r1 = (com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r1 = (com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r1 = (com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r1 = (com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf
            if (r1 != 0) goto Ld
            boolean r4 = super.equals(r5)
            return r4
        Ld:
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r5 = (com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf) r5
            boolean r1 = r4.hasDetails()
            boolean r2 = r5.hasDetails()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r4.hasDetails()
            if (r1 == 0) goto L30
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r1 = r4.getDetails()
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r2 = r5.getDetails()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L30
            return r3
        L30:
            boolean r1 = r4.hasType()
            boolean r2 = r5.hasType()
            if (r1 == r2) goto L3b
            return r3
        L3b:
            boolean r1 = r4.hasType()
            if (r1 == 0) goto L48
            int r1 = r4.type_
            int r2 = r5.type_
            if (r1 == r2) goto L48
            return r3
        L48:
            com.google.protobuf.w0 r1 = r4.getOutputDeviceUIDsList()
            com.google.protobuf.w0 r2 = r5.getOutputDeviceUIDsList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L57
            return r3
        L57:
            boolean r1 = r4.hasFadeAudio()
            boolean r2 = r5.hasFadeAudio()
            if (r1 == r2) goto L62
            return r3
        L62:
            boolean r1 = r4.hasFadeAudio()
            if (r1 == 0) goto L73
            boolean r1 = r4.getFadeAudio()
            boolean r2 = r5.getFadeAudio()
            if (r1 == r2) goto L73
            return r3
        L73:
            boolean r1 = r4.hasPassword()
            boolean r2 = r5.hasPassword()
            if (r1 == r2) goto L7e
            return r3
        L7e:
            boolean r1 = r4.hasPassword()
            if (r1 == 0) goto L93
            java.lang.String r1 = r4.getPassword()
            java.lang.String r2 = r5.getPassword()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L93
            return r3
        L93:
            boolean r1 = r4.hasSuppressErrorDialog()
            boolean r2 = r5.hasSuppressErrorDialog()
            if (r1 == r2) goto L9e
            return r3
        L9e:
            boolean r1 = r4.hasSuppressErrorDialog()
            if (r1 == 0) goto Laf
            boolean r1 = r4.getSuppressErrorDialog()
            boolean r2 = r5.getSuppressErrorDialog()
            if (r1 == r2) goto Laf
            return r3
        Laf:
            boolean r1 = r4.hasShouldNotPauseIfLastDeviceRemoved()
            boolean r2 = r5.hasShouldNotPauseIfLastDeviceRemoved()
            if (r1 == r2) goto Lba
            return r3
        Lba:
            boolean r1 = r4.hasShouldNotPauseIfLastDeviceRemoved()
            if (r1 == 0) goto Lcb
            boolean r1 = r4.getShouldNotPauseIfLastDeviceRemoved()
            boolean r2 = r5.getShouldNotPauseIfLastDeviceRemoved()
            if (r1 == r2) goto Lcb
            return r3
        Lcb:
            boolean r1 = r4.hasMuteUntilFinished()
            boolean r2 = r5.hasMuteUntilFinished()
            if (r1 == r2) goto Ld6
            return r3
        Ld6:
            boolean r1 = r4.hasMuteUntilFinished()
            if (r1 == 0) goto Le7
            boolean r1 = r4.getMuteUntilFinished()
            boolean r2 = r5.getMuteUntilFinished()
            if (r1 == r2) goto Le7
            return r3
        Le7:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto Lf6
            return r3
        Lf6:
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf getDetails() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0 = r0.details_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder getDetailsOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0 = r0.details_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public boolean getFadeAudio() {
            r0 = this;
            boolean r0 = r0.fadeAudio_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public boolean getMuteUntilFinished() {
            r0 = this;
            boolean r0 = r0.muteUntilFinished_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public java.lang.String getOutputDeviceUIDs(int r1) {
            r0 = this;
            com.google.protobuf.Q r0 = r0.outputDeviceUIDs_
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getOutputDeviceUIDsBytes(int r1) {
            r0 = this;
            com.google.protobuf.Q r0 = r0.outputDeviceUIDs_
            com.google.protobuf.h r0 = r0.t(r1)
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public int getOutputDeviceUIDsCount() {
            r0 = this;
            com.google.protobuf.Q r0 = r0.outputDeviceUIDs_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public com.google.protobuf.w0 getOutputDeviceUIDsList() {
            r0 = this;
            com.google.protobuf.Q r0 = r0.outputDeviceUIDs_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public /* bridge */ /* synthetic */ java.util.List getOutputDeviceUIDsList() {
            r0 = this;
            com.google.protobuf.w0 r0 = r0.getOutputDeviceUIDsList()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.PARSER
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public java.lang.String getPassword() {
            r2 = this;
            java.lang.Object r0 = r2.password_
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
            r2.password_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getPasswordBytes() {
            r2 = this;
            java.lang.Object r0 = r2.password_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.password_ = r0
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
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0 = r4.getDetails()
            int r0 = com.google.protobuf.AbstractC4896k.o(r1, r0)
            goto L17
        L16:
            r0 = r2
        L17:
            int r1 = r4.bitField0_
            r3 = 2
            r1 = r1 & r3
            if (r1 == 0) goto L24
            int r1 = r4.type_
            int r1 = com.google.protobuf.AbstractC4896k.f(r3, r1)
            int r0 = r0 + r1
        L24:
            r1 = r2
        L25:
            com.google.protobuf.Q r3 = r4.outputDeviceUIDs_
            int r3 = r3.size()
            if (r2 >= r3) goto L3b
            com.google.protobuf.Q r3 = r4.outputDeviceUIDs_
            java.lang.Object r3 = r3.C(r2)
            int r3 = com.google.protobuf.I.computeStringSizeNoTag(r3)
            int r1 = r1 + r3
            int r2 = r2 + 1
            goto L25
        L3b:
            int r0 = r0 + r1
            com.google.protobuf.w0 r1 = r4.getOutputDeviceUIDsList()
            int r1 = r1.size()
            int r1 = r1 + r0
            int r0 = r4.bitField0_
            r2 = 4
            r0 = r0 & r2
            if (r0 == 0) goto L50
            int r0 = com.google.protobuf.AbstractC4896k.b(r2)
            int r1 = r1 + r0
        L50:
            int r0 = r4.bitField0_
            r2 = 8
            r0 = r0 & r2
            if (r0 == 0) goto L5f
            r0 = 5
            java.lang.Object r3 = r4.password_
            int r0 = com.google.protobuf.I.computeStringSize(r0, r3)
            int r1 = r1 + r0
        L5f:
            int r0 = r4.bitField0_
            r0 = r0 & 16
            if (r0 == 0) goto L6b
            r0 = 6
            int r0 = com.google.protobuf.AbstractC4896k.b(r0)
            int r1 = r1 + r0
        L6b:
            int r0 = r4.bitField0_
            r0 = r0 & 32
            if (r0 == 0) goto L77
            r0 = 7
            int r0 = com.google.protobuf.AbstractC4896k.b(r0)
            int r1 = r1 + r0
        L77:
            int r0 = r4.bitField0_
            r0 = r0 & 64
            if (r0 == 0) goto L82
            int r0 = com.google.protobuf.AbstractC4896k.b(r2)
            int r1 = r1 + r0
        L82:
            com.google.protobuf.M0 r0 = r4.getUnknownFields()
            int r0 = r0.getSerializedSize()
            int r0 = r0 + r1
            r4.memoizedSize = r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public boolean getShouldNotPauseIfLastDeviceRemoved() {
            r0 = this;
            boolean r0 = r0.shouldNotPauseIfLastDeviceRemoved_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public boolean getSuppressErrorDialog() {
            r0 = this;
            boolean r0 = r0.suppressErrorDialog_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType getType() {
            r0 = this;
            int r0 = r0.type_
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType.Unknown
        La:
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public boolean hasDetails() {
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

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public boolean hasFadeAudio() {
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

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public boolean hasMuteUntilFinished() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 64
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public boolean hasPassword() {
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

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public boolean hasShouldNotPauseIfLastDeviceRemoved() {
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

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public boolean hasSuppressErrorDialog() {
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

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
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
            boolean r1 = r4.hasDetails()
            r2 = 53
            if (r1 == 0) goto L27
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r1 = r4.getDetails()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L27:
            boolean r1 = r4.hasType()
            if (r1 == 0) goto L37
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r4.type_
            int r0 = r0 + r1
        L37:
            int r1 = r4.getOutputDeviceUIDsCount()
            if (r1 <= 0) goto L4d
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.google.protobuf.w0 r1 = r4.getOutputDeviceUIDsList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L4d:
            boolean r1 = r4.hasFadeAudio()
            if (r1 == 0) goto L63
            r1 = 37
            r3 = 4
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r4.getFadeAudio()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L63:
            boolean r1 = r4.hasPassword()
            if (r1 == 0) goto L79
            r1 = 37
            r3 = 5
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getPassword()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L79:
            boolean r1 = r4.hasSuppressErrorDialog()
            if (r1 == 0) goto L8f
            r1 = 37
            r3 = 6
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r4.getSuppressErrorDialog()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L8f:
            boolean r1 = r4.hasShouldNotPauseIfLastDeviceRemoved()
            if (r1 == 0) goto La5
            r1 = 37
            r3 = 7
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r4.getShouldNotPauseIfLastDeviceRemoved()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        La5:
            boolean r1 = r4.hasMuteUntilFinished()
            if (r1 == 0) goto Lbc
            r1 = 37
            r3 = 8
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r4.getMuteUntilFinished()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        Lbc:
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRRequestDetailsProto.internal_static_GroupTopologyModificationRequestProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder.class
            r2.c(r0, r1)
            return r2
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final boolean isInitialized() {
            r2 = this;
            byte r0 = r2.memoizedIsInitialized
            r1 = 1
            if (r0 != r1) goto L6
            return r1
        L6:
            if (r0 != 0) goto La
            r2 = 0
            return r2
        La:
            r2.memoizedIsInitialized = r1
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r0 = new com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf r0 = com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r4) throws java.io.IOException {
            r3 = this;
            int r0 = r3.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Ld
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0 = r3.getDetails()
            r4.J(r1, r0)
        Ld:
            int r0 = r3.bitField0_
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L18
            int r0 = r3.type_
            r4.H(r1, r0)
        L18:
            r0 = 0
        L19:
            com.google.protobuf.Q r1 = r3.outputDeviceUIDs_
            int r1 = r1.size()
            if (r0 >= r1) goto L2e
            com.google.protobuf.Q r1 = r3.outputDeviceUIDs_
            java.lang.Object r1 = r1.C(r0)
            r2 = 3
            com.google.protobuf.I.writeString(r4, r2, r1)
            int r0 = r0 + 1
            goto L19
        L2e:
            int r0 = r3.bitField0_
            r1 = 4
            r0 = r0 & r1
            if (r0 == 0) goto L39
            boolean r0 = r3.fadeAudio_
            r4.x(r1, r0)
        L39:
            int r0 = r3.bitField0_
            r1 = 8
            r0 = r0 & r1
            if (r0 == 0) goto L46
            r0 = 5
            java.lang.Object r2 = r3.password_
            com.google.protobuf.I.writeString(r4, r0, r2)
        L46:
            int r0 = r3.bitField0_
            r0 = r0 & 16
            if (r0 == 0) goto L52
            r0 = 6
            boolean r2 = r3.suppressErrorDialog_
            r4.x(r0, r2)
        L52:
            int r0 = r3.bitField0_
            r0 = r0 & 32
            if (r0 == 0) goto L5e
            r0 = 7
            boolean r2 = r3.shouldNotPauseIfLastDeviceRemoved_
            r4.x(r0, r2)
        L5e:
            int r0 = r3.bitField0_
            r0 = r0 & 64
            if (r0 == 0) goto L69
            boolean r0 = r3.muteUntilFinished_
            r4.x(r1, r0)
        L69:
            com.google.protobuf.M0 r3 = r3.getUnknownFields()
            r3.writeTo(r4)
            return
    }
}
