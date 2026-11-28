package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class RadioCreationProperties extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder {
    public static final int ACCOUNTINFO_FIELD_NUMBER = 5;
    private static final com.apple.android.music.remoteclient.generated.RadioCreationProperties DEFAULT_INSTANCE = null;
    public static final int NOWPLAYINGCONTENTREFERENCE_FIELD_NUMBER = 4;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.RadioCreationProperties> PARSER = null;
    public static final int PLAYACTIVITYFEATURENAME_FIELD_NUMBER = 6;
    public static final int PLAYACTIVITYQUEUEGROUPINGID_FIELD_NUMBER = 7;
    public static final int PLAYBACKAUTHORIZATIONTOKEN_FIELD_NUMBER = 8;
    public static final int RADIOSTATIONID_FIELD_NUMBER = 1;
    public static final int RADIOSTATIONURLSTRING_FIELD_NUMBER = 2;
    public static final int SEEDCONTENTREFERENCE_FIELD_NUMBER = 3;
    private static final long serialVersionUID = 0;
    private com.apple.android.music.remoteclient.generated.DelegateInfo accountInfo_;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private com.apple.android.music.remoteclient.generated.RadioContentReference nowPlayingContentReference_;
    private volatile java.lang.Object playActivityFeatureName_;
    private volatile java.lang.Object playActivityQueueGroupingID_;
    private volatile java.lang.Object playbackAuthorizationToken_;
    private volatile java.lang.Object radioStationID_;
    private volatile java.lang.Object radioStationURLString_;
    private com.apple.android.music.remoteclient.generated.RadioContentReference seedContentReference_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder> implements com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder {
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo.Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> accountInfoBuilder_;
        private com.apple.android.music.remoteclient.generated.DelegateInfo accountInfo_;
        private int bitField0_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference.Builder, com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder> nowPlayingContentReferenceBuilder_;
        private com.apple.android.music.remoteclient.generated.RadioContentReference nowPlayingContentReference_;
        private java.lang.Object playActivityFeatureName_;
        private java.lang.Object playActivityQueueGroupingID_;
        private java.lang.Object playbackAuthorizationToken_;
        private java.lang.Object radioStationID_;
        private java.lang.Object radioStationURLString_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference.Builder, com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder> seedContentReferenceBuilder_;
        private com.apple.android.music.remoteclient.generated.RadioContentReference seedContentReference_;

        private Builder() {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = ""
                r1.radioStationID_ = r0
                r1.radioStationURLString_ = r0
                r1.playActivityFeatureName_ = r0
                r1.playActivityQueueGroupingID_ = r0
                r1.playbackAuthorizationToken_ = r0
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
                java.lang.String r1 = ""
                r0.radioStationID_ = r1
                r0.radioStationURLString_ = r1
                r0.playActivityFeatureName_ = r1
                r0.playActivityQueueGroupingID_ = r1
                r0.playbackAuthorizationToken_ = r1
                r0.maybeForceBuilderInitialization()
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.RadioCreationProperties r4) {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                java.lang.Object r1 = r3.radioStationID_
                com.apple.android.music.remoteclient.generated.RadioCreationProperties.m(r4, r1)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 2
                if (r2 == 0) goto L19
                java.lang.Object r2 = r3.radioStationURLString_
                com.apple.android.music.remoteclient.generated.RadioCreationProperties.n(r4, r2)
                r1 = r1 | 2
            L19:
                r2 = r0 & 4
                if (r2 == 0) goto L2f
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder> r2 = r3.seedContentReferenceBuilder_
                if (r2 != 0) goto L24
                com.apple.android.music.remoteclient.generated.RadioContentReference r2 = r3.seedContentReference_
                goto L2a
            L24:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.RadioContentReference r2 = (com.apple.android.music.remoteclient.generated.RadioContentReference) r2
            L2a:
                com.apple.android.music.remoteclient.generated.RadioCreationProperties.o(r4, r2)
                r1 = r1 | 4
            L2f:
                r2 = r0 & 8
                if (r2 == 0) goto L45
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder> r2 = r3.nowPlayingContentReferenceBuilder_
                if (r2 != 0) goto L3a
                com.apple.android.music.remoteclient.generated.RadioContentReference r2 = r3.nowPlayingContentReference_
                goto L40
            L3a:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.RadioContentReference r2 = (com.apple.android.music.remoteclient.generated.RadioContentReference) r2
            L40:
                com.apple.android.music.remoteclient.generated.RadioCreationProperties.i(r4, r2)
                r1 = r1 | 8
            L45:
                r2 = r0 & 16
                if (r2 == 0) goto L5b
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r2 = r3.accountInfoBuilder_
                if (r2 != 0) goto L50
                com.apple.android.music.remoteclient.generated.DelegateInfo r2 = r3.accountInfo_
                goto L56
            L50:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.DelegateInfo r2 = (com.apple.android.music.remoteclient.generated.DelegateInfo) r2
            L56:
                com.apple.android.music.remoteclient.generated.RadioCreationProperties.g(r4, r2)
                r1 = r1 | 16
            L5b:
                r2 = r0 & 32
                if (r2 == 0) goto L66
                java.lang.Object r2 = r3.playActivityFeatureName_
                com.apple.android.music.remoteclient.generated.RadioCreationProperties.j(r4, r2)
                r1 = r1 | 32
            L66:
                r2 = r0 & 64
                if (r2 == 0) goto L71
                java.lang.Object r2 = r3.playActivityQueueGroupingID_
                com.apple.android.music.remoteclient.generated.RadioCreationProperties.k(r4, r2)
                r1 = r1 | 64
            L71:
                r0 = r0 & 128(0x80, float:1.8E-43)
                if (r0 == 0) goto L7c
                java.lang.Object r3 = r3.playbackAuthorizationToken_
                com.apple.android.music.remoteclient.generated.RadioCreationProperties.l(r4, r3)
                r1 = r1 | 128(0x80, float:1.8E-43)
            L7c:
                int r3 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.a(r4)
                r3 = r3 | r1
                com.apple.android.music.remoteclient.generated.RadioCreationProperties.h(r4, r3)
                return
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo.Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> getAccountInfoFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r0 = r4.accountInfoBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.DelegateInfo r1 = r4.getAccountInfo()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.accountInfoBuilder_ = r0
                r0 = 0
                r4.accountInfo_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r4 = r4.accountInfoBuilder_
                return r4
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioCreationProperties_descriptor
                return r0
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference.Builder, com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder> getNowPlayingContentReferenceFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder> r0 = r4.nowPlayingContentReferenceBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.RadioContentReference r1 = r4.getNowPlayingContentReference()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.nowPlayingContentReferenceBuilder_ = r0
                r0 = 0
                r4.nowPlayingContentReference_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder> r4 = r4.nowPlayingContentReferenceBuilder_
                return r4
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference.Builder, com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder> getSeedContentReferenceFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder> r0 = r4.seedContentReferenceBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.RadioContentReference r1 = r4.getSeedContentReference()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.seedContentReferenceBuilder_ = r0
                r0 = 0
                r4.seedContentReference_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder> r4 = r4.seedContentReferenceBuilder_
                return r4
        }

        private void maybeForceBuilderInitialization() {
                r1 = this;
                boolean r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.access$000()
                if (r0 == 0) goto Lf
                r1.getSeedContentReferenceFieldBuilder()
                r1.getNowPlayingContentReferenceFieldBuilder()
                r1.getAccountInfoFieldBuilder()
            Lf:
                return
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.RadioCreationProperties build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.RadioCreationProperties r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.RadioCreationProperties buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties r0 = new com.apple.android.music.remoteclient.generated.RadioCreationProperties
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
                com.apple.android.music.remoteclient.generated.RadioCreationProperties r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder clear() {
                r3 = this;
                super.clear()
                r0 = 0
                r3.bitField0_ = r0
                java.lang.String r0 = ""
                r3.radioStationID_ = r0
                r3.radioStationURLString_ = r0
                r1 = 0
                r3.seedContentReference_ = r1
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder> r2 = r3.seedContentReferenceBuilder_
                if (r2 == 0) goto L17
                r2.f55632a = r1
                r3.seedContentReferenceBuilder_ = r1
            L17:
                r3.nowPlayingContentReference_ = r1
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder> r2 = r3.nowPlayingContentReferenceBuilder_
                if (r2 == 0) goto L21
                r2.f55632a = r1
                r3.nowPlayingContentReferenceBuilder_ = r1
            L21:
                r3.accountInfo_ = r1
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r2 = r3.accountInfoBuilder_
                if (r2 == 0) goto L2b
                r2.f55632a = r1
                r3.accountInfoBuilder_ = r1
            L2b:
                r3.playActivityFeatureName_ = r0
                r3.playActivityQueueGroupingID_ = r0
                r3.playbackAuthorizationToken_ = r0
                return r3
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder clearAccountInfo() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-17)
                r2.bitField0_ = r0
                r0 = 0
                r2.accountInfo_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r1 = r2.accountInfoBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.accountInfoBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.clearField(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder clearNowPlayingContentReference() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-9)
                r2.bitField0_ = r0
                r0 = 0
                r2.nowPlayingContentReference_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder> r1 = r2.nowPlayingContentReferenceBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.nowPlayingContentReferenceBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder clearPlayActivityFeatureName() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.getDefaultInstance()
                java.lang.String r0 = r0.getPlayActivityFeatureName()
                r1.playActivityFeatureName_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-33)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder clearPlayActivityQueueGroupingID() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.getDefaultInstance()
                java.lang.String r0 = r0.getPlayActivityQueueGroupingID()
                r1.playActivityQueueGroupingID_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-65)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder clearPlaybackAuthorizationToken() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.getDefaultInstance()
                java.lang.String r0 = r0.getPlaybackAuthorizationToken()
                r1.playbackAuthorizationToken_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-129(0xffffffffffffff7f, float:NaN))
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder clearRadioStationID() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.getDefaultInstance()
                java.lang.String r0 = r0.getRadioStationID()
                r1.radioStationID_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder clearRadioStationURLString() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.getDefaultInstance()
                java.lang.String r0 = r0.getRadioStationURLString()
                r1.radioStationURLString_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder clearSeedContentReference() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-5)
                r2.bitField0_ = r0
                r0 = 0
                r2.seedContentReference_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder> r1 = r2.seedContentReferenceBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.seedContentReferenceBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public com.apple.android.music.remoteclient.generated.DelegateInfo getAccountInfo() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r0 = r1.accountInfoBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.DelegateInfo r1 = r1.accountInfo_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.DelegateInfo r1 = com.apple.android.music.remoteclient.generated.DelegateInfo.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.DelegateInfo r1 = (com.apple.android.music.remoteclient.generated.DelegateInfo) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder getAccountInfoBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 16
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getAccountInfoFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r1 = (com.apple.android.music.remoteclient.generated.DelegateInfo.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder getAccountInfoOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r0 = r1.accountInfoBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder r1 = (com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.DelegateInfo r1 = r1.accountInfo_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.DelegateInfo r1 = com.apple.android.music.remoteclient.generated.DelegateInfo.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.RadioCreationProperties getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioCreationProperties_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public com.apple.android.music.remoteclient.generated.RadioContentReference getNowPlayingContentReference() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder> r0 = r1.nowPlayingContentReferenceBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.RadioContentReference r1 = r1.nowPlayingContentReference_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.RadioContentReference r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.RadioContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.RadioContentReference.Builder getNowPlayingContentReferenceBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 8
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getNowPlayingContentReferenceFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder getNowPlayingContentReferenceOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder> r0 = r1.nowPlayingContentReferenceBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder r1 = (com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.RadioContentReference r1 = r1.nowPlayingContentReference_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.RadioContentReference r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public java.lang.String getPlayActivityFeatureName() {
                r2 = this;
                java.lang.Object r0 = r2.playActivityFeatureName_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.playActivityFeatureName_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public com.google.protobuf.AbstractC4890h getPlayActivityFeatureNameBytes() {
                r2 = this;
                java.lang.Object r0 = r2.playActivityFeatureName_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.playActivityFeatureName_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public java.lang.String getPlayActivityQueueGroupingID() {
                r2 = this;
                java.lang.Object r0 = r2.playActivityQueueGroupingID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.playActivityQueueGroupingID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public com.google.protobuf.AbstractC4890h getPlayActivityQueueGroupingIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.playActivityQueueGroupingID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.playActivityQueueGroupingID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public java.lang.String getPlaybackAuthorizationToken() {
                r2 = this;
                java.lang.Object r0 = r2.playbackAuthorizationToken_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.playbackAuthorizationToken_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public com.google.protobuf.AbstractC4890h getPlaybackAuthorizationTokenBytes() {
                r2 = this;
                java.lang.Object r0 = r2.playbackAuthorizationToken_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.playbackAuthorizationToken_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public java.lang.String getRadioStationID() {
                r2 = this;
                java.lang.Object r0 = r2.radioStationID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.radioStationID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public com.google.protobuf.AbstractC4890h getRadioStationIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.radioStationID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.radioStationID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public java.lang.String getRadioStationURLString() {
                r2 = this;
                java.lang.Object r0 = r2.radioStationURLString_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.radioStationURLString_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public com.google.protobuf.AbstractC4890h getRadioStationURLStringBytes() {
                r2 = this;
                java.lang.Object r0 = r2.radioStationURLString_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.radioStationURLString_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public com.apple.android.music.remoteclient.generated.RadioContentReference getSeedContentReference() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder> r0 = r1.seedContentReferenceBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.RadioContentReference r1 = r1.seedContentReference_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.RadioContentReference r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.RadioContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.RadioContentReference.Builder getSeedContentReferenceBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 4
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getSeedContentReferenceFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder getSeedContentReferenceOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder> r0 = r1.seedContentReferenceBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder r1 = (com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.RadioContentReference r1 = r1.seedContentReference_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.RadioContentReference r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public boolean hasAccountInfo() {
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

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public boolean hasNowPlayingContentReference() {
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

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public boolean hasPlayActivityFeatureName() {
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

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public boolean hasPlayActivityQueueGroupingID() {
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

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public boolean hasPlaybackAuthorizationToken() {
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

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public boolean hasRadioStationID() {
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

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public boolean hasRadioStationURLString() {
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

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public boolean hasSeedContentReference() {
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

        @Override // com.google.protobuf.I.b
        public com.google.protobuf.I.f internalGetFieldAccessorTable() {
                r2 = this;
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioCreationProperties_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.RadioCreationProperties> r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder> r1 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder mergeAccountInfo(com.apple.android.music.remoteclient.generated.DelegateInfo r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r0 = r2.accountInfoBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 16
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.DelegateInfo r0 = r2.accountInfo_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.DelegateInfo r1 = com.apple.android.music.remoteclient.generated.DelegateInfo.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = r2.getAccountInfoBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.accountInfo_ = r3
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

        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder mergeFrom(com.apple.android.music.remoteclient.generated.RadioCreationProperties r2) {
                r1 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.getDefaultInstance()
                if (r2 != r0) goto L7
                return r1
            L7:
                boolean r0 = r2.hasRadioStationID()
                if (r0 == 0) goto L1c
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.e(r2)
                r1.radioStationID_ = r0
                int r0 = r1.bitField0_
                r0 = r0 | 1
                r1.bitField0_ = r0
                r1.onChanged()
            L1c:
                boolean r0 = r2.hasRadioStationURLString()
                if (r0 == 0) goto L31
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.f(r2)
                r1.radioStationURLString_ = r0
                int r0 = r1.bitField0_
                r0 = r0 | 2
                r1.bitField0_ = r0
                r1.onChanged()
            L31:
                boolean r0 = r2.hasSeedContentReference()
                if (r0 == 0) goto L3e
                com.apple.android.music.remoteclient.generated.RadioContentReference r0 = r2.getSeedContentReference()
                r1.mergeSeedContentReference(r0)
            L3e:
                boolean r0 = r2.hasNowPlayingContentReference()
                if (r0 == 0) goto L4b
                com.apple.android.music.remoteclient.generated.RadioContentReference r0 = r2.getNowPlayingContentReference()
                r1.mergeNowPlayingContentReference(r0)
            L4b:
                boolean r0 = r2.hasAccountInfo()
                if (r0 == 0) goto L58
                com.apple.android.music.remoteclient.generated.DelegateInfo r0 = r2.getAccountInfo()
                r1.mergeAccountInfo(r0)
            L58:
                boolean r0 = r2.hasPlayActivityFeatureName()
                if (r0 == 0) goto L6d
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.b(r2)
                r1.playActivityFeatureName_ = r0
                int r0 = r1.bitField0_
                r0 = r0 | 32
                r1.bitField0_ = r0
                r1.onChanged()
            L6d:
                boolean r0 = r2.hasPlayActivityQueueGroupingID()
                if (r0 == 0) goto L82
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.c(r2)
                r1.playActivityQueueGroupingID_ = r0
                int r0 = r1.bitField0_
                r0 = r0 | 64
                r1.bitField0_ = r0
                r1.onChanged()
            L82:
                boolean r0 = r2.hasPlaybackAuthorizationToken()
                if (r0 == 0) goto L97
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.d(r2)
                r1.playbackAuthorizationToken_ = r0
                int r0 = r1.bitField0_
                r0 = r0 | 128(0x80, float:1.8E-43)
                r1.bitField0_ = r0
                r1.onChanged()
            L97:
                com.google.protobuf.M0 r2 = r2.getUnknownFields()
                r1.mergeUnknownFields(r2)
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.RadioCreationProperties
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.RadioCreationProperties r2 = (com.apple.android.music.remoteclient.generated.RadioCreationProperties) r2
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder mergeFrom(com.google.protobuf.AbstractC4892i r5, com.google.protobuf.C4919x r6) throws java.io.IOException {
                r4 = this;
                r6.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto Lbe
                int r1 = r5.F()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r2 = 1
                if (r1 == 0) goto L33
                r3 = 10
                if (r1 == r3) goto La8
                r3 = 18
                if (r1 == r3) goto L9a
                r3 = 26
                if (r1 == r3) goto L87
                r3 = 34
                if (r1 == r3) goto L74
                r3 = 42
                if (r1 == r3) goto L62
                r3 = 50
                if (r1 == r3) goto L55
                r3 = 58
                if (r1 == r3) goto L48
                r3 = 66
                if (r1 == r3) goto L3b
                boolean r1 = super.parseUnknownField(r5, r6, r1)     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                if (r1 != 0) goto L4
            L33:
                r0 = r2
                goto L4
            L35:
                r5 = move-exception
                goto Lba
            L38:
                r5 = move-exception
                goto Lb5
            L3b:
                com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r4.playbackAuthorizationToken_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r1 = r1 | 128(0x80, float:1.8E-43)
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                goto L4
            L48:
                com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r4.playActivityQueueGroupingID_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r1 = r1 | 64
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                goto L4
            L55:
                com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r4.playActivityFeatureName_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r1 = r1 | 32
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                goto L4
            L62:
                com.google.protobuf.C0 r1 = r4.getAccountInfoFieldBuilder()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r1 = r1 | 16
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                goto L4
            L74:
                com.google.protobuf.C0 r1 = r4.getNowPlayingContentReferenceFieldBuilder()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r1 = r1 | 8
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                goto L4
            L87:
                com.google.protobuf.C0 r1 = r4.getSeedContentReferenceFieldBuilder()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r1 = r1 | 4
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                goto L4
            L9a:
                com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r4.radioStationURLString_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r1 = r1 | 2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                goto L4
            La8:
                com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r4.radioStationID_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r1 = r1 | r2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                goto L4
            Lb5:
                java.io.IOException r5 = r5.i()     // Catch: java.lang.Throwable -> L35
                throw r5     // Catch: java.lang.Throwable -> L35
            Lba:
                r4.onChanged()
                throw r5
            Lbe:
                r4.onChanged()
                return r4
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder mergeNowPlayingContentReference(com.apple.android.music.remoteclient.generated.RadioContentReference r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder> r0 = r2.nowPlayingContentReferenceBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 8
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.RadioContentReference r0 = r2.nowPlayingContentReference_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.RadioContentReference r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r2.getNowPlayingContentReferenceBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.nowPlayingContentReference_ = r3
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

        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder mergeSeedContentReference(com.apple.android.music.remoteclient.generated.RadioContentReference r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder> r0 = r2.seedContentReferenceBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 4
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.RadioContentReference r0 = r2.seedContentReference_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.RadioContentReference r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r2.getSeedContentReferenceBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.seedContentReference_ = r3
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

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder setAccountInfo(com.apple.android.music.remoteclient.generated.DelegateInfo.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r0 = r1.accountInfoBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.DelegateInfo r2 = r2.build()
                r1.accountInfo_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.DelegateInfo r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 16
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder setAccountInfo(com.apple.android.music.remoteclient.generated.DelegateInfo r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r0 = r1.accountInfoBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.accountInfo_ = r2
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

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder setNowPlayingContentReference(com.apple.android.music.remoteclient.generated.RadioContentReference.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder> r0 = r1.nowPlayingContentReferenceBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.RadioContentReference r2 = r2.build()
                r1.nowPlayingContentReference_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.RadioContentReference r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 8
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder setNowPlayingContentReference(com.apple.android.music.remoteclient.generated.RadioContentReference r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder> r0 = r1.nowPlayingContentReferenceBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.nowPlayingContentReference_ = r2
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

        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder setPlayActivityFeatureName(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.playActivityFeatureName_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 32
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder setPlayActivityFeatureNameBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.playActivityFeatureName_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 32
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder setPlayActivityQueueGroupingID(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.playActivityQueueGroupingID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 64
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder setPlayActivityQueueGroupingIDBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.playActivityQueueGroupingID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 64
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder setPlaybackAuthorizationToken(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.playbackAuthorizationToken_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 128(0x80, float:1.8E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder setPlaybackAuthorizationTokenBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.playbackAuthorizationToken_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 128(0x80, float:1.8E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder setRadioStationID(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.radioStationID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder setRadioStationIDBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.radioStationID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder setRadioStationURLString(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.radioStationURLString_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder setRadioStationURLStringBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.radioStationURLString_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder setSeedContentReference(com.apple.android.music.remoteclient.generated.RadioContentReference.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder> r0 = r1.seedContentReferenceBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.RadioContentReference r2 = r2.build()
                r1.seedContentReference_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.RadioContentReference r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 4
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder setSeedContentReference(com.apple.android.music.remoteclient.generated.RadioContentReference r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder> r0 = r1.seedContentReferenceBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.seedContentReference_ = r2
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
        public final com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.RadioCreationProperties r0 = new com.apple.android.music.remoteclient.generated.RadioCreationProperties
            r0.<init>()
            com.apple.android.music.remoteclient.generated.RadioCreationProperties.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.RadioCreationProperties$1 r0 = new com.apple.android.music.remoteclient.generated.RadioCreationProperties$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.RadioCreationProperties.PARSER = r0
            return
    }

    private RadioCreationProperties() {
            r2 = this;
            r2.<init>()
            java.lang.String r0 = ""
            r2.radioStationID_ = r0
            r2.radioStationURLString_ = r0
            r2.playActivityFeatureName_ = r0
            r2.playActivityQueueGroupingID_ = r0
            r2.playbackAuthorizationToken_ = r0
            r1 = -1
            r2.memoizedIsInitialized = r1
            r2.radioStationID_ = r0
            r2.radioStationURLString_ = r0
            r2.playActivityFeatureName_ = r0
            r2.playActivityQueueGroupingID_ = r0
            r2.playbackAuthorizationToken_ = r0
            return
    }

    public /* synthetic */ RadioCreationProperties(com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private RadioCreationProperties(com.google.protobuf.I.b<?> r1) {
            r0 = this;
            r0.<init>(r1)
            java.lang.String r1 = ""
            r0.radioStationID_ = r1
            r0.radioStationURLString_ = r1
            r0.playActivityFeatureName_ = r1
            r0.playActivityQueueGroupingID_ = r1
            r0.playbackAuthorizationToken_ = r1
            r1 = -1
            r0.memoizedIsInitialized = r1
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.RadioCreationProperties r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* synthetic */ boolean access$000() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object b(com.apple.android.music.remoteclient.generated.RadioCreationProperties r0) {
            java.lang.Object r0 = r0.playActivityFeatureName_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object c(com.apple.android.music.remoteclient.generated.RadioCreationProperties r0) {
            java.lang.Object r0 = r0.playActivityQueueGroupingID_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object d(com.apple.android.music.remoteclient.generated.RadioCreationProperties r0) {
            java.lang.Object r0 = r0.playbackAuthorizationToken_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object e(com.apple.android.music.remoteclient.generated.RadioCreationProperties r0) {
            java.lang.Object r0 = r0.radioStationID_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object f(com.apple.android.music.remoteclient.generated.RadioCreationProperties r0) {
            java.lang.Object r0 = r0.radioStationURLString_
            return r0
    }

    public static /* bridge */ /* synthetic */ void g(com.apple.android.music.remoteclient.generated.RadioCreationProperties r0, com.apple.android.music.remoteclient.generated.DelegateInfo r1) {
            r0.accountInfo_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.RadioCreationProperties getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.RadioCreationProperties r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioCreationProperties_descriptor
            return r0
    }

    public static /* bridge */ /* synthetic */ void h(com.apple.android.music.remoteclient.generated.RadioCreationProperties r0, int r1) {
            r0.bitField0_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void i(com.apple.android.music.remoteclient.generated.RadioCreationProperties r0, com.apple.android.music.remoteclient.generated.RadioContentReference r1) {
            r0.nowPlayingContentReference_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void j(com.apple.android.music.remoteclient.generated.RadioCreationProperties r0, java.lang.Object r1) {
            r0.playActivityFeatureName_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void k(com.apple.android.music.remoteclient.generated.RadioCreationProperties r0, java.lang.Object r1) {
            r0.playActivityQueueGroupingID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void l(com.apple.android.music.remoteclient.generated.RadioCreationProperties r0, java.lang.Object r1) {
            r0.playbackAuthorizationToken_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void m(com.apple.android.music.remoteclient.generated.RadioCreationProperties r0, java.lang.Object r1) {
            r0.radioStationID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void n(com.apple.android.music.remoteclient.generated.RadioCreationProperties r0, java.lang.Object r1) {
            r0.radioStationURLString_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.RadioCreationProperties r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder newBuilder(com.apple.android.music.remoteclient.generated.RadioCreationProperties r1) {
            com.apple.android.music.remoteclient.generated.RadioCreationProperties r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static /* bridge */ /* synthetic */ void o(com.apple.android.music.remoteclient.generated.RadioCreationProperties r0, com.apple.android.music.remoteclient.generated.RadioContentReference r1) {
            r0.seedContentReference_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.RadioCreationProperties parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioCreationProperties> r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.RadioCreationProperties r1 = (com.apple.android.music.remoteclient.generated.RadioCreationProperties) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RadioCreationProperties parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioCreationProperties> r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.RadioCreationProperties r1 = (com.apple.android.music.remoteclient.generated.RadioCreationProperties) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RadioCreationProperties parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioCreationProperties> r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.RadioCreationProperties r1 = (com.apple.android.music.remoteclient.generated.RadioCreationProperties) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RadioCreationProperties parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioCreationProperties> r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.RadioCreationProperties r1 = (com.apple.android.music.remoteclient.generated.RadioCreationProperties) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RadioCreationProperties parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioCreationProperties> r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.RadioCreationProperties r1 = (com.apple.android.music.remoteclient.generated.RadioCreationProperties) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RadioCreationProperties parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioCreationProperties> r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.RadioCreationProperties r1 = (com.apple.android.music.remoteclient.generated.RadioCreationProperties) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RadioCreationProperties parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioCreationProperties> r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.RadioCreationProperties r1 = (com.apple.android.music.remoteclient.generated.RadioCreationProperties) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RadioCreationProperties parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioCreationProperties> r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.RadioCreationProperties r1 = (com.apple.android.music.remoteclient.generated.RadioCreationProperties) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RadioCreationProperties parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioCreationProperties> r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.RadioCreationProperties r1 = (com.apple.android.music.remoteclient.generated.RadioCreationProperties) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RadioCreationProperties parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioCreationProperties> r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.RadioCreationProperties r1 = (com.apple.android.music.remoteclient.generated.RadioCreationProperties) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RadioCreationProperties parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioCreationProperties> r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.RadioCreationProperties r1 = (com.apple.android.music.remoteclient.generated.RadioCreationProperties) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RadioCreationProperties parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioCreationProperties> r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.RadioCreationProperties r1 = (com.apple.android.music.remoteclient.generated.RadioCreationProperties) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.RadioCreationProperties> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioCreationProperties> r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.RadioCreationProperties
            if (r1 != 0) goto Ld
            boolean r4 = super.equals(r5)
            return r4
        Ld:
            com.apple.android.music.remoteclient.generated.RadioCreationProperties r5 = (com.apple.android.music.remoteclient.generated.RadioCreationProperties) r5
            boolean r1 = r4.hasRadioStationID()
            boolean r2 = r5.hasRadioStationID()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r4.hasRadioStationID()
            if (r1 == 0) goto L30
            java.lang.String r1 = r4.getRadioStationID()
            java.lang.String r2 = r5.getRadioStationID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L30
            return r3
        L30:
            boolean r1 = r4.hasRadioStationURLString()
            boolean r2 = r5.hasRadioStationURLString()
            if (r1 == r2) goto L3b
            return r3
        L3b:
            boolean r1 = r4.hasRadioStationURLString()
            if (r1 == 0) goto L50
            java.lang.String r1 = r4.getRadioStationURLString()
            java.lang.String r2 = r5.getRadioStationURLString()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L50
            return r3
        L50:
            boolean r1 = r4.hasSeedContentReference()
            boolean r2 = r5.hasSeedContentReference()
            if (r1 == r2) goto L5b
            return r3
        L5b:
            boolean r1 = r4.hasSeedContentReference()
            if (r1 == 0) goto L70
            com.apple.android.music.remoteclient.generated.RadioContentReference r1 = r4.getSeedContentReference()
            com.apple.android.music.remoteclient.generated.RadioContentReference r2 = r5.getSeedContentReference()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L70
            return r3
        L70:
            boolean r1 = r4.hasNowPlayingContentReference()
            boolean r2 = r5.hasNowPlayingContentReference()
            if (r1 == r2) goto L7b
            return r3
        L7b:
            boolean r1 = r4.hasNowPlayingContentReference()
            if (r1 == 0) goto L90
            com.apple.android.music.remoteclient.generated.RadioContentReference r1 = r4.getNowPlayingContentReference()
            com.apple.android.music.remoteclient.generated.RadioContentReference r2 = r5.getNowPlayingContentReference()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L90
            return r3
        L90:
            boolean r1 = r4.hasAccountInfo()
            boolean r2 = r5.hasAccountInfo()
            if (r1 == r2) goto L9b
            return r3
        L9b:
            boolean r1 = r4.hasAccountInfo()
            if (r1 == 0) goto Lb0
            com.apple.android.music.remoteclient.generated.DelegateInfo r1 = r4.getAccountInfo()
            com.apple.android.music.remoteclient.generated.DelegateInfo r2 = r5.getAccountInfo()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Lb0
            return r3
        Lb0:
            boolean r1 = r4.hasPlayActivityFeatureName()
            boolean r2 = r5.hasPlayActivityFeatureName()
            if (r1 == r2) goto Lbb
            return r3
        Lbb:
            boolean r1 = r4.hasPlayActivityFeatureName()
            if (r1 == 0) goto Ld0
            java.lang.String r1 = r4.getPlayActivityFeatureName()
            java.lang.String r2 = r5.getPlayActivityFeatureName()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Ld0
            return r3
        Ld0:
            boolean r1 = r4.hasPlayActivityQueueGroupingID()
            boolean r2 = r5.hasPlayActivityQueueGroupingID()
            if (r1 == r2) goto Ldb
            return r3
        Ldb:
            boolean r1 = r4.hasPlayActivityQueueGroupingID()
            if (r1 == 0) goto Lf0
            java.lang.String r1 = r4.getPlayActivityQueueGroupingID()
            java.lang.String r2 = r5.getPlayActivityQueueGroupingID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Lf0
            return r3
        Lf0:
            boolean r1 = r4.hasPlaybackAuthorizationToken()
            boolean r2 = r5.hasPlaybackAuthorizationToken()
            if (r1 == r2) goto Lfb
            return r3
        Lfb:
            boolean r1 = r4.hasPlaybackAuthorizationToken()
            if (r1 == 0) goto L110
            java.lang.String r1 = r4.getPlaybackAuthorizationToken()
            java.lang.String r2 = r5.getPlaybackAuthorizationToken()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L110
            return r3
        L110:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L11f
            return r3
        L11f:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public com.apple.android.music.remoteclient.generated.DelegateInfo getAccountInfo() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.DelegateInfo r0 = r0.accountInfo_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.DelegateInfo r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder getAccountInfoOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.DelegateInfo r0 = r0.accountInfo_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.DelegateInfo r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.RadioCreationProperties getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioCreationProperties r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioCreationProperties r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioCreationProperties r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public com.apple.android.music.remoteclient.generated.RadioContentReference getNowPlayingContentReference() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioContentReference r0 = r0.nowPlayingContentReference_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.RadioContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder getNowPlayingContentReferenceOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioContentReference r0 = r0.nowPlayingContentReference_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.RadioContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.RadioCreationProperties> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioCreationProperties> r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.PARSER
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public java.lang.String getPlayActivityFeatureName() {
            r2 = this;
            java.lang.Object r0 = r2.playActivityFeatureName_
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
            r2.playActivityFeatureName_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public com.google.protobuf.AbstractC4890h getPlayActivityFeatureNameBytes() {
            r2 = this;
            java.lang.Object r0 = r2.playActivityFeatureName_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.playActivityFeatureName_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public java.lang.String getPlayActivityQueueGroupingID() {
            r2 = this;
            java.lang.Object r0 = r2.playActivityQueueGroupingID_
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
            r2.playActivityQueueGroupingID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public com.google.protobuf.AbstractC4890h getPlayActivityQueueGroupingIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.playActivityQueueGroupingID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.playActivityQueueGroupingID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public java.lang.String getPlaybackAuthorizationToken() {
            r2 = this;
            java.lang.Object r0 = r2.playbackAuthorizationToken_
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
            r2.playbackAuthorizationToken_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public com.google.protobuf.AbstractC4890h getPlaybackAuthorizationTokenBytes() {
            r2 = this;
            java.lang.Object r0 = r2.playbackAuthorizationToken_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.playbackAuthorizationToken_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public java.lang.String getRadioStationID() {
            r2 = this;
            java.lang.Object r0 = r2.radioStationID_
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
            r2.radioStationID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public com.google.protobuf.AbstractC4890h getRadioStationIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.radioStationID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.radioStationID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public java.lang.String getRadioStationURLString() {
            r2 = this;
            java.lang.Object r0 = r2.radioStationURLString_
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
            r2.radioStationURLString_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public com.google.protobuf.AbstractC4890h getRadioStationURLStringBytes() {
            r2 = this;
            java.lang.Object r0 = r2.radioStationURLString_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.radioStationURLString_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public com.apple.android.music.remoteclient.generated.RadioContentReference getSeedContentReference() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioContentReference r0 = r0.seedContentReference_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.RadioContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder getSeedContentReferenceOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioContentReference r0 = r0.seedContentReference_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.RadioContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.getDefaultInstance()
        L8:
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
            java.lang.Object r0 = r4.radioStationID_
            int r0 = com.google.protobuf.I.computeStringSize(r1, r0)
            goto L14
        L13:
            r0 = 0
        L14:
            int r1 = r4.bitField0_
            r2 = 2
            r1 = r1 & r2
            if (r1 == 0) goto L21
            java.lang.Object r1 = r4.radioStationURLString_
            int r1 = com.google.protobuf.I.computeStringSize(r2, r1)
            int r0 = r0 + r1
        L21:
            int r1 = r4.bitField0_
            r2 = 4
            r1 = r1 & r2
            if (r1 == 0) goto L31
            r1 = 3
            com.apple.android.music.remoteclient.generated.RadioContentReference r3 = r4.getSeedContentReference()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r3)
            int r0 = r0 + r1
        L31:
            int r1 = r4.bitField0_
            r3 = 8
            r1 = r1 & r3
            if (r1 == 0) goto L41
            com.apple.android.music.remoteclient.generated.RadioContentReference r1 = r4.getNowPlayingContentReference()
            int r1 = com.google.protobuf.AbstractC4896k.o(r2, r1)
            int r0 = r0 + r1
        L41:
            int r1 = r4.bitField0_
            r1 = r1 & 16
            if (r1 == 0) goto L51
            r1 = 5
            com.apple.android.music.remoteclient.generated.DelegateInfo r2 = r4.getAccountInfo()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r2)
            int r0 = r0 + r1
        L51:
            int r1 = r4.bitField0_
            r1 = r1 & 32
            if (r1 == 0) goto L5f
            r1 = 6
            java.lang.Object r2 = r4.playActivityFeatureName_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r2)
            int r0 = r0 + r1
        L5f:
            int r1 = r4.bitField0_
            r1 = r1 & 64
            if (r1 == 0) goto L6d
            r1 = 7
            java.lang.Object r2 = r4.playActivityQueueGroupingID_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r2)
            int r0 = r0 + r1
        L6d:
            int r1 = r4.bitField0_
            r1 = r1 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L7a
            java.lang.Object r1 = r4.playbackAuthorizationToken_
            int r1 = com.google.protobuf.I.computeStringSize(r3, r1)
            int r0 = r0 + r1
        L7a:
            com.google.protobuf.M0 r1 = r4.getUnknownFields()
            int r1 = r1.getSerializedSize()
            int r1 = r1 + r0
            r4.memoizedSize = r1
            return r1
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public boolean hasAccountInfo() {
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

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public boolean hasNowPlayingContentReference() {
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

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public boolean hasPlayActivityFeatureName() {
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

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public boolean hasPlayActivityQueueGroupingID() {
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

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public boolean hasPlaybackAuthorizationToken() {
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

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public boolean hasRadioStationID() {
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

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public boolean hasRadioStationURLString() {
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

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public boolean hasSeedContentReference() {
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
            boolean r1 = r4.hasRadioStationID()
            r2 = 53
            if (r1 == 0) goto L27
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getRadioStationID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L27:
            boolean r1 = r4.hasRadioStationURLString()
            if (r1 == 0) goto L3d
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getRadioStationURLString()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L3d:
            boolean r1 = r4.hasSeedContentReference()
            if (r1 == 0) goto L53
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.RadioContentReference r1 = r4.getSeedContentReference()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L53:
            boolean r1 = r4.hasNowPlayingContentReference()
            if (r1 == 0) goto L69
            r1 = 37
            r3 = 4
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.RadioContentReference r1 = r4.getNowPlayingContentReference()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L69:
            boolean r1 = r4.hasAccountInfo()
            if (r1 == 0) goto L7f
            r1 = 37
            r3 = 5
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.DelegateInfo r1 = r4.getAccountInfo()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L7f:
            boolean r1 = r4.hasPlayActivityFeatureName()
            if (r1 == 0) goto L95
            r1 = 37
            r3 = 6
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getPlayActivityFeatureName()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L95:
            boolean r1 = r4.hasPlayActivityQueueGroupingID()
            if (r1 == 0) goto Lab
            r1 = 37
            r3 = 7
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getPlayActivityQueueGroupingID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        Lab:
            boolean r1 = r4.hasPlaybackAuthorizationToken()
            if (r1 == 0) goto Lc2
            r1 = 37
            r3 = 8
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getPlaybackAuthorizationToken()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        Lc2:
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioCreationProperties_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.RadioCreationProperties> r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder> r1 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder.class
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
    public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r1 = new com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioCreationProperties r0 = new com.apple.android.music.remoteclient.generated.RadioCreationProperties
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.RadioCreationProperties.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.RadioCreationProperties r0 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r2 = new com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = new com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r4) throws java.io.IOException {
            r3 = this;
            int r0 = r3.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            java.lang.Object r0 = r3.radioStationID_
            com.google.protobuf.I.writeString(r4, r1, r0)
        Lb:
            int r0 = r3.bitField0_
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L16
            java.lang.Object r0 = r3.radioStationURLString_
            com.google.protobuf.I.writeString(r4, r1, r0)
        L16:
            int r0 = r3.bitField0_
            r1 = 4
            r0 = r0 & r1
            if (r0 == 0) goto L24
            r0 = 3
            com.apple.android.music.remoteclient.generated.RadioContentReference r2 = r3.getSeedContentReference()
            r4.J(r0, r2)
        L24:
            int r0 = r3.bitField0_
            r2 = 8
            r0 = r0 & r2
            if (r0 == 0) goto L32
            com.apple.android.music.remoteclient.generated.RadioContentReference r0 = r3.getNowPlayingContentReference()
            r4.J(r1, r0)
        L32:
            int r0 = r3.bitField0_
            r0 = r0 & 16
            if (r0 == 0) goto L40
            r0 = 5
            com.apple.android.music.remoteclient.generated.DelegateInfo r1 = r3.getAccountInfo()
            r4.J(r0, r1)
        L40:
            int r0 = r3.bitField0_
            r0 = r0 & 32
            if (r0 == 0) goto L4c
            r0 = 6
            java.lang.Object r1 = r3.playActivityFeatureName_
            com.google.protobuf.I.writeString(r4, r0, r1)
        L4c:
            int r0 = r3.bitField0_
            r0 = r0 & 64
            if (r0 == 0) goto L58
            r0 = 7
            java.lang.Object r1 = r3.playActivityQueueGroupingID_
            com.google.protobuf.I.writeString(r4, r0, r1)
        L58:
            int r0 = r3.bitField0_
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L63
            java.lang.Object r0 = r3.playbackAuthorizationToken_
            com.google.protobuf.I.writeString(r4, r2, r0)
        L63:
            com.google.protobuf.M0 r3 = r3.getUnknownFields()
            r3.writeTo(r4)
            return
    }
}
