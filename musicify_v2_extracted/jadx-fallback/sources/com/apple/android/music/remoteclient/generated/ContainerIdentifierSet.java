package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class ContainerIdentifierSet extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder {
    public static final int CLOUDCOLLECTIONID_FIELD_NUMBER = 6;
    public static final int CLOUDID_FIELD_NUMBER = 5;
    public static final int CLOUDUNIVERSALLIBRARYID_FIELD_NUMBER = 8;
    private static final com.apple.android.music.remoteclient.generated.ContainerIdentifierSet DEFAULT_INSTANCE = null;
    public static final int DELEGATEINFOID_FIELD_NUMBER = 1;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet> PARSER = null;
    public static final int PLAYBACKAUTHORIZATIONTOKEN_FIELD_NUMBER = 9;
    public static final int RADIOSTATIONID_FIELD_NUMBER = 7;
    public static final int STOREADAMID_FIELD_NUMBER = 2;
    public static final int STOREPLAYLISTGLOBALID_FIELD_NUMBER = 3;
    public static final int STOREPLAYLISTVERSIONHASH_FIELD_NUMBER = 4;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private volatile java.lang.Object cloudCollectionID_;
    private long cloudID_;
    private volatile java.lang.Object cloudUniversalLibraryID_;
    private long delegateInfoID_;
    private byte memoizedIsInitialized;
    private volatile java.lang.Object playbackAuthorizationToken_;
    private volatile java.lang.Object radioStationID_;
    private long storeAdamID_;
    private volatile java.lang.Object storePlaylistGlobalID_;
    private volatile java.lang.Object storePlaylistVersionHash_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder> implements com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder {
        private int bitField0_;
        private java.lang.Object cloudCollectionID_;
        private long cloudID_;
        private java.lang.Object cloudUniversalLibraryID_;
        private long delegateInfoID_;
        private java.lang.Object playbackAuthorizationToken_;
        private java.lang.Object radioStationID_;
        private long storeAdamID_;
        private java.lang.Object storePlaylistGlobalID_;
        private java.lang.Object storePlaylistVersionHash_;

        private Builder() {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = ""
                r1.storePlaylistGlobalID_ = r0
                r1.storePlaylistVersionHash_ = r0
                r1.cloudCollectionID_ = r0
                r1.radioStationID_ = r0
                r1.cloudUniversalLibraryID_ = r0
                r1.playbackAuthorizationToken_ = r0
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
                r0.storePlaylistGlobalID_ = r1
                r0.storePlaylistVersionHash_ = r1
                r0.cloudCollectionID_ = r1
                r0.radioStationID_ = r1
                r0.cloudUniversalLibraryID_ = r1
                r0.playbackAuthorizationToken_ = r1
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r5) {
                r4 = this;
                int r0 = r4.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                long r1 = r4.delegateInfoID_
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.l(r5, r1)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 2
                if (r2 == 0) goto L19
                long r2 = r4.storeAdamID_
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.o(r5, r2)
                r1 = r1 | 2
            L19:
                r2 = r0 & 4
                if (r2 == 0) goto L24
                java.lang.Object r2 = r4.storePlaylistGlobalID_
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.p(r5, r2)
                r1 = r1 | 4
            L24:
                r2 = r0 & 8
                if (r2 == 0) goto L2f
                java.lang.Object r2 = r4.storePlaylistVersionHash_
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.q(r5, r2)
                r1 = r1 | 8
            L2f:
                r2 = r0 & 16
                if (r2 == 0) goto L3a
                long r2 = r4.cloudID_
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.j(r5, r2)
                r1 = r1 | 16
            L3a:
                r2 = r0 & 32
                if (r2 == 0) goto L45
                java.lang.Object r2 = r4.cloudCollectionID_
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.i(r5, r2)
                r1 = r1 | 32
            L45:
                r2 = r0 & 64
                if (r2 == 0) goto L50
                java.lang.Object r2 = r4.radioStationID_
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.n(r5, r2)
                r1 = r1 | 64
            L50:
                r2 = r0 & 128(0x80, float:1.8E-43)
                if (r2 == 0) goto L5b
                java.lang.Object r2 = r4.cloudUniversalLibraryID_
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.k(r5, r2)
                r1 = r1 | 128(0x80, float:1.8E-43)
            L5b:
                r0 = r0 & 256(0x100, float:3.59E-43)
                if (r0 == 0) goto L66
                java.lang.Object r4 = r4.playbackAuthorizationToken_
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.m(r5, r4)
                r1 = r1 | 256(0x100, float:3.59E-43)
            L66:
                int r4 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.a(r5)
                r4 = r4 | r1
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.h(r5, r4)
                return
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_ContainerIdentifierSet_descriptor
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = (com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0 = new com.apple.android.music.remoteclient.generated.ContainerIdentifierSet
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
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder clear() {
                r3 = this;
                super.clear()
                r0 = 0
                r3.bitField0_ = r0
                r0 = 0
                r3.delegateInfoID_ = r0
                r3.storeAdamID_ = r0
                java.lang.String r2 = ""
                r3.storePlaylistGlobalID_ = r2
                r3.storePlaylistVersionHash_ = r2
                r3.cloudID_ = r0
                r3.cloudCollectionID_ = r2
                r3.radioStationID_ = r2
                r3.cloudUniversalLibraryID_ = r2
                r3.playbackAuthorizationToken_ = r2
                return r3
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder clearCloudCollectionID() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.getDefaultInstance()
                java.lang.String r0 = r0.getCloudCollectionID()
                r1.cloudCollectionID_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-33)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder clearCloudID() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-17)
                r2.bitField0_ = r0
                r0 = 0
                r2.cloudID_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder clearCloudUniversalLibraryID() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.getDefaultInstance()
                java.lang.String r0 = r0.getCloudUniversalLibraryID()
                r1.cloudUniversalLibraryID_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-129(0xffffffffffffff7f, float:NaN))
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder clearDelegateInfoID() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-2)
                r2.bitField0_ = r0
                r0 = 0
                r2.delegateInfoID_ = r0
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = (com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = (com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder clearPlaybackAuthorizationToken() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.getDefaultInstance()
                java.lang.String r0 = r0.getPlaybackAuthorizationToken()
                r1.playbackAuthorizationToken_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-257(0xfffffffffffffeff, float:NaN))
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder clearRadioStationID() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.getDefaultInstance()
                java.lang.String r0 = r0.getRadioStationID()
                r1.radioStationID_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-65)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder clearStoreAdamID() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-3)
                r2.bitField0_ = r0
                r0 = 0
                r2.storeAdamID_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder clearStorePlaylistGlobalID() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.getDefaultInstance()
                java.lang.String r0 = r0.getStorePlaylistGlobalID()
                r1.storePlaylistGlobalID_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder clearStorePlaylistVersionHash() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.getDefaultInstance()
                java.lang.String r0 = r0.getStorePlaylistVersionHash()
                r1.storePlaylistVersionHash_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-9)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = (com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public java.lang.String getCloudCollectionID() {
                r2 = this;
                java.lang.Object r0 = r2.cloudCollectionID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.cloudCollectionID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public com.google.protobuf.AbstractC4890h getCloudCollectionIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.cloudCollectionID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.cloudCollectionID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public long getCloudID() {
                r2 = this;
                long r0 = r2.cloudID_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public java.lang.String getCloudUniversalLibraryID() {
                r2 = this;
                java.lang.Object r0 = r2.cloudUniversalLibraryID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.cloudUniversalLibraryID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public com.google.protobuf.AbstractC4890h getCloudUniversalLibraryIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.cloudUniversalLibraryID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.cloudUniversalLibraryID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public long getDelegateInfoID() {
                r2 = this;
                long r0 = r2.delegateInfoID_
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_ContainerIdentifierSet_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public long getStoreAdamID() {
                r2 = this;
                long r0 = r2.storeAdamID_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public java.lang.String getStorePlaylistGlobalID() {
                r2 = this;
                java.lang.Object r0 = r2.storePlaylistGlobalID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.storePlaylistGlobalID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public com.google.protobuf.AbstractC4890h getStorePlaylistGlobalIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.storePlaylistGlobalID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.storePlaylistGlobalID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public java.lang.String getStorePlaylistVersionHash() {
                r2 = this;
                java.lang.Object r0 = r2.storePlaylistVersionHash_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.storePlaylistVersionHash_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public com.google.protobuf.AbstractC4890h getStorePlaylistVersionHashBytes() {
                r2 = this;
                java.lang.Object r0 = r2.storePlaylistVersionHash_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.storePlaylistVersionHash_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public boolean hasCloudCollectionID() {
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

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public boolean hasCloudID() {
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

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public boolean hasCloudUniversalLibraryID() {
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

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public boolean hasDelegateInfoID() {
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

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public boolean hasPlaybackAuthorizationToken() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 256(0x100, float:3.59E-43)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public boolean hasRadioStationID() {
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

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public boolean hasStoreAdamID() {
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

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public boolean hasStorePlaylistGlobalID() {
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

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public boolean hasStorePlaylistVersionHash() {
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
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_ContainerIdentifierSet_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet> r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder> r1 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder mergeFrom(com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r3) {
                r2 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.getDefaultInstance()
                if (r3 != r0) goto L7
                return r2
            L7:
                boolean r0 = r3.hasDelegateInfoID()
                if (r0 == 0) goto L14
                long r0 = r3.getDelegateInfoID()
                r2.setDelegateInfoID(r0)
            L14:
                boolean r0 = r3.hasStoreAdamID()
                if (r0 == 0) goto L21
                long r0 = r3.getStoreAdamID()
                r2.setStoreAdamID(r0)
            L21:
                boolean r0 = r3.hasStorePlaylistGlobalID()
                if (r0 == 0) goto L36
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.f(r3)
                r2.storePlaylistGlobalID_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 4
                r2.bitField0_ = r0
                r2.onChanged()
            L36:
                boolean r0 = r3.hasStorePlaylistVersionHash()
                if (r0 == 0) goto L4b
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.g(r3)
                r2.storePlaylistVersionHash_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 8
                r2.bitField0_ = r0
                r2.onChanged()
            L4b:
                boolean r0 = r3.hasCloudID()
                if (r0 == 0) goto L58
                long r0 = r3.getCloudID()
                r2.setCloudID(r0)
            L58:
                boolean r0 = r3.hasCloudCollectionID()
                if (r0 == 0) goto L6d
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.b(r3)
                r2.cloudCollectionID_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 32
                r2.bitField0_ = r0
                r2.onChanged()
            L6d:
                boolean r0 = r3.hasRadioStationID()
                if (r0 == 0) goto L82
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.e(r3)
                r2.radioStationID_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 64
                r2.bitField0_ = r0
                r2.onChanged()
            L82:
                boolean r0 = r3.hasCloudUniversalLibraryID()
                if (r0 == 0) goto L97
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.c(r3)
                r2.cloudUniversalLibraryID_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 128(0x80, float:1.8E-43)
                r2.bitField0_ = r0
                r2.onChanged()
            L97:
                boolean r0 = r3.hasPlaybackAuthorizationToken()
                if (r0 == 0) goto Lac
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.d(r3)
                r2.playbackAuthorizationToken_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 256(0x100, float:3.59E-43)
                r2.bitField0_ = r0
                r2.onChanged()
            Lac:
                com.google.protobuf.M0 r3 = r3.getUnknownFields()
                r2.mergeUnknownFields(r3)
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.ContainerIdentifierSet
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r2 = (com.apple.android.music.remoteclient.generated.ContainerIdentifierSet) r2
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder mergeFrom(com.google.protobuf.AbstractC4892i r7, com.google.protobuf.C4919x r8) throws java.io.IOException {
                r6 = this;
                r8.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto Lbe
                int r1 = r7.F()     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r2 = 1
                if (r1 == 0) goto L37
                r3 = 8
                if (r1 == r3) goto La8
                r4 = 16
                if (r1 == r4) goto L9a
                r5 = 26
                if (r1 == r5) goto L8c
                r5 = 34
                if (r1 == r5) goto L7f
                r3 = 40
                if (r1 == r3) goto L73
                r3 = 50
                if (r1 == r3) goto L66
                r3 = 58
                if (r1 == r3) goto L59
                r3 = 66
                if (r1 == r3) goto L4c
                r3 = 74
                if (r1 == r3) goto L3f
                boolean r1 = super.parseUnknownField(r7, r8, r1)     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                if (r1 != 0) goto L4
            L37:
                r0 = r2
                goto L4
            L39:
                r7 = move-exception
                goto Lba
            L3c:
                r7 = move-exception
                goto Lb5
            L3f:
                com.google.protobuf.h$h r1 = r7.m()     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r6.playbackAuthorizationToken_ = r1     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r1 = r1 | 256(0x100, float:3.59E-43)
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                goto L4
            L4c:
                com.google.protobuf.h$h r1 = r7.m()     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r6.cloudUniversalLibraryID_ = r1     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r1 = r1 | 128(0x80, float:1.8E-43)
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                goto L4
            L59:
                com.google.protobuf.h$h r1 = r7.m()     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r6.radioStationID_ = r1     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r1 = r1 | 64
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                goto L4
            L66:
                com.google.protobuf.h$h r1 = r7.m()     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r6.cloudCollectionID_ = r1     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r1 = r1 | 32
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                goto L4
            L73:
                long r1 = r7.u()     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r6.cloudID_ = r1     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r1 = r1 | r4
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                goto L4
            L7f:
                com.google.protobuf.h$h r1 = r7.m()     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r6.storePlaylistVersionHash_ = r1     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r1 = r1 | r3
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                goto L4
            L8c:
                com.google.protobuf.h$h r1 = r7.m()     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r6.storePlaylistGlobalID_ = r1     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r1 = r1 | 4
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                goto L4
            L9a:
                long r1 = r7.u()     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r6.storeAdamID_ = r1     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r1 = r1 | 2
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                goto L4
            La8:
                long r3 = r7.u()     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r6.delegateInfoID_ = r3     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r1 = r1 | r2
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                goto L4
            Lb5:
                java.io.IOException r7 = r7.i()     // Catch: java.lang.Throwable -> L39
                throw r7     // Catch: java.lang.Throwable -> L39
            Lba:
                r6.onChanged()
                throw r7
            Lbe:
                r6.onChanged()
                return r6
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = (com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder setCloudCollectionID(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.cloudCollectionID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 32
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder setCloudCollectionIDBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.cloudCollectionID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 32
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder setCloudID(long r1) {
                r0 = this;
                r0.cloudID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder setCloudUniversalLibraryID(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.cloudUniversalLibraryID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 128(0x80, float:1.8E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder setCloudUniversalLibraryIDBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.cloudUniversalLibraryID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 128(0x80, float:1.8E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder setDelegateInfoID(long r1) {
                r0 = this;
                r0.delegateInfoID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = (com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder setPlaybackAuthorizationToken(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.playbackAuthorizationToken_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 256(0x100, float:3.59E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder setPlaybackAuthorizationTokenBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.playbackAuthorizationToken_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 256(0x100, float:3.59E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder setRadioStationID(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.radioStationID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 64
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder setRadioStationIDBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.radioStationID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 64
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = (com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder setStoreAdamID(long r1) {
                r0 = this;
                r0.storeAdamID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder setStorePlaylistGlobalID(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.storePlaylistGlobalID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder setStorePlaylistGlobalIDBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.storePlaylistGlobalID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder setStorePlaylistVersionHash(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.storePlaylistVersionHash_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder setStorePlaylistVersionHashBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.storePlaylistVersionHash_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = (com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0 = new com.apple.android.music.remoteclient.generated.ContainerIdentifierSet
            r0.<init>()
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$1 r0 = new com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.PARSER = r0
            return
    }

    private ContainerIdentifierSet() {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.delegateInfoID_ = r0
            r3.storeAdamID_ = r0
            java.lang.String r2 = ""
            r3.storePlaylistGlobalID_ = r2
            r3.storePlaylistVersionHash_ = r2
            r3.cloudID_ = r0
            r3.cloudCollectionID_ = r2
            r3.radioStationID_ = r2
            r3.cloudUniversalLibraryID_ = r2
            r3.playbackAuthorizationToken_ = r2
            r0 = -1
            r3.memoizedIsInitialized = r0
            r3.storePlaylistGlobalID_ = r2
            r3.storePlaylistVersionHash_ = r2
            r3.cloudCollectionID_ = r2
            r3.radioStationID_ = r2
            r3.cloudUniversalLibraryID_ = r2
            r3.playbackAuthorizationToken_ = r2
            return
    }

    public /* synthetic */ ContainerIdentifierSet(com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private ContainerIdentifierSet(com.google.protobuf.I.b<?> r3) {
            r2 = this;
            r2.<init>(r3)
            r0 = 0
            r2.delegateInfoID_ = r0
            r2.storeAdamID_ = r0
            java.lang.String r3 = ""
            r2.storePlaylistGlobalID_ = r3
            r2.storePlaylistVersionHash_ = r3
            r2.cloudID_ = r0
            r2.cloudCollectionID_ = r3
            r2.radioStationID_ = r3
            r2.cloudUniversalLibraryID_ = r3
            r2.playbackAuthorizationToken_ = r3
            r3 = -1
            r2.memoizedIsInitialized = r3
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object b(com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0) {
            java.lang.Object r0 = r0.cloudCollectionID_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object c(com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0) {
            java.lang.Object r0 = r0.cloudUniversalLibraryID_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object d(com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0) {
            java.lang.Object r0 = r0.playbackAuthorizationToken_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object e(com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0) {
            java.lang.Object r0 = r0.radioStationID_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object f(com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0) {
            java.lang.Object r0 = r0.storePlaylistGlobalID_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object g(com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0) {
            java.lang.Object r0 = r0.storePlaylistVersionHash_
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.ContainerIdentifierSet getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_ContainerIdentifierSet_descriptor
            return r0
    }

    public static /* bridge */ /* synthetic */ void h(com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0, int r1) {
            r0.bitField0_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void i(com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0, java.lang.Object r1) {
            r0.cloudCollectionID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void j(com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0, long r1) {
            r0.cloudID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void k(com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0, java.lang.Object r1) {
            r0.cloudUniversalLibraryID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void l(com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0, long r1) {
            r0.delegateInfoID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void m(com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0, java.lang.Object r1) {
            r0.playbackAuthorizationToken_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void n(com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0, java.lang.Object r1) {
            r0.radioStationID_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder newBuilder(com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r1) {
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static /* bridge */ /* synthetic */ void o(com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0, long r1) {
            r0.storeAdamID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void p(com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0, java.lang.Object r1) {
            r0.storePlaylistGlobalID_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.ContainerIdentifierSet parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet> r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r1 = (com.apple.android.music.remoteclient.generated.ContainerIdentifierSet) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ContainerIdentifierSet parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet> r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r1 = (com.apple.android.music.remoteclient.generated.ContainerIdentifierSet) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ContainerIdentifierSet parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet> r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r1 = (com.apple.android.music.remoteclient.generated.ContainerIdentifierSet) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ContainerIdentifierSet parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet> r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r1 = (com.apple.android.music.remoteclient.generated.ContainerIdentifierSet) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ContainerIdentifierSet parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet> r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r1 = (com.apple.android.music.remoteclient.generated.ContainerIdentifierSet) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ContainerIdentifierSet parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet> r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r1 = (com.apple.android.music.remoteclient.generated.ContainerIdentifierSet) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ContainerIdentifierSet parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet> r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r1 = (com.apple.android.music.remoteclient.generated.ContainerIdentifierSet) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ContainerIdentifierSet parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet> r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r1 = (com.apple.android.music.remoteclient.generated.ContainerIdentifierSet) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ContainerIdentifierSet parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet> r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r1 = (com.apple.android.music.remoteclient.generated.ContainerIdentifierSet) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ContainerIdentifierSet parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet> r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r1 = (com.apple.android.music.remoteclient.generated.ContainerIdentifierSet) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ContainerIdentifierSet parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet> r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r1 = (com.apple.android.music.remoteclient.generated.ContainerIdentifierSet) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ContainerIdentifierSet parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet> r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r1 = (com.apple.android.music.remoteclient.generated.ContainerIdentifierSet) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet> r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.PARSER
            return r0
    }

    public static /* bridge */ /* synthetic */ void q(com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0, java.lang.Object r1) {
            r0.storePlaylistVersionHash_ = r1
            return
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof com.apple.android.music.remoteclient.generated.ContainerIdentifierSet
            if (r1 != 0) goto Ld
            boolean r6 = super.equals(r7)
            return r6
        Ld:
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r7 = (com.apple.android.music.remoteclient.generated.ContainerIdentifierSet) r7
            boolean r1 = r6.hasDelegateInfoID()
            boolean r2 = r7.hasDelegateInfoID()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r6.hasDelegateInfoID()
            if (r1 == 0) goto L2e
            long r1 = r6.getDelegateInfoID()
            long r4 = r7.getDelegateInfoID()
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L2e
            return r3
        L2e:
            boolean r1 = r6.hasStoreAdamID()
            boolean r2 = r7.hasStoreAdamID()
            if (r1 == r2) goto L39
            return r3
        L39:
            boolean r1 = r6.hasStoreAdamID()
            if (r1 == 0) goto L4c
            long r1 = r6.getStoreAdamID()
            long r4 = r7.getStoreAdamID()
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L4c
            return r3
        L4c:
            boolean r1 = r6.hasStorePlaylistGlobalID()
            boolean r2 = r7.hasStorePlaylistGlobalID()
            if (r1 == r2) goto L57
            return r3
        L57:
            boolean r1 = r6.hasStorePlaylistGlobalID()
            if (r1 == 0) goto L6c
            java.lang.String r1 = r6.getStorePlaylistGlobalID()
            java.lang.String r2 = r7.getStorePlaylistGlobalID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L6c
            return r3
        L6c:
            boolean r1 = r6.hasStorePlaylistVersionHash()
            boolean r2 = r7.hasStorePlaylistVersionHash()
            if (r1 == r2) goto L77
            return r3
        L77:
            boolean r1 = r6.hasStorePlaylistVersionHash()
            if (r1 == 0) goto L8c
            java.lang.String r1 = r6.getStorePlaylistVersionHash()
            java.lang.String r2 = r7.getStorePlaylistVersionHash()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L8c
            return r3
        L8c:
            boolean r1 = r6.hasCloudID()
            boolean r2 = r7.hasCloudID()
            if (r1 == r2) goto L97
            return r3
        L97:
            boolean r1 = r6.hasCloudID()
            if (r1 == 0) goto Laa
            long r1 = r6.getCloudID()
            long r4 = r7.getCloudID()
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto Laa
            return r3
        Laa:
            boolean r1 = r6.hasCloudCollectionID()
            boolean r2 = r7.hasCloudCollectionID()
            if (r1 == r2) goto Lb5
            return r3
        Lb5:
            boolean r1 = r6.hasCloudCollectionID()
            if (r1 == 0) goto Lca
            java.lang.String r1 = r6.getCloudCollectionID()
            java.lang.String r2 = r7.getCloudCollectionID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Lca
            return r3
        Lca:
            boolean r1 = r6.hasRadioStationID()
            boolean r2 = r7.hasRadioStationID()
            if (r1 == r2) goto Ld5
            return r3
        Ld5:
            boolean r1 = r6.hasRadioStationID()
            if (r1 == 0) goto Lea
            java.lang.String r1 = r6.getRadioStationID()
            java.lang.String r2 = r7.getRadioStationID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Lea
            return r3
        Lea:
            boolean r1 = r6.hasCloudUniversalLibraryID()
            boolean r2 = r7.hasCloudUniversalLibraryID()
            if (r1 == r2) goto Lf5
            return r3
        Lf5:
            boolean r1 = r6.hasCloudUniversalLibraryID()
            if (r1 == 0) goto L10a
            java.lang.String r1 = r6.getCloudUniversalLibraryID()
            java.lang.String r2 = r7.getCloudUniversalLibraryID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L10a
            return r3
        L10a:
            boolean r1 = r6.hasPlaybackAuthorizationToken()
            boolean r2 = r7.hasPlaybackAuthorizationToken()
            if (r1 == r2) goto L115
            return r3
        L115:
            boolean r1 = r6.hasPlaybackAuthorizationToken()
            if (r1 == 0) goto L12a
            java.lang.String r1 = r6.getPlaybackAuthorizationToken()
            java.lang.String r2 = r7.getPlaybackAuthorizationToken()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L12a
            return r3
        L12a:
            com.google.protobuf.M0 r6 = r6.getUnknownFields()
            com.google.protobuf.M0 r7 = r7.getUnknownFields()
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L139
            return r3
        L139:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public java.lang.String getCloudCollectionID() {
            r2 = this;
            java.lang.Object r0 = r2.cloudCollectionID_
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
            r2.cloudCollectionID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public com.google.protobuf.AbstractC4890h getCloudCollectionIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.cloudCollectionID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.cloudCollectionID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public long getCloudID() {
            r2 = this;
            long r0 = r2.cloudID_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public java.lang.String getCloudUniversalLibraryID() {
            r2 = this;
            java.lang.Object r0 = r2.cloudUniversalLibraryID_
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
            r2.cloudUniversalLibraryID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public com.google.protobuf.AbstractC4890h getCloudUniversalLibraryIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.cloudUniversalLibraryID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.cloudUniversalLibraryID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public long getDelegateInfoID() {
            r2 = this;
            long r0 = r2.delegateInfoID_
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet> r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.PARSER
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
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

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
            r6 = this;
            int r0 = r6.memoizedSize
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            int r0 = r6.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto L13
            long r2 = r6.delegateInfoID_
            int r0 = com.google.protobuf.AbstractC4896k.m(r1, r2)
            goto L14
        L13:
            r0 = 0
        L14:
            int r1 = r6.bitField0_
            r2 = 2
            r1 = r1 & r2
            if (r1 == 0) goto L21
            long r3 = r6.storeAdamID_
            int r1 = com.google.protobuf.AbstractC4896k.m(r2, r3)
            int r0 = r0 + r1
        L21:
            int r1 = r6.bitField0_
            r2 = 4
            r1 = r1 & r2
            if (r1 == 0) goto L2f
            r1 = 3
            java.lang.Object r3 = r6.storePlaylistGlobalID_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r3)
            int r0 = r0 + r1
        L2f:
            int r1 = r6.bitField0_
            r3 = 8
            r1 = r1 & r3
            if (r1 == 0) goto L3d
            java.lang.Object r1 = r6.storePlaylistVersionHash_
            int r1 = com.google.protobuf.I.computeStringSize(r2, r1)
            int r0 = r0 + r1
        L3d:
            int r1 = r6.bitField0_
            r1 = r1 & 16
            if (r1 == 0) goto L4b
            r1 = 5
            long r4 = r6.cloudID_
            int r1 = com.google.protobuf.AbstractC4896k.m(r1, r4)
            int r0 = r0 + r1
        L4b:
            int r1 = r6.bitField0_
            r1 = r1 & 32
            if (r1 == 0) goto L59
            r1 = 6
            java.lang.Object r2 = r6.cloudCollectionID_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r2)
            int r0 = r0 + r1
        L59:
            int r1 = r6.bitField0_
            r1 = r1 & 64
            if (r1 == 0) goto L67
            r1 = 7
            java.lang.Object r2 = r6.radioStationID_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r2)
            int r0 = r0 + r1
        L67:
            int r1 = r6.bitField0_
            r1 = r1 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L74
            java.lang.Object r1 = r6.cloudUniversalLibraryID_
            int r1 = com.google.protobuf.I.computeStringSize(r3, r1)
            int r0 = r0 + r1
        L74:
            int r1 = r6.bitField0_
            r1 = r1 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L83
            r1 = 9
            java.lang.Object r2 = r6.playbackAuthorizationToken_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r2)
            int r0 = r0 + r1
        L83:
            com.google.protobuf.M0 r1 = r6.getUnknownFields()
            int r1 = r1.getSerializedSize()
            int r1 = r1 + r0
            r6.memoizedSize = r1
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public long getStoreAdamID() {
            r2 = this;
            long r0 = r2.storeAdamID_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public java.lang.String getStorePlaylistGlobalID() {
            r2 = this;
            java.lang.Object r0 = r2.storePlaylistGlobalID_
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
            r2.storePlaylistGlobalID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public com.google.protobuf.AbstractC4890h getStorePlaylistGlobalIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.storePlaylistGlobalID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.storePlaylistGlobalID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public java.lang.String getStorePlaylistVersionHash() {
            r2 = this;
            java.lang.Object r0 = r2.storePlaylistVersionHash_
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
            r2.storePlaylistVersionHash_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public com.google.protobuf.AbstractC4890h getStorePlaylistVersionHashBytes() {
            r2 = this;
            java.lang.Object r0 = r2.storePlaylistVersionHash_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.storePlaylistVersionHash_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public boolean hasCloudCollectionID() {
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

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public boolean hasCloudID() {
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

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public boolean hasCloudUniversalLibraryID() {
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

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public boolean hasDelegateInfoID() {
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

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public boolean hasPlaybackAuthorizationToken() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public boolean hasRadioStationID() {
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

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public boolean hasStoreAdamID() {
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

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public boolean hasStorePlaylistGlobalID() {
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

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public boolean hasStorePlaylistVersionHash() {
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

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
            r5 = this;
            int r0 = r5.memoizedHashCode
            if (r0 == 0) goto L5
            return r0
        L5:
            com.google.protobuf.q$b r0 = getDescriptor()
            int r0 = r0.hashCode()
            int r0 = r0 + 779
            boolean r1 = r5.hasDelegateInfoID()
            r2 = 53
            if (r1 == 0) goto L27
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            long r3 = r5.getDelegateInfoID()
            int r1 = com.google.protobuf.K.c(r3)
            int r0 = r0 + r1
        L27:
            boolean r1 = r5.hasStoreAdamID()
            if (r1 == 0) goto L3d
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            long r3 = r5.getStoreAdamID()
            int r1 = com.google.protobuf.K.c(r3)
            int r0 = r0 + r1
        L3d:
            boolean r1 = r5.hasStorePlaylistGlobalID()
            if (r1 == 0) goto L53
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getStorePlaylistGlobalID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L53:
            boolean r1 = r5.hasStorePlaylistVersionHash()
            if (r1 == 0) goto L69
            r1 = 37
            r3 = 4
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getStorePlaylistVersionHash()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L69:
            boolean r1 = r5.hasCloudID()
            if (r1 == 0) goto L7f
            r1 = 37
            r3 = 5
            int r0 = H4.b.a(r0, r1, r3, r2)
            long r3 = r5.getCloudID()
            int r1 = com.google.protobuf.K.c(r3)
            int r0 = r0 + r1
        L7f:
            boolean r1 = r5.hasCloudCollectionID()
            if (r1 == 0) goto L95
            r1 = 37
            r3 = 6
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getCloudCollectionID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L95:
            boolean r1 = r5.hasRadioStationID()
            if (r1 == 0) goto Lab
            r1 = 37
            r3 = 7
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getRadioStationID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        Lab:
            boolean r1 = r5.hasCloudUniversalLibraryID()
            if (r1 == 0) goto Lc2
            r1 = 37
            r3 = 8
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getCloudUniversalLibraryID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        Lc2:
            boolean r1 = r5.hasPlaybackAuthorizationToken()
            if (r1 == 0) goto Ld9
            r1 = 37
            r3 = 9
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getPlaybackAuthorizationToken()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        Ld9:
            int r0 = r0 * 29
            com.google.protobuf.M0 r1 = r5.getUnknownFields()
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            r5.memoizedHashCode = r1
            return r1
    }

    @Override // com.google.protobuf.I
    public com.google.protobuf.I.f internalGetFieldAccessorTable() {
            r2 = this;
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_ContainerIdentifierSet_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet> r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder> r1 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder.class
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
    public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r1 = new com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0 = new com.apple.android.music.remoteclient.generated.ContainerIdentifierSet
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r2 = new com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = new com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r5) throws java.io.IOException {
            r4 = this;
            int r0 = r4.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            long r2 = r4.delegateInfoID_
            r5.T(r1, r2)
        Lb:
            int r0 = r4.bitField0_
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L16
            long r2 = r4.storeAdamID_
            r5.T(r1, r2)
        L16:
            int r0 = r4.bitField0_
            r1 = 4
            r0 = r0 & r1
            if (r0 == 0) goto L22
            r0 = 3
            java.lang.Object r2 = r4.storePlaylistGlobalID_
            com.google.protobuf.I.writeString(r5, r0, r2)
        L22:
            int r0 = r4.bitField0_
            r2 = 8
            r0 = r0 & r2
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r4.storePlaylistVersionHash_
            com.google.protobuf.I.writeString(r5, r1, r0)
        L2e:
            int r0 = r4.bitField0_
            r0 = r0 & 16
            if (r0 == 0) goto L3a
            long r0 = r4.cloudID_
            r3 = 5
            r5.T(r3, r0)
        L3a:
            int r0 = r4.bitField0_
            r0 = r0 & 32
            if (r0 == 0) goto L46
            r0 = 6
            java.lang.Object r1 = r4.cloudCollectionID_
            com.google.protobuf.I.writeString(r5, r0, r1)
        L46:
            int r0 = r4.bitField0_
            r0 = r0 & 64
            if (r0 == 0) goto L52
            r0 = 7
            java.lang.Object r1 = r4.radioStationID_
            com.google.protobuf.I.writeString(r5, r0, r1)
        L52:
            int r0 = r4.bitField0_
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L5d
            java.lang.Object r0 = r4.cloudUniversalLibraryID_
            com.google.protobuf.I.writeString(r5, r2, r0)
        L5d:
            int r0 = r4.bitField0_
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L6a
            r0 = 9
            java.lang.Object r1 = r4.playbackAuthorizationToken_
            com.google.protobuf.I.writeString(r5, r0, r1)
        L6a:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            r4.writeTo(r5)
            return
    }
}
