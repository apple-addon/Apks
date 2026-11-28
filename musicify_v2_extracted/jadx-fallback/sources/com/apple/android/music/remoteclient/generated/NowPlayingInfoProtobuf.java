package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class NowPlayingInfoProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder {
    public static final int ALBUM_FIELD_NUMBER = 1;
    public static final int ARTIST_FIELD_NUMBER = 2;
    public static final int ARTWORKDATADIGEST_FIELD_NUMBER = 16;
    private static final com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf DEFAULT_INSTANCE = null;
    public static final int DURATION_FIELD_NUMBER = 3;
    public static final int ELAPSEDTIME_FIELD_NUMBER = 4;
    public static final int ISADVERTISEMENT_FIELD_NUMBER = 18;
    public static final int ISALWAYSLIVE_FIELD_NUMBER = 17;
    public static final int ISEXPLICITTRACK_FIELD_NUMBER = 11;
    public static final int ISMUSICAPP_FIELD_NUMBER = 12;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf> PARSER = null;
    public static final int PLAYBACKRATE_FIELD_NUMBER = 5;
    public static final int RADIOSTATIONHASH_FIELD_NUMBER = 14;
    public static final int RADIOSTATIONIDENTIFIER_FIELD_NUMBER = 13;
    public static final int RADIOSTATIONNAME_FIELD_NUMBER = 15;
    public static final int REPEATMODE_FIELD_NUMBER = 6;
    public static final int SHUFFLEMODE_FIELD_NUMBER = 7;
    public static final int TIMESTAMP_FIELD_NUMBER = 8;
    public static final int TITLE_FIELD_NUMBER = 9;
    public static final int UNIQUEIDENTIFIER_FIELD_NUMBER = 10;
    private static final long serialVersionUID = 0;
    private volatile java.lang.Object album_;
    private volatile java.lang.Object artist_;
    private com.google.protobuf.AbstractC4890h artworkDataDigest_;
    private int bitField0_;
    private double duration_;
    private double elapsedTime_;
    private boolean isAdvertisement_;
    private boolean isAlwaysLive_;
    private boolean isExplicitTrack_;
    private boolean isMusicApp_;
    private byte memoizedIsInitialized;
    private float playbackRate_;
    private volatile java.lang.Object radioStationHash_;
    private long radioStationIdentifier_;
    private volatile java.lang.Object radioStationName_;
    private int repeatMode_;
    private int shuffleMode_;
    private double timestamp_;
    private volatile java.lang.Object title_;
    private long uniqueIdentifier_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder {
        private java.lang.Object album_;
        private java.lang.Object artist_;
        private com.google.protobuf.AbstractC4890h artworkDataDigest_;
        private int bitField0_;
        private double duration_;
        private double elapsedTime_;
        private boolean isAdvertisement_;
        private boolean isAlwaysLive_;
        private boolean isExplicitTrack_;
        private boolean isMusicApp_;
        private float playbackRate_;
        private java.lang.Object radioStationHash_;
        private long radioStationIdentifier_;
        private java.lang.Object radioStationName_;
        private int repeatMode_;
        private int shuffleMode_;
        private double timestamp_;
        private java.lang.Object title_;
        private long uniqueIdentifier_;

        private Builder() {
                r2 = this;
                r2.<init>()
                java.lang.String r0 = ""
                r2.album_ = r0
                r2.artist_ = r0
                r1 = 0
                r2.repeatMode_ = r1
                r2.shuffleMode_ = r1
                r2.title_ = r0
                r2.radioStationHash_ = r0
                r2.radioStationName_ = r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.f55854b
                r2.artworkDataDigest_ = r0
                return
        }

        public /* synthetic */ Builder(int r1) {
                r0 = this;
                r0.<init>()
                return
        }

        private Builder(com.google.protobuf.I.c r2) {
                r1 = this;
                r1.<init>(r2)
                java.lang.String r2 = ""
                r1.album_ = r2
                r1.artist_ = r2
                r0 = 0
                r1.repeatMode_ = r0
                r1.shuffleMode_ = r0
                r1.title_ = r2
                r1.radioStationHash_ = r2
                r1.radioStationName_ = r2
                com.google.protobuf.h$h r2 = com.google.protobuf.AbstractC4890h.f55854b
                r1.artworkDataDigest_ = r2
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r5) {
                r4 = this;
                int r0 = r4.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                java.lang.Object r1 = r4.album_
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.g(r5, r1)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 2
                if (r2 == 0) goto L19
                java.lang.Object r2 = r4.artist_
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.h(r5, r2)
                r1 = r1 | 2
            L19:
                r2 = r0 & 4
                if (r2 == 0) goto L24
                double r2 = r4.duration_
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.k(r5, r2)
                r1 = r1 | 4
            L24:
                r2 = r0 & 8
                if (r2 == 0) goto L2f
                double r2 = r4.elapsedTime_
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.l(r5, r2)
                r1 = r1 | 8
            L2f:
                r2 = r0 & 16
                if (r2 == 0) goto L3a
                float r2 = r4.playbackRate_
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.q(r5, r2)
                r1 = r1 | 16
            L3a:
                r2 = r0 & 32
                if (r2 == 0) goto L45
                int r2 = r4.repeatMode_
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.u(r5, r2)
                r1 = r1 | 32
            L45:
                r2 = r0 & 64
                if (r2 == 0) goto L50
                int r2 = r4.shuffleMode_
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.v(r5, r2)
                r1 = r1 | 64
            L50:
                r2 = r0 & 128(0x80, float:1.8E-43)
                if (r2 == 0) goto L5b
                double r2 = r4.timestamp_
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.w(r5, r2)
                r1 = r1 | 128(0x80, float:1.8E-43)
            L5b:
                r2 = r0 & 256(0x100, float:3.59E-43)
                if (r2 == 0) goto L66
                java.lang.Object r2 = r4.title_
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.x(r5, r2)
                r1 = r1 | 256(0x100, float:3.59E-43)
            L66:
                r2 = r0 & 512(0x200, float:7.17E-43)
                if (r2 == 0) goto L71
                long r2 = r4.uniqueIdentifier_
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.y(r5, r2)
                r1 = r1 | 512(0x200, float:7.17E-43)
            L71:
                r2 = r0 & 1024(0x400, float:1.435E-42)
                if (r2 == 0) goto L7c
                boolean r2 = r4.isExplicitTrack_
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.o(r5, r2)
                r1 = r1 | 1024(0x400, float:1.435E-42)
            L7c:
                r2 = r0 & 2048(0x800, float:2.87E-42)
                if (r2 == 0) goto L87
                boolean r2 = r4.isMusicApp_
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.p(r5, r2)
                r1 = r1 | 2048(0x800, float:2.87E-42)
            L87:
                r2 = r0 & 4096(0x1000, float:5.74E-42)
                if (r2 == 0) goto L92
                long r2 = r4.radioStationIdentifier_
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.s(r5, r2)
                r1 = r1 | 4096(0x1000, float:5.74E-42)
            L92:
                r2 = r0 & 8192(0x2000, float:1.148E-41)
                if (r2 == 0) goto L9d
                java.lang.Object r2 = r4.radioStationHash_
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.r(r5, r2)
                r1 = r1 | 8192(0x2000, float:1.148E-41)
            L9d:
                r2 = r0 & 16384(0x4000, float:2.2959E-41)
                if (r2 == 0) goto La8
                java.lang.Object r2 = r4.radioStationName_
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.t(r5, r2)
                r1 = r1 | 16384(0x4000, float:2.2959E-41)
            La8:
                r2 = 32768(0x8000, float:4.5918E-41)
                r3 = r0 & r2
                if (r3 == 0) goto Lb5
                com.google.protobuf.h r3 = r4.artworkDataDigest_
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.i(r5, r3)
                r1 = r1 | r2
            Lb5:
                r2 = 65536(0x10000, float:9.1835E-41)
                r3 = r0 & r2
                if (r3 == 0) goto Lc1
                boolean r3 = r4.isAlwaysLive_
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.n(r5, r3)
                r1 = r1 | r2
            Lc1:
                r2 = 131072(0x20000, float:1.83671E-40)
                r0 = r0 & r2
                if (r0 == 0) goto Lcc
                boolean r4 = r4.isAdvertisement_
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.m(r5, r4)
                r1 = r1 | r2
            Lcc:
                int r4 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.c(r5)
                r4 = r4 | r1
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.j(r5, r4)
                return
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRNowPlayingInfoProto.internal_static_NowPlayingInfoProtobuf_descriptor
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = new com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf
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
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder clear() {
                r5 = this;
                super.clear()
                r0 = 0
                r5.bitField0_ = r0
                java.lang.String r1 = ""
                r5.album_ = r1
                r5.artist_ = r1
                r2 = 0
                r5.duration_ = r2
                r5.elapsedTime_ = r2
                r4 = 0
                r5.playbackRate_ = r4
                r5.repeatMode_ = r0
                r5.shuffleMode_ = r0
                r5.timestamp_ = r2
                r5.title_ = r1
                r2 = 0
                r5.uniqueIdentifier_ = r2
                r5.isExplicitTrack_ = r0
                r5.isMusicApp_ = r0
                r5.radioStationIdentifier_ = r2
                r5.radioStationHash_ = r1
                r5.radioStationName_ = r1
                com.google.protobuf.h$h r1 = com.google.protobuf.AbstractC4890h.f55854b
                r5.artworkDataDigest_ = r1
                r5.isAlwaysLive_ = r0
                r5.isAdvertisement_ = r0
                return r5
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder clearAlbum() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getAlbum()
                r1.album_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder clearArtist() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getArtist()
                r1.artist_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder clearArtworkDataDigest() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -32769(0xffffffffffff7fff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.getDefaultInstance()
                com.google.protobuf.h r0 = r0.getArtworkDataDigest()
                r2.artworkDataDigest_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder clearDuration() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-5)
                r2.bitField0_ = r0
                r0 = 0
                r2.duration_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder clearElapsedTime() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-9)
                r2.bitField0_ = r0
                r0 = 0
                r2.elapsedTime_ = r0
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder clearIsAdvertisement() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -131073(0xfffffffffffdffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.isAdvertisement_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder clearIsAlwaysLive() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -65537(0xfffffffffffeffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.isAlwaysLive_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder clearIsExplicitTrack() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-1025(0xfffffffffffffbff, float:NaN))
                r1.bitField0_ = r0
                r0 = 0
                r1.isExplicitTrack_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder clearIsMusicApp() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-2049(0xfffffffffffff7ff, float:NaN))
                r1.bitField0_ = r0
                r0 = 0
                r1.isMusicApp_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder clearPlaybackRate() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-17)
                r1.bitField0_ = r0
                r0 = 0
                r1.playbackRate_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder clearRadioStationHash() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getRadioStationHash()
                r1.radioStationHash_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-8193(0xffffffffffffdfff, float:NaN))
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder clearRadioStationIdentifier() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-4097(0xffffffffffffefff, float:NaN))
                r2.bitField0_ = r0
                r0 = 0
                r2.radioStationIdentifier_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder clearRadioStationName() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getRadioStationName()
                r1.radioStationName_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-16385(0xffffffffffffbfff, float:NaN))
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder clearRepeatMode() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-33)
                r1.bitField0_ = r0
                r0 = 0
                r1.repeatMode_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder clearShuffleMode() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-65)
                r1.bitField0_ = r0
                r0 = 0
                r1.shuffleMode_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder clearTimestamp() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-129(0xffffffffffffff7f, float:NaN))
                r2.bitField0_ = r0
                r0 = 0
                r2.timestamp_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder clearTitle() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getTitle()
                r1.title_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-257(0xfffffffffffffeff, float:NaN))
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder clearUniqueIdentifier() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-513(0xfffffffffffffdff, float:NaN))
                r2.bitField0_ = r0
                r0 = 0
                r2.uniqueIdentifier_ = r0
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public java.lang.String getAlbum() {
                r2 = this;
                java.lang.Object r0 = r2.album_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.album_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getAlbumBytes() {
                r2 = this;
                java.lang.Object r0 = r2.album_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.album_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public java.lang.String getArtist() {
                r2 = this;
                java.lang.Object r0 = r2.artist_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.artist_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getArtistBytes() {
                r2 = this;
                java.lang.Object r0 = r2.artist_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.artist_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getArtworkDataDigest() {
                r0 = this;
                com.google.protobuf.h r0 = r0.artworkDataDigest_
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRNowPlayingInfoProto.internal_static_NowPlayingInfoProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public double getDuration() {
                r2 = this;
                double r0 = r2.duration_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public double getElapsedTime() {
                r2 = this;
                double r0 = r2.elapsedTime_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean getIsAdvertisement() {
                r0 = this;
                boolean r0 = r0.isAdvertisement_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean getIsAlwaysLive() {
                r0 = this;
                boolean r0 = r0.isAlwaysLive_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean getIsExplicitTrack() {
                r0 = this;
                boolean r0 = r0.isExplicitTrack_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean getIsMusicApp() {
                r0 = this;
                boolean r0 = r0.isMusicApp_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public float getPlaybackRate() {
                r0 = this;
                float r0 = r0.playbackRate_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public java.lang.String getRadioStationHash() {
                r2 = this;
                java.lang.Object r0 = r2.radioStationHash_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.radioStationHash_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getRadioStationHashBytes() {
                r2 = this;
                java.lang.Object r0 = r2.radioStationHash_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.radioStationHash_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public long getRadioStationIdentifier() {
                r2 = this;
                long r0 = r2.radioStationIdentifier_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public java.lang.String getRadioStationName() {
                r2 = this;
                java.lang.Object r0 = r2.radioStationName_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.radioStationName_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getRadioStationNameBytes() {
                r2 = this;
                java.lang.Object r0 = r2.radioStationName_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.radioStationName_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.RepeatModeProtobuf getRepeatMode() {
                r0 = this;
                int r0 = r0.repeatMode_
                com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r0 = com.apple.android.music.remoteclient.generated.RepeatModeProtobuf.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r0 = com.apple.android.music.remoteclient.generated.RepeatModeProtobuf.RepeatModeProtobuf_Unknown
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf getShuffleMode() {
                r0 = this;
                int r0 = r0.shuffleMode_
                com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r0 = com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r0 = com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf.ShuffleModeProtobuf_Unknown
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public double getTimestamp() {
                r2 = this;
                double r0 = r2.timestamp_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public long getUniqueIdentifier() {
                r2 = this;
                long r0 = r2.uniqueIdentifier_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasAlbum() {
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

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasArtist() {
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

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasArtworkDataDigest() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 32768(0x8000, float:4.5918E-41)
                r1 = r1 & r0
                if (r1 == 0) goto La
                r1 = 1
                return r1
            La:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasDuration() {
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

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasElapsedTime() {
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

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasIsAdvertisement() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 131072(0x20000, float:1.83671E-40)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasIsAlwaysLive() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 65536(0x10000, float:9.1835E-41)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasIsExplicitTrack() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 1024(0x400, float:1.435E-42)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasIsMusicApp() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 2048(0x800, float:2.87E-42)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasPlaybackRate() {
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

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasRadioStationHash() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 8192(0x2000, float:1.148E-41)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasRadioStationIdentifier() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 4096(0x1000, float:5.74E-42)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasRadioStationName() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 16384(0x4000, float:2.2959E-41)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasRepeatMode() {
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

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasShuffleMode() {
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

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasTimestamp() {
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

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasTitle() {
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

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
        public boolean hasUniqueIdentifier() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 512(0x200, float:7.17E-43)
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
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRNowPlayingInfoProto.internal_static_NowPlayingInfoProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r3) {
                r2 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.getDefaultInstance()
                if (r3 != r0) goto L7
                return r2
            L7:
                boolean r0 = r3.hasAlbum()
                if (r0 == 0) goto L1c
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.a(r3)
                r2.album_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 1
                r2.bitField0_ = r0
                r2.onChanged()
            L1c:
                boolean r0 = r3.hasArtist()
                if (r0 == 0) goto L31
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.b(r3)
                r2.artist_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 2
                r2.bitField0_ = r0
                r2.onChanged()
            L31:
                boolean r0 = r3.hasDuration()
                if (r0 == 0) goto L3e
                double r0 = r3.getDuration()
                r2.setDuration(r0)
            L3e:
                boolean r0 = r3.hasElapsedTime()
                if (r0 == 0) goto L4b
                double r0 = r3.getElapsedTime()
                r2.setElapsedTime(r0)
            L4b:
                boolean r0 = r3.hasPlaybackRate()
                if (r0 == 0) goto L58
                float r0 = r3.getPlaybackRate()
                r2.setPlaybackRate(r0)
            L58:
                boolean r0 = r3.hasRepeatMode()
                if (r0 == 0) goto L65
                com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r0 = r3.getRepeatMode()
                r2.setRepeatMode(r0)
            L65:
                boolean r0 = r3.hasShuffleMode()
                if (r0 == 0) goto L72
                com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r0 = r3.getShuffleMode()
                r2.setShuffleMode(r0)
            L72:
                boolean r0 = r3.hasTimestamp()
                if (r0 == 0) goto L7f
                double r0 = r3.getTimestamp()
                r2.setTimestamp(r0)
            L7f:
                boolean r0 = r3.hasTitle()
                if (r0 == 0) goto L94
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.f(r3)
                r2.title_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 256(0x100, float:3.59E-43)
                r2.bitField0_ = r0
                r2.onChanged()
            L94:
                boolean r0 = r3.hasUniqueIdentifier()
                if (r0 == 0) goto La1
                long r0 = r3.getUniqueIdentifier()
                r2.setUniqueIdentifier(r0)
            La1:
                boolean r0 = r3.hasIsExplicitTrack()
                if (r0 == 0) goto Lae
                boolean r0 = r3.getIsExplicitTrack()
                r2.setIsExplicitTrack(r0)
            Lae:
                boolean r0 = r3.hasIsMusicApp()
                if (r0 == 0) goto Lbb
                boolean r0 = r3.getIsMusicApp()
                r2.setIsMusicApp(r0)
            Lbb:
                boolean r0 = r3.hasRadioStationIdentifier()
                if (r0 == 0) goto Lc8
                long r0 = r3.getRadioStationIdentifier()
                r2.setRadioStationIdentifier(r0)
            Lc8:
                boolean r0 = r3.hasRadioStationHash()
                if (r0 == 0) goto Ldd
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.d(r3)
                r2.radioStationHash_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 8192(0x2000, float:1.148E-41)
                r2.bitField0_ = r0
                r2.onChanged()
            Ldd:
                boolean r0 = r3.hasRadioStationName()
                if (r0 == 0) goto Lf2
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.e(r3)
                r2.radioStationName_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 16384(0x4000, float:2.2959E-41)
                r2.bitField0_ = r0
                r2.onChanged()
            Lf2:
                boolean r0 = r3.hasArtworkDataDigest()
                if (r0 == 0) goto Lff
                com.google.protobuf.h r0 = r3.getArtworkDataDigest()
                r2.setArtworkDataDigest(r0)
            Lff:
                boolean r0 = r3.hasIsAlwaysLive()
                if (r0 == 0) goto L10c
                boolean r0 = r3.getIsAlwaysLive()
                r2.setIsAlwaysLive(r0)
            L10c:
                boolean r0 = r3.hasIsAdvertisement()
                if (r0 == 0) goto L119
                boolean r0 = r3.getIsAdvertisement()
                r2.setIsAdvertisement(r0)
            L119:
                com.google.protobuf.M0 r3 = r3.getUnknownFields()
                r2.mergeUnknownFields(r3)
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r2 = (com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf) r2
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r4, com.google.protobuf.C4919x r5) throws java.io.IOException {
                r3 = this;
                r5.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto L135
                int r1 = r4.F()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2 = 1
                switch(r1) {
                    case 0: goto L14;
                    case 10: goto L11f;
                    case 18: goto L111;
                    case 25: goto L103;
                    case 33: goto Lf5;
                    case 45: goto Le7;
                    case 48: goto Lcd;
                    case 56: goto Lb3;
                    case 65: goto La5;
                    case 74: goto L97;
                    case 80: goto L89;
                    case 88: goto L7b;
                    case 96: goto L6e;
                    case 104: goto L61;
                    case 114: goto L54;
                    case 122: goto L47;
                    case 130: goto L38;
                    case 136: goto L2a;
                    case 144: goto L1c;
                    default: goto Le;
                }     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
            Le:
                boolean r1 = super.parseUnknownField(r4, r5, r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                if (r1 != 0) goto L4
            L14:
                r0 = r2
                goto L4
            L16:
                r4 = move-exception
                goto L131
            L19:
                r4 = move-exception
                goto L12c
            L1c:
                boolean r1 = r4.l()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.isAdvertisement_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2 = 131072(0x20000, float:1.83671E-40)
                r1 = r1 | r2
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L2a:
                boolean r1 = r4.l()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.isAlwaysLive_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2 = 65536(0x10000, float:9.1835E-41)
                r1 = r1 | r2
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L38:
                com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.artworkDataDigest_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2 = 32768(0x8000, float:4.5918E-41)
                r1 = r1 | r2
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L47:
                com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.radioStationName_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 16384(0x4000, float:2.2959E-41)
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L54:
                com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.radioStationHash_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 8192(0x2000, float:1.148E-41)
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L61:
                long r1 = r4.u()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.radioStationIdentifier_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 4096(0x1000, float:5.74E-42)
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L6e:
                boolean r1 = r4.l()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.isMusicApp_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 2048(0x800, float:2.87E-42)
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L7b:
                boolean r1 = r4.l()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.isExplicitTrack_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 1024(0x400, float:1.435E-42)
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L89:
                long r1 = r4.H()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.uniqueIdentifier_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 512(0x200, float:7.17E-43)
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L97:
                com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.title_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 256(0x100, float:3.59E-43)
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            La5:
                double r1 = r4.n()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.timestamp_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 128(0x80, float:1.8E-43)
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            Lb3:
                int r1 = r4.o()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r2 = com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf.forNumber(r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                if (r2 != 0) goto Lc3
                r2 = 7
                r3.mergeUnknownVarintField(r2, r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            Lc3:
                r3.shuffleMode_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 64
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            Lcd:
                int r1 = r4.o()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r2 = com.apple.android.music.remoteclient.generated.RepeatModeProtobuf.forNumber(r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                if (r2 != 0) goto Ldd
                r2 = 6
                r3.mergeUnknownVarintField(r2, r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            Ldd:
                r3.repeatMode_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 32
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            Le7:
                float r1 = r4.r()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.playbackRate_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 16
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            Lf5:
                double r1 = r4.n()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.elapsedTime_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 8
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L103:
                double r1 = r4.n()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.duration_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 4
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L111:
                com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.artist_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 2
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L11f:
                com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.album_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | r2
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L12c:
                java.io.IOException r4 = r4.i()     // Catch: java.lang.Throwable -> L16
                throw r4     // Catch: java.lang.Throwable -> L16
            L131:
                r3.onChanged()
                throw r4
            L135:
                r3.onChanged()
                return r3
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder setAlbum(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.album_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder setAlbumBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.album_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder setArtist(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.artist_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder setArtistBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.artist_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder setArtworkDataDigest(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.artworkDataDigest_ = r2
                int r2 = r1.bitField0_
                r0 = 32768(0x8000, float:4.5918E-41)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder setDuration(double r1) {
                r0 = this;
                r0.duration_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder setElapsedTime(double r1) {
                r0 = this;
                r0.elapsedTime_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder setIsAdvertisement(boolean r2) {
                r1 = this;
                r1.isAdvertisement_ = r2
                int r2 = r1.bitField0_
                r0 = 131072(0x20000, float:1.83671E-40)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder setIsAlwaysLive(boolean r2) {
                r1 = this;
                r1.isAlwaysLive_ = r2
                int r2 = r1.bitField0_
                r0 = 65536(0x10000, float:9.1835E-41)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder setIsExplicitTrack(boolean r1) {
                r0 = this;
                r0.isExplicitTrack_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1024(0x400, float:1.435E-42)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder setIsMusicApp(boolean r1) {
                r0 = this;
                r0.isMusicApp_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2048(0x800, float:2.87E-42)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder setPlaybackRate(float r1) {
                r0 = this;
                r0.playbackRate_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder setRadioStationHash(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.radioStationHash_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8192(0x2000, float:1.148E-41)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder setRadioStationHashBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.radioStationHash_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8192(0x2000, float:1.148E-41)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder setRadioStationIdentifier(long r1) {
                r0 = this;
                r0.radioStationIdentifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4096(0x1000, float:5.74E-42)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder setRadioStationName(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.radioStationName_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16384(0x4000, float:2.2959E-41)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder setRadioStationNameBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.radioStationName_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16384(0x4000, float:2.2959E-41)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder setRepeatMode(com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r2) {
                r1 = this;
                r2.getClass()
                int r0 = r1.bitField0_
                r0 = r0 | 32
                r1.bitField0_ = r0
                int r2 = r2.getNumber()
                r1.repeatMode_ = r2
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder setShuffleMode(com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r2) {
                r1 = this;
                r2.getClass()
                int r0 = r1.bitField0_
                r0 = r0 | 64
                r1.bitField0_ = r0
                int r2 = r2.getNumber()
                r1.shuffleMode_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder setTimestamp(double r1) {
                r0 = this;
                r0.timestamp_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 128(0x80, float:1.8E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder setTitle(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.title_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 256(0x100, float:3.59E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder setTitleBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.title_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 256(0x100, float:3.59E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder setUniqueIdentifier(long r1) {
                r0 = this;
                r0.uniqueIdentifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 512(0x200, float:7.17E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = new com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.PARSER = r0
            return
    }

    private NowPlayingInfoProtobuf() {
            r4 = this;
            r4.<init>()
            java.lang.String r0 = ""
            r4.album_ = r0
            r4.artist_ = r0
            r1 = 0
            r4.duration_ = r1
            r4.elapsedTime_ = r1
            r3 = 0
            r4.playbackRate_ = r3
            r3 = 0
            r4.repeatMode_ = r3
            r4.shuffleMode_ = r3
            r4.timestamp_ = r1
            r4.title_ = r0
            r1 = 0
            r4.uniqueIdentifier_ = r1
            r4.isExplicitTrack_ = r3
            r4.isMusicApp_ = r3
            r4.radioStationIdentifier_ = r1
            r4.radioStationHash_ = r0
            r4.radioStationName_ = r0
            com.google.protobuf.h$h r1 = com.google.protobuf.AbstractC4890h.f55854b
            r4.artworkDataDigest_ = r1
            r4.isAlwaysLive_ = r3
            r4.isAdvertisement_ = r3
            r2 = -1
            r4.memoizedIsInitialized = r2
            r4.album_ = r0
            r4.artist_ = r0
            r4.repeatMode_ = r3
            r4.shuffleMode_ = r3
            r4.title_ = r0
            r4.radioStationHash_ = r0
            r4.radioStationName_ = r0
            r4.artworkDataDigest_ = r1
            return
    }

    public /* synthetic */ NowPlayingInfoProtobuf(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private NowPlayingInfoProtobuf(com.google.protobuf.I.b<?> r4) {
            r3 = this;
            r3.<init>(r4)
            java.lang.String r4 = ""
            r3.album_ = r4
            r3.artist_ = r4
            r0 = 0
            r3.duration_ = r0
            r3.elapsedTime_ = r0
            r2 = 0
            r3.playbackRate_ = r2
            r2 = 0
            r3.repeatMode_ = r2
            r3.shuffleMode_ = r2
            r3.timestamp_ = r0
            r3.title_ = r4
            r0 = 0
            r3.uniqueIdentifier_ = r0
            r3.isExplicitTrack_ = r2
            r3.isMusicApp_ = r2
            r3.radioStationIdentifier_ = r0
            r3.radioStationHash_ = r4
            r3.radioStationName_ = r4
            com.google.protobuf.h$h r4 = com.google.protobuf.AbstractC4890h.f55854b
            r3.artworkDataDigest_ = r4
            r3.isAlwaysLive_ = r2
            r3.isAdvertisement_ = r2
            r4 = -1
            r3.memoizedIsInitialized = r4
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object a(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0) {
            java.lang.Object r0 = r0.album_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object b(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0) {
            java.lang.Object r0 = r0.artist_
            return r0
    }

    public static /* bridge */ /* synthetic */ int c(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object d(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0) {
            java.lang.Object r0 = r0.radioStationHash_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object e(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0) {
            java.lang.Object r0 = r0.radioStationName_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object f(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0) {
            java.lang.Object r0 = r0.title_
            return r0
    }

    public static /* bridge */ /* synthetic */ void g(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0, java.lang.Object r1) {
            r0.album_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRNowPlayingInfoProto.internal_static_NowPlayingInfoProtobuf_descriptor
            return r0
    }

    public static /* bridge */ /* synthetic */ void h(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0, java.lang.Object r1) {
            r0.artist_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void i(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0, com.google.protobuf.AbstractC4890h r1) {
            r0.artworkDataDigest_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void j(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0, int r1) {
            r0.bitField0_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void k(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0, double r1) {
            r0.duration_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void l(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0, double r1) {
            r0.elapsedTime_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void m(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0, boolean r1) {
            r0.isAdvertisement_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void n(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0, boolean r1) {
            r0.isAlwaysLive_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r1) {
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static /* bridge */ /* synthetic */ void o(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0, boolean r1) {
            r0.isExplicitTrack_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void p(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0, boolean r1) {
            r0.isMusicApp_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.PARSER
            return r0
    }

    public static /* bridge */ /* synthetic */ void q(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0, float r1) {
            r0.playbackRate_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void r(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0, java.lang.Object r1) {
            r0.radioStationHash_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void s(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0, long r1) {
            r0.radioStationIdentifier_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void t(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0, java.lang.Object r1) {
            r0.radioStationName_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void u(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0, int r1) {
            r0.repeatMode_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void v(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0, int r1) {
            r0.shuffleMode_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void w(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0, double r1) {
            r0.timestamp_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void x(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0, java.lang.Object r1) {
            r0.title_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void y(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0, long r1) {
            r0.uniqueIdentifier_ = r1
            return
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf
            if (r1 != 0) goto Ld
            boolean r6 = super.equals(r7)
            return r6
        Ld:
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r7 = (com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf) r7
            boolean r1 = r6.hasAlbum()
            boolean r2 = r7.hasAlbum()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r6.hasAlbum()
            if (r1 == 0) goto L30
            java.lang.String r1 = r6.getAlbum()
            java.lang.String r2 = r7.getAlbum()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L30
            return r3
        L30:
            boolean r1 = r6.hasArtist()
            boolean r2 = r7.hasArtist()
            if (r1 == r2) goto L3b
            return r3
        L3b:
            boolean r1 = r6.hasArtist()
            if (r1 == 0) goto L50
            java.lang.String r1 = r6.getArtist()
            java.lang.String r2 = r7.getArtist()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L50
            return r3
        L50:
            boolean r1 = r6.hasDuration()
            boolean r2 = r7.hasDuration()
            if (r1 == r2) goto L5b
            return r3
        L5b:
            boolean r1 = r6.hasDuration()
            if (r1 == 0) goto L76
            double r1 = r6.getDuration()
            long r1 = java.lang.Double.doubleToLongBits(r1)
            double r4 = r7.getDuration()
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L76
            return r3
        L76:
            boolean r1 = r6.hasElapsedTime()
            boolean r2 = r7.hasElapsedTime()
            if (r1 == r2) goto L81
            return r3
        L81:
            boolean r1 = r6.hasElapsedTime()
            if (r1 == 0) goto L9c
            double r1 = r6.getElapsedTime()
            long r1 = java.lang.Double.doubleToLongBits(r1)
            double r4 = r7.getElapsedTime()
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L9c
            return r3
        L9c:
            boolean r1 = r6.hasPlaybackRate()
            boolean r2 = r7.hasPlaybackRate()
            if (r1 == r2) goto La7
            return r3
        La7:
            boolean r1 = r6.hasPlaybackRate()
            if (r1 == 0) goto Lc0
            float r1 = r6.getPlaybackRate()
            int r1 = java.lang.Float.floatToIntBits(r1)
            float r2 = r7.getPlaybackRate()
            int r2 = java.lang.Float.floatToIntBits(r2)
            if (r1 == r2) goto Lc0
            return r3
        Lc0:
            boolean r1 = r6.hasRepeatMode()
            boolean r2 = r7.hasRepeatMode()
            if (r1 == r2) goto Lcb
            return r3
        Lcb:
            boolean r1 = r6.hasRepeatMode()
            if (r1 == 0) goto Ld8
            int r1 = r6.repeatMode_
            int r2 = r7.repeatMode_
            if (r1 == r2) goto Ld8
            return r3
        Ld8:
            boolean r1 = r6.hasShuffleMode()
            boolean r2 = r7.hasShuffleMode()
            if (r1 == r2) goto Le3
            return r3
        Le3:
            boolean r1 = r6.hasShuffleMode()
            if (r1 == 0) goto Lf0
            int r1 = r6.shuffleMode_
            int r2 = r7.shuffleMode_
            if (r1 == r2) goto Lf0
            return r3
        Lf0:
            boolean r1 = r6.hasTimestamp()
            boolean r2 = r7.hasTimestamp()
            if (r1 == r2) goto Lfb
            return r3
        Lfb:
            boolean r1 = r6.hasTimestamp()
            if (r1 == 0) goto L116
            double r1 = r6.getTimestamp()
            long r1 = java.lang.Double.doubleToLongBits(r1)
            double r4 = r7.getTimestamp()
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L116
            return r3
        L116:
            boolean r1 = r6.hasTitle()
            boolean r2 = r7.hasTitle()
            if (r1 == r2) goto L121
            return r3
        L121:
            boolean r1 = r6.hasTitle()
            if (r1 == 0) goto L136
            java.lang.String r1 = r6.getTitle()
            java.lang.String r2 = r7.getTitle()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L136
            return r3
        L136:
            boolean r1 = r6.hasUniqueIdentifier()
            boolean r2 = r7.hasUniqueIdentifier()
            if (r1 == r2) goto L141
            return r3
        L141:
            boolean r1 = r6.hasUniqueIdentifier()
            if (r1 == 0) goto L154
            long r1 = r6.getUniqueIdentifier()
            long r4 = r7.getUniqueIdentifier()
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L154
            return r3
        L154:
            boolean r1 = r6.hasIsExplicitTrack()
            boolean r2 = r7.hasIsExplicitTrack()
            if (r1 == r2) goto L15f
            return r3
        L15f:
            boolean r1 = r6.hasIsExplicitTrack()
            if (r1 == 0) goto L170
            boolean r1 = r6.getIsExplicitTrack()
            boolean r2 = r7.getIsExplicitTrack()
            if (r1 == r2) goto L170
            return r3
        L170:
            boolean r1 = r6.hasIsMusicApp()
            boolean r2 = r7.hasIsMusicApp()
            if (r1 == r2) goto L17b
            return r3
        L17b:
            boolean r1 = r6.hasIsMusicApp()
            if (r1 == 0) goto L18c
            boolean r1 = r6.getIsMusicApp()
            boolean r2 = r7.getIsMusicApp()
            if (r1 == r2) goto L18c
            return r3
        L18c:
            boolean r1 = r6.hasRadioStationIdentifier()
            boolean r2 = r7.hasRadioStationIdentifier()
            if (r1 == r2) goto L197
            return r3
        L197:
            boolean r1 = r6.hasRadioStationIdentifier()
            if (r1 == 0) goto L1aa
            long r1 = r6.getRadioStationIdentifier()
            long r4 = r7.getRadioStationIdentifier()
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L1aa
            return r3
        L1aa:
            boolean r1 = r6.hasRadioStationHash()
            boolean r2 = r7.hasRadioStationHash()
            if (r1 == r2) goto L1b5
            return r3
        L1b5:
            boolean r1 = r6.hasRadioStationHash()
            if (r1 == 0) goto L1ca
            java.lang.String r1 = r6.getRadioStationHash()
            java.lang.String r2 = r7.getRadioStationHash()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L1ca
            return r3
        L1ca:
            boolean r1 = r6.hasRadioStationName()
            boolean r2 = r7.hasRadioStationName()
            if (r1 == r2) goto L1d5
            return r3
        L1d5:
            boolean r1 = r6.hasRadioStationName()
            if (r1 == 0) goto L1ea
            java.lang.String r1 = r6.getRadioStationName()
            java.lang.String r2 = r7.getRadioStationName()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L1ea
            return r3
        L1ea:
            boolean r1 = r6.hasArtworkDataDigest()
            boolean r2 = r7.hasArtworkDataDigest()
            if (r1 == r2) goto L1f5
            return r3
        L1f5:
            boolean r1 = r6.hasArtworkDataDigest()
            if (r1 == 0) goto L20a
            com.google.protobuf.h r1 = r6.getArtworkDataDigest()
            com.google.protobuf.h r2 = r7.getArtworkDataDigest()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L20a
            return r3
        L20a:
            boolean r1 = r6.hasIsAlwaysLive()
            boolean r2 = r7.hasIsAlwaysLive()
            if (r1 == r2) goto L215
            return r3
        L215:
            boolean r1 = r6.hasIsAlwaysLive()
            if (r1 == 0) goto L226
            boolean r1 = r6.getIsAlwaysLive()
            boolean r2 = r7.getIsAlwaysLive()
            if (r1 == r2) goto L226
            return r3
        L226:
            boolean r1 = r6.hasIsAdvertisement()
            boolean r2 = r7.hasIsAdvertisement()
            if (r1 == r2) goto L231
            return r3
        L231:
            boolean r1 = r6.hasIsAdvertisement()
            if (r1 == 0) goto L242
            boolean r1 = r6.getIsAdvertisement()
            boolean r2 = r7.getIsAdvertisement()
            if (r1 == r2) goto L242
            return r3
        L242:
            com.google.protobuf.M0 r6 = r6.getUnknownFields()
            com.google.protobuf.M0 r7 = r7.getUnknownFields()
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L251
            return r3
        L251:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public java.lang.String getAlbum() {
            r2 = this;
            java.lang.Object r0 = r2.album_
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
            r2.album_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getAlbumBytes() {
            r2 = this;
            java.lang.Object r0 = r2.album_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.album_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public java.lang.String getArtist() {
            r2 = this;
            java.lang.Object r0 = r2.artist_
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
            r2.artist_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getArtistBytes() {
            r2 = this;
            java.lang.Object r0 = r2.artist_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.artist_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getArtworkDataDigest() {
            r0 = this;
            com.google.protobuf.h r0 = r0.artworkDataDigest_
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public double getDuration() {
            r2 = this;
            double r0 = r2.duration_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public double getElapsedTime() {
            r2 = this;
            double r0 = r2.elapsedTime_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean getIsAdvertisement() {
            r0 = this;
            boolean r0 = r0.isAdvertisement_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean getIsAlwaysLive() {
            r0 = this;
            boolean r0 = r0.isAlwaysLive_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean getIsExplicitTrack() {
            r0 = this;
            boolean r0 = r0.isExplicitTrack_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean getIsMusicApp() {
            r0 = this;
            boolean r0 = r0.isMusicApp_
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.PARSER
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public float getPlaybackRate() {
            r0 = this;
            float r0 = r0.playbackRate_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public java.lang.String getRadioStationHash() {
            r2 = this;
            java.lang.Object r0 = r2.radioStationHash_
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
            r2.radioStationHash_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getRadioStationHashBytes() {
            r2 = this;
            java.lang.Object r0 = r2.radioStationHash_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.radioStationHash_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public long getRadioStationIdentifier() {
            r2 = this;
            long r0 = r2.radioStationIdentifier_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public java.lang.String getRadioStationName() {
            r2 = this;
            java.lang.Object r0 = r2.radioStationName_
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
            r2.radioStationName_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getRadioStationNameBytes() {
            r2 = this;
            java.lang.Object r0 = r2.radioStationName_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.radioStationName_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.RepeatModeProtobuf getRepeatMode() {
            r0 = this;
            int r0 = r0.repeatMode_
            com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r0 = com.apple.android.music.remoteclient.generated.RepeatModeProtobuf.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r0 = com.apple.android.music.remoteclient.generated.RepeatModeProtobuf.RepeatModeProtobuf_Unknown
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
            if (r0 == 0) goto L13
            java.lang.Object r0 = r5.album_
            int r0 = com.google.protobuf.I.computeStringSize(r1, r0)
            goto L14
        L13:
            r0 = 0
        L14:
            int r1 = r5.bitField0_
            r2 = 2
            r1 = r1 & r2
            if (r1 == 0) goto L21
            java.lang.Object r1 = r5.artist_
            int r1 = com.google.protobuf.I.computeStringSize(r2, r1)
            int r0 = r0 + r1
        L21:
            int r1 = r5.bitField0_
            r2 = 4
            r1 = r1 & r2
            if (r1 == 0) goto L2d
            r1 = 3
            int r1 = com.google.protobuf.AbstractC4896k.e(r1)
            int r0 = r0 + r1
        L2d:
            int r1 = r5.bitField0_
            r3 = 8
            r1 = r1 & r3
            if (r1 == 0) goto L39
            int r1 = com.google.protobuf.AbstractC4896k.e(r2)
            int r0 = r0 + r1
        L39:
            int r1 = r5.bitField0_
            r2 = 16
            r1 = r1 & r2
            if (r1 == 0) goto L46
            r1 = 5
            int r1 = com.google.protobuf.AbstractC4896k.i(r1)
            int r0 = r0 + r1
        L46:
            int r1 = r5.bitField0_
            r1 = r1 & 32
            if (r1 == 0) goto L54
            r1 = 6
            int r4 = r5.repeatMode_
            int r1 = com.google.protobuf.AbstractC4896k.f(r1, r4)
            int r0 = r0 + r1
        L54:
            int r1 = r5.bitField0_
            r1 = r1 & 64
            if (r1 == 0) goto L62
            r1 = 7
            int r4 = r5.shuffleMode_
            int r1 = com.google.protobuf.AbstractC4896k.f(r1, r4)
            int r0 = r0 + r1
        L62:
            int r1 = r5.bitField0_
            r1 = r1 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L6d
            int r1 = com.google.protobuf.AbstractC4896k.e(r3)
            int r0 = r0 + r1
        L6d:
            int r1 = r5.bitField0_
            r1 = r1 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L7c
            r1 = 9
            java.lang.Object r3 = r5.title_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r3)
            int r0 = r0 + r1
        L7c:
            int r1 = r5.bitField0_
            r1 = r1 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L8b
            r1 = 10
            long r3 = r5.uniqueIdentifier_
            int r1 = com.google.protobuf.AbstractC4896k.t(r1, r3)
            int r0 = r0 + r1
        L8b:
            int r1 = r5.bitField0_
            r1 = r1 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L98
            r1 = 11
            int r1 = com.google.protobuf.AbstractC4896k.b(r1)
            int r0 = r0 + r1
        L98:
            int r1 = r5.bitField0_
            r1 = r1 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto La5
            r1 = 12
            int r1 = com.google.protobuf.AbstractC4896k.b(r1)
            int r0 = r0 + r1
        La5:
            int r1 = r5.bitField0_
            r1 = r1 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto Lb4
            r1 = 13
            long r3 = r5.radioStationIdentifier_
            int r1 = com.google.protobuf.AbstractC4896k.m(r1, r3)
            int r0 = r0 + r1
        Lb4:
            int r1 = r5.bitField0_
            r1 = r1 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto Lc3
            r1 = 14
            java.lang.Object r3 = r5.radioStationHash_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r3)
            int r0 = r0 + r1
        Lc3:
            int r1 = r5.bitField0_
            r1 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto Ld2
            r1 = 15
            java.lang.Object r3 = r5.radioStationName_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r3)
            int r0 = r0 + r1
        Ld2:
            int r1 = r5.bitField0_
            r3 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r3
            if (r1 == 0) goto Le1
            com.google.protobuf.h r1 = r5.artworkDataDigest_
            int r1 = com.google.protobuf.AbstractC4896k.c(r2, r1)
            int r0 = r0 + r1
        Le1:
            int r1 = r5.bitField0_
            r2 = 65536(0x10000, float:9.1835E-41)
            r1 = r1 & r2
            if (r1 == 0) goto Lef
            r1 = 17
            int r1 = com.google.protobuf.AbstractC4896k.b(r1)
            int r0 = r0 + r1
        Lef:
            int r1 = r5.bitField0_
            r2 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r2
            if (r1 == 0) goto Lfd
            r1 = 18
            int r1 = com.google.protobuf.AbstractC4896k.b(r1)
            int r0 = r0 + r1
        Lfd:
            com.google.protobuf.M0 r1 = r5.getUnknownFields()
            int r1 = r1.getSerializedSize()
            int r1 = r1 + r0
            r5.memoizedSize = r1
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf getShuffleMode() {
            r0 = this;
            int r0 = r0.shuffleMode_
            com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r0 = com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r0 = com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf.ShuffleModeProtobuf_Unknown
        La:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public double getTimestamp() {
            r2 = this;
            double r0 = r2.timestamp_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public long getUniqueIdentifier() {
            r2 = this;
            long r0 = r2.uniqueIdentifier_
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasAlbum() {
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

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasArtist() {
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

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasArtworkDataDigest() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasDuration() {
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

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasElapsedTime() {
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

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasIsAdvertisement() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasIsAlwaysLive() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 65536(0x10000, float:9.1835E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasIsExplicitTrack() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasIsMusicApp() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasPlaybackRate() {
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

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasRadioStationHash() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasRadioStationIdentifier() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasRadioStationName() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasRepeatMode() {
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

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasShuffleMode() {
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

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasTimestamp() {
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

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasTitle() {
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

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder
    public boolean hasUniqueIdentifier() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 512(0x200, float:7.17E-43)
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
            boolean r1 = r5.hasAlbum()
            r2 = 53
            if (r1 == 0) goto L27
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getAlbum()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L27:
            boolean r1 = r5.hasArtist()
            if (r1 == 0) goto L3d
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getArtist()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L3d:
            boolean r1 = r5.hasDuration()
            if (r1 == 0) goto L57
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            double r3 = r5.getDuration()
            long r3 = java.lang.Double.doubleToLongBits(r3)
            int r1 = com.google.protobuf.K.c(r3)
            int r0 = r0 + r1
        L57:
            boolean r1 = r5.hasElapsedTime()
            if (r1 == 0) goto L71
            r1 = 37
            r3 = 4
            int r0 = H4.b.a(r0, r1, r3, r2)
            double r3 = r5.getElapsedTime()
            long r3 = java.lang.Double.doubleToLongBits(r3)
            int r1 = com.google.protobuf.K.c(r3)
            int r0 = r0 + r1
        L71:
            boolean r1 = r5.hasPlaybackRate()
            if (r1 == 0) goto L87
            r1 = 37
            r3 = 5
            int r0 = H4.b.a(r0, r1, r3, r2)
            float r1 = r5.getPlaybackRate()
            int r1 = java.lang.Float.floatToIntBits(r1)
            int r0 = r0 + r1
        L87:
            boolean r1 = r5.hasRepeatMode()
            if (r1 == 0) goto L97
            r1 = 37
            r3 = 6
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r5.repeatMode_
            int r0 = r0 + r1
        L97:
            boolean r1 = r5.hasShuffleMode()
            if (r1 == 0) goto La7
            r1 = 37
            r3 = 7
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r5.shuffleMode_
            int r0 = r0 + r1
        La7:
            boolean r1 = r5.hasTimestamp()
            if (r1 == 0) goto Lc2
            r1 = 37
            r3 = 8
            int r0 = H4.b.a(r0, r1, r3, r2)
            double r3 = r5.getTimestamp()
            long r3 = java.lang.Double.doubleToLongBits(r3)
            int r1 = com.google.protobuf.K.c(r3)
            int r0 = r0 + r1
        Lc2:
            boolean r1 = r5.hasTitle()
            if (r1 == 0) goto Ld9
            r1 = 37
            r3 = 9
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getTitle()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        Ld9:
            boolean r1 = r5.hasUniqueIdentifier()
            if (r1 == 0) goto Lf0
            r1 = 37
            r3 = 10
            int r0 = H4.b.a(r0, r1, r3, r2)
            long r3 = r5.getUniqueIdentifier()
            int r1 = com.google.protobuf.K.c(r3)
            int r0 = r0 + r1
        Lf0:
            boolean r1 = r5.hasIsExplicitTrack()
            if (r1 == 0) goto L107
            r1 = 37
            r3 = 11
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r5.getIsExplicitTrack()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L107:
            boolean r1 = r5.hasIsMusicApp()
            if (r1 == 0) goto L11e
            r1 = 37
            r3 = 12
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r5.getIsMusicApp()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L11e:
            boolean r1 = r5.hasRadioStationIdentifier()
            if (r1 == 0) goto L135
            r1 = 37
            r3 = 13
            int r0 = H4.b.a(r0, r1, r3, r2)
            long r3 = r5.getRadioStationIdentifier()
            int r1 = com.google.protobuf.K.c(r3)
            int r0 = r0 + r1
        L135:
            boolean r1 = r5.hasRadioStationHash()
            if (r1 == 0) goto L14c
            r1 = 37
            r3 = 14
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getRadioStationHash()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L14c:
            boolean r1 = r5.hasRadioStationName()
            if (r1 == 0) goto L163
            r1 = 37
            r3 = 15
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getRadioStationName()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L163:
            boolean r1 = r5.hasArtworkDataDigest()
            if (r1 == 0) goto L17a
            r1 = 37
            r3 = 16
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.google.protobuf.h r1 = r5.getArtworkDataDigest()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L17a:
            boolean r1 = r5.hasIsAlwaysLive()
            if (r1 == 0) goto L191
            r1 = 37
            r3 = 17
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r5.getIsAlwaysLive()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L191:
            boolean r1 = r5.hasIsAdvertisement()
            if (r1 == 0) goto L1a8
            r1 = 37
            r3 = 18
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r5.getIsAdvertisement()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L1a8:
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRNowPlayingInfoProto.internal_static_NowPlayingInfoProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder.class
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
    public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = new com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r6) throws java.io.IOException {
            r5 = this;
            int r0 = r5.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            java.lang.Object r0 = r5.album_
            com.google.protobuf.I.writeString(r6, r1, r0)
        Lb:
            int r0 = r5.bitField0_
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L16
            java.lang.Object r0 = r5.artist_
            com.google.protobuf.I.writeString(r6, r1, r0)
        L16:
            int r0 = r5.bitField0_
            r1 = 4
            r0 = r0 & r1
            if (r0 == 0) goto L22
            r0 = 3
            double r2 = r5.duration_
            r6.B(r0, r2)
        L22:
            int r0 = r5.bitField0_
            r2 = 8
            r0 = r0 & r2
            if (r0 == 0) goto L2e
            double r3 = r5.elapsedTime_
            r6.B(r1, r3)
        L2e:
            int r0 = r5.bitField0_
            r1 = 16
            r0 = r0 & r1
            if (r0 == 0) goto L3b
            r0 = 5
            float r3 = r5.playbackRate_
            r6.G(r3, r0)
        L3b:
            int r0 = r5.bitField0_
            r0 = r0 & 32
            if (r0 == 0) goto L47
            int r0 = r5.repeatMode_
            r3 = 6
            r6.H(r3, r0)
        L47:
            int r0 = r5.bitField0_
            r0 = r0 & 64
            if (r0 == 0) goto L53
            int r0 = r5.shuffleMode_
            r3 = 7
            r6.H(r3, r0)
        L53:
            int r0 = r5.bitField0_
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L5e
            double r3 = r5.timestamp_
            r6.B(r2, r3)
        L5e:
            int r0 = r5.bitField0_
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L6b
            r0 = 9
            java.lang.Object r2 = r5.title_
            com.google.protobuf.I.writeString(r6, r0, r2)
        L6b:
            int r0 = r5.bitField0_
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L78
            r0 = 10
            long r2 = r5.uniqueIdentifier_
            r6.T(r0, r2)
        L78:
            int r0 = r5.bitField0_
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L85
            r0 = 11
            boolean r2 = r5.isExplicitTrack_
            r6.x(r0, r2)
        L85:
            int r0 = r5.bitField0_
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L92
            r0 = 12
            boolean r2 = r5.isMusicApp_
            r6.x(r0, r2)
        L92:
            int r0 = r5.bitField0_
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L9f
            long r2 = r5.radioStationIdentifier_
            r0 = 13
            r6.T(r0, r2)
        L9f:
            int r0 = r5.bitField0_
            r0 = r0 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto Lac
            r0 = 14
            java.lang.Object r2 = r5.radioStationHash_
            com.google.protobuf.I.writeString(r6, r0, r2)
        Lac:
            int r0 = r5.bitField0_
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto Lb9
            r0 = 15
            java.lang.Object r2 = r5.radioStationName_
            com.google.protobuf.I.writeString(r6, r0, r2)
        Lb9:
            int r0 = r5.bitField0_
            r2 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 & r2
            if (r0 == 0) goto Lc6
            com.google.protobuf.h r0 = r5.artworkDataDigest_
            r6.z(r1, r0)
        Lc6:
            int r0 = r5.bitField0_
            r1 = 65536(0x10000, float:9.1835E-41)
            r0 = r0 & r1
            if (r0 == 0) goto Ld4
            r0 = 17
            boolean r1 = r5.isAlwaysLive_
            r6.x(r0, r1)
        Ld4:
            int r0 = r5.bitField0_
            r1 = 131072(0x20000, float:1.83671E-40)
            r0 = r0 & r1
            if (r0 == 0) goto Le2
            r0 = 18
            boolean r1 = r5.isAdvertisement_
            r6.x(r0, r1)
        Le2:
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            r5.writeTo(r6)
            return
    }
}
