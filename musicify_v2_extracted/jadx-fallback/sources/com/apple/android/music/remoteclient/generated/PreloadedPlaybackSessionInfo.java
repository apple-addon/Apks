package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class PreloadedPlaybackSessionInfo extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder {
    private static final com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo DEFAULT_INSTANCE = null;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> PARSER = null;
    public static final int PLAYBACKSESSIONIDENTIFIER_FIELD_NUMBER = 1;
    public static final int PLAYBACKSESSIONPRIORITY_FIELD_NUMBER = 3;
    public static final int PLAYBACKSESSIONREVISION_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private volatile java.lang.Object playbackSessionIdentifier_;
    private int playbackSessionPriority_;
    private volatile java.lang.Object playbackSessionRevision_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder> implements com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder {
        private int bitField0_;
        private java.lang.Object playbackSessionIdentifier_;
        private int playbackSessionPriority_;
        private java.lang.Object playbackSessionRevision_;

        private Builder() {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = ""
                r1.playbackSessionIdentifier_ = r0
                r1.playbackSessionRevision_ = r0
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
                r0.playbackSessionIdentifier_ = r1
                r0.playbackSessionRevision_ = r1
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r4) {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                java.lang.Object r1 = r3.playbackSessionIdentifier_
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.e(r4, r1)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 2
                if (r2 == 0) goto L19
                java.lang.Object r2 = r3.playbackSessionRevision_
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.g(r4, r2)
                r1 = r1 | 2
            L19:
                r0 = r0 & 4
                if (r0 == 0) goto L24
                int r3 = r3.playbackSessionPriority_
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.f(r3, r4)
                r1 = r1 | 4
            L24:
                int r3 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.a(r4)
                r3 = r3 | r1
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.d(r3, r4)
                return
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRPreloadedPlaybackSessionInfo.internal_static_PreloadedPlaybackSessionInfo_descriptor
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r0 = new com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo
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
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder clear() {
                r2 = this;
                super.clear()
                r0 = 0
                r2.bitField0_ = r0
                java.lang.String r1 = ""
                r2.playbackSessionIdentifier_ = r1
                r2.playbackSessionRevision_ = r1
                r2.playbackSessionPriority_ = r0
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder clearPlaybackSessionIdentifier() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r0 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.getDefaultInstance()
                java.lang.String r0 = r0.getPlaybackSessionIdentifier()
                r1.playbackSessionIdentifier_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder clearPlaybackSessionPriority() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
                r0 = 0
                r1.playbackSessionPriority_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder clearPlaybackSessionRevision() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r0 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.getDefaultInstance()
                java.lang.String r0 = r0.getPlaybackSessionRevision()
                r1.playbackSessionRevision_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r0 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRPreloadedPlaybackSessionInfo.internal_static_PreloadedPlaybackSessionInfo_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
        public java.lang.String getPlaybackSessionIdentifier() {
                r2 = this;
                java.lang.Object r0 = r2.playbackSessionIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.playbackSessionIdentifier_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
        public com.google.protobuf.AbstractC4890h getPlaybackSessionIdentifierBytes() {
                r2 = this;
                java.lang.Object r0 = r2.playbackSessionIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.playbackSessionIdentifier_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
        public int getPlaybackSessionPriority() {
                r0 = this;
                int r0 = r0.playbackSessionPriority_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
        public java.lang.String getPlaybackSessionRevision() {
                r2 = this;
                java.lang.Object r0 = r2.playbackSessionRevision_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.playbackSessionRevision_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
        public com.google.protobuf.AbstractC4890h getPlaybackSessionRevisionBytes() {
                r2 = this;
                java.lang.Object r0 = r2.playbackSessionRevision_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.playbackSessionRevision_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
        public boolean hasPlaybackSessionIdentifier() {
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

        @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
        public boolean hasPlaybackSessionPriority() {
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

        @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
        public boolean hasPlaybackSessionRevision() {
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
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRPreloadedPlaybackSessionInfo.internal_static_PreloadedPlaybackSessionInfo_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder> r1 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder mergeFrom(com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r2) {
                r1 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r0 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.getDefaultInstance()
                if (r2 != r0) goto L7
                return r1
            L7:
                boolean r0 = r2.hasPlaybackSessionIdentifier()
                if (r0 == 0) goto L1c
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.b(r2)
                r1.playbackSessionIdentifier_ = r0
                int r0 = r1.bitField0_
                r0 = r0 | 1
                r1.bitField0_ = r0
                r1.onChanged()
            L1c:
                boolean r0 = r2.hasPlaybackSessionRevision()
                if (r0 == 0) goto L31
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.c(r2)
                r1.playbackSessionRevision_ = r0
                int r0 = r1.bitField0_
                r0 = r0 | 2
                r1.bitField0_ = r0
                r1.onChanged()
            L31:
                boolean r0 = r2.hasPlaybackSessionPriority()
                if (r0 == 0) goto L3e
                int r0 = r2.getPlaybackSessionPriority()
                r1.setPlaybackSessionPriority(r0)
            L3e:
                com.google.protobuf.M0 r2 = r2.getUnknownFields()
                r1.mergeUnknownFields(r2)
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r2 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo) r2
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder mergeFrom(com.google.protobuf.AbstractC4892i r5, com.google.protobuf.C4919x r6) throws java.io.IOException {
                r4 = this;
                r6.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto L54
                int r1 = r5.F()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r2 = 1
                if (r1 == 0) goto L1f
                r3 = 10
                if (r1 == r3) goto L3f
                r3 = 18
                if (r1 == r3) goto L32
                r3 = 24
                if (r1 == r3) goto L25
                boolean r1 = super.parseUnknownField(r5, r6, r1)     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                if (r1 != 0) goto L4
            L1f:
                r0 = r2
                goto L4
            L21:
                r5 = move-exception
                goto L50
            L23:
                r5 = move-exception
                goto L4b
            L25:
                int r1 = r5.t()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r4.playbackSessionPriority_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r1 = r1 | 4
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                goto L4
            L32:
                com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r4.playbackSessionRevision_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r1 = r1 | 2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                goto L4
            L3f:
                com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r4.playbackSessionIdentifier_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r1 = r1 | r2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                goto L4
            L4b:
                java.io.IOException r5 = r5.i()     // Catch: java.lang.Throwable -> L21
                throw r5     // Catch: java.lang.Throwable -> L21
            L50:
                r4.onChanged()
                throw r5
            L54:
                r4.onChanged()
                return r4
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder setPlaybackSessionIdentifier(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.playbackSessionIdentifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder setPlaybackSessionIdentifierBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.playbackSessionIdentifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder setPlaybackSessionPriority(int r1) {
                r0 = this;
                r0.playbackSessionPriority_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder setPlaybackSessionRevision(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.playbackSessionRevision_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder setPlaybackSessionRevisionBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.playbackSessionRevision_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r0 = new com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo
            r0.<init>()
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$1 r0 = new com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.PARSER = r0
            return
    }

    private PreloadedPlaybackSessionInfo() {
            r2 = this;
            r2.<init>()
            java.lang.String r0 = ""
            r2.playbackSessionIdentifier_ = r0
            r2.playbackSessionRevision_ = r0
            r1 = 0
            r2.playbackSessionPriority_ = r1
            r1 = -1
            r2.memoizedIsInitialized = r1
            r2.playbackSessionIdentifier_ = r0
            r2.playbackSessionRevision_ = r0
            return
    }

    public /* synthetic */ PreloadedPlaybackSessionInfo(com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private PreloadedPlaybackSessionInfo(com.google.protobuf.I.b<?> r1) {
            r0 = this;
            r0.<init>(r1)
            java.lang.String r1 = ""
            r0.playbackSessionIdentifier_ = r1
            r0.playbackSessionRevision_ = r1
            r1 = 0
            r0.playbackSessionPriority_ = r1
            r1 = -1
            r0.memoizedIsInitialized = r1
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object b(com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r0) {
            java.lang.Object r0 = r0.playbackSessionIdentifier_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object c(com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r0) {
            java.lang.Object r0 = r0.playbackSessionRevision_
            return r0
    }

    public static /* bridge */ /* synthetic */ void d(int r0, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r1) {
            r1.bitField0_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void e(com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r0, java.lang.Object r1) {
            r0.playbackSessionIdentifier_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void f(int r0, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r1) {
            r1.playbackSessionPriority_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void g(com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r0, java.lang.Object r1) {
            r0.playbackSessionRevision_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r0 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRPreloadedPlaybackSessionInfo.internal_static_PreloadedPlaybackSessionInfo_descriptor
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r0 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder newBuilder(com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r1) {
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r0 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r1 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r1 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r1 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r1 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r1 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r1 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r1 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r1 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r1 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r1 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r1 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r1 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo
            if (r1 != 0) goto Ld
            boolean r4 = super.equals(r5)
            return r4
        Ld:
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r5 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo) r5
            boolean r1 = r4.hasPlaybackSessionIdentifier()
            boolean r2 = r5.hasPlaybackSessionIdentifier()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r4.hasPlaybackSessionIdentifier()
            if (r1 == 0) goto L30
            java.lang.String r1 = r4.getPlaybackSessionIdentifier()
            java.lang.String r2 = r5.getPlaybackSessionIdentifier()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L30
            return r3
        L30:
            boolean r1 = r4.hasPlaybackSessionRevision()
            boolean r2 = r5.hasPlaybackSessionRevision()
            if (r1 == r2) goto L3b
            return r3
        L3b:
            boolean r1 = r4.hasPlaybackSessionRevision()
            if (r1 == 0) goto L50
            java.lang.String r1 = r4.getPlaybackSessionRevision()
            java.lang.String r2 = r5.getPlaybackSessionRevision()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L50
            return r3
        L50:
            boolean r1 = r4.hasPlaybackSessionPriority()
            boolean r2 = r5.hasPlaybackSessionPriority()
            if (r1 == r2) goto L5b
            return r3
        L5b:
            boolean r1 = r4.hasPlaybackSessionPriority()
            if (r1 == 0) goto L6c
            int r1 = r4.getPlaybackSessionPriority()
            int r2 = r5.getPlaybackSessionPriority()
            if (r1 == r2) goto L6c
            return r3
        L6c:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L7b
            return r3
        L7b:
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r0 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.PARSER
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
    public java.lang.String getPlaybackSessionIdentifier() {
            r2 = this;
            java.lang.Object r0 = r2.playbackSessionIdentifier_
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
            r2.playbackSessionIdentifier_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
    public com.google.protobuf.AbstractC4890h getPlaybackSessionIdentifierBytes() {
            r2 = this;
            java.lang.Object r0 = r2.playbackSessionIdentifier_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.playbackSessionIdentifier_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
    public int getPlaybackSessionPriority() {
            r0 = this;
            int r0 = r0.playbackSessionPriority_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
    public java.lang.String getPlaybackSessionRevision() {
            r2 = this;
            java.lang.Object r0 = r2.playbackSessionRevision_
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
            r2.playbackSessionRevision_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
    public com.google.protobuf.AbstractC4890h getPlaybackSessionRevisionBytes() {
            r2 = this;
            java.lang.Object r0 = r2.playbackSessionRevision_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.playbackSessionRevision_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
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
            java.lang.Object r0 = r3.playbackSessionIdentifier_
            int r0 = com.google.protobuf.I.computeStringSize(r1, r0)
            goto L14
        L13:
            r0 = 0
        L14:
            int r1 = r3.bitField0_
            r2 = 2
            r1 = r1 & r2
            if (r1 == 0) goto L21
            java.lang.Object r1 = r3.playbackSessionRevision_
            int r1 = com.google.protobuf.I.computeStringSize(r2, r1)
            int r0 = r0 + r1
        L21:
            int r1 = r3.bitField0_
            r1 = r1 & 4
            if (r1 == 0) goto L2f
            r1 = 3
            int r2 = r3.playbackSessionPriority_
            int r1 = com.google.protobuf.AbstractC4896k.k(r1, r2)
            int r0 = r0 + r1
        L2f:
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

    @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
    public boolean hasPlaybackSessionIdentifier() {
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

    @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
    public boolean hasPlaybackSessionPriority() {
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

    @Override // com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder
    public boolean hasPlaybackSessionRevision() {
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
            boolean r1 = r4.hasPlaybackSessionIdentifier()
            r2 = 53
            if (r1 == 0) goto L27
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getPlaybackSessionIdentifier()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L27:
            boolean r1 = r4.hasPlaybackSessionRevision()
            if (r1 == 0) goto L3d
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getPlaybackSessionRevision()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L3d:
            boolean r1 = r4.hasPlaybackSessionPriority()
            if (r1 == 0) goto L4f
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r4.getPlaybackSessionPriority()
            int r0 = r0 + r1
        L4f:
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRPreloadedPlaybackSessionInfo.internal_static_PreloadedPlaybackSessionInfo_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder> r1 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder.class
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
    public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r1 = new com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r0 = new com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r0 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r2 = new com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = new com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r3) throws java.io.IOException {
            r2 = this;
            int r0 = r2.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            java.lang.Object r0 = r2.playbackSessionIdentifier_
            com.google.protobuf.I.writeString(r3, r1, r0)
        Lb:
            int r0 = r2.bitField0_
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L16
            java.lang.Object r0 = r2.playbackSessionRevision_
            com.google.protobuf.I.writeString(r3, r1, r0)
        L16:
            int r0 = r2.bitField0_
            r0 = r0 & 4
            if (r0 == 0) goto L22
            r0 = 3
            int r1 = r2.playbackSessionPriority_
            r3.H(r0, r1)
        L22:
            com.google.protobuf.M0 r2 = r2.getUnknownFields()
            r2.writeTo(r3)
            return
    }
}
