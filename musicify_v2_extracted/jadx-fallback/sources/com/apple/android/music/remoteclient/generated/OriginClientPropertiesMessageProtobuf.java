package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class OriginClientPropertiesMessageProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobufOrBuilder {
    private static final com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf DEFAULT_INSTANCE = null;
    public static final int DEVICEPLAYBACKSESSIONID_FIELD_NUMBER = 2;
    public static final int LASTPLAYINGTIMESTAMP_FIELD_NUMBER = 1;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf> PARSER = null;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private volatile java.lang.Object devicePlaybackSessionID_;
    private double lastPlayingTimestamp_;
    private byte memoizedIsInitialized;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobufOrBuilder {
        private int bitField0_;
        private java.lang.Object devicePlaybackSessionID_;
        private double lastPlayingTimestamp_;

        private Builder() {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = ""
                r1.devicePlaybackSessionID_ = r0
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
                r0.devicePlaybackSessionID_ = r1
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r4) {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                double r1 = r3.lastPlayingTimestamp_
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.e(r4, r1)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r0 = r0 & 2
                if (r0 == 0) goto L19
                java.lang.Object r3 = r3.devicePlaybackSessionID_
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.d(r4, r3)
                r1 = r1 | 2
            L19:
                int r3 = com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.a(r4)
                r3 = r3 | r1
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.c(r4, r3)
                return
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MROriginClientPropertiesMessageProto.internal_static_OriginClientPropertiesMessageProtobuf_descriptor
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf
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
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder clear() {
                r2 = this;
                super.clear()
                r0 = 0
                r2.bitField0_ = r0
                r0 = 0
                r2.lastPlayingTimestamp_ = r0
                java.lang.String r0 = ""
                r2.devicePlaybackSessionID_ = r0
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder clearDevicePlaybackSessionID() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getDevicePlaybackSessionID()
                r1.devicePlaybackSessionID_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder clearLastPlayingTimestamp() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-2)
                r2.bitField0_ = r0
                r0 = 0
                r2.lastPlayingTimestamp_ = r0
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MROriginClientPropertiesMessageProto.internal_static_OriginClientPropertiesMessageProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobufOrBuilder
        public java.lang.String getDevicePlaybackSessionID() {
                r2 = this;
                java.lang.Object r0 = r2.devicePlaybackSessionID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.devicePlaybackSessionID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getDevicePlaybackSessionIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.devicePlaybackSessionID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.devicePlaybackSessionID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobufOrBuilder
        public double getLastPlayingTimestamp() {
                r2 = this;
                double r0 = r2.lastPlayingTimestamp_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobufOrBuilder
        public boolean hasDevicePlaybackSessionID() {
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

        @Override // com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobufOrBuilder
        public boolean hasLastPlayingTimestamp() {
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
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MROriginClientPropertiesMessageProto.internal_static_OriginClientPropertiesMessageProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r3) {
                r2 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.getDefaultInstance()
                if (r3 != r0) goto L7
                return r2
            L7:
                boolean r0 = r3.hasLastPlayingTimestamp()
                if (r0 == 0) goto L14
                double r0 = r3.getLastPlayingTimestamp()
                r2.setLastPlayingTimestamp(r0)
            L14:
                boolean r0 = r3.hasDevicePlaybackSessionID()
                if (r0 == 0) goto L29
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.b(r3)
                r2.devicePlaybackSessionID_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 2
                r2.bitField0_ = r0
                r2.onChanged()
            L29:
                com.google.protobuf.M0 r3 = r3.getUnknownFields()
                r2.mergeUnknownFields(r3)
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r2 = (com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf) r2
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r6, com.google.protobuf.C4919x r7) throws java.io.IOException {
                r5 = this;
                r7.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto L43
                int r1 = r6.F()     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                r2 = 1
                if (r1 == 0) goto L1b
                r3 = 9
                if (r1 == r3) goto L2e
                r3 = 18
                if (r1 == r3) goto L21
                boolean r1 = super.parseUnknownField(r6, r7, r1)     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                if (r1 != 0) goto L4
            L1b:
                r0 = r2
                goto L4
            L1d:
                r6 = move-exception
                goto L3f
            L1f:
                r6 = move-exception
                goto L3a
            L21:
                com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                r5.devicePlaybackSessionID_ = r1     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                r1 = r1 | 2
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                goto L4
            L2e:
                double r3 = r6.n()     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                r5.lastPlayingTimestamp_ = r3     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                r1 = r1 | r2
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                goto L4
            L3a:
                java.io.IOException r6 = r6.i()     // Catch: java.lang.Throwable -> L1d
                throw r6     // Catch: java.lang.Throwable -> L1d
            L3f:
                r5.onChanged()
                throw r6
            L43:
                r5.onChanged()
                return r5
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder setDevicePlaybackSessionID(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.devicePlaybackSessionID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder setDevicePlaybackSessionIDBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.devicePlaybackSessionID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder setLastPlayingTimestamp(double r1) {
                r0 = this;
                r0.lastPlayingTimestamp_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.PARSER = r0
            return
    }

    private OriginClientPropertiesMessageProtobuf() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.lastPlayingTimestamp_ = r0
            java.lang.String r0 = ""
            r2.devicePlaybackSessionID_ = r0
            r1 = -1
            r2.memoizedIsInitialized = r1
            r2.devicePlaybackSessionID_ = r0
            return
    }

    public /* synthetic */ OriginClientPropertiesMessageProtobuf(com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private OriginClientPropertiesMessageProtobuf(com.google.protobuf.I.b<?> r3) {
            r2 = this;
            r2.<init>(r3)
            r0 = 0
            r2.lastPlayingTimestamp_ = r0
            java.lang.String r3 = ""
            r2.devicePlaybackSessionID_ = r3
            r3 = -1
            r2.memoizedIsInitialized = r3
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object b(com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r0) {
            java.lang.Object r0 = r0.devicePlaybackSessionID_
            return r0
    }

    public static /* bridge */ /* synthetic */ void c(com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r0, int r1) {
            r0.bitField0_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void d(com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r0, java.lang.Object r1) {
            r0.devicePlaybackSessionID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void e(com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r0, double r1) {
            r0.lastPlayingTimestamp_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MROriginClientPropertiesMessageProto.internal_static_OriginClientPropertiesMessageProtobuf_descriptor
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r1) {
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf
            if (r1 != 0) goto Ld
            boolean r6 = super.equals(r7)
            return r6
        Ld:
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r7 = (com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf) r7
            boolean r1 = r6.hasLastPlayingTimestamp()
            boolean r2 = r7.hasLastPlayingTimestamp()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r6.hasLastPlayingTimestamp()
            if (r1 == 0) goto L36
            double r1 = r6.getLastPlayingTimestamp()
            long r1 = java.lang.Double.doubleToLongBits(r1)
            double r4 = r7.getLastPlayingTimestamp()
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L36
            return r3
        L36:
            boolean r1 = r6.hasDevicePlaybackSessionID()
            boolean r2 = r7.hasDevicePlaybackSessionID()
            if (r1 == r2) goto L41
            return r3
        L41:
            boolean r1 = r6.hasDevicePlaybackSessionID()
            if (r1 == 0) goto L56
            java.lang.String r1 = r6.getDevicePlaybackSessionID()
            java.lang.String r2 = r7.getDevicePlaybackSessionID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L56
            return r3
        L56:
            com.google.protobuf.M0 r6 = r6.getUnknownFields()
            com.google.protobuf.M0 r7 = r7.getUnknownFields()
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L65
            return r3
        L65:
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobufOrBuilder
    public java.lang.String getDevicePlaybackSessionID() {
            r2 = this;
            java.lang.Object r0 = r2.devicePlaybackSessionID_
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
            r2.devicePlaybackSessionID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getDevicePlaybackSessionIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.devicePlaybackSessionID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.devicePlaybackSessionID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobufOrBuilder
    public double getLastPlayingTimestamp() {
            r2 = this;
            double r0 = r2.lastPlayingTimestamp_
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.PARSER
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
            if (r0 == 0) goto L11
            int r0 = com.google.protobuf.AbstractC4896k.e(r1)
            goto L12
        L11:
            r0 = 0
        L12:
            int r1 = r3.bitField0_
            r2 = 2
            r1 = r1 & r2
            if (r1 == 0) goto L1f
            java.lang.Object r1 = r3.devicePlaybackSessionID_
            int r1 = com.google.protobuf.I.computeStringSize(r2, r1)
            int r0 = r0 + r1
        L1f:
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

    @Override // com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobufOrBuilder
    public boolean hasDevicePlaybackSessionID() {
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

    @Override // com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobufOrBuilder
    public boolean hasLastPlayingTimestamp() {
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
            r5 = this;
            int r0 = r5.memoizedHashCode
            if (r0 == 0) goto L5
            return r0
        L5:
            com.google.protobuf.q$b r0 = getDescriptor()
            int r0 = r0.hashCode()
            int r0 = r0 + 779
            boolean r1 = r5.hasLastPlayingTimestamp()
            r2 = 53
            if (r1 == 0) goto L2b
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            double r3 = r5.getLastPlayingTimestamp()
            long r3 = java.lang.Double.doubleToLongBits(r3)
            int r1 = com.google.protobuf.K.c(r3)
            int r0 = r0 + r1
        L2b:
            boolean r1 = r5.hasDevicePlaybackSessionID()
            if (r1 == 0) goto L41
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getDevicePlaybackSessionID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L41:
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MROriginClientPropertiesMessageProto.internal_static_OriginClientPropertiesMessageProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder.class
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
    public com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.OriginClientPropertiesMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r5) throws java.io.IOException {
            r4 = this;
            int r0 = r4.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            double r2 = r4.lastPlayingTimestamp_
            r5.B(r1, r2)
        Lb:
            int r0 = r4.bitField0_
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L16
            java.lang.Object r0 = r4.devicePlaybackSessionID_
            com.google.protobuf.I.writeString(r5, r1, r0)
        L16:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            r4.writeTo(r5)
            return
    }
}
