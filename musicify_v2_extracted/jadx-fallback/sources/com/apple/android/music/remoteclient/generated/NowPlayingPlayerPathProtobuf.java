package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class NowPlayingPlayerPathProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder {
    public static final int CLIENT_FIELD_NUMBER = 2;
    private static final com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf DEFAULT_INSTANCE = null;
    public static final int ORIGIN_FIELD_NUMBER = 1;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> PARSER = null;
    public static final int PLAYER_FIELD_NUMBER = 3;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf client_;
    private byte memoizedIsInitialized;
    private com.apple.android.music.remoteclient.generated.OriginProtobuf origin_;
    private com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf player_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder {
        private int bitField0_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder, com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder> clientBuilder_;
        private com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf client_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.OriginProtobuf, com.apple.android.music.remoteclient.generated.OriginProtobuf.Builder, com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder> originBuilder_;
        private com.apple.android.music.remoteclient.generated.OriginProtobuf origin_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder> playerBuilder_;
        private com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf player_;

        private Builder() {
                r0 = this;
                r0.<init>()
                r0.maybeForceBuilderInitialization()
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
                r0.maybeForceBuilderInitialization()
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r4) {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto L18
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.OriginProtobuf, com.apple.android.music.remoteclient.generated.OriginProtobuf$Builder, com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder> r1 = r3.originBuilder_
                if (r1 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.OriginProtobuf r1 = r3.origin_
                goto L13
            Ld:
                com.google.protobuf.a r1 = r1.b()
                com.apple.android.music.remoteclient.generated.OriginProtobuf r1 = (com.apple.android.music.remoteclient.generated.OriginProtobuf) r1
            L13:
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.d(r4, r1)
                r1 = 1
                goto L19
            L18:
                r1 = 0
            L19:
                r2 = r0 & 2
                if (r2 == 0) goto L2f
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder> r2 = r3.clientBuilder_
                if (r2 != 0) goto L24
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r2 = r3.client_
                goto L2a
            L24:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r2 = (com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf) r2
            L2a:
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.c(r4, r2)
                r1 = r1 | 2
            L2f:
                r0 = r0 & 4
                if (r0 == 0) goto L45
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder> r0 = r3.playerBuilder_
                if (r0 != 0) goto L3a
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r3 = r3.player_
                goto L40
            L3a:
                com.google.protobuf.a r3 = r0.b()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r3 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf) r3
            L40:
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.e(r4, r3)
                r1 = r1 | 4
            L45:
                int r3 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.a(r4)
                r3 = r3 | r1
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.b(r3, r4)
                return
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder, com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder> getClientFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder> r0 = r4.clientBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r1 = r4.getClient()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.clientBuilder_ = r0
                r0 = 0
                r4.client_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder> r4 = r4.clientBuilder_
                return r4
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRNowPlayingPlayerPathProto.internal_static_NowPlayingPlayerPathProtobuf_descriptor
                return r0
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.OriginProtobuf, com.apple.android.music.remoteclient.generated.OriginProtobuf.Builder, com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder> getOriginFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.OriginProtobuf, com.apple.android.music.remoteclient.generated.OriginProtobuf$Builder, com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder> r0 = r4.originBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.OriginProtobuf r1 = r4.getOrigin()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.originBuilder_ = r0
                r0 = 0
                r4.origin_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.OriginProtobuf, com.apple.android.music.remoteclient.generated.OriginProtobuf$Builder, com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder> r4 = r4.originBuilder_
                return r4
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder> getPlayerFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder> r0 = r4.playerBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r1 = r4.getPlayer()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.playerBuilder_ = r0
                r0 = 0
                r4.player_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder> r4 = r4.playerBuilder_
                return r4
        }

        private void maybeForceBuilderInitialization() {
                r1 = this;
                boolean r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.access$000()
                if (r0 == 0) goto Lf
                r1.getOriginFieldBuilder()
                r1.getClientFieldBuilder()
                r1.getPlayerFieldBuilder()
            Lf:
                return
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = new com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf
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
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder clear() {
                r2 = this;
                super.clear()
                r0 = 0
                r2.bitField0_ = r0
                r0 = 0
                r2.origin_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.OriginProtobuf, com.apple.android.music.remoteclient.generated.OriginProtobuf$Builder, com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder> r1 = r2.originBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.originBuilder_ = r0
            L11:
                r2.client_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder> r1 = r2.clientBuilder_
                if (r1 == 0) goto L1b
                r1.f55632a = r0
                r2.clientBuilder_ = r0
            L1b:
                r2.player_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder> r1 = r2.playerBuilder_
                if (r1 == 0) goto L25
                r1.f55632a = r0
                r2.playerBuilder_ = r0
            L25:
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder clearClient() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-3)
                r2.bitField0_ = r0
                r0 = 0
                r2.client_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder> r1 = r2.clientBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.clientBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder clearOrigin() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-2)
                r2.bitField0_ = r0
                r0 = 0
                r2.origin_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.OriginProtobuf, com.apple.android.music.remoteclient.generated.OriginProtobuf$Builder, com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder> r1 = r2.originBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.originBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder clearPlayer() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-5)
                r2.bitField0_ = r0
                r0 = 0
                r2.player_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder> r1 = r2.playerBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.playerBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf getClient() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder> r0 = r1.clientBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r1 = r1.client_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r1 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder getClientBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 2
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getClientFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder getClientOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder> r0 = r1.clientBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r1 = r1.client_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r1 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRNowPlayingPlayerPathProto.internal_static_NowPlayingPlayerPathProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.OriginProtobuf getOrigin() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.OriginProtobuf, com.apple.android.music.remoteclient.generated.OriginProtobuf$Builder, com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder> r0 = r1.originBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.OriginProtobuf r1 = r1.origin_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.OriginProtobuf r1 = com.apple.android.music.remoteclient.generated.OriginProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.OriginProtobuf r1 = (com.apple.android.music.remoteclient.generated.OriginProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.OriginProtobuf.Builder getOriginBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 1
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getOriginFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.OriginProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.OriginProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder getOriginOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.OriginProtobuf, com.apple.android.music.remoteclient.generated.OriginProtobuf$Builder, com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder> r0 = r1.originBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.OriginProtobuf r1 = r1.origin_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.OriginProtobuf r1 = com.apple.android.music.remoteclient.generated.OriginProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf getPlayer() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder> r0 = r1.playerBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r1 = r1.player_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r1 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder getPlayerBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 4
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getPlayerFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder getPlayerOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder> r0 = r1.playerBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r1 = r1.player_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r1 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
        public boolean hasClient() {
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

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
        public boolean hasOrigin() {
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

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
        public boolean hasPlayer() {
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
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRNowPlayingPlayerPathProto.internal_static_NowPlayingPlayerPathProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder mergeClient(com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder> r0 = r2.clientBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 2
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0 = r2.client_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r1 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r2.getClientBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.client_ = r3
                goto L22
            L1f:
                r0.g(r3)
            L22:
                int r3 = r2.bitField0_
                r3 = r3 | 2
                r2.bitField0_ = r3
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2) {
                r1 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.getDefaultInstance()
                if (r2 != r0) goto L7
                return r1
            L7:
                boolean r0 = r2.hasOrigin()
                if (r0 == 0) goto L14
                com.apple.android.music.remoteclient.generated.OriginProtobuf r0 = r2.getOrigin()
                r1.mergeOrigin(r0)
            L14:
                boolean r0 = r2.hasClient()
                if (r0 == 0) goto L21
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0 = r2.getClient()
                r1.mergeClient(r0)
            L21:
                boolean r0 = r2.hasPlayer()
                if (r0 == 0) goto L2e
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0 = r2.getPlayer()
                r1.mergePlayer(r0)
            L2e:
                com.google.protobuf.M0 r2 = r2.getUnknownFields()
                r1.mergeUnknownFields(r2)
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf) r2
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r5, com.google.protobuf.C4919x r6) throws java.io.IOException {
                r4 = this;
                r6.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto L63
                int r1 = r5.F()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r2 = 1
                if (r1 == 0) goto L1f
                r3 = 10
                if (r1 == r3) goto L49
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
                com.google.protobuf.C0 r1 = r4.getPlayerFieldBuilder()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r1 = r1 | 4
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                goto L4
            L37:
                com.google.protobuf.C0 r1 = r4.getClientFieldBuilder()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r1 = r1 | 2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                goto L4
            L49:
                com.google.protobuf.C0 r1 = r4.getOriginFieldBuilder()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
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
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder mergeOrigin(com.apple.android.music.remoteclient.generated.OriginProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.OriginProtobuf, com.apple.android.music.remoteclient.generated.OriginProtobuf$Builder, com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder> r0 = r2.originBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 1
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.OriginProtobuf r0 = r2.origin_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.OriginProtobuf r1 = com.apple.android.music.remoteclient.generated.OriginProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.OriginProtobuf$Builder r0 = r2.getOriginBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.origin_ = r3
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

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder mergePlayer(com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder> r0 = r2.playerBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 4
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0 = r2.player_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r1 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r2.getPlayerBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.player_ = r3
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
        public final com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder setClient(com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder> r0 = r1.clientBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r2 = r2.build()
                r1.client_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 2
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder setClient(com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder> r0 = r1.clientBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.client_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r2 = r2 | 2
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder setOrigin(com.apple.android.music.remoteclient.generated.OriginProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.OriginProtobuf, com.apple.android.music.remoteclient.generated.OriginProtobuf$Builder, com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder> r0 = r1.originBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.OriginProtobuf r2 = r2.build()
                r1.origin_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.OriginProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 1
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder setOrigin(com.apple.android.music.remoteclient.generated.OriginProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.OriginProtobuf, com.apple.android.music.remoteclient.generated.OriginProtobuf$Builder, com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder> r0 = r1.originBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.origin_ = r2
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

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder setPlayer(com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder> r0 = r1.playerBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r2 = r2.build()
                r1.player_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 4
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder setPlayer(com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder> r0 = r1.playerBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.player_ = r2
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

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = new com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.PARSER = r0
            return
    }

    private NowPlayingPlayerPathProtobuf() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.memoizedIsInitialized = r0
            return
    }

    public /* synthetic */ NowPlayingPlayerPathProtobuf(com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private NowPlayingPlayerPathProtobuf(com.google.protobuf.I.b<?> r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = -1
            r0.memoizedIsInitialized = r1
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* synthetic */ boolean access$000() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* bridge */ /* synthetic */ void b(int r0, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1) {
            r1.bitField0_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void c(com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0, com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r1) {
            r0.client_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void d(com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0, com.apple.android.music.remoteclient.generated.OriginProtobuf r1) {
            r0.origin_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void e(com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0, com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r1) {
            r0.player_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRNowPlayingPlayerPathProto.internal_static_NowPlayingPlayerPathProtobuf_descriptor
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1) {
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf
            if (r1 != 0) goto Ld
            boolean r4 = super.equals(r5)
            return r4
        Ld:
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r5 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf) r5
            boolean r1 = r4.hasOrigin()
            boolean r2 = r5.hasOrigin()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r4.hasOrigin()
            if (r1 == 0) goto L30
            com.apple.android.music.remoteclient.generated.OriginProtobuf r1 = r4.getOrigin()
            com.apple.android.music.remoteclient.generated.OriginProtobuf r2 = r5.getOrigin()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L30
            return r3
        L30:
            boolean r1 = r4.hasClient()
            boolean r2 = r5.hasClient()
            if (r1 == r2) goto L3b
            return r3
        L3b:
            boolean r1 = r4.hasClient()
            if (r1 == 0) goto L50
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r1 = r4.getClient()
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r2 = r5.getClient()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L50
            return r3
        L50:
            boolean r1 = r4.hasPlayer()
            boolean r2 = r5.hasPlayer()
            if (r1 == r2) goto L5b
            return r3
        L5b:
            boolean r1 = r4.hasPlayer()
            if (r1 == 0) goto L70
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r1 = r4.getPlayer()
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r2 = r5.getPlayer()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L70
            return r3
        L70:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L7f
            return r3
        L7f:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf getClient() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0 = r0.client_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder getClientOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0 = r0.client_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.OriginProtobuf getOrigin() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.OriginProtobuf r0 = r0.origin_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.OriginProtobuf r0 = com.apple.android.music.remoteclient.generated.OriginProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.OriginProtobufOrBuilder getOriginOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.OriginProtobuf r0 = r0.origin_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.OriginProtobuf r0 = com.apple.android.music.remoteclient.generated.OriginProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.PARSER
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf getPlayer() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0 = r0.player_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder getPlayerOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0 = r0.player_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.getDefaultInstance()
        L8:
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
            if (r0 == 0) goto L15
            com.apple.android.music.remoteclient.generated.OriginProtobuf r0 = r3.getOrigin()
            int r0 = com.google.protobuf.AbstractC4896k.o(r1, r0)
            goto L16
        L15:
            r0 = 0
        L16:
            int r1 = r3.bitField0_
            r2 = 2
            r1 = r1 & r2
            if (r1 == 0) goto L25
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r1 = r3.getClient()
            int r1 = com.google.protobuf.AbstractC4896k.o(r2, r1)
            int r0 = r0 + r1
        L25:
            int r1 = r3.bitField0_
            r1 = r1 & 4
            if (r1 == 0) goto L35
            r1 = 3
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r2 = r3.getPlayer()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r2)
            int r0 = r0 + r1
        L35:
            com.google.protobuf.M0 r1 = r3.getUnknownFields()
            int r1 = r1.getSerializedSize()
            int r1 = r1 + r0
            r3.memoizedSize = r1
            return r1
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
    public boolean hasClient() {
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

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
    public boolean hasOrigin() {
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

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder
    public boolean hasPlayer() {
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
            boolean r1 = r4.hasOrigin()
            r2 = 53
            if (r1 == 0) goto L27
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.OriginProtobuf r1 = r4.getOrigin()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L27:
            boolean r1 = r4.hasClient()
            if (r1 == 0) goto L3d
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r1 = r4.getClient()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L3d:
            boolean r1 = r4.hasPlayer()
            if (r1 == 0) goto L53
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r1 = r4.getPlayer()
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRNowPlayingPlayerPathProto.internal_static_NowPlayingPlayerPathProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder.class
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
    public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = new com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r3) throws java.io.IOException {
            r2 = this;
            int r0 = r2.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Ld
            com.apple.android.music.remoteclient.generated.OriginProtobuf r0 = r2.getOrigin()
            r3.J(r1, r0)
        Ld:
            int r0 = r2.bitField0_
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L1a
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0 = r2.getClient()
            r3.J(r1, r0)
        L1a:
            int r0 = r2.bitField0_
            r0 = r0 & 4
            if (r0 == 0) goto L28
            r0 = 3
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r1 = r2.getPlayer()
            r3.J(r0, r1)
        L28:
            com.google.protobuf.M0 r2 = r2.getUnknownFields()
            r2.writeTo(r3)
            return
    }
}
