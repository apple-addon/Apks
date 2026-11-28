package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class NowPlayingClientProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder {
    public static final int BUNDLEIDENTIFIER_FIELD_NUMBER = 2;
    private static final com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf DEFAULT_INSTANCE = null;
    public static final int DISPLAYNAME_FIELD_NUMBER = 7;
    public static final int EXTENDEDBUNDLEIDENTIFIERHIERARCHY_FIELD_NUMBER = 8;
    public static final int ICONURL_FIELD_NUMBER = 10;
    public static final int ISEMPTYDEPRECATED_FIELD_NUMBER = 9;
    public static final int NOWPLAYINGVISIBILITY_FIELD_NUMBER = 5;
    public static final int PARENTAPPLICATIONBUNDLEIDENTIFIER_FIELD_NUMBER = 3;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf> PARSER = null;
    public static final int PROCESSIDENTIFIER_FIELD_NUMBER = 1;
    public static final int PROCESSUSERIDENTIFIER_FIELD_NUMBER = 4;
    public static final int TINTCOLOR_FIELD_NUMBER = 6;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private volatile java.lang.Object bundleIdentifier_;
    private volatile java.lang.Object displayName_;
    private com.google.protobuf.Q extendedBundleIdentifierHierarchy_;
    private volatile java.lang.Object iconURL_;
    private boolean isEmptyDeprecated_;
    private byte memoizedIsInitialized;
    private int nowPlayingVisibility_;
    private volatile java.lang.Object parentApplicationBundleIdentifier_;
    private int processIdentifier_;
    private int processUserIdentifier_;
    private com.apple.android.music.remoteclient.generated.ColorProtobuf tintColor_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder {
        private int bitField0_;
        private java.lang.Object bundleIdentifier_;
        private java.lang.Object displayName_;
        private com.google.protobuf.Q extendedBundleIdentifierHierarchy_;
        private java.lang.Object iconURL_;
        private boolean isEmptyDeprecated_;
        private int nowPlayingVisibility_;
        private java.lang.Object parentApplicationBundleIdentifier_;
        private int processIdentifier_;
        private int processUserIdentifier_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ColorProtobuf, com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder, com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder> tintColorBuilder_;
        private com.apple.android.music.remoteclient.generated.ColorProtobuf tintColor_;

        private Builder() {
                r2 = this;
                r2.<init>()
                java.lang.String r0 = ""
                r2.bundleIdentifier_ = r0
                r2.parentApplicationBundleIdentifier_ = r0
                r1 = 0
                r2.nowPlayingVisibility_ = r1
                r2.displayName_ = r0
                com.google.protobuf.P r1 = com.google.protobuf.P.f55801c
                r2.extendedBundleIdentifierHierarchy_ = r1
                r2.iconURL_ = r0
                r2.maybeForceBuilderInitialization()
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
                r1.bundleIdentifier_ = r2
                r1.parentApplicationBundleIdentifier_ = r2
                r0 = 0
                r1.nowPlayingVisibility_ = r0
                r1.displayName_ = r2
                com.google.protobuf.P r0 = com.google.protobuf.P.f55801c
                r1.extendedBundleIdentifierHierarchy_ = r0
                r1.iconURL_ = r2
                r1.maybeForceBuilderInitialization()
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r4) {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                int r1 = r3.processIdentifier_
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.o(r4, r1)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 2
                if (r2 == 0) goto L19
                java.lang.Object r2 = r3.bundleIdentifier_
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.h(r4, r2)
                r1 = r1 | 2
            L19:
                r2 = r0 & 4
                if (r2 == 0) goto L24
                java.lang.Object r2 = r3.parentApplicationBundleIdentifier_
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.n(r4, r2)
                r1 = r1 | 4
            L24:
                r2 = r0 & 8
                if (r2 == 0) goto L2f
                int r2 = r3.processUserIdentifier_
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.p(r4, r2)
                r1 = r1 | 8
            L2f:
                r2 = r0 & 16
                if (r2 == 0) goto L3a
                int r2 = r3.nowPlayingVisibility_
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.m(r4, r2)
                r1 = r1 | 16
            L3a:
                r2 = r0 & 32
                if (r2 == 0) goto L50
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ColorProtobuf, com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder> r2 = r3.tintColorBuilder_
                if (r2 != 0) goto L45
                com.apple.android.music.remoteclient.generated.ColorProtobuf r2 = r3.tintColor_
                goto L4b
            L45:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.ColorProtobuf r2 = (com.apple.android.music.remoteclient.generated.ColorProtobuf) r2
            L4b:
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.q(r4, r2)
                r1 = r1 | 32
            L50:
                r2 = r0 & 64
                if (r2 == 0) goto L5b
                java.lang.Object r2 = r3.displayName_
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.i(r4, r2)
                r1 = r1 | 64
            L5b:
                r2 = r0 & 256(0x100, float:3.59E-43)
                if (r2 == 0) goto L66
                boolean r2 = r3.isEmptyDeprecated_
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.l(r4, r2)
                r1 = r1 | 128(0x80, float:1.8E-43)
            L66:
                r0 = r0 & 512(0x200, float:7.17E-43)
                if (r0 == 0) goto L71
                java.lang.Object r3 = r3.iconURL_
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.k(r4, r3)
                r1 = r1 | 256(0x100, float:3.59E-43)
            L71:
                int r3 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.a(r4)
                r3 = r3 | r1
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.g(r4, r3)
                return
        }

        private void buildPartialRepeatedFields(com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r2) {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & 128(0x80, float:1.8E-43)
                if (r0 == 0) goto L14
                com.google.protobuf.Q r0 = r1.extendedBundleIdentifierHierarchy_
                com.google.protobuf.Q r0 = r0.o()
                r1.extendedBundleIdentifierHierarchy_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-129(0xffffffffffffff7f, float:NaN))
                r1.bitField0_ = r0
            L14:
                com.google.protobuf.Q r1 = r1.extendedBundleIdentifierHierarchy_
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.j(r2, r1)
                return
        }

        private void ensureExtendedBundleIdentifierHierarchyIsMutable() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & 128(0x80, float:1.8E-43)
                if (r0 != 0) goto L15
                com.google.protobuf.P r0 = new com.google.protobuf.P
                com.google.protobuf.Q r1 = r2.extendedBundleIdentifierHierarchy_
                r0.<init>(r1)
                r2.extendedBundleIdentifierHierarchy_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 128(0x80, float:1.8E-43)
                r2.bitField0_ = r0
            L15:
                return
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRNowPlayingPlayerPathProto.internal_static_NowPlayingClientProtobuf_descriptor
                return r0
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ColorProtobuf, com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder, com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder> getTintColorFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ColorProtobuf, com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder> r0 = r4.tintColorBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.ColorProtobuf r1 = r4.getTintColor()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.tintColorBuilder_ = r0
                r0 = 0
                r4.tintColor_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ColorProtobuf, com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder> r4 = r4.tintColorBuilder_
                return r4
        }

        private void maybeForceBuilderInitialization() {
                r1 = this;
                boolean r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.access$000()
                if (r0 == 0) goto L9
                r1.getTintColorFieldBuilder()
            L9:
                return
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder addAllExtendedBundleIdentifierHierarchy(java.lang.Iterable<java.lang.String> r2) {
                r1 = this;
                r1.ensureExtendedBundleIdentifierHierarchyIsMutable()
                com.google.protobuf.Q r0 = r1.extendedBundleIdentifierHierarchy_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder addExtendedBundleIdentifierHierarchy(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.ensureExtendedBundleIdentifierHierarchyIsMutable()
                com.google.protobuf.Q r0 = r1.extendedBundleIdentifierHierarchy_
                r0.add(r2)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder addExtendedBundleIdentifierHierarchyBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.ensureExtendedBundleIdentifierHierarchyIsMutable()
                com.google.protobuf.Q r0 = r1.extendedBundleIdentifierHierarchy_
                r0.G(r2)
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0 = new com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf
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
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder clear() {
                r4 = this;
                super.clear()
                r0 = 0
                r4.bitField0_ = r0
                r4.processIdentifier_ = r0
                java.lang.String r1 = ""
                r4.bundleIdentifier_ = r1
                r4.parentApplicationBundleIdentifier_ = r1
                r4.processUserIdentifier_ = r0
                r4.nowPlayingVisibility_ = r0
                r2 = 0
                r4.tintColor_ = r2
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ColorProtobuf, com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder> r3 = r4.tintColorBuilder_
                if (r3 == 0) goto L1d
                r3.f55632a = r2
                r4.tintColorBuilder_ = r2
            L1d:
                r4.displayName_ = r1
                com.google.protobuf.P r2 = com.google.protobuf.P.f55801c
                r4.extendedBundleIdentifierHierarchy_ = r2
                r4.bitField0_ = r0
                r4.isEmptyDeprecated_ = r0
                r4.iconURL_ = r1
                return r4
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder clearBundleIdentifier() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getBundleIdentifier()
                r1.bundleIdentifier_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder clearDisplayName() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getDisplayName()
                r1.displayName_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-65)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder clearExtendedBundleIdentifierHierarchy() {
                r1 = this;
                com.google.protobuf.P r0 = com.google.protobuf.P.f55801c
                r1.extendedBundleIdentifierHierarchy_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-129(0xffffffffffffff7f, float:NaN))
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder clearIconURL() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getIconURL()
                r1.iconURL_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-513(0xfffffffffffffdff, float:NaN))
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder clearIsEmptyDeprecated() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-257(0xfffffffffffffeff, float:NaN))
                r1.bitField0_ = r0
                r0 = 0
                r1.isEmptyDeprecated_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder clearNowPlayingVisibility() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-17)
                r1.bitField0_ = r0
                r0 = 0
                r1.nowPlayingVisibility_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder clearParentApplicationBundleIdentifier() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getParentApplicationBundleIdentifier()
                r1.parentApplicationBundleIdentifier_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder clearProcessIdentifier() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r0 = 0
                r1.processIdentifier_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder clearProcessUserIdentifier() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-9)
                r1.bitField0_ = r0
                r0 = 0
                r1.processUserIdentifier_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder clearTintColor() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-33)
                r2.bitField0_ = r0
                r0 = 0
                r2.tintColor_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ColorProtobuf, com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder> r1 = r2.tintColorBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.tintColorBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public java.lang.String getBundleIdentifier() {
                r2 = this;
                java.lang.Object r0 = r2.bundleIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.bundleIdentifier_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getBundleIdentifierBytes() {
                r2 = this;
                java.lang.Object r0 = r2.bundleIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.bundleIdentifier_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRNowPlayingPlayerPathProto.internal_static_NowPlayingClientProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public java.lang.String getDisplayName() {
                r2 = this;
                java.lang.Object r0 = r2.displayName_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.displayName_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getDisplayNameBytes() {
                r2 = this;
                java.lang.Object r0 = r2.displayName_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.displayName_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public java.lang.String getExtendedBundleIdentifierHierarchy(int r1) {
                r0 = this;
                com.google.protobuf.Q r0 = r0.extendedBundleIdentifierHierarchy_
                java.lang.Object r0 = r0.get(r1)
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getExtendedBundleIdentifierHierarchyBytes(int r1) {
                r0 = this;
                com.google.protobuf.Q r0 = r0.extendedBundleIdentifierHierarchy_
                com.google.protobuf.h r0 = r0.t(r1)
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public int getExtendedBundleIdentifierHierarchyCount() {
                r0 = this;
                com.google.protobuf.Q r0 = r0.extendedBundleIdentifierHierarchy_
                int r0 = r0.size()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public com.google.protobuf.w0 getExtendedBundleIdentifierHierarchyList() {
                r0 = this;
                com.google.protobuf.Q r0 = r0.extendedBundleIdentifierHierarchy_
                com.google.protobuf.Q r0 = r0.o()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public /* bridge */ /* synthetic */ java.util.List getExtendedBundleIdentifierHierarchyList() {
                r0 = this;
                com.google.protobuf.w0 r0 = r0.getExtendedBundleIdentifierHierarchyList()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public java.lang.String getIconURL() {
                r2 = this;
                java.lang.Object r0 = r2.iconURL_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.iconURL_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getIconURLBytes() {
                r2 = this;
                java.lang.Object r0 = r2.iconURL_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.iconURL_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public boolean getIsEmptyDeprecated() {
                r0 = this;
                boolean r0 = r0.isEmptyDeprecated_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.NowPlayingClientVisibility getNowPlayingVisibility() {
                r0 = this;
                int r0 = r0.nowPlayingVisibility_
                com.apple.android.music.remoteclient.generated.NowPlayingClientVisibility r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientVisibility.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.NowPlayingClientVisibility r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientVisibility.Undefined
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public java.lang.String getParentApplicationBundleIdentifier() {
                r2 = this;
                java.lang.Object r0 = r2.parentApplicationBundleIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.parentApplicationBundleIdentifier_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getParentApplicationBundleIdentifierBytes() {
                r2 = this;
                java.lang.Object r0 = r2.parentApplicationBundleIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.parentApplicationBundleIdentifier_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public int getProcessIdentifier() {
                r0 = this;
                int r0 = r0.processIdentifier_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public int getProcessUserIdentifier() {
                r0 = this;
                int r0 = r0.processUserIdentifier_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.ColorProtobuf getTintColor() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ColorProtobuf, com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder> r0 = r1.tintColorBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.ColorProtobuf r1 = r1.tintColor_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.ColorProtobuf r1 = com.apple.android.music.remoteclient.generated.ColorProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.ColorProtobuf r1 = (com.apple.android.music.remoteclient.generated.ColorProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder getTintColorBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 32
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getTintColorFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder getTintColorOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ColorProtobuf, com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder> r0 = r1.tintColorBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.ColorProtobuf r1 = r1.tintColor_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.ColorProtobuf r1 = com.apple.android.music.remoteclient.generated.ColorProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public boolean hasBundleIdentifier() {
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

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public boolean hasDisplayName() {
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

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public boolean hasIconURL() {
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

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public boolean hasIsEmptyDeprecated() {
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

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public boolean hasNowPlayingVisibility() {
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

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public boolean hasParentApplicationBundleIdentifier() {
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

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public boolean hasProcessIdentifier() {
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

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public boolean hasProcessUserIdentifier() {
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

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public boolean hasTintColor() {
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

        @Override // com.google.protobuf.I.b
        public com.google.protobuf.I.f internalGetFieldAccessorTable() {
                r2 = this;
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRNowPlayingPlayerPathProto.internal_static_NowPlayingClientProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r3) {
                r2 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.getDefaultInstance()
                if (r3 != r0) goto L7
                return r2
            L7:
                boolean r0 = r3.hasProcessIdentifier()
                if (r0 == 0) goto L14
                int r0 = r3.getProcessIdentifier()
                r2.setProcessIdentifier(r0)
            L14:
                boolean r0 = r3.hasBundleIdentifier()
                if (r0 == 0) goto L29
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.b(r3)
                r2.bundleIdentifier_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 2
                r2.bitField0_ = r0
                r2.onChanged()
            L29:
                boolean r0 = r3.hasParentApplicationBundleIdentifier()
                if (r0 == 0) goto L3e
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.f(r3)
                r2.parentApplicationBundleIdentifier_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 4
                r2.bitField0_ = r0
                r2.onChanged()
            L3e:
                boolean r0 = r3.hasProcessUserIdentifier()
                if (r0 == 0) goto L4b
                int r0 = r3.getProcessUserIdentifier()
                r2.setProcessUserIdentifier(r0)
            L4b:
                boolean r0 = r3.hasNowPlayingVisibility()
                if (r0 == 0) goto L58
                com.apple.android.music.remoteclient.generated.NowPlayingClientVisibility r0 = r3.getNowPlayingVisibility()
                r2.setNowPlayingVisibility(r0)
            L58:
                boolean r0 = r3.hasTintColor()
                if (r0 == 0) goto L65
                com.apple.android.music.remoteclient.generated.ColorProtobuf r0 = r3.getTintColor()
                r2.mergeTintColor(r0)
            L65:
                boolean r0 = r3.hasDisplayName()
                if (r0 == 0) goto L7a
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.c(r3)
                r2.displayName_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 64
                r2.bitField0_ = r0
                r2.onChanged()
            L7a:
                com.google.protobuf.Q r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.d(r3)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto La8
                com.google.protobuf.Q r0 = r2.extendedBundleIdentifierHierarchy_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L99
                com.google.protobuf.Q r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.d(r3)
                r2.extendedBundleIdentifierHierarchy_ = r0
                int r0 = r2.bitField0_
                r0 = r0 & (-129(0xffffffffffffff7f, float:NaN))
                r2.bitField0_ = r0
                goto La5
            L99:
                r2.ensureExtendedBundleIdentifierHierarchyIsMutable()
                com.google.protobuf.Q r0 = r2.extendedBundleIdentifierHierarchy_
                com.google.protobuf.Q r1 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.d(r3)
                r0.addAll(r1)
            La5:
                r2.onChanged()
            La8:
                boolean r0 = r3.hasIsEmptyDeprecated()
                if (r0 == 0) goto Lb5
                boolean r0 = r3.getIsEmptyDeprecated()
                r2.setIsEmptyDeprecated(r0)
            Lb5:
                boolean r0 = r3.hasIconURL()
                if (r0 == 0) goto Lca
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.e(r3)
                r2.iconURL_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 512(0x200, float:7.17E-43)
                r2.bitField0_ = r0
                r2.onChanged()
            Lca:
                com.google.protobuf.M0 r3 = r3.getUnknownFields()
                r2.mergeUnknownFields(r3)
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r2 = (com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf) r2
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r4, com.google.protobuf.C4919x r5) throws java.io.IOException {
                r3 = this;
                r5.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto Lba
                int r1 = r4.F()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2 = 1
                switch(r1) {
                    case 0: goto L14;
                    case 8: goto La4;
                    case 18: goto L96;
                    case 26: goto L88;
                    case 32: goto L7a;
                    case 40: goto L62;
                    case 50: goto L50;
                    case 58: goto L43;
                    case 66: goto L36;
                    case 72: goto L29;
                    case 82: goto L1c;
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
                goto Lb6
            L19:
                r4 = move-exception
                goto Lb1
            L1c:
                com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.iconURL_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 512(0x200, float:7.17E-43)
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L29:
                boolean r1 = r4.l()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.isEmptyDeprecated_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 256(0x100, float:3.59E-43)
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L36:
                com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.ensureExtendedBundleIdentifierHierarchyIsMutable()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.Q r2 = r3.extendedBundleIdentifierHierarchy_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2.G(r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L43:
                com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.displayName_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 64
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L50:
                com.google.protobuf.C0 r1 = r3.getTintColorFieldBuilder()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r4.w(r1, r5)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 32
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L62:
                int r1 = r4.o()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.apple.android.music.remoteclient.generated.NowPlayingClientVisibility r2 = com.apple.android.music.remoteclient.generated.NowPlayingClientVisibility.forNumber(r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                if (r2 != 0) goto L71
                r2 = 5
                r3.mergeUnknownVarintField(r2, r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L71:
                r3.nowPlayingVisibility_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 16
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L7a:
                int r1 = r4.t()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.processUserIdentifier_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 8
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L88:
                com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.parentApplicationBundleIdentifier_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 4
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L96:
                com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.bundleIdentifier_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 2
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            La4:
                int r1 = r4.t()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.processIdentifier_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | r2
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            Lb1:
                java.io.IOException r4 = r4.i()     // Catch: java.lang.Throwable -> L16
                throw r4     // Catch: java.lang.Throwable -> L16
            Lb6:
                r3.onChanged()
                throw r4
            Lba:
                r3.onChanged()
                return r3
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder mergeTintColor(com.apple.android.music.remoteclient.generated.ColorProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ColorProtobuf, com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder> r0 = r2.tintColorBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 32
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.ColorProtobuf r0 = r2.tintColor_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.ColorProtobuf r1 = com.apple.android.music.remoteclient.generated.ColorProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r2.getTintColorBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.tintColor_ = r3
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

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder setBundleIdentifier(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.bundleIdentifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder setBundleIdentifierBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.bundleIdentifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder setDisplayName(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.displayName_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 64
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder setDisplayNameBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.displayName_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 64
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder setExtendedBundleIdentifierHierarchy(int r2, java.lang.String r3) {
                r1 = this;
                r3.getClass()
                r1.ensureExtendedBundleIdentifierHierarchyIsMutable()
                com.google.protobuf.Q r0 = r1.extendedBundleIdentifierHierarchy_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder setIconURL(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.iconURL_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 512(0x200, float:7.17E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder setIconURLBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.iconURL_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 512(0x200, float:7.17E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder setIsEmptyDeprecated(boolean r1) {
                r0 = this;
                r0.isEmptyDeprecated_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 256(0x100, float:3.59E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder setNowPlayingVisibility(com.apple.android.music.remoteclient.generated.NowPlayingClientVisibility r2) {
                r1 = this;
                r2.getClass()
                int r0 = r1.bitField0_
                r0 = r0 | 16
                r1.bitField0_ = r0
                int r2 = r2.getNumber()
                r1.nowPlayingVisibility_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder setParentApplicationBundleIdentifier(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.parentApplicationBundleIdentifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder setParentApplicationBundleIdentifierBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.parentApplicationBundleIdentifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder setProcessIdentifier(int r1) {
                r0 = this;
                r0.processIdentifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder setProcessUserIdentifier(int r1) {
                r0 = this;
                r0.processUserIdentifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder setTintColor(com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ColorProtobuf, com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder> r0 = r1.tintColorBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.ColorProtobuf r2 = r2.build()
                r1.tintColor_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.ColorProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 32
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder setTintColor(com.apple.android.music.remoteclient.generated.ColorProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ColorProtobuf, com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder> r0 = r1.tintColorBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.tintColor_ = r2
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
        public final com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0 = new com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.PARSER = r0
            return
    }

    private NowPlayingClientProtobuf() {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.processIdentifier_ = r0
            java.lang.String r1 = ""
            r3.bundleIdentifier_ = r1
            r3.parentApplicationBundleIdentifier_ = r1
            r3.processUserIdentifier_ = r0
            r3.nowPlayingVisibility_ = r0
            r3.displayName_ = r1
            r3.isEmptyDeprecated_ = r0
            r3.iconURL_ = r1
            r2 = -1
            r3.memoizedIsInitialized = r2
            r3.bundleIdentifier_ = r1
            r3.parentApplicationBundleIdentifier_ = r1
            r3.nowPlayingVisibility_ = r0
            r3.displayName_ = r1
            com.google.protobuf.P r0 = com.google.protobuf.P.f55801c
            r3.extendedBundleIdentifierHierarchy_ = r0
            r3.iconURL_ = r1
            return
    }

    public /* synthetic */ NowPlayingClientProtobuf(com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private NowPlayingClientProtobuf(com.google.protobuf.I.b<?> r2) {
            r1 = this;
            r1.<init>(r2)
            r2 = 0
            r1.processIdentifier_ = r2
            java.lang.String r0 = ""
            r1.bundleIdentifier_ = r0
            r1.parentApplicationBundleIdentifier_ = r0
            r1.processUserIdentifier_ = r2
            r1.nowPlayingVisibility_ = r2
            r1.displayName_ = r0
            r1.isEmptyDeprecated_ = r2
            r1.iconURL_ = r0
            r2 = -1
            r1.memoizedIsInitialized = r2
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* synthetic */ boolean access$000() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object b(com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0) {
            java.lang.Object r0 = r0.bundleIdentifier_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object c(com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0) {
            java.lang.Object r0 = r0.displayName_
            return r0
    }

    public static /* bridge */ /* synthetic */ com.google.protobuf.Q d(com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0) {
            com.google.protobuf.Q r0 = r0.extendedBundleIdentifierHierarchy_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object e(com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0) {
            java.lang.Object r0 = r0.iconURL_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object f(com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0) {
            java.lang.Object r0 = r0.parentApplicationBundleIdentifier_
            return r0
    }

    public static /* bridge */ /* synthetic */ void g(com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0, int r1) {
            r0.bitField0_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRNowPlayingPlayerPathProto.internal_static_NowPlayingClientProtobuf_descriptor
            return r0
    }

    public static /* bridge */ /* synthetic */ void h(com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0, java.lang.Object r1) {
            r0.bundleIdentifier_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void i(com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0, java.lang.Object r1) {
            r0.displayName_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void j(com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0, com.google.protobuf.Q r1) {
            r0.extendedBundleIdentifierHierarchy_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void k(com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0, java.lang.Object r1) {
            r0.iconURL_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void l(com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0, boolean r1) {
            r0.isEmptyDeprecated_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void m(com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0, int r1) {
            r0.nowPlayingVisibility_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void n(com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0, java.lang.Object r1) {
            r0.parentApplicationBundleIdentifier_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r1) {
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static /* bridge */ /* synthetic */ void o(com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0, int r1) {
            r0.processIdentifier_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void p(com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0, int r1) {
            r0.processUserIdentifier_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.PARSER
            return r0
    }

    public static /* bridge */ /* synthetic */ void q(com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0, com.apple.android.music.remoteclient.generated.ColorProtobuf r1) {
            r0.tintColor_ = r1
            return
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf
            if (r1 != 0) goto Ld
            boolean r4 = super.equals(r5)
            return r4
        Ld:
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r5 = (com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf) r5
            boolean r1 = r4.hasProcessIdentifier()
            boolean r2 = r5.hasProcessIdentifier()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r4.hasProcessIdentifier()
            if (r1 == 0) goto L2c
            int r1 = r4.getProcessIdentifier()
            int r2 = r5.getProcessIdentifier()
            if (r1 == r2) goto L2c
            return r3
        L2c:
            boolean r1 = r4.hasBundleIdentifier()
            boolean r2 = r5.hasBundleIdentifier()
            if (r1 == r2) goto L37
            return r3
        L37:
            boolean r1 = r4.hasBundleIdentifier()
            if (r1 == 0) goto L4c
            java.lang.String r1 = r4.getBundleIdentifier()
            java.lang.String r2 = r5.getBundleIdentifier()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L4c
            return r3
        L4c:
            boolean r1 = r4.hasParentApplicationBundleIdentifier()
            boolean r2 = r5.hasParentApplicationBundleIdentifier()
            if (r1 == r2) goto L57
            return r3
        L57:
            boolean r1 = r4.hasParentApplicationBundleIdentifier()
            if (r1 == 0) goto L6c
            java.lang.String r1 = r4.getParentApplicationBundleIdentifier()
            java.lang.String r2 = r5.getParentApplicationBundleIdentifier()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L6c
            return r3
        L6c:
            boolean r1 = r4.hasProcessUserIdentifier()
            boolean r2 = r5.hasProcessUserIdentifier()
            if (r1 == r2) goto L77
            return r3
        L77:
            boolean r1 = r4.hasProcessUserIdentifier()
            if (r1 == 0) goto L88
            int r1 = r4.getProcessUserIdentifier()
            int r2 = r5.getProcessUserIdentifier()
            if (r1 == r2) goto L88
            return r3
        L88:
            boolean r1 = r4.hasNowPlayingVisibility()
            boolean r2 = r5.hasNowPlayingVisibility()
            if (r1 == r2) goto L93
            return r3
        L93:
            boolean r1 = r4.hasNowPlayingVisibility()
            if (r1 == 0) goto La0
            int r1 = r4.nowPlayingVisibility_
            int r2 = r5.nowPlayingVisibility_
            if (r1 == r2) goto La0
            return r3
        La0:
            boolean r1 = r4.hasTintColor()
            boolean r2 = r5.hasTintColor()
            if (r1 == r2) goto Lab
            return r3
        Lab:
            boolean r1 = r4.hasTintColor()
            if (r1 == 0) goto Lc0
            com.apple.android.music.remoteclient.generated.ColorProtobuf r1 = r4.getTintColor()
            com.apple.android.music.remoteclient.generated.ColorProtobuf r2 = r5.getTintColor()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Lc0
            return r3
        Lc0:
            boolean r1 = r4.hasDisplayName()
            boolean r2 = r5.hasDisplayName()
            if (r1 == r2) goto Lcb
            return r3
        Lcb:
            boolean r1 = r4.hasDisplayName()
            if (r1 == 0) goto Le0
            java.lang.String r1 = r4.getDisplayName()
            java.lang.String r2 = r5.getDisplayName()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Le0
            return r3
        Le0:
            com.google.protobuf.w0 r1 = r4.getExtendedBundleIdentifierHierarchyList()
            com.google.protobuf.w0 r2 = r5.getExtendedBundleIdentifierHierarchyList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Lef
            return r3
        Lef:
            boolean r1 = r4.hasIsEmptyDeprecated()
            boolean r2 = r5.hasIsEmptyDeprecated()
            if (r1 == r2) goto Lfa
            return r3
        Lfa:
            boolean r1 = r4.hasIsEmptyDeprecated()
            if (r1 == 0) goto L10b
            boolean r1 = r4.getIsEmptyDeprecated()
            boolean r2 = r5.getIsEmptyDeprecated()
            if (r1 == r2) goto L10b
            return r3
        L10b:
            boolean r1 = r4.hasIconURL()
            boolean r2 = r5.hasIconURL()
            if (r1 == r2) goto L116
            return r3
        L116:
            boolean r1 = r4.hasIconURL()
            if (r1 == 0) goto L12b
            java.lang.String r1 = r4.getIconURL()
            java.lang.String r2 = r5.getIconURL()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L12b
            return r3
        L12b:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L13a
            return r3
        L13a:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public java.lang.String getBundleIdentifier() {
            r2 = this;
            java.lang.Object r0 = r2.bundleIdentifier_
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
            r2.bundleIdentifier_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getBundleIdentifierBytes() {
            r2 = this;
            java.lang.Object r0 = r2.bundleIdentifier_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.bundleIdentifier_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public java.lang.String getDisplayName() {
            r2 = this;
            java.lang.Object r0 = r2.displayName_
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
            r2.displayName_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getDisplayNameBytes() {
            r2 = this;
            java.lang.Object r0 = r2.displayName_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.displayName_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public java.lang.String getExtendedBundleIdentifierHierarchy(int r1) {
            r0 = this;
            com.google.protobuf.Q r0 = r0.extendedBundleIdentifierHierarchy_
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getExtendedBundleIdentifierHierarchyBytes(int r1) {
            r0 = this;
            com.google.protobuf.Q r0 = r0.extendedBundleIdentifierHierarchy_
            com.google.protobuf.h r0 = r0.t(r1)
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public int getExtendedBundleIdentifierHierarchyCount() {
            r0 = this;
            com.google.protobuf.Q r0 = r0.extendedBundleIdentifierHierarchy_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public com.google.protobuf.w0 getExtendedBundleIdentifierHierarchyList() {
            r0 = this;
            com.google.protobuf.Q r0 = r0.extendedBundleIdentifierHierarchy_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public /* bridge */ /* synthetic */ java.util.List getExtendedBundleIdentifierHierarchyList() {
            r0 = this;
            com.google.protobuf.w0 r0 = r0.getExtendedBundleIdentifierHierarchyList()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public java.lang.String getIconURL() {
            r2 = this;
            java.lang.Object r0 = r2.iconURL_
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
            r2.iconURL_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getIconURLBytes() {
            r2 = this;
            java.lang.Object r0 = r2.iconURL_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.iconURL_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public boolean getIsEmptyDeprecated() {
            r0 = this;
            boolean r0 = r0.isEmptyDeprecated_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.NowPlayingClientVisibility getNowPlayingVisibility() {
            r0 = this;
            int r0 = r0.nowPlayingVisibility_
            com.apple.android.music.remoteclient.generated.NowPlayingClientVisibility r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientVisibility.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.NowPlayingClientVisibility r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientVisibility.Undefined
        La:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public java.lang.String getParentApplicationBundleIdentifier() {
            r2 = this;
            java.lang.Object r0 = r2.parentApplicationBundleIdentifier_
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
            r2.parentApplicationBundleIdentifier_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getParentApplicationBundleIdentifierBytes() {
            r2 = this;
            java.lang.Object r0 = r2.parentApplicationBundleIdentifier_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.parentApplicationBundleIdentifier_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.PARSER
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public int getProcessIdentifier() {
            r0 = this;
            int r0 = r0.processIdentifier_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public int getProcessUserIdentifier() {
            r0 = this;
            int r0 = r0.processUserIdentifier_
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
            int r0 = r5.processIdentifier_
            int r0 = com.google.protobuf.AbstractC4896k.k(r1, r0)
            goto L15
        L14:
            r0 = r2
        L15:
            int r1 = r5.bitField0_
            r3 = 2
            r1 = r1 & r3
            if (r1 == 0) goto L22
            java.lang.Object r1 = r5.bundleIdentifier_
            int r1 = com.google.protobuf.I.computeStringSize(r3, r1)
            int r0 = r0 + r1
        L22:
            int r1 = r5.bitField0_
            r3 = 4
            r1 = r1 & r3
            if (r1 == 0) goto L30
            r1 = 3
            java.lang.Object r4 = r5.parentApplicationBundleIdentifier_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r4)
            int r0 = r0 + r1
        L30:
            int r1 = r5.bitField0_
            r1 = r1 & 8
            if (r1 == 0) goto L3d
            int r1 = r5.processUserIdentifier_
            int r1 = com.google.protobuf.AbstractC4896k.k(r3, r1)
            int r0 = r0 + r1
        L3d:
            int r1 = r5.bitField0_
            r1 = r1 & 16
            if (r1 == 0) goto L4b
            r1 = 5
            int r3 = r5.nowPlayingVisibility_
            int r1 = com.google.protobuf.AbstractC4896k.f(r1, r3)
            int r0 = r0 + r1
        L4b:
            int r1 = r5.bitField0_
            r1 = r1 & 32
            if (r1 == 0) goto L5b
            r1 = 6
            com.apple.android.music.remoteclient.generated.ColorProtobuf r3 = r5.getTintColor()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r3)
            int r0 = r0 + r1
        L5b:
            int r1 = r5.bitField0_
            r1 = r1 & 64
            if (r1 == 0) goto L69
            r1 = 7
            java.lang.Object r3 = r5.displayName_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r3)
            int r0 = r0 + r1
        L69:
            r1 = r2
        L6a:
            com.google.protobuf.Q r3 = r5.extendedBundleIdentifierHierarchy_
            int r3 = r3.size()
            if (r2 >= r3) goto L80
            com.google.protobuf.Q r3 = r5.extendedBundleIdentifierHierarchy_
            java.lang.Object r3 = r3.C(r2)
            int r3 = com.google.protobuf.I.computeStringSizeNoTag(r3)
            int r1 = r1 + r3
            int r2 = r2 + 1
            goto L6a
        L80:
            int r0 = r0 + r1
            com.google.protobuf.w0 r1 = r5.getExtendedBundleIdentifierHierarchyList()
            int r1 = r1.size()
            int r1 = r1 + r0
            int r0 = r5.bitField0_
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L97
            r0 = 9
            int r0 = com.google.protobuf.AbstractC4896k.b(r0)
            int r1 = r1 + r0
        L97:
            int r0 = r5.bitField0_
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto La6
            r0 = 10
            java.lang.Object r2 = r5.iconURL_
            int r0 = com.google.protobuf.I.computeStringSize(r0, r2)
            int r1 = r1 + r0
        La6:
            com.google.protobuf.M0 r0 = r5.getUnknownFields()
            int r0 = r0.getSerializedSize()
            int r0 = r0 + r1
            r5.memoizedSize = r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.ColorProtobuf getTintColor() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ColorProtobuf r0 = r0.tintColor_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.ColorProtobuf r0 = com.apple.android.music.remoteclient.generated.ColorProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder getTintColorOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ColorProtobuf r0 = r0.tintColor_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.ColorProtobuf r0 = com.apple.android.music.remoteclient.generated.ColorProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public boolean hasBundleIdentifier() {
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

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public boolean hasDisplayName() {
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

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public boolean hasIconURL() {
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

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public boolean hasIsEmptyDeprecated() {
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

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public boolean hasNowPlayingVisibility() {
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

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public boolean hasParentApplicationBundleIdentifier() {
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

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public boolean hasProcessIdentifier() {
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

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public boolean hasProcessUserIdentifier() {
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

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public boolean hasTintColor() {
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
            boolean r1 = r4.hasProcessIdentifier()
            r2 = 53
            if (r1 == 0) goto L23
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r4.getProcessIdentifier()
            int r0 = r0 + r1
        L23:
            boolean r1 = r4.hasBundleIdentifier()
            if (r1 == 0) goto L39
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getBundleIdentifier()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L39:
            boolean r1 = r4.hasParentApplicationBundleIdentifier()
            if (r1 == 0) goto L4f
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getParentApplicationBundleIdentifier()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L4f:
            boolean r1 = r4.hasProcessUserIdentifier()
            if (r1 == 0) goto L61
            r1 = 37
            r3 = 4
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r4.getProcessUserIdentifier()
            int r0 = r0 + r1
        L61:
            boolean r1 = r4.hasNowPlayingVisibility()
            if (r1 == 0) goto L71
            r1 = 37
            r3 = 5
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r4.nowPlayingVisibility_
            int r0 = r0 + r1
        L71:
            boolean r1 = r4.hasTintColor()
            if (r1 == 0) goto L87
            r1 = 37
            r3 = 6
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.ColorProtobuf r1 = r4.getTintColor()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L87:
            boolean r1 = r4.hasDisplayName()
            if (r1 == 0) goto L9d
            r1 = 37
            r3 = 7
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getDisplayName()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L9d:
            int r1 = r4.getExtendedBundleIdentifierHierarchyCount()
            if (r1 <= 0) goto Lb4
            r1 = 37
            r3 = 8
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.google.protobuf.w0 r1 = r4.getExtendedBundleIdentifierHierarchyList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        Lb4:
            boolean r1 = r4.hasIsEmptyDeprecated()
            if (r1 == 0) goto Lcb
            r1 = 37
            r3 = 9
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r4.getIsEmptyDeprecated()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        Lcb:
            boolean r1 = r4.hasIconURL()
            if (r1 == 0) goto Le2
            r1 = 37
            r3 = 10
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getIconURL()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        Le2:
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRNowPlayingPlayerPathProto.internal_static_NowPlayingClientProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder.class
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
    public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0 = new com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r4) throws java.io.IOException {
            r3 = this;
            int r0 = r3.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            int r0 = r3.processIdentifier_
            r4.H(r1, r0)
        Lb:
            int r0 = r3.bitField0_
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L16
            java.lang.Object r0 = r3.bundleIdentifier_
            com.google.protobuf.I.writeString(r4, r1, r0)
        L16:
            int r0 = r3.bitField0_
            r1 = 4
            r0 = r0 & r1
            if (r0 == 0) goto L22
            r0 = 3
            java.lang.Object r2 = r3.parentApplicationBundleIdentifier_
            com.google.protobuf.I.writeString(r4, r0, r2)
        L22:
            int r0 = r3.bitField0_
            r2 = 8
            r0 = r0 & r2
            if (r0 == 0) goto L2e
            int r0 = r3.processUserIdentifier_
            r4.H(r1, r0)
        L2e:
            int r0 = r3.bitField0_
            r0 = r0 & 16
            if (r0 == 0) goto L3a
            int r0 = r3.nowPlayingVisibility_
            r1 = 5
            r4.H(r1, r0)
        L3a:
            int r0 = r3.bitField0_
            r0 = r0 & 32
            if (r0 == 0) goto L48
            r0 = 6
            com.apple.android.music.remoteclient.generated.ColorProtobuf r1 = r3.getTintColor()
            r4.J(r0, r1)
        L48:
            int r0 = r3.bitField0_
            r0 = r0 & 64
            if (r0 == 0) goto L54
            r0 = 7
            java.lang.Object r1 = r3.displayName_
            com.google.protobuf.I.writeString(r4, r0, r1)
        L54:
            r0 = 0
        L55:
            com.google.protobuf.Q r1 = r3.extendedBundleIdentifierHierarchy_
            int r1 = r1.size()
            if (r0 >= r1) goto L69
            com.google.protobuf.Q r1 = r3.extendedBundleIdentifierHierarchy_
            java.lang.Object r1 = r1.C(r0)
            com.google.protobuf.I.writeString(r4, r2, r1)
            int r0 = r0 + 1
            goto L55
        L69:
            int r0 = r3.bitField0_
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L76
            r0 = 9
            boolean r1 = r3.isEmptyDeprecated_
            r4.x(r0, r1)
        L76:
            int r0 = r3.bitField0_
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L83
            r0 = 10
            java.lang.Object r1 = r3.iconURL_
            com.google.protobuf.I.writeString(r4, r0, r1)
        L83:
            com.google.protobuf.M0 r3 = r3.getUnknownFields()
            r3.writeTo(r4)
            return
    }
}
