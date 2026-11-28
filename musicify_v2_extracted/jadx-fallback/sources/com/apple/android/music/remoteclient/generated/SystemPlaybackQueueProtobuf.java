package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class SystemPlaybackQueueProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder {
    public static final int CUSTOMDATA_FIELD_NUMBER = 6;
    private static final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf DEFAULT_INSTANCE = null;
    public static final int FEATURENAME_FIELD_NUMBER = 4;
    public static final int ISREQUESTINGIMMEDIATEPLAYBACK_FIELD_NUMBER = 3;
    public static final int METRICS_FIELD_NUMBER = 9;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf> PARSER = null;
    public static final int REPLACEINTENT_FIELD_NUMBER = 2;
    public static final int TRACKLIST_FIELD_NUMBER = 7;
    public static final int TYPE_FIELD_NUMBER = 1;
    public static final int USERINFO_FIELD_NUMBER = 8;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf customData_;
    private volatile java.lang.Object featureName_;
    private boolean isRequestingImmediatePlayback_;
    private byte memoizedIsInitialized;
    private com.google.protobuf.AbstractC4890h metrics_;
    private int replaceIntent_;
    private com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf tracklist_;
    private int type_;
    private com.google.protobuf.AbstractC4890h userInfo_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder {
        private int bitField0_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder> customDataBuilder_;
        private com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf customData_;
        private java.lang.Object featureName_;
        private boolean isRequestingImmediatePlayback_;
        private com.google.protobuf.AbstractC4890h metrics_;
        private int replaceIntent_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder> tracklistBuilder_;
        private com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf tracklist_;
        private int type_;
        private com.google.protobuf.AbstractC4890h userInfo_;

        private Builder() {
                r1 = this;
                r1.<init>()
                r0 = 1
                r1.type_ = r0
                r1.replaceIntent_ = r0
                java.lang.String r0 = ""
                r1.featureName_ = r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.f55854b
                r1.userInfo_ = r0
                r1.metrics_ = r0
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
                r1 = 1
                r0.type_ = r1
                r0.replaceIntent_ = r1
                java.lang.String r1 = ""
                r0.featureName_ = r1
                com.google.protobuf.h$h r1 = com.google.protobuf.AbstractC4890h.f55854b
                r0.userInfo_ = r1
                r0.metrics_ = r1
                r0.maybeForceBuilderInitialization()
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r4) {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                int r1 = r3.type_
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.j(r4, r1)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 2
                if (r2 == 0) goto L19
                int r2 = r3.replaceIntent_
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.h(r4, r2)
                r1 = r1 | 2
            L19:
                r2 = r0 & 4
                if (r2 == 0) goto L24
                boolean r2 = r3.isRequestingImmediatePlayback_
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.f(r4, r2)
                r1 = r1 | 4
            L24:
                r2 = r0 & 8
                if (r2 == 0) goto L2f
                java.lang.Object r2 = r3.featureName_
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.e(r4, r2)
                r1 = r1 | 8
            L2f:
                r2 = r0 & 16
                if (r2 == 0) goto L45
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobufOrBuilder> r2 = r3.customDataBuilder_
                if (r2 != 0) goto L3a
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r2 = r3.customData_
                goto L40
            L3a:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r2 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf) r2
            L40:
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.d(r4, r2)
                r1 = r1 | 16
            L45:
                r2 = r0 & 32
                if (r2 == 0) goto L5b
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobufOrBuilder> r2 = r3.tracklistBuilder_
                if (r2 != 0) goto L50
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r2 = r3.tracklist_
                goto L56
            L50:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r2 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf) r2
            L56:
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.i(r4, r2)
                r1 = r1 | 32
            L5b:
                r2 = r0 & 64
                if (r2 == 0) goto L66
                com.google.protobuf.h r2 = r3.userInfo_
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.k(r4, r2)
                r1 = r1 | 64
            L66:
                r0 = r0 & 128(0x80, float:1.8E-43)
                if (r0 == 0) goto L71
                com.google.protobuf.h r3 = r3.metrics_
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.g(r4, r3)
                r1 = r1 | 128(0x80, float:1.8E-43)
            L71:
                int r3 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.a(r4)
                r3 = r3 | r1
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.c(r4, r3)
                return
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder> getCustomDataFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobufOrBuilder> r0 = r4.customDataBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r1 = r4.getCustomData()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.customDataBuilder_ = r0
                r0 = 0
                r4.customData_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobufOrBuilder> r4 = r4.customDataBuilder_
                return r4
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_descriptor
                return r0
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder> getTracklistFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobufOrBuilder> r0 = r4.tracklistBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r1 = r4.getTracklist()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.tracklistBuilder_ = r0
                r0 = 0
                r4.tracklist_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobufOrBuilder> r4 = r4.tracklistBuilder_
                return r4
        }

        private void maybeForceBuilderInitialization() {
                r1 = this;
                boolean r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.access$000()
                if (r0 == 0) goto Lc
                r1.getCustomDataFieldBuilder()
                r1.getTracklistFieldBuilder()
            Lc:
                return
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf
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
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder clear() {
                r2 = this;
                super.clear()
                r0 = 0
                r2.bitField0_ = r0
                r1 = 1
                r2.type_ = r1
                r2.replaceIntent_ = r1
                r2.isRequestingImmediatePlayback_ = r0
                java.lang.String r0 = ""
                r2.featureName_ = r0
                r0 = 0
                r2.customData_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobufOrBuilder> r1 = r2.customDataBuilder_
                if (r1 == 0) goto L1c
                r1.f55632a = r0
                r2.customDataBuilder_ = r0
            L1c:
                r2.tracklist_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobufOrBuilder> r1 = r2.tracklistBuilder_
                if (r1 == 0) goto L26
                r1.f55632a = r0
                r2.tracklistBuilder_ = r0
            L26:
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.f55854b
                r2.userInfo_ = r0
                r2.metrics_ = r0
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder clearCustomData() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-17)
                r2.bitField0_ = r0
                r0 = 0
                r2.customData_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobufOrBuilder> r1 = r2.customDataBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.customDataBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder clearFeatureName() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getFeatureName()
                r1.featureName_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-9)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder clearIsRequestingImmediatePlayback() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
                r0 = 0
                r1.isRequestingImmediatePlayback_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder clearMetrics() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-129(0xffffffffffffff7f, float:NaN))
                r1.bitField0_ = r0
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.getDefaultInstance()
                com.google.protobuf.h r0 = r0.getMetrics()
                r1.metrics_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder clearReplaceIntent() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
                r0 = 1
                r1.replaceIntent_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder clearTracklist() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-33)
                r2.bitField0_ = r0
                r0 = 0
                r2.tracklist_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobufOrBuilder> r1 = r2.tracklistBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.tracklistBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder clearType() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r0 = 1
                r1.type_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder clearUserInfo() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-65)
                r1.bitField0_ = r0
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.getDefaultInstance()
                com.google.protobuf.h r0 = r0.getUserInfo()
                r1.userInfo_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf getCustomData() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobufOrBuilder> r0 = r1.customDataBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r1 = r1.customData_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r1 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder getCustomDataBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 16
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getCustomDataFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder getCustomDataOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobufOrBuilder> r0 = r1.customDataBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r1 = r1.customData_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r1 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public java.lang.String getFeatureName() {
                r2 = this;
                java.lang.Object r0 = r2.featureName_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.featureName_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getFeatureNameBytes() {
                r2 = this;
                java.lang.Object r0 = r2.featureName_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.featureName_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public boolean getIsRequestingImmediatePlayback() {
                r0 = this;
                boolean r0 = r0.isRequestingImmediatePlayback_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getMetrics() {
                r0 = this;
                com.google.protobuf.h r0 = r0.metrics_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent getReplaceIntent() {
                r0 = this;
                int r0 = r0.replaceIntent_
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.SystemPlaybackQueueReplaceIntentNonDestructive
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf getTracklist() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobufOrBuilder> r0 = r1.tracklistBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r1 = r1.tracklist_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r1 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder getTracklistBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 32
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getTracklistFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder getTracklistOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobufOrBuilder> r0 = r1.tracklistBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r1 = r1.tracklist_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r1 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType getType() {
                r0 = this;
                int r0 = r0.type_
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.SystemPlaybackQueueTypeUnknown
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getUserInfo() {
                r0 = this;
                com.google.protobuf.h r0 = r0.userInfo_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public boolean hasCustomData() {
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

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public boolean hasFeatureName() {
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

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public boolean hasIsRequestingImmediatePlayback() {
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

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public boolean hasMetrics() {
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

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public boolean hasReplaceIntent() {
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

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public boolean hasTracklist() {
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

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public boolean hasType() {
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

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public boolean hasUserInfo() {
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

        @Override // com.google.protobuf.I.b
        public com.google.protobuf.I.f internalGetFieldAccessorTable() {
                r2 = this;
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r2 = this;
                boolean r0 = r2.hasType()
                r1 = 0
                if (r0 != 0) goto L8
                return r1
            L8:
                boolean r0 = r2.hasCustomData()
                if (r0 == 0) goto L19
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r2 = r2.getCustomData()
                boolean r2 = r2.isInitialized()
                if (r2 != 0) goto L19
                return r1
            L19:
                r2 = 1
                return r2
        }

        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder mergeCustomData(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobufOrBuilder> r0 = r2.customDataBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 16
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r0 = r2.customData_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r1 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r2.getCustomDataBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.customData_ = r3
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

        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r2) {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.getDefaultInstance()
                if (r2 != r0) goto L7
                return r1
            L7:
                boolean r0 = r2.hasType()
                if (r0 == 0) goto L14
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType r0 = r2.getType()
                r1.setType(r0)
            L14:
                boolean r0 = r2.hasReplaceIntent()
                if (r0 == 0) goto L21
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent r0 = r2.getReplaceIntent()
                r1.setReplaceIntent(r0)
            L21:
                boolean r0 = r2.hasIsRequestingImmediatePlayback()
                if (r0 == 0) goto L2e
                boolean r0 = r2.getIsRequestingImmediatePlayback()
                r1.setIsRequestingImmediatePlayback(r0)
            L2e:
                boolean r0 = r2.hasFeatureName()
                if (r0 == 0) goto L43
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.b(r2)
                r1.featureName_ = r0
                int r0 = r1.bitField0_
                r0 = r0 | 8
                r1.bitField0_ = r0
                r1.onChanged()
            L43:
                boolean r0 = r2.hasCustomData()
                if (r0 == 0) goto L50
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r0 = r2.getCustomData()
                r1.mergeCustomData(r0)
            L50:
                boolean r0 = r2.hasTracklist()
                if (r0 == 0) goto L5d
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r0 = r2.getTracklist()
                r1.mergeTracklist(r0)
            L5d:
                boolean r0 = r2.hasUserInfo()
                if (r0 == 0) goto L6a
                com.google.protobuf.h r0 = r2.getUserInfo()
                r1.setUserInfo(r0)
            L6a:
                boolean r0 = r2.hasMetrics()
                if (r0 == 0) goto L77
                com.google.protobuf.h r0 = r2.getMetrics()
                r1.setMetrics(r0)
            L77:
                com.google.protobuf.M0 r2 = r2.getUnknownFields()
                r1.mergeUnknownFields(r2)
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r2 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf) r2
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r7, com.google.protobuf.C4919x r8) throws java.io.IOException {
                r6 = this;
                r8.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto Lcc
                int r1 = r7.F()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r2 = 1
                if (r1 == 0) goto L33
                r3 = 8
                if (r1 == r3) goto Lab
                r4 = 16
                if (r1 == r4) goto L92
                r5 = 24
                if (r1 == r5) goto L84
                r5 = 34
                if (r1 == r5) goto L78
                r3 = 50
                if (r1 == r3) goto L67
                r3 = 58
                if (r1 == r3) goto L55
                r3 = 66
                if (r1 == r3) goto L48
                r3 = 74
                if (r1 == r3) goto L3b
                boolean r1 = super.parseUnknownField(r7, r8, r1)     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                if (r1 != 0) goto L4
            L33:
                r0 = r2
                goto L4
            L35:
                r7 = move-exception
                goto Lc8
            L38:
                r7 = move-exception
                goto Lc3
            L3b:
                com.google.protobuf.h$h r1 = r7.m()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r6.metrics_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r1 = r1 | 128(0x80, float:1.8E-43)
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                goto L4
            L48:
                com.google.protobuf.h$h r1 = r7.m()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r6.userInfo_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r1 = r1 | 64
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                goto L4
            L55:
                com.google.protobuf.C0 r1 = r6.getTracklistFieldBuilder()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r7.w(r1, r8)     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r1 = r1 | 32
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                goto L4
            L67:
                com.google.protobuf.C0 r1 = r6.getCustomDataFieldBuilder()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r7.w(r1, r8)     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r1 = r1 | r4
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                goto L4
            L78:
                com.google.protobuf.h$h r1 = r7.m()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r6.featureName_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r1 = r1 | r3
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                goto L4
            L84:
                boolean r1 = r7.l()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r6.isRequestingImmediatePlayback_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r1 = r1 | 4
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                goto L4
            L92:
                int r1 = r7.o()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent r2 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.forNumber(r1)     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r3 = 2
                if (r2 != 0) goto La2
                r6.mergeUnknownVarintField(r3, r1)     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                goto L4
            La2:
                r6.replaceIntent_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r1 = r1 | r3
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                goto L4
            Lab:
                int r1 = r7.o()     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType r3 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.forNumber(r1)     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                if (r3 != 0) goto Lba
                r6.mergeUnknownVarintField(r2, r1)     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                goto L4
            Lba:
                r6.type_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                int r1 = r6.bitField0_     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                r1 = r1 | r2
                r6.bitField0_ = r1     // Catch: java.lang.Throwable -> L35 com.google.protobuf.L -> L38
                goto L4
            Lc3:
                java.io.IOException r7 = r7.i()     // Catch: java.lang.Throwable -> L35
                throw r7     // Catch: java.lang.Throwable -> L35
            Lc8:
                r6.onChanged()
                throw r7
            Lcc:
                r6.onChanged()
                return r6
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder mergeTracklist(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobufOrBuilder> r0 = r2.tracklistBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 32
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r0 = r2.tracklist_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r1 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r2.getTracklistBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.tracklist_ = r3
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
        public final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder setCustomData(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobufOrBuilder> r0 = r1.customDataBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r2 = r2.build()
                r1.customData_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 16
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder setCustomData(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobufOrBuilder> r0 = r1.customDataBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.customData_ = r2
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

        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder setFeatureName(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.featureName_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder setFeatureNameBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.featureName_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder setIsRequestingImmediatePlayback(boolean r1) {
                r0 = this;
                r0.isRequestingImmediatePlayback_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder setMetrics(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.metrics_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 128(0x80, float:1.8E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder setReplaceIntent(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent r2) {
                r1 = this;
                r2.getClass()
                int r0 = r1.bitField0_
                r0 = r0 | 2
                r1.bitField0_ = r0
                int r2 = r2.getNumber()
                r1.replaceIntent_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder setTracklist(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobufOrBuilder> r0 = r1.tracklistBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r2 = r2.build()
                r1.tracklist_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 32
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder setTracklist(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobufOrBuilder> r0 = r1.tracklistBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.tracklist_ = r2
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

        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder setType(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType r2) {
                r1 = this;
                r2.getClass()
                int r0 = r1.bitField0_
                r0 = r0 | 1
                r1.bitField0_ = r0
                int r2 = r2.getNumber()
                r1.type_ = r2
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder setUserInfo(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.userInfo_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 64
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class SystemPlaybackCustomDataQueueProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder {
        public static final int DATA_FIELD_NUMBER = 2;
        private static final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf DEFAULT_INSTANCE = null;
        public static final int IDENTIFIER_FIELD_NUMBER = 1;

        @java.lang.Deprecated
        public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf> PARSER = null;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private com.google.protobuf.AbstractC4890h data_;
        private volatile java.lang.Object identifier_;
        private byte memoizedIsInitialized;


        /* JADX INFO: compiled from: MusicApp */
        public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder {
            private int bitField0_;
            private com.google.protobuf.AbstractC4890h data_;
            private java.lang.Object identifier_;

            private Builder() {
                    r1 = this;
                    r1.<init>()
                    java.lang.String r0 = ""
                    r1.identifier_ = r0
                    com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.f55854b
                    r1.data_ = r0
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
                    r0.identifier_ = r1
                    com.google.protobuf.h$h r1 = com.google.protobuf.AbstractC4890h.f55854b
                    r0.data_ = r1
                    return
            }

            public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                    r0 = this;
                    r0.<init>(r1)
                    return
            }

            private void buildPartial0(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf r3) {
                    r2 = this;
                    int r0 = r2.bitField0_
                    r1 = r0 & 1
                    if (r1 == 0) goto Ld
                    java.lang.Object r1 = r2.identifier_
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.e(r3, r1)
                    r1 = 1
                    goto Le
                Ld:
                    r1 = 0
                Le:
                    r0 = r0 & 2
                    if (r0 == 0) goto L19
                    com.google.protobuf.h r2 = r2.data_
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.d(r3, r2)
                    r1 = r1 | 2
                L19:
                    int r2 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.a(r3)
                    r2 = r2 | r1
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.c(r3, r2)
                    return
            }

            public static final com.google.protobuf.C4908q.b getDescriptor() {
                    com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackCustomDataQueueProtobuf_descriptor
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf build() {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r1 = r1.buildPartial()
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
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r0 = r0.build()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r0 = r0.build()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf buildPartial() {
                    r2 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf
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
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r0 = r0.buildPartial()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r0 = r0.buildPartial()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder clear() {
                    r1 = this;
                    super.clear()
                    r0 = 0
                    r1.bitField0_ = r0
                    java.lang.String r0 = ""
                    r1.identifier_ = r0
                    com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.f55854b
                    r1.data_ = r0
                    return r1
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.clear()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.clear()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.clear()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.clear()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder clearData() {
                    r1 = this;
                    int r0 = r1.bitField0_
                    r0 = r0 & (-3)
                    r1.bitField0_ = r0
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.getDefaultInstance()
                    com.google.protobuf.h r0 = r0.getData()
                    r1.data_ = r0
                    r1.onChanged()
                    return r1
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.clearField(r1)
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.clearField(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.clearField(r1)
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder clearIdentifier() {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.getDefaultInstance()
                    java.lang.String r0 = r0.getIdentifier()
                    r1.identifier_ = r0
                    int r0 = r1.bitField0_
                    r0 = r0 & (-2)
                    r1.bitField0_ = r0
                    r1.onChanged()
                    return r1
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.clearOneof(r1)
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.clearOneof(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.clearOneof(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.clearOneof(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder clone() {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.clone()
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder
            public com.google.protobuf.AbstractC4890h getData() {
                    r0 = this;
                    com.google.protobuf.h r0 = r0.data_
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf getDefaultInstanceForType() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.getDefaultInstance()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r0 = r0.getDefaultInstanceForType()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r0 = r0.getDefaultInstanceForType()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public com.google.protobuf.C4908q.b getDescriptorForType() {
                    r0 = this;
                    com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackCustomDataQueueProtobuf_descriptor
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder
            public java.lang.String getIdentifier() {
                    r2 = this;
                    java.lang.Object r0 = r2.identifier_
                    boolean r1 = r0 instanceof java.lang.String
                    if (r1 != 0) goto L1a
                    com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                    r0.getClass()
                    java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                    java.lang.String r1 = r0.B(r1)
                    boolean r0 = r0.r()
                    if (r0 == 0) goto L19
                    r2.identifier_ = r1
                L19:
                    return r1
                L1a:
                    java.lang.String r0 = (java.lang.String) r0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder
            public com.google.protobuf.AbstractC4890h getIdentifierBytes() {
                    r2 = this;
                    java.lang.Object r0 = r2.identifier_
                    boolean r1 = r0 instanceof java.lang.String
                    if (r1 == 0) goto Lf
                    java.lang.String r0 = (java.lang.String) r0
                    com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                    r2.identifier_ = r0
                    return r0
                Lf:
                    com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder
            public boolean hasData() {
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

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder
            public boolean hasIdentifier() {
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
                    com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackCustomDataQueueProtobuf_fieldAccessorTable
                    java.lang.Class<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.class
                    java.lang.Class<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder.class
                    r2.c(r0, r1)
                    return r2
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                    r2 = this;
                    boolean r0 = r2.hasIdentifier()
                    r1 = 0
                    if (r0 != 0) goto L8
                    return r1
                L8:
                    boolean r2 = r2.hasData()
                    if (r2 != 0) goto Lf
                    return r1
                Lf:
                    r2 = 1
                    return r2
            }

            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf r2) {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.getDefaultInstance()
                    if (r2 != r0) goto L7
                    return r1
                L7:
                    boolean r0 = r2.hasIdentifier()
                    if (r0 == 0) goto L1c
                    java.lang.Object r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.b(r2)
                    r1.identifier_ = r0
                    int r0 = r1.bitField0_
                    r0 = r0 | 1
                    r1.bitField0_ = r0
                    r1.onChanged()
                L1c:
                    boolean r0 = r2.hasData()
                    if (r0 == 0) goto L29
                    com.google.protobuf.h r0 = r2.getData()
                    r1.setData(r0)
                L29:
                    com.google.protobuf.M0 r2 = r2.getUnknownFields()
                    r1.mergeUnknownFields(r2)
                    r1.onChanged()
                    return r1
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                    r1 = this;
                    boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf
                    if (r0 == 0) goto Lb
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r2 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf) r2
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r1 = r1.mergeFrom(r2)
                    return r1
                Lb:
                    super.mergeFrom(r2)
                    return r1
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r5, com.google.protobuf.C4919x r6) throws java.io.IOException {
                    r4 = this;
                    r6.getClass()
                    r0 = 0
                L4:
                    if (r0 != 0) goto L43
                    int r1 = r5.F()     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                    r2 = 1
                    if (r1 == 0) goto L1b
                    r3 = 10
                    if (r1 == r3) goto L2e
                    r3 = 18
                    if (r1 == r3) goto L21
                    boolean r1 = super.parseUnknownField(r5, r6, r1)     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                    if (r1 != 0) goto L4
                L1b:
                    r0 = r2
                    goto L4
                L1d:
                    r5 = move-exception
                    goto L3f
                L1f:
                    r5 = move-exception
                    goto L3a
                L21:
                    com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                    r4.data_ = r1     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                    int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                    r1 = r1 | 2
                    r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                    goto L4
                L2e:
                    com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                    r4.identifier_ = r1     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                    int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                    r1 = r1 | r2
                    r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                    goto L4
                L3a:
                    java.io.IOException r5 = r5.i()     // Catch: java.lang.Throwable -> L1d
                    throw r5     // Catch: java.lang.Throwable -> L1d
                L3f:
                    r4.onChanged()
                    throw r5
                L43:
                    r4.onChanged()
                    return r4
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.mergeFrom(r1)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.mergeFrom(r1)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder setData(com.google.protobuf.AbstractC4890h r1) {
                    r0 = this;
                    r1.getClass()
                    r0.data_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 2
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.setField(r1, r2)
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.setField(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.setField(r1, r2)
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder setIdentifier(java.lang.String r1) {
                    r0 = this;
                    r1.getClass()
                    r0.identifier_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 1
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder setIdentifierBytes(com.google.protobuf.AbstractC4890h r1) {
                    r0 = this;
                    r1.getClass()
                    r0.identifier_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 1
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            @Override // com.google.protobuf.I.b
            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                    return r0
            }

            @Override // com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.setUnknownFields(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.setUnknownFields(r1)
                    return r0
            }
        }

        static {
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf
                r0.<init>()
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.DEFAULT_INSTANCE = r0
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$1
                r0.<init>()
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.PARSER = r0
                return
        }

        private SystemPlaybackCustomDataQueueProtobuf() {
                r3 = this;
                r3.<init>()
                java.lang.String r0 = ""
                r3.identifier_ = r0
                com.google.protobuf.h$h r1 = com.google.protobuf.AbstractC4890h.f55854b
                r3.data_ = r1
                r2 = -1
                r3.memoizedIsInitialized = r2
                r3.identifier_ = r0
                r3.data_ = r1
                return
        }

        public /* synthetic */ SystemPlaybackCustomDataQueueProtobuf(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private SystemPlaybackCustomDataQueueProtobuf(com.google.protobuf.I.b<?> r1) {
                r0 = this;
                r0.<init>(r1)
                java.lang.String r1 = ""
                r0.identifier_ = r1
                com.google.protobuf.h$h r1 = com.google.protobuf.AbstractC4890h.f55854b
                r0.data_ = r1
                r1 = -1
                r0.memoizedIsInitialized = r1
                return
        }

        public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf r0) {
                int r0 = r0.bitField0_
                return r0
        }

        public static /* bridge */ /* synthetic */ java.lang.Object b(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf r0) {
                java.lang.Object r0 = r0.identifier_
                return r0
        }

        public static /* bridge */ /* synthetic */ void c(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf r0, int r1) {
                r0.bitField0_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void d(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf r0, com.google.protobuf.AbstractC4890h r1) {
                r0.data_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void e(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf r0, java.lang.Object r1) {
                r0.identifier_ = r1
                return
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf getDefaultInstance() {
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.DEFAULT_INSTANCE
                return r0
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackCustomDataQueueProtobuf_descriptor
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder newBuilder() {
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.DEFAULT_INSTANCE
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.toBuilder()
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf r1) {
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.DEFAULT_INSTANCE
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.toBuilder()
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r1 = r0.mergeFrom(r1)
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.PARSER
                java.lang.Object r1 = r0.parseFrom(r1)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.PARSER
                java.lang.Object r1 = r0.parseFrom(r1, r2)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.PARSER
                java.lang.Object r1 = r0.parseFrom(r1)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.PARSER
                java.lang.Object r1 = r0.parseFrom(r1, r2)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.PARSER
                java.lang.Object r1 = r0.parseFrom(r1)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.PARSER
                java.lang.Object r1 = r0.parseFrom(r1, r2)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf) r1
                return r1
        }

        public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf> parser() {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.PARSER
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a
        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r5 != r4) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf
                if (r1 != 0) goto Ld
                boolean r4 = super.equals(r5)
                return r4
            Ld:
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r5 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf) r5
                boolean r1 = r4.hasIdentifier()
                boolean r2 = r5.hasIdentifier()
                r3 = 0
                if (r1 == r2) goto L1b
                return r3
            L1b:
                boolean r1 = r4.hasIdentifier()
                if (r1 == 0) goto L30
                java.lang.String r1 = r4.getIdentifier()
                java.lang.String r2 = r5.getIdentifier()
                boolean r1 = r1.equals(r2)
                if (r1 != 0) goto L30
                return r3
            L30:
                boolean r1 = r4.hasData()
                boolean r2 = r5.hasData()
                if (r1 == r2) goto L3b
                return r3
            L3b:
                boolean r1 = r4.hasData()
                if (r1 == 0) goto L50
                com.google.protobuf.h r1 = r4.getData()
                com.google.protobuf.h r2 = r5.getData()
                boolean r1 = r1.equals(r2)
                if (r1 != 0) goto L50
                return r3
            L50:
                com.google.protobuf.M0 r4 = r4.getUnknownFields()
                com.google.protobuf.M0 r5 = r5.getUnknownFields()
                boolean r4 = r4.equals(r5)
                if (r4 != 0) goto L5f
                return r3
            L5f:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getData() {
                r0 = this;
                com.google.protobuf.h r0 = r0.data_
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.DEFAULT_INSTANCE
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder
        public java.lang.String getIdentifier() {
                r2 = this;
                java.lang.Object r0 = r2.identifier_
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
                r2.identifier_ = r1
            L1c:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getIdentifierBytes() {
                r2 = this;
                java.lang.Object r0 = r2.identifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.identifier_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf> getParserForType() {
                r0 = this;
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.PARSER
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
                if (r0 == 0) goto L13
                java.lang.Object r0 = r3.identifier_
                int r0 = com.google.protobuf.I.computeStringSize(r1, r0)
                goto L14
            L13:
                r0 = 0
            L14:
                int r1 = r3.bitField0_
                r2 = 2
                r1 = r1 & r2
                if (r1 == 0) goto L21
                com.google.protobuf.h r1 = r3.data_
                int r1 = com.google.protobuf.AbstractC4896k.c(r2, r1)
                int r0 = r0 + r1
            L21:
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

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder
        public boolean hasData() {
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

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder
        public boolean hasIdentifier() {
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
                boolean r1 = r4.hasIdentifier()
                r2 = 53
                if (r1 == 0) goto L27
                r1 = 37
                r3 = 1
                int r0 = H4.b.a(r0, r1, r3, r2)
                java.lang.String r1 = r4.getIdentifier()
                int r1 = r1.hashCode()
                int r0 = r0 + r1
            L27:
                boolean r1 = r4.hasData()
                if (r1 == 0) goto L3d
                r1 = 37
                r3 = 2
                int r0 = H4.b.a(r0, r1, r3, r2)
                com.google.protobuf.h r1 = r4.getData()
                int r1 = r1.hashCode()
                int r0 = r0 + r1
            L3d:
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
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackCustomDataQueueProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder.class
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
                boolean r0 = r3.hasIdentifier()
                if (r0 != 0) goto L13
                r3.memoizedIsInitialized = r2
                return r2
            L13:
                boolean r0 = r3.hasData()
                if (r0 != 0) goto L1c
                r3.memoizedIsInitialized = r2
                return r2
            L1c:
                r3.memoizedIsInitialized = r1
                return r1
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder newBuilderForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = newBuilder()
                return r0
        }

        @Override // com.google.protobuf.I
        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder
                r0 = 0
                r1.<init>(r2, r0)
                return r1
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.newBuilderForType()
                return r0
        }

        @Override // com.google.protobuf.I
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.newBuilderForType(r1)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.newBuilderForType()
                return r0
        }

        @Override // com.google.protobuf.I
        public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf
                r0.<init>()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder toBuilder() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.DEFAULT_INSTANCE
                r1 = 0
                if (r2 != r0) goto Lb
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder
                r2.<init>(r1)
                return r2
            Lb:
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder
                r0.<init>(r1)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r2 = r0.mergeFrom(r2)
                return r2
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.toBuilder()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0.toBuilder()
                return r0
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public void writeTo(com.google.protobuf.AbstractC4896k r3) throws java.io.IOException {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = 1
                r0 = r0 & r1
                if (r0 == 0) goto Lb
                java.lang.Object r0 = r2.identifier_
                com.google.protobuf.I.writeString(r3, r1, r0)
            Lb:
                int r0 = r2.bitField0_
                r1 = 2
                r0 = r0 & r1
                if (r0 == 0) goto L16
                com.google.protobuf.h r0 = r2.data_
                r3.z(r1, r0)
            L16:
                com.google.protobuf.M0 r2 = r2.getUnknownFields()
                r2.writeTo(r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface SystemPlaybackCustomDataQueueProtobufOrBuilder extends com.google.protobuf.InterfaceC4895j0 {
        /* synthetic */ java.util.List findInitializationErrors();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ java.util.Map getAllFields();

        com.google.protobuf.AbstractC4890h getData();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.C4908q.b getDescriptorForType();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ java.lang.Object getField(com.google.protobuf.C4908q.g r1);

        java.lang.String getIdentifier();

        com.google.protobuf.AbstractC4890h getIdentifierBytes();

        /* synthetic */ java.lang.String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.C4908q.g getOneofFieldDescriptor(com.google.protobuf.C4908q.k r1);

        /* synthetic */ java.lang.Object getRepeatedField(com.google.protobuf.C4908q.g r1, int r2);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.C4908q.g r1);

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.M0 getUnknownFields();

        boolean hasData();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ boolean hasField(com.google.protobuf.C4908q.g r1);

        boolean hasIdentifier();

        /* synthetic */ boolean hasOneof(com.google.protobuf.C4908q.k r1);

        @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class SystemPlaybackGenericTracklistQueueProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder {
        public static final int COLLECTIONIDENTIFIERSET_FIELD_NUMBER = 3;
        private static final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf DEFAULT_INSTANCE = null;
        public static final int FIRSTTRACKIDENTIFIER_FIELD_NUMBER = 1;

        @java.lang.Deprecated
        public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf> PARSER = null;
        public static final int REPEATMODE_FIELD_NUMBER = 5;
        public static final int SHUFFLEMODE_FIELD_NUMBER = 4;
        public static final int TRACKIDENTIFIERS_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private com.google.protobuf.AbstractC4890h collectionIdentifierSet_;
        private volatile java.lang.Object firstTrackIdentifier_;
        private byte memoizedIsInitialized;
        private int repeatMode_;
        private int shuffleMode_;
        private volatile java.lang.Object trackIdentifiers_;


        /* JADX INFO: compiled from: MusicApp */
        public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder {
            private int bitField0_;
            private com.google.protobuf.AbstractC4890h collectionIdentifierSet_;
            private java.lang.Object firstTrackIdentifier_;
            private int repeatMode_;
            private int shuffleMode_;
            private java.lang.Object trackIdentifiers_;

            private Builder() {
                    r1 = this;
                    r1.<init>()
                    java.lang.String r0 = ""
                    r1.firstTrackIdentifier_ = r0
                    r1.trackIdentifiers_ = r0
                    com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.f55854b
                    r1.collectionIdentifierSet_ = r0
                    r0 = 0
                    r1.shuffleMode_ = r0
                    r1.repeatMode_ = r0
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
                    r0.firstTrackIdentifier_ = r1
                    r0.trackIdentifiers_ = r1
                    com.google.protobuf.h$h r1 = com.google.protobuf.AbstractC4890h.f55854b
                    r0.collectionIdentifierSet_ = r1
                    r1 = 0
                    r0.shuffleMode_ = r1
                    r0.repeatMode_ = r1
                    return
            }

            public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                    r0 = this;
                    r0.<init>(r1)
                    return
            }

            private void buildPartial0(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf r4) {
                    r3 = this;
                    int r0 = r3.bitField0_
                    r1 = r0 & 1
                    if (r1 == 0) goto Ld
                    java.lang.Object r1 = r3.firstTrackIdentifier_
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.f(r4, r1)
                    r1 = 1
                    goto Le
                Ld:
                    r1 = 0
                Le:
                    r2 = r0 & 2
                    if (r2 == 0) goto L19
                    java.lang.Object r2 = r3.trackIdentifiers_
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.i(r4, r2)
                    r1 = r1 | 2
                L19:
                    r2 = r0 & 4
                    if (r2 == 0) goto L24
                    com.google.protobuf.h r2 = r3.collectionIdentifierSet_
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.e(r4, r2)
                    r1 = r1 | 4
                L24:
                    r2 = r0 & 8
                    if (r2 == 0) goto L2f
                    int r2 = r3.shuffleMode_
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.h(r4, r2)
                    r1 = r1 | 8
                L2f:
                    r0 = r0 & 16
                    if (r0 == 0) goto L3a
                    int r3 = r3.repeatMode_
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.g(r4, r3)
                    r1 = r1 | 16
                L3a:
                    int r3 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.a(r4)
                    r3 = r3 | r1
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.d(r4, r3)
                    return
            }

            public static final com.google.protobuf.C4908q.b getDescriptor() {
                    com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackGenericTracklistQueueProtobuf_descriptor
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf build() {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r1 = r1.buildPartial()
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
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r0 = r0.build()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r0 = r0.build()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf buildPartial() {
                    r2 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf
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
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r0 = r0.buildPartial()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r0 = r0.buildPartial()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder clear() {
                    r2 = this;
                    super.clear()
                    r0 = 0
                    r2.bitField0_ = r0
                    java.lang.String r1 = ""
                    r2.firstTrackIdentifier_ = r1
                    r2.trackIdentifiers_ = r1
                    com.google.protobuf.h$h r1 = com.google.protobuf.AbstractC4890h.f55854b
                    r2.collectionIdentifierSet_ = r1
                    r2.shuffleMode_ = r0
                    r2.repeatMode_ = r0
                    return r2
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.clear()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.clear()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.clear()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.clear()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder clearCollectionIdentifierSet() {
                    r1 = this;
                    int r0 = r1.bitField0_
                    r0 = r0 & (-5)
                    r1.bitField0_ = r0
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.getDefaultInstance()
                    com.google.protobuf.h r0 = r0.getCollectionIdentifierSet()
                    r1.collectionIdentifierSet_ = r0
                    r1.onChanged()
                    return r1
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.clearField(r1)
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.clearField(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.clearField(r1)
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder clearFirstTrackIdentifier() {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.getDefaultInstance()
                    java.lang.String r0 = r0.getFirstTrackIdentifier()
                    r1.firstTrackIdentifier_ = r0
                    int r0 = r1.bitField0_
                    r0 = r0 & (-2)
                    r1.bitField0_ = r0
                    r1.onChanged()
                    return r1
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.clearOneof(r1)
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.clearOneof(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.clearOneof(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.clearOneof(r1)
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder clearRepeatMode() {
                    r1 = this;
                    int r0 = r1.bitField0_
                    r0 = r0 & (-17)
                    r1.bitField0_ = r0
                    r0 = 0
                    r1.repeatMode_ = r0
                    r1.onChanged()
                    return r1
            }

            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder clearShuffleMode() {
                    r1 = this;
                    int r0 = r1.bitField0_
                    r0 = r0 & (-9)
                    r1.bitField0_ = r0
                    r0 = 0
                    r1.shuffleMode_ = r0
                    r1.onChanged()
                    return r1
            }

            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder clearTrackIdentifiers() {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.getDefaultInstance()
                    java.lang.String r0 = r0.getTrackIdentifiers()
                    r1.trackIdentifiers_ = r0
                    int r0 = r1.bitField0_
                    r0 = r0 & (-3)
                    r1.bitField0_ = r0
                    r1.onChanged()
                    return r1
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder clone() {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.clone()
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
            public com.google.protobuf.AbstractC4890h getCollectionIdentifierSet() {
                    r0 = this;
                    com.google.protobuf.h r0 = r0.collectionIdentifierSet_
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf getDefaultInstanceForType() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.getDefaultInstance()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r0 = r0.getDefaultInstanceForType()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r0 = r0.getDefaultInstanceForType()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public com.google.protobuf.C4908q.b getDescriptorForType() {
                    r0 = this;
                    com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackGenericTracklistQueueProtobuf_descriptor
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
            public java.lang.String getFirstTrackIdentifier() {
                    r2 = this;
                    java.lang.Object r0 = r2.firstTrackIdentifier_
                    boolean r1 = r0 instanceof java.lang.String
                    if (r1 != 0) goto L1a
                    com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                    r0.getClass()
                    java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                    java.lang.String r1 = r0.B(r1)
                    boolean r0 = r0.r()
                    if (r0 == 0) goto L19
                    r2.firstTrackIdentifier_ = r1
                L19:
                    return r1
                L1a:
                    java.lang.String r0 = (java.lang.String) r0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
            public com.google.protobuf.AbstractC4890h getFirstTrackIdentifierBytes() {
                    r2 = this;
                    java.lang.Object r0 = r2.firstTrackIdentifier_
                    boolean r1 = r0 instanceof java.lang.String
                    if (r1 == 0) goto Lf
                    java.lang.String r0 = (java.lang.String) r0
                    com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                    r2.firstTrackIdentifier_ = r0
                    return r0
                Lf:
                    com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
            public com.apple.android.music.remoteclient.generated.RepeatModeProtobuf getRepeatMode() {
                    r0 = this;
                    int r0 = r0.repeatMode_
                    com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r0 = com.apple.android.music.remoteclient.generated.RepeatModeProtobuf.forNumber(r0)
                    if (r0 != 0) goto La
                    com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r0 = com.apple.android.music.remoteclient.generated.RepeatModeProtobuf.RepeatModeProtobuf_Unknown
                La:
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
            public com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf getShuffleMode() {
                    r0 = this;
                    int r0 = r0.shuffleMode_
                    com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r0 = com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf.forNumber(r0)
                    if (r0 != 0) goto La
                    com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r0 = com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf.ShuffleModeProtobuf_Unknown
                La:
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
            public java.lang.String getTrackIdentifiers() {
                    r2 = this;
                    java.lang.Object r0 = r2.trackIdentifiers_
                    boolean r1 = r0 instanceof java.lang.String
                    if (r1 != 0) goto L1a
                    com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                    r0.getClass()
                    java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                    java.lang.String r1 = r0.B(r1)
                    boolean r0 = r0.r()
                    if (r0 == 0) goto L19
                    r2.trackIdentifiers_ = r1
                L19:
                    return r1
                L1a:
                    java.lang.String r0 = (java.lang.String) r0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
            public com.google.protobuf.AbstractC4890h getTrackIdentifiersBytes() {
                    r2 = this;
                    java.lang.Object r0 = r2.trackIdentifiers_
                    boolean r1 = r0 instanceof java.lang.String
                    if (r1 == 0) goto Lf
                    java.lang.String r0 = (java.lang.String) r0
                    com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                    r2.trackIdentifiers_ = r0
                    return r0
                Lf:
                    com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
            public boolean hasCollectionIdentifierSet() {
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

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
            public boolean hasFirstTrackIdentifier() {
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

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
            public boolean hasRepeatMode() {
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

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
            public boolean hasShuffleMode() {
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

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
            public boolean hasTrackIdentifiers() {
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
                    com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackGenericTracklistQueueProtobuf_fieldAccessorTable
                    java.lang.Class<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.class
                    java.lang.Class<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder.class
                    r2.c(r0, r1)
                    return r2
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                    r0 = this;
                    r0 = 1
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf r2) {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.getDefaultInstance()
                    if (r2 != r0) goto L7
                    return r1
                L7:
                    boolean r0 = r2.hasFirstTrackIdentifier()
                    if (r0 == 0) goto L1c
                    java.lang.Object r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.b(r2)
                    r1.firstTrackIdentifier_ = r0
                    int r0 = r1.bitField0_
                    r0 = r0 | 1
                    r1.bitField0_ = r0
                    r1.onChanged()
                L1c:
                    boolean r0 = r2.hasTrackIdentifiers()
                    if (r0 == 0) goto L31
                    java.lang.Object r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.c(r2)
                    r1.trackIdentifiers_ = r0
                    int r0 = r1.bitField0_
                    r0 = r0 | 2
                    r1.bitField0_ = r0
                    r1.onChanged()
                L31:
                    boolean r0 = r2.hasCollectionIdentifierSet()
                    if (r0 == 0) goto L3e
                    com.google.protobuf.h r0 = r2.getCollectionIdentifierSet()
                    r1.setCollectionIdentifierSet(r0)
                L3e:
                    boolean r0 = r2.hasShuffleMode()
                    if (r0 == 0) goto L4b
                    com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r0 = r2.getShuffleMode()
                    r1.setShuffleMode(r0)
                L4b:
                    boolean r0 = r2.hasRepeatMode()
                    if (r0 == 0) goto L58
                    com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r0 = r2.getRepeatMode()
                    r1.setRepeatMode(r0)
                L58:
                    com.google.protobuf.M0 r2 = r2.getUnknownFields()
                    r1.mergeUnknownFields(r2)
                    r1.onChanged()
                    return r1
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                    r1 = this;
                    boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf
                    if (r0 == 0) goto Lb
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r2 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf) r2
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r1 = r1.mergeFrom(r2)
                    return r1
                Lb:
                    super.mergeFrom(r2)
                    return r1
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r6, com.google.protobuf.C4919x r7) throws java.io.IOException {
                    r5 = this;
                    r7.getClass()
                    r0 = 0
                L4:
                    if (r0 != 0) goto L8b
                    int r1 = r6.F()     // Catch: java.lang.Throwable -> L2a com.google.protobuf.L -> L2c
                    r2 = 1
                    if (r1 == 0) goto L28
                    r3 = 10
                    if (r1 == r3) goto L76
                    r3 = 18
                    if (r1 == r3) goto L69
                    r3 = 26
                    r4 = 4
                    if (r1 == r3) goto L5d
                    r3 = 32
                    if (r1 == r3) goto L46
                    r3 = 40
                    if (r1 == r3) goto L2e
                    boolean r1 = super.parseUnknownField(r6, r7, r1)     // Catch: java.lang.Throwable -> L2a com.google.protobuf.L -> L2c
                    if (r1 != 0) goto L4
                L28:
                    r0 = r2
                    goto L4
                L2a:
                    r6 = move-exception
                    goto L87
                L2c:
                    r6 = move-exception
                    goto L82
                L2e:
                    int r1 = r6.o()     // Catch: java.lang.Throwable -> L2a com.google.protobuf.L -> L2c
                    com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r2 = com.apple.android.music.remoteclient.generated.RepeatModeProtobuf.forNumber(r1)     // Catch: java.lang.Throwable -> L2a com.google.protobuf.L -> L2c
                    if (r2 != 0) goto L3d
                    r2 = 5
                    r5.mergeUnknownVarintField(r2, r1)     // Catch: java.lang.Throwable -> L2a com.google.protobuf.L -> L2c
                    goto L4
                L3d:
                    r5.repeatMode_ = r1     // Catch: java.lang.Throwable -> L2a com.google.protobuf.L -> L2c
                    int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L2a com.google.protobuf.L -> L2c
                    r1 = r1 | 16
                    r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L2a com.google.protobuf.L -> L2c
                    goto L4
                L46:
                    int r1 = r6.o()     // Catch: java.lang.Throwable -> L2a com.google.protobuf.L -> L2c
                    com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r2 = com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf.forNumber(r1)     // Catch: java.lang.Throwable -> L2a com.google.protobuf.L -> L2c
                    if (r2 != 0) goto L54
                    r5.mergeUnknownVarintField(r4, r1)     // Catch: java.lang.Throwable -> L2a com.google.protobuf.L -> L2c
                    goto L4
                L54:
                    r5.shuffleMode_ = r1     // Catch: java.lang.Throwable -> L2a com.google.protobuf.L -> L2c
                    int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L2a com.google.protobuf.L -> L2c
                    r1 = r1 | 8
                    r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L2a com.google.protobuf.L -> L2c
                    goto L4
                L5d:
                    com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L2a com.google.protobuf.L -> L2c
                    r5.collectionIdentifierSet_ = r1     // Catch: java.lang.Throwable -> L2a com.google.protobuf.L -> L2c
                    int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L2a com.google.protobuf.L -> L2c
                    r1 = r1 | r4
                    r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L2a com.google.protobuf.L -> L2c
                    goto L4
                L69:
                    com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L2a com.google.protobuf.L -> L2c
                    r5.trackIdentifiers_ = r1     // Catch: java.lang.Throwable -> L2a com.google.protobuf.L -> L2c
                    int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L2a com.google.protobuf.L -> L2c
                    r1 = r1 | 2
                    r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L2a com.google.protobuf.L -> L2c
                    goto L4
                L76:
                    com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L2a com.google.protobuf.L -> L2c
                    r5.firstTrackIdentifier_ = r1     // Catch: java.lang.Throwable -> L2a com.google.protobuf.L -> L2c
                    int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L2a com.google.protobuf.L -> L2c
                    r1 = r1 | r2
                    r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L2a com.google.protobuf.L -> L2c
                    goto L4
                L82:
                    java.io.IOException r6 = r6.i()     // Catch: java.lang.Throwable -> L2a
                    throw r6     // Catch: java.lang.Throwable -> L2a
                L87:
                    r5.onChanged()
                    throw r6
                L8b:
                    r5.onChanged()
                    return r5
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.mergeFrom(r1)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.mergeFrom(r1)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder setCollectionIdentifierSet(com.google.protobuf.AbstractC4890h r1) {
                    r0 = this;
                    r1.getClass()
                    r0.collectionIdentifierSet_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 4
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.setField(r1, r2)
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.setField(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.setField(r1, r2)
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder setFirstTrackIdentifier(java.lang.String r1) {
                    r0 = this;
                    r1.getClass()
                    r0.firstTrackIdentifier_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 1
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder setFirstTrackIdentifierBytes(com.google.protobuf.AbstractC4890h r1) {
                    r0 = this;
                    r1.getClass()
                    r0.firstTrackIdentifier_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 1
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder setRepeatMode(com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r2) {
                    r1 = this;
                    r2.getClass()
                    int r0 = r1.bitField0_
                    r0 = r0 | 16
                    r1.bitField0_ = r0
                    int r2 = r2.getNumber()
                    r1.repeatMode_ = r2
                    r1.onChanged()
                    return r1
            }

            @Override // com.google.protobuf.I.b
            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                    return r0
            }

            @Override // com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder setShuffleMode(com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r2) {
                    r1 = this;
                    r2.getClass()
                    int r0 = r1.bitField0_
                    r0 = r0 | 8
                    r1.bitField0_ = r0
                    int r2 = r2.getNumber()
                    r1.shuffleMode_ = r2
                    r1.onChanged()
                    return r1
            }

            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder setTrackIdentifiers(java.lang.String r1) {
                    r0 = this;
                    r1.getClass()
                    r0.trackIdentifiers_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 2
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder setTrackIdentifiersBytes(com.google.protobuf.AbstractC4890h r1) {
                    r0 = this;
                    r1.getClass()
                    r0.trackIdentifiers_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 2
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.setUnknownFields(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.setUnknownFields(r1)
                    return r0
            }
        }

        static {
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf
                r0.<init>()
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.DEFAULT_INSTANCE = r0
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$1
                r0.<init>()
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.PARSER = r0
                return
        }

        private SystemPlaybackGenericTracklistQueueProtobuf() {
                r4 = this;
                r4.<init>()
                java.lang.String r0 = ""
                r4.firstTrackIdentifier_ = r0
                r4.trackIdentifiers_ = r0
                com.google.protobuf.h$h r1 = com.google.protobuf.AbstractC4890h.f55854b
                r4.collectionIdentifierSet_ = r1
                r2 = 0
                r4.shuffleMode_ = r2
                r4.repeatMode_ = r2
                r3 = -1
                r4.memoizedIsInitialized = r3
                r4.firstTrackIdentifier_ = r0
                r4.trackIdentifiers_ = r0
                r4.collectionIdentifierSet_ = r1
                r4.shuffleMode_ = r2
                r4.repeatMode_ = r2
                return
        }

        public /* synthetic */ SystemPlaybackGenericTracklistQueueProtobuf(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private SystemPlaybackGenericTracklistQueueProtobuf(com.google.protobuf.I.b<?> r1) {
                r0 = this;
                r0.<init>(r1)
                java.lang.String r1 = ""
                r0.firstTrackIdentifier_ = r1
                r0.trackIdentifiers_ = r1
                com.google.protobuf.h$h r1 = com.google.protobuf.AbstractC4890h.f55854b
                r0.collectionIdentifierSet_ = r1
                r1 = 0
                r0.shuffleMode_ = r1
                r0.repeatMode_ = r1
                r1 = -1
                r0.memoizedIsInitialized = r1
                return
        }

        public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf r0) {
                int r0 = r0.bitField0_
                return r0
        }

        public static /* bridge */ /* synthetic */ java.lang.Object b(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf r0) {
                java.lang.Object r0 = r0.firstTrackIdentifier_
                return r0
        }

        public static /* bridge */ /* synthetic */ java.lang.Object c(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf r0) {
                java.lang.Object r0 = r0.trackIdentifiers_
                return r0
        }

        public static /* bridge */ /* synthetic */ void d(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf r0, int r1) {
                r0.bitField0_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void e(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf r0, com.google.protobuf.AbstractC4890h r1) {
                r0.collectionIdentifierSet_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void f(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf r0, java.lang.Object r1) {
                r0.firstTrackIdentifier_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void g(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf r0, int r1) {
                r0.repeatMode_ = r1
                return
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf getDefaultInstance() {
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.DEFAULT_INSTANCE
                return r0
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackGenericTracklistQueueProtobuf_descriptor
                return r0
        }

        public static /* bridge */ /* synthetic */ void h(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf r0, int r1) {
                r0.shuffleMode_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void i(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf r0, java.lang.Object r1) {
                r0.trackIdentifiers_ = r1
                return
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder newBuilder() {
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.DEFAULT_INSTANCE
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.toBuilder()
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf r1) {
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.DEFAULT_INSTANCE
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.toBuilder()
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r1 = r0.mergeFrom(r1)
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.PARSER
                java.lang.Object r1 = r0.parseFrom(r1)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.PARSER
                java.lang.Object r1 = r0.parseFrom(r1, r2)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.PARSER
                java.lang.Object r1 = r0.parseFrom(r1)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.PARSER
                java.lang.Object r1 = r0.parseFrom(r1, r2)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.PARSER
                java.lang.Object r1 = r0.parseFrom(r1)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.PARSER
                java.lang.Object r1 = r0.parseFrom(r1, r2)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf) r1
                return r1
        }

        public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf> parser() {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.PARSER
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a
        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r5 != r4) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf
                if (r1 != 0) goto Ld
                boolean r4 = super.equals(r5)
                return r4
            Ld:
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r5 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf) r5
                boolean r1 = r4.hasFirstTrackIdentifier()
                boolean r2 = r5.hasFirstTrackIdentifier()
                r3 = 0
                if (r1 == r2) goto L1b
                return r3
            L1b:
                boolean r1 = r4.hasFirstTrackIdentifier()
                if (r1 == 0) goto L30
                java.lang.String r1 = r4.getFirstTrackIdentifier()
                java.lang.String r2 = r5.getFirstTrackIdentifier()
                boolean r1 = r1.equals(r2)
                if (r1 != 0) goto L30
                return r3
            L30:
                boolean r1 = r4.hasTrackIdentifiers()
                boolean r2 = r5.hasTrackIdentifiers()
                if (r1 == r2) goto L3b
                return r3
            L3b:
                boolean r1 = r4.hasTrackIdentifiers()
                if (r1 == 0) goto L50
                java.lang.String r1 = r4.getTrackIdentifiers()
                java.lang.String r2 = r5.getTrackIdentifiers()
                boolean r1 = r1.equals(r2)
                if (r1 != 0) goto L50
                return r3
            L50:
                boolean r1 = r4.hasCollectionIdentifierSet()
                boolean r2 = r5.hasCollectionIdentifierSet()
                if (r1 == r2) goto L5b
                return r3
            L5b:
                boolean r1 = r4.hasCollectionIdentifierSet()
                if (r1 == 0) goto L70
                com.google.protobuf.h r1 = r4.getCollectionIdentifierSet()
                com.google.protobuf.h r2 = r5.getCollectionIdentifierSet()
                boolean r1 = r1.equals(r2)
                if (r1 != 0) goto L70
                return r3
            L70:
                boolean r1 = r4.hasShuffleMode()
                boolean r2 = r5.hasShuffleMode()
                if (r1 == r2) goto L7b
                return r3
            L7b:
                boolean r1 = r4.hasShuffleMode()
                if (r1 == 0) goto L88
                int r1 = r4.shuffleMode_
                int r2 = r5.shuffleMode_
                if (r1 == r2) goto L88
                return r3
            L88:
                boolean r1 = r4.hasRepeatMode()
                boolean r2 = r5.hasRepeatMode()
                if (r1 == r2) goto L93
                return r3
            L93:
                boolean r1 = r4.hasRepeatMode()
                if (r1 == 0) goto La0
                int r1 = r4.repeatMode_
                int r2 = r5.repeatMode_
                if (r1 == r2) goto La0
                return r3
            La0:
                com.google.protobuf.M0 r4 = r4.getUnknownFields()
                com.google.protobuf.M0 r5 = r5.getUnknownFields()
                boolean r4 = r4.equals(r5)
                if (r4 != 0) goto Laf
                return r3
            Laf:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getCollectionIdentifierSet() {
                r0 = this;
                com.google.protobuf.h r0 = r0.collectionIdentifierSet_
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.DEFAULT_INSTANCE
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
        public java.lang.String getFirstTrackIdentifier() {
                r2 = this;
                java.lang.Object r0 = r2.firstTrackIdentifier_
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
                r2.firstTrackIdentifier_ = r1
            L1c:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getFirstTrackIdentifierBytes() {
                r2 = this;
                java.lang.Object r0 = r2.firstTrackIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.firstTrackIdentifier_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf> getParserForType() {
                r0 = this;
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.PARSER
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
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
                java.lang.Object r0 = r4.firstTrackIdentifier_
                int r0 = com.google.protobuf.I.computeStringSize(r1, r0)
                goto L14
            L13:
                r0 = 0
            L14:
                int r1 = r4.bitField0_
                r2 = 2
                r1 = r1 & r2
                if (r1 == 0) goto L21
                java.lang.Object r1 = r4.trackIdentifiers_
                int r1 = com.google.protobuf.I.computeStringSize(r2, r1)
                int r0 = r0 + r1
            L21:
                int r1 = r4.bitField0_
                r2 = 4
                r1 = r1 & r2
                if (r1 == 0) goto L2f
                r1 = 3
                com.google.protobuf.h r3 = r4.collectionIdentifierSet_
                int r1 = com.google.protobuf.AbstractC4896k.c(r1, r3)
                int r0 = r0 + r1
            L2f:
                int r1 = r4.bitField0_
                r1 = r1 & 8
                if (r1 == 0) goto L3c
                int r1 = r4.shuffleMode_
                int r1 = com.google.protobuf.AbstractC4896k.f(r2, r1)
                int r0 = r0 + r1
            L3c:
                int r1 = r4.bitField0_
                r1 = r1 & 16
                if (r1 == 0) goto L4a
                r1 = 5
                int r2 = r4.repeatMode_
                int r1 = com.google.protobuf.AbstractC4896k.f(r1, r2)
                int r0 = r0 + r1
            L4a:
                com.google.protobuf.M0 r1 = r4.getUnknownFields()
                int r1 = r1.getSerializedSize()
                int r1 = r1 + r0
                r4.memoizedSize = r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf getShuffleMode() {
                r0 = this;
                int r0 = r0.shuffleMode_
                com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r0 = com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r0 = com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf.ShuffleModeProtobuf_Unknown
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
        public java.lang.String getTrackIdentifiers() {
                r2 = this;
                java.lang.Object r0 = r2.trackIdentifiers_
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
                r2.trackIdentifiers_ = r1
            L1c:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getTrackIdentifiersBytes() {
                r2 = this;
                java.lang.Object r0 = r2.trackIdentifiers_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.trackIdentifiers_ = r0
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

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
        public boolean hasCollectionIdentifierSet() {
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

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
        public boolean hasFirstTrackIdentifier() {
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

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
        public boolean hasRepeatMode() {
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

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
        public boolean hasShuffleMode() {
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

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
        public boolean hasTrackIdentifiers() {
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
                boolean r1 = r4.hasFirstTrackIdentifier()
                r2 = 53
                if (r1 == 0) goto L27
                r1 = 37
                r3 = 1
                int r0 = H4.b.a(r0, r1, r3, r2)
                java.lang.String r1 = r4.getFirstTrackIdentifier()
                int r1 = r1.hashCode()
                int r0 = r0 + r1
            L27:
                boolean r1 = r4.hasTrackIdentifiers()
                if (r1 == 0) goto L3d
                r1 = 37
                r3 = 2
                int r0 = H4.b.a(r0, r1, r3, r2)
                java.lang.String r1 = r4.getTrackIdentifiers()
                int r1 = r1.hashCode()
                int r0 = r0 + r1
            L3d:
                boolean r1 = r4.hasCollectionIdentifierSet()
                if (r1 == 0) goto L53
                r1 = 37
                r3 = 3
                int r0 = H4.b.a(r0, r1, r3, r2)
                com.google.protobuf.h r1 = r4.getCollectionIdentifierSet()
                int r1 = r1.hashCode()
                int r0 = r0 + r1
            L53:
                boolean r1 = r4.hasShuffleMode()
                if (r1 == 0) goto L63
                r1 = 37
                r3 = 4
                int r0 = H4.b.a(r0, r1, r3, r2)
                int r1 = r4.shuffleMode_
                int r0 = r0 + r1
            L63:
                boolean r1 = r4.hasRepeatMode()
                if (r1 == 0) goto L73
                r1 = 37
                r3 = 5
                int r0 = H4.b.a(r0, r1, r3, r2)
                int r1 = r4.repeatMode_
                int r0 = r0 + r1
            L73:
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
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackGenericTracklistQueueProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder.class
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
        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder newBuilderForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = newBuilder()
                return r0
        }

        @Override // com.google.protobuf.I
        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder
                r0 = 0
                r1.<init>(r2, r0)
                return r1
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.newBuilderForType()
                return r0
        }

        @Override // com.google.protobuf.I
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.newBuilderForType(r1)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.newBuilderForType()
                return r0
        }

        @Override // com.google.protobuf.I
        public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf
                r0.<init>()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder toBuilder() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.DEFAULT_INSTANCE
                r1 = 0
                if (r2 != r0) goto Lb
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder
                r2.<init>(r1)
                return r2
            Lb:
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder
                r0.<init>(r1)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r2 = r0.mergeFrom(r2)
                return r2
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.toBuilder()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0.toBuilder()
                return r0
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public void writeTo(com.google.protobuf.AbstractC4896k r4) throws java.io.IOException {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = 1
                r0 = r0 & r1
                if (r0 == 0) goto Lb
                java.lang.Object r0 = r3.firstTrackIdentifier_
                com.google.protobuf.I.writeString(r4, r1, r0)
            Lb:
                int r0 = r3.bitField0_
                r1 = 2
                r0 = r0 & r1
                if (r0 == 0) goto L16
                java.lang.Object r0 = r3.trackIdentifiers_
                com.google.protobuf.I.writeString(r4, r1, r0)
            L16:
                int r0 = r3.bitField0_
                r1 = 4
                r0 = r0 & r1
                if (r0 == 0) goto L22
                r0 = 3
                com.google.protobuf.h r2 = r3.collectionIdentifierSet_
                r4.z(r0, r2)
            L22:
                int r0 = r3.bitField0_
                r0 = r0 & 8
                if (r0 == 0) goto L2d
                int r0 = r3.shuffleMode_
                r4.H(r1, r0)
            L2d:
                int r0 = r3.bitField0_
                r0 = r0 & 16
                if (r0 == 0) goto L39
                int r0 = r3.repeatMode_
                r1 = 5
                r4.H(r1, r0)
            L39:
                com.google.protobuf.M0 r3 = r3.getUnknownFields()
                r3.writeTo(r4)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface SystemPlaybackGenericTracklistQueueProtobufOrBuilder extends com.google.protobuf.InterfaceC4895j0 {
        /* synthetic */ java.util.List findInitializationErrors();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ java.util.Map getAllFields();

        com.google.protobuf.AbstractC4890h getCollectionIdentifierSet();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.C4908q.b getDescriptorForType();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ java.lang.Object getField(com.google.protobuf.C4908q.g r1);

        java.lang.String getFirstTrackIdentifier();

        com.google.protobuf.AbstractC4890h getFirstTrackIdentifierBytes();

        /* synthetic */ java.lang.String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.C4908q.g getOneofFieldDescriptor(com.google.protobuf.C4908q.k r1);

        com.apple.android.music.remoteclient.generated.RepeatModeProtobuf getRepeatMode();

        /* synthetic */ java.lang.Object getRepeatedField(com.google.protobuf.C4908q.g r1, int r2);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.C4908q.g r1);

        com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf getShuffleMode();

        java.lang.String getTrackIdentifiers();

        com.google.protobuf.AbstractC4890h getTrackIdentifiersBytes();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.M0 getUnknownFields();

        boolean hasCollectionIdentifierSet();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ boolean hasField(com.google.protobuf.C4908q.g r1);

        boolean hasFirstTrackIdentifier();

        /* synthetic */ boolean hasOneof(com.google.protobuf.C4908q.k r1);

        boolean hasRepeatMode();

        boolean hasShuffleMode();

        boolean hasTrackIdentifiers();

        @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum SystemPlaybackQueueReplaceIntent extends java.lang.Enum<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent> implements com.google.protobuf.K.c {
        private static final /* synthetic */ com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent[] $VALUES = null;
        public static final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent SystemPlaybackQueueReplaceIntentClearUpNext = null;
        public static final int SystemPlaybackQueueReplaceIntentClearUpNext_VALUE = 2;
        public static final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent SystemPlaybackQueueReplaceIntentKeepUpNext = null;
        public static final int SystemPlaybackQueueReplaceIntentKeepUpNext_VALUE = 3;
        public static final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent SystemPlaybackQueueReplaceIntentLeaveSharedSession = null;
        public static final int SystemPlaybackQueueReplaceIntentLeaveSharedSession_VALUE = 4;
        public static final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent SystemPlaybackQueueReplaceIntentNonDestructive = null;
        public static final int SystemPlaybackQueueReplaceIntentNonDestructive_VALUE = 1;
        private static final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent[] VALUES = null;
        private static final com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent> internalValueMap = null;
        private final int value;


        private static /* synthetic */ com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent[] $values() {
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.SystemPlaybackQueueReplaceIntentNonDestructive
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent r1 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.SystemPlaybackQueueReplaceIntentClearUpNext
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent r2 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.SystemPlaybackQueueReplaceIntentKeepUpNext
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent r3 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.SystemPlaybackQueueReplaceIntentLeaveSharedSession
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent[] r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent[]{r0, r1, r2, r3}
                return r0
        }

        static {
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent
                java.lang.String r1 = "SystemPlaybackQueueReplaceIntentNonDestructive"
                r2 = 0
                r3 = 1
                r0.<init>(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.SystemPlaybackQueueReplaceIntentNonDestructive = r0
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent
                java.lang.String r1 = "SystemPlaybackQueueReplaceIntentClearUpNext"
                r2 = 2
                r0.<init>(r1, r3, r2)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.SystemPlaybackQueueReplaceIntentClearUpNext = r0
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent
                java.lang.String r1 = "SystemPlaybackQueueReplaceIntentKeepUpNext"
                r3 = 3
                r0.<init>(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.SystemPlaybackQueueReplaceIntentKeepUpNext = r0
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent
                java.lang.String r1 = "SystemPlaybackQueueReplaceIntentLeaveSharedSession"
                r2 = 4
                r0.<init>(r1, r3, r2)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.SystemPlaybackQueueReplaceIntentLeaveSharedSession = r0
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent[] r0 = $values()
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.$VALUES = r0
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent$1 r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent$1
                r0.<init>()
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.internalValueMap = r0
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent[] r0 = values()
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.VALUES = r0
                return
        }

        private SystemPlaybackQueueReplaceIntent(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent forNumber(int r1) {
                r0 = 1
                if (r1 == r0) goto L17
                r0 = 2
                if (r1 == r0) goto L14
                r0 = 3
                if (r1 == r0) goto L11
                r0 = 4
                if (r1 == r0) goto Le
                r1 = 0
                return r1
            Le:
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent r1 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.SystemPlaybackQueueReplaceIntentLeaveSharedSession
                return r1
            L11:
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent r1 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.SystemPlaybackQueueReplaceIntentKeepUpNext
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent r1 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.SystemPlaybackQueueReplaceIntentClearUpNext
                return r1
            L17:
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent r1 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.SystemPlaybackQueueReplaceIntentNonDestructive
                return r1
        }

        public static final com.google.protobuf.C4908q.e getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.getDescriptor()
                java.util.List r0 = r0.r()
                r1 = 1
                java.lang.Object r0 = r0.get(r1)
                com.google.protobuf.q$e r0 = (com.google.protobuf.C4908q.e) r0
                return r0
        }

        public static com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent> internalGetValueMap() {
                com.google.protobuf.K$d<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.internalValueMap
                return r0
        }

        @java.lang.Deprecated
        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent valueOf(int r0) {
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent r0 = forNumber(r0)
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent valueOf(com.google.protobuf.C4908q.f r2) {
                com.google.protobuf.q$e r0 = r2.f56416d
                com.google.protobuf.q$e r1 = getDescriptor()
                if (r0 != r1) goto Lf
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent[] r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.VALUES
                int r2 = r2.f56413a
                r2 = r0[r2]
                return r2
            Lf:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "EnumValueDescriptor is not for this type."
                r2.<init>(r0)
                throw r2
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent[] values() {
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent[] r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent[] r0 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent[]) r0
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
    public static final enum SystemPlaybackQueueType extends java.lang.Enum<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType> implements com.google.protobuf.K.c {
        private static final /* synthetic */ com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType[] $VALUES = null;
        public static final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType SystemPlaybackQueueTypeCustom = null;
        public static final int SystemPlaybackQueueTypeCustom_VALUE = 3;
        public static final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType SystemPlaybackQueueTypeEmpty = null;
        public static final int SystemPlaybackQueueTypeEmpty_VALUE = 4;
        public static final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType SystemPlaybackQueueTypeGeneric = null;
        public static final int SystemPlaybackQueueTypeGeneric_VALUE = 2;
        public static final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType SystemPlaybackQueueTypeUnknown = null;
        public static final int SystemPlaybackQueueTypeUnknown_VALUE = 1;
        private static final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType[] VALUES = null;
        private static final com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType> internalValueMap = null;
        private final int value;


        private static /* synthetic */ com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType[] $values() {
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.SystemPlaybackQueueTypeUnknown
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType r1 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.SystemPlaybackQueueTypeGeneric
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType r2 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.SystemPlaybackQueueTypeCustom
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType r3 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.SystemPlaybackQueueTypeEmpty
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType[] r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType[]{r0, r1, r2, r3}
                return r0
        }

        static {
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType
                java.lang.String r1 = "SystemPlaybackQueueTypeUnknown"
                r2 = 0
                r3 = 1
                r0.<init>(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.SystemPlaybackQueueTypeUnknown = r0
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType
                java.lang.String r1 = "SystemPlaybackQueueTypeGeneric"
                r2 = 2
                r0.<init>(r1, r3, r2)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.SystemPlaybackQueueTypeGeneric = r0
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType
                java.lang.String r1 = "SystemPlaybackQueueTypeCustom"
                r3 = 3
                r0.<init>(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.SystemPlaybackQueueTypeCustom = r0
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType
                java.lang.String r1 = "SystemPlaybackQueueTypeEmpty"
                r2 = 4
                r0.<init>(r1, r3, r2)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.SystemPlaybackQueueTypeEmpty = r0
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType[] r0 = $values()
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.$VALUES = r0
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType$1 r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType$1
                r0.<init>()
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.internalValueMap = r0
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType[] r0 = values()
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.VALUES = r0
                return
        }

        private SystemPlaybackQueueType(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType forNumber(int r1) {
                r0 = 1
                if (r1 == r0) goto L17
                r0 = 2
                if (r1 == r0) goto L14
                r0 = 3
                if (r1 == r0) goto L11
                r0 = 4
                if (r1 == r0) goto Le
                r1 = 0
                return r1
            Le:
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType r1 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.SystemPlaybackQueueTypeEmpty
                return r1
            L11:
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType r1 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.SystemPlaybackQueueTypeCustom
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType r1 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.SystemPlaybackQueueTypeGeneric
                return r1
            L17:
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType r1 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.SystemPlaybackQueueTypeUnknown
                return r1
        }

        public static final com.google.protobuf.C4908q.e getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.getDescriptor()
                java.util.List r0 = r0.r()
                r1 = 0
                java.lang.Object r0 = r0.get(r1)
                com.google.protobuf.q$e r0 = (com.google.protobuf.C4908q.e) r0
                return r0
        }

        public static com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType> internalGetValueMap() {
                com.google.protobuf.K$d<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.internalValueMap
                return r0
        }

        @java.lang.Deprecated
        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType valueOf(int r0) {
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType r0 = forNumber(r0)
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType valueOf(com.google.protobuf.C4908q.f r2) {
                com.google.protobuf.q$e r0 = r2.f56416d
                com.google.protobuf.q$e r1 = getDescriptor()
                if (r0 != r1) goto Lf
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType[] r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.VALUES
                int r2 = r2.f56413a
                r2 = r0[r2]
                return r2
            Lf:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "EnumValueDescriptor is not for this type."
                r2.<init>(r0)
                throw r2
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType[] values() {
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType[] r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType[] r0 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType[]) r0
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
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.PARSER = r0
            return
    }

    private SystemPlaybackQueueProtobuf() {
            r4 = this;
            r4.<init>()
            r0 = 1
            r4.type_ = r0
            r4.replaceIntent_ = r0
            r1 = 0
            r4.isRequestingImmediatePlayback_ = r1
            java.lang.String r1 = ""
            r4.featureName_ = r1
            com.google.protobuf.h$h r2 = com.google.protobuf.AbstractC4890h.f55854b
            r4.userInfo_ = r2
            r4.metrics_ = r2
            r3 = -1
            r4.memoizedIsInitialized = r3
            r4.type_ = r0
            r4.replaceIntent_ = r0
            r4.featureName_ = r1
            r4.userInfo_ = r2
            r4.metrics_ = r2
            return
    }

    public /* synthetic */ SystemPlaybackQueueProtobuf(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private SystemPlaybackQueueProtobuf(com.google.protobuf.I.b<?> r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 1
            r0.type_ = r1
            r0.replaceIntent_ = r1
            r1 = 0
            r0.isRequestingImmediatePlayback_ = r1
            java.lang.String r1 = ""
            r0.featureName_ = r1
            com.google.protobuf.h$h r1 = com.google.protobuf.AbstractC4890h.f55854b
            r0.userInfo_ = r1
            r0.metrics_ = r1
            r1 = -1
            r0.memoizedIsInitialized = r1
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* synthetic */ boolean access$000() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object b(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0) {
            java.lang.Object r0 = r0.featureName_
            return r0
    }

    public static /* bridge */ /* synthetic */ void c(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0, int r1) {
            r0.bitField0_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void d(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf r1) {
            r0.customData_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void e(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0, java.lang.Object r1) {
            r0.featureName_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void f(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0, boolean r1) {
            r0.isRequestingImmediatePlayback_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void g(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0, com.google.protobuf.AbstractC4890h r1) {
            r0.metrics_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_descriptor
            return r0
    }

    public static /* bridge */ /* synthetic */ void h(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0, int r1) {
            r0.replaceIntent_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void i(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf r1) {
            r0.tracklist_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void j(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0, int r1) {
            r0.type_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void k(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0, com.google.protobuf.AbstractC4890h r1) {
            r0.userInfo_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r1) {
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf
            if (r1 != 0) goto Ld
            boolean r4 = super.equals(r5)
            return r4
        Ld:
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r5 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf) r5
            boolean r1 = r4.hasType()
            boolean r2 = r5.hasType()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r4.hasType()
            if (r1 == 0) goto L28
            int r1 = r4.type_
            int r2 = r5.type_
            if (r1 == r2) goto L28
            return r3
        L28:
            boolean r1 = r4.hasReplaceIntent()
            boolean r2 = r5.hasReplaceIntent()
            if (r1 == r2) goto L33
            return r3
        L33:
            boolean r1 = r4.hasReplaceIntent()
            if (r1 == 0) goto L40
            int r1 = r4.replaceIntent_
            int r2 = r5.replaceIntent_
            if (r1 == r2) goto L40
            return r3
        L40:
            boolean r1 = r4.hasIsRequestingImmediatePlayback()
            boolean r2 = r5.hasIsRequestingImmediatePlayback()
            if (r1 == r2) goto L4b
            return r3
        L4b:
            boolean r1 = r4.hasIsRequestingImmediatePlayback()
            if (r1 == 0) goto L5c
            boolean r1 = r4.getIsRequestingImmediatePlayback()
            boolean r2 = r5.getIsRequestingImmediatePlayback()
            if (r1 == r2) goto L5c
            return r3
        L5c:
            boolean r1 = r4.hasFeatureName()
            boolean r2 = r5.hasFeatureName()
            if (r1 == r2) goto L67
            return r3
        L67:
            boolean r1 = r4.hasFeatureName()
            if (r1 == 0) goto L7c
            java.lang.String r1 = r4.getFeatureName()
            java.lang.String r2 = r5.getFeatureName()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L7c
            return r3
        L7c:
            boolean r1 = r4.hasCustomData()
            boolean r2 = r5.hasCustomData()
            if (r1 == r2) goto L87
            return r3
        L87:
            boolean r1 = r4.hasCustomData()
            if (r1 == 0) goto L9c
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r1 = r4.getCustomData()
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r2 = r5.getCustomData()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L9c
            return r3
        L9c:
            boolean r1 = r4.hasTracklist()
            boolean r2 = r5.hasTracklist()
            if (r1 == r2) goto La7
            return r3
        La7:
            boolean r1 = r4.hasTracklist()
            if (r1 == 0) goto Lbc
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r1 = r4.getTracklist()
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r2 = r5.getTracklist()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Lbc
            return r3
        Lbc:
            boolean r1 = r4.hasUserInfo()
            boolean r2 = r5.hasUserInfo()
            if (r1 == r2) goto Lc7
            return r3
        Lc7:
            boolean r1 = r4.hasUserInfo()
            if (r1 == 0) goto Ldc
            com.google.protobuf.h r1 = r4.getUserInfo()
            com.google.protobuf.h r2 = r5.getUserInfo()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Ldc
            return r3
        Ldc:
            boolean r1 = r4.hasMetrics()
            boolean r2 = r5.hasMetrics()
            if (r1 == r2) goto Le7
            return r3
        Le7:
            boolean r1 = r4.hasMetrics()
            if (r1 == 0) goto Lfc
            com.google.protobuf.h r1 = r4.getMetrics()
            com.google.protobuf.h r2 = r5.getMetrics()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Lfc
            return r3
        Lfc:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L10b
            return r3
        L10b:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf getCustomData() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r0 = r0.customData_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder getCustomDataOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r0 = r0.customData_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public java.lang.String getFeatureName() {
            r2 = this;
            java.lang.Object r0 = r2.featureName_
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
            r2.featureName_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getFeatureNameBytes() {
            r2 = this;
            java.lang.Object r0 = r2.featureName_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.featureName_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public boolean getIsRequestingImmediatePlayback() {
            r0 = this;
            boolean r0 = r0.isRequestingImmediatePlayback_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getMetrics() {
            r0 = this;
            com.google.protobuf.h r0 = r0.metrics_
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.PARSER
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent getReplaceIntent() {
            r0 = this;
            int r0 = r0.replaceIntent_
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.SystemPlaybackQueueReplaceIntentNonDestructive
        La:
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
            int r0 = r4.type_
            int r0 = com.google.protobuf.AbstractC4896k.f(r1, r0)
            goto L14
        L13:
            r0 = 0
        L14:
            int r1 = r4.bitField0_
            r2 = 2
            r1 = r1 & r2
            if (r1 == 0) goto L21
            int r1 = r4.replaceIntent_
            int r1 = com.google.protobuf.AbstractC4896k.f(r2, r1)
            int r0 = r0 + r1
        L21:
            int r1 = r4.bitField0_
            r2 = 4
            r1 = r1 & r2
            if (r1 == 0) goto L2d
            r1 = 3
            int r1 = com.google.protobuf.AbstractC4896k.b(r1)
            int r0 = r0 + r1
        L2d:
            int r1 = r4.bitField0_
            r3 = 8
            r1 = r1 & r3
            if (r1 == 0) goto L3b
            java.lang.Object r1 = r4.featureName_
            int r1 = com.google.protobuf.I.computeStringSize(r2, r1)
            int r0 = r0 + r1
        L3b:
            int r1 = r4.bitField0_
            r1 = r1 & 16
            if (r1 == 0) goto L4b
            r1 = 6
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r2 = r4.getCustomData()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r2)
            int r0 = r0 + r1
        L4b:
            int r1 = r4.bitField0_
            r1 = r1 & 32
            if (r1 == 0) goto L5b
            r1 = 7
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r2 = r4.getTracklist()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r2)
            int r0 = r0 + r1
        L5b:
            int r1 = r4.bitField0_
            r1 = r1 & 64
            if (r1 == 0) goto L68
            com.google.protobuf.h r1 = r4.userInfo_
            int r1 = com.google.protobuf.AbstractC4896k.c(r3, r1)
            int r0 = r0 + r1
        L68:
            int r1 = r4.bitField0_
            r1 = r1 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L77
            r1 = 9
            com.google.protobuf.h r2 = r4.metrics_
            int r1 = com.google.protobuf.AbstractC4896k.c(r1, r2)
            int r0 = r0 + r1
        L77:
            com.google.protobuf.M0 r1 = r4.getUnknownFields()
            int r1 = r1.getSerializedSize()
            int r1 = r1 + r0
            r4.memoizedSize = r1
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf getTracklist() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r0 = r0.tracklist_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder getTracklistOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r0 = r0.tracklist_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType getType() {
            r0 = this;
            int r0 = r0.type_
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.SystemPlaybackQueueTypeUnknown
        La:
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getUserInfo() {
            r0 = this;
            com.google.protobuf.h r0 = r0.userInfo_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public boolean hasCustomData() {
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

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public boolean hasFeatureName() {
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

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public boolean hasIsRequestingImmediatePlayback() {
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

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public boolean hasMetrics() {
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

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public boolean hasReplaceIntent() {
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

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public boolean hasTracklist() {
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

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public boolean hasType() {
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

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public boolean hasUserInfo() {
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
            boolean r1 = r4.hasType()
            r2 = 53
            if (r1 == 0) goto L21
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r4.type_
            int r0 = r0 + r1
        L21:
            boolean r1 = r4.hasReplaceIntent()
            if (r1 == 0) goto L31
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r4.replaceIntent_
            int r0 = r0 + r1
        L31:
            boolean r1 = r4.hasIsRequestingImmediatePlayback()
            if (r1 == 0) goto L47
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r4.getIsRequestingImmediatePlayback()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L47:
            boolean r1 = r4.hasFeatureName()
            if (r1 == 0) goto L5d
            r1 = 37
            r3 = 4
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getFeatureName()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L5d:
            boolean r1 = r4.hasCustomData()
            if (r1 == 0) goto L73
            r1 = 37
            r3 = 6
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r1 = r4.getCustomData()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L73:
            boolean r1 = r4.hasTracklist()
            if (r1 == 0) goto L89
            r1 = 37
            r3 = 7
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r1 = r4.getTracklist()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L89:
            boolean r1 = r4.hasUserInfo()
            if (r1 == 0) goto La0
            r1 = 37
            r3 = 8
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.google.protobuf.h r1 = r4.getUserInfo()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        La0:
            boolean r1 = r4.hasMetrics()
            if (r1 == 0) goto Lb7
            r1 = 37
            r3 = 9
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.google.protobuf.h r1 = r4.getMetrics()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        Lb7:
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder.class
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
            boolean r0 = r3.hasType()
            if (r0 != 0) goto L13
            r3.memoizedIsInitialized = r2
            return r2
        L13:
            boolean r0 = r3.hasCustomData()
            if (r0 == 0) goto L26
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r0 = r3.getCustomData()
            boolean r0 = r0.isInitialized()
            if (r0 != 0) goto L26
            r3.memoizedIsInitialized = r2
            return r2
        L26:
            r3.memoizedIsInitialized = r1
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r4) throws java.io.IOException {
            r3 = this;
            int r0 = r3.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            int r0 = r3.type_
            r4.H(r1, r0)
        Lb:
            int r0 = r3.bitField0_
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L16
            int r0 = r3.replaceIntent_
            r4.H(r1, r0)
        L16:
            int r0 = r3.bitField0_
            r1 = 4
            r0 = r0 & r1
            if (r0 == 0) goto L22
            r0 = 3
            boolean r2 = r3.isRequestingImmediatePlayback_
            r4.x(r0, r2)
        L22:
            int r0 = r3.bitField0_
            r2 = 8
            r0 = r0 & r2
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r3.featureName_
            com.google.protobuf.I.writeString(r4, r1, r0)
        L2e:
            int r0 = r3.bitField0_
            r0 = r0 & 16
            if (r0 == 0) goto L3c
            r0 = 6
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r1 = r3.getCustomData()
            r4.J(r0, r1)
        L3c:
            int r0 = r3.bitField0_
            r0 = r0 & 32
            if (r0 == 0) goto L4a
            r0 = 7
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r1 = r3.getTracklist()
            r4.J(r0, r1)
        L4a:
            int r0 = r3.bitField0_
            r0 = r0 & 64
            if (r0 == 0) goto L55
            com.google.protobuf.h r0 = r3.userInfo_
            r4.z(r2, r0)
        L55:
            int r0 = r3.bitField0_
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L62
            r0 = 9
            com.google.protobuf.h r1 = r3.metrics_
            r4.z(r0, r1)
        L62:
            com.google.protobuf.M0 r3 = r3.getUnknownFields()
            r3.writeTo(r4)
            return
    }
}
