package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class ClientUpdatesConfigurationProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder {
    public static final int ARTWORKUPDATES_FIELD_NUMBER = 2;
    private static final com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf DEFAULT_INSTANCE = null;
    public static final int KEYBOARDUPDATES_FIELD_NUMBER = 4;
    public static final int NOWPLAYINGUPDATES_FIELD_NUMBER = 1;
    public static final int OUTPUTDEVICEUPDATES_FIELD_NUMBER = 5;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf> PARSER = null;
    public static final int SUBSCRIBEDPLAYERPATHS_FIELD_NUMBER = 7;
    public static final int SYSTEMENDPOINTUPDATES_FIELD_NUMBER = 6;
    public static final int VOLUMEUPDATES_FIELD_NUMBER = 3;
    private static final long serialVersionUID = 0;
    private boolean artworkUpdates_;
    private int bitField0_;
    private boolean keyboardUpdates_;
    private byte memoizedIsInitialized;
    private boolean nowPlayingUpdates_;
    private boolean outputDeviceUpdates_;
    private java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> subscribedPlayerPaths_;
    private boolean systemEndpointUpdates_;
    private boolean volumeUpdates_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder {
        private boolean artworkUpdates_;
        private int bitField0_;
        private boolean keyboardUpdates_;
        private boolean nowPlayingUpdates_;
        private boolean outputDeviceUpdates_;
        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> subscribedPlayerPathsBuilder_;
        private java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> subscribedPlayerPaths_;
        private boolean systemEndpointUpdates_;
        private boolean volumeUpdates_;

        private Builder() {
                r1 = this;
                r1.<init>()
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.subscribedPlayerPaths_ = r0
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
                r0.subscribedPlayerPaths_ = r1
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r4) {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                boolean r1 = r3.nowPlayingUpdates_
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.f(r4, r1)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 2
                if (r2 == 0) goto L19
                boolean r2 = r3.artworkUpdates_
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.c(r4, r2)
                r1 = r1 | 2
            L19:
                r2 = r0 & 4
                if (r2 == 0) goto L24
                boolean r2 = r3.volumeUpdates_
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.j(r4, r2)
                r1 = r1 | 4
            L24:
                r2 = r0 & 8
                if (r2 == 0) goto L2f
                boolean r2 = r3.keyboardUpdates_
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.e(r4, r2)
                r1 = r1 | 8
            L2f:
                r2 = r0 & 16
                if (r2 == 0) goto L3a
                boolean r2 = r3.outputDeviceUpdates_
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.g(r4, r2)
                r1 = r1 | 16
            L3a:
                r0 = r0 & 32
                if (r0 == 0) goto L45
                boolean r3 = r3.systemEndpointUpdates_
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.i(r4, r3)
                r1 = r1 | 32
            L45:
                int r3 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.a(r4)
                r3 = r3 | r1
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.d(r4, r3)
                return
        }

        private void buildPartialRepeatedFields(com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.subscribedPlayerPathsBuilder_
                if (r0 != 0) goto L1e
                int r0 = r1.bitField0_
                r0 = r0 & 64
                if (r0 == 0) goto L18
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r1.subscribedPlayerPaths_
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                r1.subscribedPlayerPaths_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-65)
                r1.bitField0_ = r0
            L18:
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r1 = r1.subscribedPlayerPaths_
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.h(r2, r1)
                return
            L1e:
                java.util.List r1 = r0.g()
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.h(r2, r1)
                return
        }

        private void ensureSubscribedPlayerPathsIsMutable() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & 64
                if (r0 != 0) goto L15
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r1 = r2.subscribedPlayerPaths_
                r0.<init>(r1)
                r2.subscribedPlayerPaths_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 64
                r2.bitField0_ = r0
            L15:
                return
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRClientUpdatesConfigurationProto.internal_static_ClientUpdatesConfigurationProtobuf_descriptor
                return r0
        }

        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> getSubscribedPlayerPathsFieldBuilder() {
                r5 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r5.subscribedPlayerPathsBuilder_
                if (r0 != 0) goto L21
                com.google.protobuf.z0 r0 = new com.google.protobuf.z0
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r1 = r5.subscribedPlayerPaths_
                int r2 = r5.bitField0_
                r2 = r2 & 64
                if (r2 == 0) goto L10
                r2 = 1
                goto L11
            L10:
                r2 = 0
            L11:
                com.google.protobuf.I$c r3 = r5.getParentForChildren()
                boolean r4 = r5.isClean()
                r0.<init>(r1, r2, r3, r4)
                r5.subscribedPlayerPathsBuilder_ = r0
                r0 = 0
                r5.subscribedPlayerPaths_ = r0
            L21:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r5 = r5.subscribedPlayerPathsBuilder_
                return r5
        }

        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder addAllSubscribedPlayerPaths(java.lang.Iterable<? extends com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.subscribedPlayerPathsBuilder_
                if (r0 != 0) goto L10
                r1.ensureSubscribedPlayerPathsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r1.subscribedPlayerPaths_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
            L10:
                r0.b(r2)
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder addSubscribedPlayerPaths(int r2, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.subscribedPlayerPathsBuilder_
                if (r0 != 0) goto L14
                r1.ensureSubscribedPlayerPathsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r1.subscribedPlayerPaths_
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r3 = r3.build()
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r3 = r3.build()
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder addSubscribedPlayerPaths(int r2, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.subscribedPlayerPathsBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureSubscribedPlayerPathsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r1.subscribedPlayerPaths_
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder addSubscribedPlayerPaths(com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.subscribedPlayerPathsBuilder_
                if (r0 != 0) goto L14
                r1.ensureSubscribedPlayerPathsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r1.subscribedPlayerPaths_
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2 = r2.build()
                r0.add(r2)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2 = r2.build()
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder addSubscribedPlayerPaths(com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.subscribedPlayerPathsBuilder_
                if (r0 != 0) goto L13
                r2.getClass()
                r1.ensureSubscribedPlayerPathsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r1.subscribedPlayerPaths_
                r0.add(r2)
                r1.onChanged()
                return r1
            L13:
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder addSubscribedPlayerPathsBuilder() {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getSubscribedPlayerPathsFieldBuilder()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.d(r0)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder addSubscribedPlayerPathsBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getSubscribedPlayerPathsFieldBuilder()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.c(r2, r0)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder) r1
                return r1
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0 = new com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf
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
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder clear() {
                r2 = this;
                super.clear()
                r0 = 0
                r2.bitField0_ = r0
                r2.nowPlayingUpdates_ = r0
                r2.artworkUpdates_ = r0
                r2.volumeUpdates_ = r0
                r2.keyboardUpdates_ = r0
                r2.outputDeviceUpdates_ = r0
                r2.systemEndpointUpdates_ = r0
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r2.subscribedPlayerPathsBuilder_
                if (r0 != 0) goto L1b
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r2.subscribedPlayerPaths_ = r0
                goto L21
            L1b:
                r1 = 0
                r2.subscribedPlayerPaths_ = r1
                r0.h()
            L21:
                int r0 = r2.bitField0_
                r0 = r0 & (-65)
                r2.bitField0_ = r0
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder clearArtworkUpdates() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
                r0 = 0
                r1.artworkUpdates_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder clearKeyboardUpdates() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-9)
                r1.bitField0_ = r0
                r0 = 0
                r1.keyboardUpdates_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder clearNowPlayingUpdates() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r0 = 0
                r1.nowPlayingUpdates_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder clearOutputDeviceUpdates() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-17)
                r1.bitField0_ = r0
                r0 = 0
                r1.outputDeviceUpdates_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder clearSubscribedPlayerPaths() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.subscribedPlayerPathsBuilder_
                if (r0 != 0) goto L12
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.subscribedPlayerPaths_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-65)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
            L12:
                r0.h()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder clearSystemEndpointUpdates() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-33)
                r1.bitField0_ = r0
                r0 = 0
                r1.systemEndpointUpdates_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder clearVolumeUpdates() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
                r0 = 0
                r1.volumeUpdates_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public boolean getArtworkUpdates() {
                r0 = this;
                boolean r0 = r0.artworkUpdates_
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRClientUpdatesConfigurationProto.internal_static_ClientUpdatesConfigurationProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public boolean getKeyboardUpdates() {
                r0 = this;
                boolean r0 = r0.keyboardUpdates_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public boolean getNowPlayingUpdates() {
                r0 = this;
                boolean r0 = r0.nowPlayingUpdates_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public boolean getOutputDeviceUpdates() {
                r0 = this;
                boolean r0 = r0.outputDeviceUpdates_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf getSubscribedPlayerPaths(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.subscribedPlayerPathsBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r1 = r1.subscribedPlayerPaths_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf) r1
                return r1
            Ld:
                r1 = 0
                com.google.protobuf.a r1 = r0.m(r2, r1)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder getSubscribedPlayerPathsBuilder(int r1) {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getSubscribedPlayerPathsFieldBuilder()
                com.google.protobuf.a$a r0 = r0.k(r1)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder) r0
                return r0
        }

        public java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder> getSubscribedPlayerPathsBuilderList() {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getSubscribedPlayerPathsFieldBuilder()
                com.google.protobuf.z0$a r0 = r0.l()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public int getSubscribedPlayerPathsCount() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.subscribedPlayerPathsBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r1 = r1.subscribedPlayerPaths_
                int r1 = r1.size()
                return r1
            Lb:
                java.util.List<MType extends com.google.protobuf.a> r1 = r0.f56488b
                int r1 = r1.size()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> getSubscribedPlayerPathsList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.subscribedPlayerPathsBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r1 = r1.subscribedPlayerPaths_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
            Lb:
                com.google.protobuf.z0$b r1 = r0.n()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder getSubscribedPlayerPathsOrBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.subscribedPlayerPathsBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r1 = r1.subscribedPlayerPaths_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder) r1
                return r1
            Ld:
                com.google.protobuf.j0 r1 = r0.o(r2)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public java.util.List<? extends com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> getSubscribedPlayerPathsOrBuilderList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.subscribedPlayerPathsBuilder_
                if (r0 == 0) goto L9
                com.google.protobuf.z0$c r1 = r0.p()
                return r1
            L9:
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r1 = r1.subscribedPlayerPaths_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public boolean getSystemEndpointUpdates() {
                r0 = this;
                boolean r0 = r0.systemEndpointUpdates_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public boolean getVolumeUpdates() {
                r0 = this;
                boolean r0 = r0.volumeUpdates_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public boolean hasArtworkUpdates() {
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

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public boolean hasKeyboardUpdates() {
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

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public boolean hasNowPlayingUpdates() {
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

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public boolean hasOutputDeviceUpdates() {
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

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public boolean hasSystemEndpointUpdates() {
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

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public boolean hasVolumeUpdates() {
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
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRClientUpdatesConfigurationProto.internal_static_ClientUpdatesConfigurationProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf> r0 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r3) {
                r2 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.getDefaultInstance()
                if (r3 != r0) goto L7
                return r2
            L7:
                boolean r0 = r3.hasNowPlayingUpdates()
                if (r0 == 0) goto L14
                boolean r0 = r3.getNowPlayingUpdates()
                r2.setNowPlayingUpdates(r0)
            L14:
                boolean r0 = r3.hasArtworkUpdates()
                if (r0 == 0) goto L21
                boolean r0 = r3.getArtworkUpdates()
                r2.setArtworkUpdates(r0)
            L21:
                boolean r0 = r3.hasVolumeUpdates()
                if (r0 == 0) goto L2e
                boolean r0 = r3.getVolumeUpdates()
                r2.setVolumeUpdates(r0)
            L2e:
                boolean r0 = r3.hasKeyboardUpdates()
                if (r0 == 0) goto L3b
                boolean r0 = r3.getKeyboardUpdates()
                r2.setKeyboardUpdates(r0)
            L3b:
                boolean r0 = r3.hasOutputDeviceUpdates()
                if (r0 == 0) goto L48
                boolean r0 = r3.getOutputDeviceUpdates()
                r2.setOutputDeviceUpdates(r0)
            L48:
                boolean r0 = r3.hasSystemEndpointUpdates()
                if (r0 == 0) goto L55
                boolean r0 = r3.getSystemEndpointUpdates()
                r2.setSystemEndpointUpdates(r0)
            L55:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r2.subscribedPlayerPathsBuilder_
                if (r0 != 0) goto L88
                java.util.List r0 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.b(r3)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto Lc5
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r2.subscribedPlayerPaths_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L78
                java.util.List r0 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.b(r3)
                r2.subscribedPlayerPaths_ = r0
                int r0 = r2.bitField0_
                r0 = r0 & (-65)
                r2.bitField0_ = r0
                goto L84
            L78:
                r2.ensureSubscribedPlayerPathsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r2.subscribedPlayerPaths_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.b(r3)
                r0.addAll(r1)
            L84:
                r2.onChanged()
                goto Lc5
            L88:
                java.util.List r0 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.b(r3)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto Lc5
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r2.subscribedPlayerPathsBuilder_
                java.util.List<MType extends com.google.protobuf.a> r0 = r0.f56488b
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto Lbc
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r2.subscribedPlayerPathsBuilder_
                r1 = 0
                r0.f56487a = r1
                r2.subscribedPlayerPathsBuilder_ = r1
                java.util.List r0 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.b(r3)
                r2.subscribedPlayerPaths_ = r0
                int r0 = r2.bitField0_
                r0 = r0 & (-65)
                r2.bitField0_ = r0
                boolean r0 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.access$000()
                if (r0 == 0) goto Lb9
                com.google.protobuf.z0 r1 = r2.getSubscribedPlayerPathsFieldBuilder()
            Lb9:
                r2.subscribedPlayerPathsBuilder_ = r1
                goto Lc5
            Lbc:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r2.subscribedPlayerPathsBuilder_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.b(r3)
                r0.b(r1)
            Lc5:
                com.google.protobuf.M0 r3 = r3.getUnknownFields()
                r2.mergeUnknownFields(r3)
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r2 = (com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf) r2
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r7, com.google.protobuf.C4919x r8) throws java.io.IOException {
                r6 = this;
                r8.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto La4
                int r1 = r7.F()     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                r2 = 1
                if (r1 == 0) goto L2f
                r3 = 8
                if (r1 == r3) goto L8e
                r4 = 16
                if (r1 == r4) goto L80
                r5 = 24
                if (r1 == r5) goto L73
                r5 = 32
                if (r1 == r5) goto L67
                r3 = 40
                if (r1 == r3) goto L5b
                r3 = 48
                if (r1 == r3) goto L4f
                r3 = 58
                if (r1 == r3) goto L36
                boolean r1 = super.parseUnknownField(r7, r8, r1)     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                if (r1 != 0) goto L4
            L2f:
                r0 = r2
                goto L4
            L31:
                r7 = move-exception
                goto La0
            L34:
                r7 = move-exception
                goto L9b
            L36:
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r1 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.PARSER     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                com.google.protobuf.g0 r1 = r7.v(r1, r8)     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf) r1     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r2 = r6.subscribedPlayerPathsBuilder_     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                if (r2 != 0) goto L4b
                r6.ensureSubscribedPlayerPathsIsMutable()     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r2 = r6.subscribedPlayerPaths_     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                r2.add(r1)     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                goto L4
            L4b:
                r2.f(r1)     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                goto L4
            L4f:
                boolean r1 = r7.l()     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                r6.systemEndpointUpdates_ = r1     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                r1 = r1 | r5
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                goto L4
            L5b:
                boolean r1 = r7.l()     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                r6.outputDeviceUpdates_ = r1     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                r1 = r1 | r4
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                goto L4
            L67:
                boolean r1 = r7.l()     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                r6.keyboardUpdates_ = r1     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                r1 = r1 | r3
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                goto L4
            L73:
                boolean r1 = r7.l()     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                r6.volumeUpdates_ = r1     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                r1 = r1 | 4
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                goto L4
            L80:
                boolean r1 = r7.l()     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                r6.artworkUpdates_ = r1     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                r1 = r1 | 2
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                goto L4
            L8e:
                boolean r1 = r7.l()     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                r6.nowPlayingUpdates_ = r1     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                r1 = r1 | r2
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                goto L4
            L9b:
                java.io.IOException r7 = r7.i()     // Catch: java.lang.Throwable -> L31
                throw r7     // Catch: java.lang.Throwable -> L31
            La0:
                r6.onChanged()
                throw r7
            La4:
                r6.onChanged()
                return r6
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder removeSubscribedPlayerPaths(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.subscribedPlayerPathsBuilder_
                if (r0 != 0) goto L10
                r1.ensureSubscribedPlayerPathsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r1.subscribedPlayerPaths_
                r0.remove(r2)
                r1.onChanged()
                return r1
            L10:
                r0.s(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder setArtworkUpdates(boolean r1) {
                r0 = this;
                r0.artworkUpdates_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder setKeyboardUpdates(boolean r1) {
                r0 = this;
                r0.keyboardUpdates_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder setNowPlayingUpdates(boolean r1) {
                r0 = this;
                r0.nowPlayingUpdates_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder setOutputDeviceUpdates(boolean r1) {
                r0 = this;
                r0.outputDeviceUpdates_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder setSubscribedPlayerPaths(int r2, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.subscribedPlayerPathsBuilder_
                if (r0 != 0) goto L14
                r1.ensureSubscribedPlayerPathsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r1.subscribedPlayerPaths_
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r3 = r3.build()
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r3 = r3.build()
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder setSubscribedPlayerPaths(int r2, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.subscribedPlayerPathsBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureSubscribedPlayerPathsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r1.subscribedPlayerPaths_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder setSystemEndpointUpdates(boolean r1) {
                r0 = this;
                r0.systemEndpointUpdates_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 32
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder setVolumeUpdates(boolean r1) {
                r0 = this;
                r0.volumeUpdates_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0 = new com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.PARSER = r0
            return
    }

    private ClientUpdatesConfigurationProtobuf() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.nowPlayingUpdates_ = r0
            r1.artworkUpdates_ = r0
            r1.volumeUpdates_ = r0
            r1.keyboardUpdates_ = r0
            r1.outputDeviceUpdates_ = r0
            r1.systemEndpointUpdates_ = r0
            r0 = -1
            r1.memoizedIsInitialized = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.subscribedPlayerPaths_ = r0
            return
    }

    public /* synthetic */ ClientUpdatesConfigurationProtobuf(com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private ClientUpdatesConfigurationProtobuf(com.google.protobuf.I.b<?> r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 0
            r0.nowPlayingUpdates_ = r1
            r0.artworkUpdates_ = r1
            r0.volumeUpdates_ = r1
            r0.keyboardUpdates_ = r1
            r0.outputDeviceUpdates_ = r1
            r0.systemEndpointUpdates_ = r1
            r1 = -1
            r0.memoizedIsInitialized = r1
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* synthetic */ boolean access$000() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* bridge */ /* synthetic */ java.util.List b(com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0) {
            java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r0.subscribedPlayerPaths_
            return r0
    }

    public static /* bridge */ /* synthetic */ void c(com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0, boolean r1) {
            r0.artworkUpdates_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void d(com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0, int r1) {
            r0.bitField0_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void e(com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0, boolean r1) {
            r0.keyboardUpdates_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void f(com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0, boolean r1) {
            r0.nowPlayingUpdates_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void g(com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0, boolean r1) {
            r0.outputDeviceUpdates_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRClientUpdatesConfigurationProto.internal_static_ClientUpdatesConfigurationProtobuf_descriptor
            return r0
    }

    public static /* bridge */ /* synthetic */ void h(com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0, java.util.List r1) {
            r0.subscribedPlayerPaths_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void i(com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0, boolean r1) {
            r0.systemEndpointUpdates_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void j(com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0, boolean r1) {
            r0.volumeUpdates_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r1) {
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf> r0 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r1 = (com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf> r0 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r1 = (com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf> r0 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r1 = (com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf> r0 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r1 = (com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf> r0 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r1 = (com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf> r0 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r1 = (com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf> r0 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r1 = (com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf> r0 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r1 = (com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf> r0 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r1 = (com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf> r0 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r1 = (com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf> r0 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r1 = (com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf> r0 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r1 = (com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf> r0 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf
            if (r1 != 0) goto Ld
            boolean r4 = super.equals(r5)
            return r4
        Ld:
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r5 = (com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf) r5
            boolean r1 = r4.hasNowPlayingUpdates()
            boolean r2 = r5.hasNowPlayingUpdates()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r4.hasNowPlayingUpdates()
            if (r1 == 0) goto L2c
            boolean r1 = r4.getNowPlayingUpdates()
            boolean r2 = r5.getNowPlayingUpdates()
            if (r1 == r2) goto L2c
            return r3
        L2c:
            boolean r1 = r4.hasArtworkUpdates()
            boolean r2 = r5.hasArtworkUpdates()
            if (r1 == r2) goto L37
            return r3
        L37:
            boolean r1 = r4.hasArtworkUpdates()
            if (r1 == 0) goto L48
            boolean r1 = r4.getArtworkUpdates()
            boolean r2 = r5.getArtworkUpdates()
            if (r1 == r2) goto L48
            return r3
        L48:
            boolean r1 = r4.hasVolumeUpdates()
            boolean r2 = r5.hasVolumeUpdates()
            if (r1 == r2) goto L53
            return r3
        L53:
            boolean r1 = r4.hasVolumeUpdates()
            if (r1 == 0) goto L64
            boolean r1 = r4.getVolumeUpdates()
            boolean r2 = r5.getVolumeUpdates()
            if (r1 == r2) goto L64
            return r3
        L64:
            boolean r1 = r4.hasKeyboardUpdates()
            boolean r2 = r5.hasKeyboardUpdates()
            if (r1 == r2) goto L6f
            return r3
        L6f:
            boolean r1 = r4.hasKeyboardUpdates()
            if (r1 == 0) goto L80
            boolean r1 = r4.getKeyboardUpdates()
            boolean r2 = r5.getKeyboardUpdates()
            if (r1 == r2) goto L80
            return r3
        L80:
            boolean r1 = r4.hasOutputDeviceUpdates()
            boolean r2 = r5.hasOutputDeviceUpdates()
            if (r1 == r2) goto L8b
            return r3
        L8b:
            boolean r1 = r4.hasOutputDeviceUpdates()
            if (r1 == 0) goto L9c
            boolean r1 = r4.getOutputDeviceUpdates()
            boolean r2 = r5.getOutputDeviceUpdates()
            if (r1 == r2) goto L9c
            return r3
        L9c:
            boolean r1 = r4.hasSystemEndpointUpdates()
            boolean r2 = r5.hasSystemEndpointUpdates()
            if (r1 == r2) goto La7
            return r3
        La7:
            boolean r1 = r4.hasSystemEndpointUpdates()
            if (r1 == 0) goto Lb8
            boolean r1 = r4.getSystemEndpointUpdates()
            boolean r2 = r5.getSystemEndpointUpdates()
            if (r1 == r2) goto Lb8
            return r3
        Lb8:
            java.util.List r1 = r4.getSubscribedPlayerPathsList()
            java.util.List r2 = r5.getSubscribedPlayerPathsList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Lc7
            return r3
        Lc7:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto Ld6
            return r3
        Ld6:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public boolean getArtworkUpdates() {
            r0 = this;
            boolean r0 = r0.artworkUpdates_
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public boolean getKeyboardUpdates() {
            r0 = this;
            boolean r0 = r0.keyboardUpdates_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public boolean getNowPlayingUpdates() {
            r0 = this;
            boolean r0 = r0.nowPlayingUpdates_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public boolean getOutputDeviceUpdates() {
            r0 = this;
            boolean r0 = r0.outputDeviceUpdates_
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf> r0 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.PARSER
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
            if (r0 == 0) goto L12
            int r0 = com.google.protobuf.AbstractC4896k.b(r1)
            goto L13
        L12:
            r0 = r2
        L13:
            int r1 = r4.bitField0_
            r3 = 2
            r1 = r1 & r3
            if (r1 == 0) goto L1e
            int r1 = com.google.protobuf.AbstractC4896k.b(r3)
            int r0 = r0 + r1
        L1e:
            int r1 = r4.bitField0_
            r3 = 4
            r1 = r1 & r3
            if (r1 == 0) goto L2a
            r1 = 3
            int r1 = com.google.protobuf.AbstractC4896k.b(r1)
            int r0 = r0 + r1
        L2a:
            int r1 = r4.bitField0_
            r1 = r1 & 8
            if (r1 == 0) goto L35
            int r1 = com.google.protobuf.AbstractC4896k.b(r3)
            int r0 = r0 + r1
        L35:
            int r1 = r4.bitField0_
            r1 = r1 & 16
            if (r1 == 0) goto L41
            r1 = 5
            int r1 = com.google.protobuf.AbstractC4896k.b(r1)
            int r0 = r0 + r1
        L41:
            int r1 = r4.bitField0_
            r1 = r1 & 32
            if (r1 == 0) goto L4d
            r1 = 6
            int r1 = com.google.protobuf.AbstractC4896k.b(r1)
            int r0 = r0 + r1
        L4d:
            java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r1 = r4.subscribedPlayerPaths_
            int r1 = r1.size()
            if (r2 >= r1) goto L66
            java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r1 = r4.subscribedPlayerPaths_
            java.lang.Object r1 = r1.get(r2)
            com.google.protobuf.g0 r1 = (com.google.protobuf.InterfaceC4889g0) r1
            r3 = 7
            int r1 = com.google.protobuf.AbstractC4896k.o(r3, r1)
            int r0 = r0 + r1
            int r2 = r2 + 1
            goto L4d
        L66:
            com.google.protobuf.M0 r1 = r4.getUnknownFields()
            int r1 = r1.getSerializedSize()
            int r1 = r1 + r0
            r4.memoizedSize = r1
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf getSubscribedPlayerPaths(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r0.subscribedPlayerPaths_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public int getSubscribedPlayerPathsCount() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r0.subscribedPlayerPaths_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> getSubscribedPlayerPathsList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r0.subscribedPlayerPaths_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder getSubscribedPlayerPathsOrBuilder(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r0.subscribedPlayerPaths_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public java.util.List<? extends com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> getSubscribedPlayerPathsOrBuilderList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r0.subscribedPlayerPaths_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public boolean getSystemEndpointUpdates() {
            r0 = this;
            boolean r0 = r0.systemEndpointUpdates_
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public boolean getVolumeUpdates() {
            r0 = this;
            boolean r0 = r0.volumeUpdates_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public boolean hasArtworkUpdates() {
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

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public boolean hasKeyboardUpdates() {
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

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public boolean hasNowPlayingUpdates() {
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

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public boolean hasOutputDeviceUpdates() {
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

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public boolean hasSystemEndpointUpdates() {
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

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public boolean hasVolumeUpdates() {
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
            boolean r1 = r4.hasNowPlayingUpdates()
            r2 = 53
            if (r1 == 0) goto L27
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r4.getNowPlayingUpdates()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L27:
            boolean r1 = r4.hasArtworkUpdates()
            if (r1 == 0) goto L3d
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r4.getArtworkUpdates()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L3d:
            boolean r1 = r4.hasVolumeUpdates()
            if (r1 == 0) goto L53
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r4.getVolumeUpdates()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L53:
            boolean r1 = r4.hasKeyboardUpdates()
            if (r1 == 0) goto L69
            r1 = 37
            r3 = 4
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r4.getKeyboardUpdates()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L69:
            boolean r1 = r4.hasOutputDeviceUpdates()
            if (r1 == 0) goto L7f
            r1 = 37
            r3 = 5
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r4.getOutputDeviceUpdates()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L7f:
            boolean r1 = r4.hasSystemEndpointUpdates()
            if (r1 == 0) goto L95
            r1 = 37
            r3 = 6
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r4.getSystemEndpointUpdates()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L95:
            int r1 = r4.getSubscribedPlayerPathsCount()
            if (r1 <= 0) goto Lab
            r1 = 37
            r3 = 7
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.util.List r1 = r4.getSubscribedPlayerPathsList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        Lab:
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRClientUpdatesConfigurationProto.internal_static_ClientUpdatesConfigurationProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf> r0 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder.class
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
    public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0 = new com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r4) throws java.io.IOException {
            r3 = this;
            int r0 = r3.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            boolean r0 = r3.nowPlayingUpdates_
            r4.x(r1, r0)
        Lb:
            int r0 = r3.bitField0_
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L16
            boolean r0 = r3.artworkUpdates_
            r4.x(r1, r0)
        L16:
            int r0 = r3.bitField0_
            r1 = 4
            r0 = r0 & r1
            if (r0 == 0) goto L22
            r0 = 3
            boolean r2 = r3.volumeUpdates_
            r4.x(r0, r2)
        L22:
            int r0 = r3.bitField0_
            r0 = r0 & 8
            if (r0 == 0) goto L2d
            boolean r0 = r3.keyboardUpdates_
            r4.x(r1, r0)
        L2d:
            int r0 = r3.bitField0_
            r0 = r0 & 16
            if (r0 == 0) goto L39
            r0 = 5
            boolean r1 = r3.outputDeviceUpdates_
            r4.x(r0, r1)
        L39:
            int r0 = r3.bitField0_
            r0 = r0 & 32
            if (r0 == 0) goto L45
            r0 = 6
            boolean r1 = r3.systemEndpointUpdates_
            r4.x(r0, r1)
        L45:
            r0 = 0
        L46:
            java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r1 = r3.subscribedPlayerPaths_
            int r1 = r1.size()
            if (r0 >= r1) goto L5d
            java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r1 = r3.subscribedPlayerPaths_
            java.lang.Object r1 = r1.get(r0)
            com.google.protobuf.g0 r1 = (com.google.protobuf.InterfaceC4889g0) r1
            r2 = 7
            r4.J(r2, r1)
            int r0 = r0 + 1
            goto L46
        L5d:
            com.google.protobuf.M0 r3 = r3.getUnknownFields()
            r3.writeTo(r4)
            return
    }
}
