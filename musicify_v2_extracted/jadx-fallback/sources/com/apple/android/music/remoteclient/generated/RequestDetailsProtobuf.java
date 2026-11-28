package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class RequestDetailsProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder {
    private static final com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf DEFAULT_INSTANCE = null;
    public static final int NAME_FIELD_NUMBER = 1;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf> PARSER = null;
    public static final int QOS_FIELD_NUMBER = 4;
    public static final int REASON_FIELD_NUMBER = 3;
    public static final int REQUESTID_FIELD_NUMBER = 2;
    public static final int STARTDATE_FIELD_NUMBER = 5;
    public static final int USERINITIATED_FIELD_NUMBER = 6;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private volatile java.lang.Object name_;
    private int qos_;
    private volatile java.lang.Object reason_;
    private volatile java.lang.Object requestID_;
    private long startDate_;
    private boolean userInitiated_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder {
        private int bitField0_;
        private java.lang.Object name_;
        private int qos_;
        private java.lang.Object reason_;
        private java.lang.Object requestID_;
        private long startDate_;
        private boolean userInitiated_;

        private Builder() {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = ""
                r1.name_ = r0
                r1.requestID_ = r0
                r1.reason_ = r0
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
                r0.name_ = r1
                r0.requestID_ = r1
                r0.reason_ = r1
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r5) {
                r4 = this;
                int r0 = r4.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                java.lang.Object r1 = r4.name_
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.f(r5, r1)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 2
                if (r2 == 0) goto L19
                java.lang.Object r2 = r4.requestID_
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.i(r5, r2)
                r1 = r1 | 2
            L19:
                r2 = r0 & 4
                if (r2 == 0) goto L24
                java.lang.Object r2 = r4.reason_
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.h(r5, r2)
                r1 = r1 | 4
            L24:
                r2 = r0 & 8
                if (r2 == 0) goto L2f
                int r2 = r4.qos_
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.g(r5, r2)
                r1 = r1 | 8
            L2f:
                r2 = r0 & 16
                if (r2 == 0) goto L3a
                long r2 = r4.startDate_
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.j(r5, r2)
                r1 = r1 | 16
            L3a:
                r0 = r0 & 32
                if (r0 == 0) goto L45
                boolean r4 = r4.userInitiated_
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.k(r5, r4)
                r1 = r1 | 32
            L45:
                int r4 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.a(r5)
                r4 = r4 | r1
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.e(r5, r4)
                return
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRRequestDetailsProto.internal_static_RequestDetailsProtobuf_descriptor
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0 = new com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf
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
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder clear() {
                r3 = this;
                super.clear()
                r0 = 0
                r3.bitField0_ = r0
                java.lang.String r1 = ""
                r3.name_ = r1
                r3.requestID_ = r1
                r3.reason_ = r1
                r3.qos_ = r0
                r1 = 0
                r3.startDate_ = r1
                r3.userInitiated_ = r0
                return r3
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder clearName() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getName()
                r1.name_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder clearQos() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-9)
                r1.bitField0_ = r0
                r0 = 0
                r1.qos_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder clearReason() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getReason()
                r1.reason_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder clearRequestID() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getRequestID()
                r1.requestID_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder clearStartDate() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-17)
                r2.bitField0_ = r0
                r0 = 0
                r2.startDate_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder clearUserInitiated() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-33)
                r1.bitField0_ = r0
                r0 = 0
                r1.userInitiated_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRRequestDetailsProto.internal_static_RequestDetailsProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public java.lang.String getName() {
                r2 = this;
                java.lang.Object r0 = r2.name_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.name_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getNameBytes() {
                r2 = this;
                java.lang.Object r0 = r2.name_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.name_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public int getQos() {
                r0 = this;
                int r0 = r0.qos_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public java.lang.String getReason() {
                r2 = this;
                java.lang.Object r0 = r2.reason_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.reason_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getReasonBytes() {
                r2 = this;
                java.lang.Object r0 = r2.reason_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.reason_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public java.lang.String getRequestID() {
                r2 = this;
                java.lang.Object r0 = r2.requestID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.requestID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getRequestIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.requestID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.requestID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public long getStartDate() {
                r2 = this;
                long r0 = r2.startDate_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public boolean getUserInitiated() {
                r0 = this;
                boolean r0 = r0.userInitiated_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public boolean hasName() {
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

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public boolean hasQos() {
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

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public boolean hasReason() {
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

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public boolean hasRequestID() {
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

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public boolean hasStartDate() {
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

        @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
        public boolean hasUserInitiated() {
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
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRRequestDetailsProto.internal_static_RequestDetailsProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf> r0 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r3) {
                r2 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.getDefaultInstance()
                if (r3 != r0) goto L7
                return r2
            L7:
                boolean r0 = r3.hasName()
                if (r0 == 0) goto L1c
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.b(r3)
                r2.name_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 1
                r2.bitField0_ = r0
                r2.onChanged()
            L1c:
                boolean r0 = r3.hasRequestID()
                if (r0 == 0) goto L31
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.d(r3)
                r2.requestID_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 2
                r2.bitField0_ = r0
                r2.onChanged()
            L31:
                boolean r0 = r3.hasReason()
                if (r0 == 0) goto L46
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.c(r3)
                r2.reason_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 4
                r2.bitField0_ = r0
                r2.onChanged()
            L46:
                boolean r0 = r3.hasQos()
                if (r0 == 0) goto L53
                int r0 = r3.getQos()
                r2.setQos(r0)
            L53:
                boolean r0 = r3.hasStartDate()
                if (r0 == 0) goto L60
                long r0 = r3.getStartDate()
                r2.setStartDate(r0)
            L60:
                boolean r0 = r3.hasUserInitiated()
                if (r0 == 0) goto L6d
                boolean r0 = r3.getUserInitiated()
                r2.setUserInitiated(r0)
            L6d:
                com.google.protobuf.M0 r3 = r3.getUnknownFields()
                r2.mergeUnknownFields(r3)
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r2 = (com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf) r2
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r6, com.google.protobuf.C4919x r7) throws java.io.IOException {
                r5 = this;
                r7.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto L86
                int r1 = r6.F()     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L2f
                r2 = 1
                if (r1 == 0) goto L2b
                r3 = 10
                if (r1 == r3) goto L71
                r3 = 18
                if (r1 == r3) goto L64
                r3 = 26
                if (r1 == r3) goto L57
                r3 = 32
                if (r1 == r3) goto L4a
                r4 = 40
                if (r1 == r4) goto L3d
                r4 = 48
                if (r1 == r4) goto L31
                boolean r1 = super.parseUnknownField(r6, r7, r1)     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L2f
                if (r1 != 0) goto L4
            L2b:
                r0 = r2
                goto L4
            L2d:
                r6 = move-exception
                goto L82
            L2f:
                r6 = move-exception
                goto L7d
            L31:
                boolean r1 = r6.l()     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L2f
                r5.userInitiated_ = r1     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L2f
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L2f
                r1 = r1 | r3
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L2f
                goto L4
            L3d:
                long r1 = r6.H()     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L2f
                r5.startDate_ = r1     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L2f
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L2f
                r1 = r1 | 16
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L2f
                goto L4
            L4a:
                int r1 = r6.G()     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L2f
                r5.qos_ = r1     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L2f
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L2f
                r1 = r1 | 8
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L2f
                goto L4
            L57:
                com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L2f
                r5.reason_ = r1     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L2f
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L2f
                r1 = r1 | 4
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L2f
                goto L4
            L64:
                com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L2f
                r5.requestID_ = r1     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L2f
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L2f
                r1 = r1 | 2
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L2f
                goto L4
            L71:
                com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L2f
                r5.name_ = r1     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L2f
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L2f
                r1 = r1 | r2
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L2d com.google.protobuf.L -> L2f
                goto L4
            L7d:
                java.io.IOException r6 = r6.i()     // Catch: java.lang.Throwable -> L2d
                throw r6     // Catch: java.lang.Throwable -> L2d
            L82:
                r5.onChanged()
                throw r6
            L86:
                r5.onChanged()
                return r5
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder setName(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.name_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder setNameBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.name_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder setQos(int r1) {
                r0 = this;
                r0.qos_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder setReason(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.reason_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder setReasonBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.reason_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder setRequestID(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.requestID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder setRequestIDBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.requestID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder setStartDate(long r1) {
                r0 = this;
                r0.startDate_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder setUserInitiated(boolean r1) {
                r0 = this;
                r0.userInitiated_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 32
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0 = new com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.PARSER = r0
            return
    }

    private RequestDetailsProtobuf() {
            r4 = this;
            r4.<init>()
            java.lang.String r0 = ""
            r4.name_ = r0
            r4.requestID_ = r0
            r4.reason_ = r0
            r1 = 0
            r4.qos_ = r1
            r2 = 0
            r4.startDate_ = r2
            r4.userInitiated_ = r1
            r1 = -1
            r4.memoizedIsInitialized = r1
            r4.name_ = r0
            r4.requestID_ = r0
            r4.reason_ = r0
            return
    }

    public /* synthetic */ RequestDetailsProtobuf(com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private RequestDetailsProtobuf(com.google.protobuf.I.b<?> r3) {
            r2 = this;
            r2.<init>(r3)
            java.lang.String r3 = ""
            r2.name_ = r3
            r2.requestID_ = r3
            r2.reason_ = r3
            r3 = 0
            r2.qos_ = r3
            r0 = 0
            r2.startDate_ = r0
            r2.userInitiated_ = r3
            r3 = -1
            r2.memoizedIsInitialized = r3
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object b(com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0) {
            java.lang.Object r0 = r0.name_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object c(com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0) {
            java.lang.Object r0 = r0.reason_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object d(com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0) {
            java.lang.Object r0 = r0.requestID_
            return r0
    }

    public static /* bridge */ /* synthetic */ void e(com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0, int r1) {
            r0.bitField0_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void f(com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0, java.lang.Object r1) {
            r0.name_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void g(com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0, int r1) {
            r0.qos_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRRequestDetailsProto.internal_static_RequestDetailsProtobuf_descriptor
            return r0
    }

    public static /* bridge */ /* synthetic */ void h(com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0, java.lang.Object r1) {
            r0.reason_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void i(com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0, java.lang.Object r1) {
            r0.requestID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void j(com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0, long r1) {
            r0.startDate_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void k(com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0, boolean r1) {
            r0.userInitiated_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r1) {
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf> r0 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r1 = (com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf> r0 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r1 = (com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf> r0 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r1 = (com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf> r0 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r1 = (com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf> r0 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r1 = (com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf> r0 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r1 = (com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf> r0 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r1 = (com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf> r0 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r1 = (com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf> r0 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r1 = (com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf> r0 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r1 = (com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf> r0 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r1 = (com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf> r0 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r1 = (com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf> r0 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf
            if (r1 != 0) goto Ld
            boolean r6 = super.equals(r7)
            return r6
        Ld:
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r7 = (com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf) r7
            boolean r1 = r6.hasName()
            boolean r2 = r7.hasName()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r6.hasName()
            if (r1 == 0) goto L30
            java.lang.String r1 = r6.getName()
            java.lang.String r2 = r7.getName()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L30
            return r3
        L30:
            boolean r1 = r6.hasRequestID()
            boolean r2 = r7.hasRequestID()
            if (r1 == r2) goto L3b
            return r3
        L3b:
            boolean r1 = r6.hasRequestID()
            if (r1 == 0) goto L50
            java.lang.String r1 = r6.getRequestID()
            java.lang.String r2 = r7.getRequestID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L50
            return r3
        L50:
            boolean r1 = r6.hasReason()
            boolean r2 = r7.hasReason()
            if (r1 == r2) goto L5b
            return r3
        L5b:
            boolean r1 = r6.hasReason()
            if (r1 == 0) goto L70
            java.lang.String r1 = r6.getReason()
            java.lang.String r2 = r7.getReason()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L70
            return r3
        L70:
            boolean r1 = r6.hasQos()
            boolean r2 = r7.hasQos()
            if (r1 == r2) goto L7b
            return r3
        L7b:
            boolean r1 = r6.hasQos()
            if (r1 == 0) goto L8c
            int r1 = r6.getQos()
            int r2 = r7.getQos()
            if (r1 == r2) goto L8c
            return r3
        L8c:
            boolean r1 = r6.hasStartDate()
            boolean r2 = r7.hasStartDate()
            if (r1 == r2) goto L97
            return r3
        L97:
            boolean r1 = r6.hasStartDate()
            if (r1 == 0) goto Laa
            long r1 = r6.getStartDate()
            long r4 = r7.getStartDate()
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto Laa
            return r3
        Laa:
            boolean r1 = r6.hasUserInitiated()
            boolean r2 = r7.hasUserInitiated()
            if (r1 == r2) goto Lb5
            return r3
        Lb5:
            boolean r1 = r6.hasUserInitiated()
            if (r1 == 0) goto Lc6
            boolean r1 = r6.getUserInitiated()
            boolean r2 = r7.getUserInitiated()
            if (r1 == r2) goto Lc6
            return r3
        Lc6:
            com.google.protobuf.M0 r6 = r6.getUnknownFields()
            com.google.protobuf.M0 r7 = r7.getUnknownFields()
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto Ld5
            return r3
        Ld5:
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public java.lang.String getName() {
            r2 = this;
            java.lang.Object r0 = r2.name_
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
            r2.name_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getNameBytes() {
            r2 = this;
            java.lang.Object r0 = r2.name_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.name_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf> r0 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.PARSER
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public int getQos() {
            r0 = this;
            int r0 = r0.qos_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public java.lang.String getReason() {
            r2 = this;
            java.lang.Object r0 = r2.reason_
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
            r2.reason_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getReasonBytes() {
            r2 = this;
            java.lang.Object r0 = r2.reason_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.reason_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public java.lang.String getRequestID() {
            r2 = this;
            java.lang.Object r0 = r2.requestID_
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
            r2.requestID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getRequestIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.requestID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.requestID_ = r0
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
            if (r0 == 0) goto L13
            java.lang.Object r0 = r4.name_
            int r0 = com.google.protobuf.I.computeStringSize(r1, r0)
            goto L14
        L13:
            r0 = 0
        L14:
            int r1 = r4.bitField0_
            r2 = 2
            r1 = r1 & r2
            if (r1 == 0) goto L21
            java.lang.Object r1 = r4.requestID_
            int r1 = com.google.protobuf.I.computeStringSize(r2, r1)
            int r0 = r0 + r1
        L21:
            int r1 = r4.bitField0_
            r2 = 4
            r1 = r1 & r2
            if (r1 == 0) goto L2f
            r1 = 3
            java.lang.Object r3 = r4.reason_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r3)
            int r0 = r0 + r1
        L2f:
            int r1 = r4.bitField0_
            r1 = r1 & 8
            if (r1 == 0) goto L3c
            int r1 = r4.qos_
            int r1 = com.google.protobuf.AbstractC4896k.r(r2, r1)
            int r0 = r0 + r1
        L3c:
            int r1 = r4.bitField0_
            r1 = r1 & 16
            if (r1 == 0) goto L4a
            r1 = 5
            long r2 = r4.startDate_
            int r1 = com.google.protobuf.AbstractC4896k.t(r1, r2)
            int r0 = r0 + r1
        L4a:
            int r1 = r4.bitField0_
            r1 = r1 & 32
            if (r1 == 0) goto L56
            r1 = 6
            int r1 = com.google.protobuf.AbstractC4896k.b(r1)
            int r0 = r0 + r1
        L56:
            com.google.protobuf.M0 r1 = r4.getUnknownFields()
            int r1 = r1.getSerializedSize()
            int r1 = r1 + r0
            r4.memoizedSize = r1
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public long getStartDate() {
            r2 = this;
            long r0 = r2.startDate_
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public boolean getUserInitiated() {
            r0 = this;
            boolean r0 = r0.userInitiated_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public boolean hasName() {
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

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public boolean hasQos() {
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

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public boolean hasReason() {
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

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public boolean hasRequestID() {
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

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public boolean hasStartDate() {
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

    @Override // com.apple.android.music.remoteclient.generated.RequestDetailsProtobufOrBuilder
    public boolean hasUserInitiated() {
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
            r5 = this;
            int r0 = r5.memoizedHashCode
            if (r0 == 0) goto L5
            return r0
        L5:
            com.google.protobuf.q$b r0 = getDescriptor()
            int r0 = r0.hashCode()
            int r0 = r0 + 779
            boolean r1 = r5.hasName()
            r2 = 53
            if (r1 == 0) goto L27
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getName()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L27:
            boolean r1 = r5.hasRequestID()
            if (r1 == 0) goto L3d
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getRequestID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L3d:
            boolean r1 = r5.hasReason()
            if (r1 == 0) goto L53
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getReason()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L53:
            boolean r1 = r5.hasQos()
            if (r1 == 0) goto L65
            r1 = 37
            r3 = 4
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r5.getQos()
            int r0 = r0 + r1
        L65:
            boolean r1 = r5.hasStartDate()
            if (r1 == 0) goto L7b
            r1 = 37
            r3 = 5
            int r0 = H4.b.a(r0, r1, r3, r2)
            long r3 = r5.getStartDate()
            int r1 = com.google.protobuf.K.c(r3)
            int r0 = r0 + r1
        L7b:
            boolean r1 = r5.hasUserInitiated()
            if (r1 == 0) goto L91
            r1 = 37
            r3 = 6
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r5.getUserInitiated()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L91:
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRRequestDetailsProto.internal_static_RequestDetailsProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf> r0 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder.class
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
    public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0 = new com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0 = com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r4) throws java.io.IOException {
            r3 = this;
            int r0 = r3.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            java.lang.Object r0 = r3.name_
            com.google.protobuf.I.writeString(r4, r1, r0)
        Lb:
            int r0 = r3.bitField0_
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L16
            java.lang.Object r0 = r3.requestID_
            com.google.protobuf.I.writeString(r4, r1, r0)
        L16:
            int r0 = r3.bitField0_
            r1 = 4
            r0 = r0 & r1
            if (r0 == 0) goto L22
            r0 = 3
            java.lang.Object r2 = r3.reason_
            com.google.protobuf.I.writeString(r4, r0, r2)
        L22:
            int r0 = r3.bitField0_
            r0 = r0 & 8
            if (r0 == 0) goto L2d
            int r0 = r3.qos_
            r4.R(r1, r0)
        L2d:
            int r0 = r3.bitField0_
            r0 = r0 & 16
            if (r0 == 0) goto L39
            r0 = 5
            long r1 = r3.startDate_
            r4.T(r0, r1)
        L39:
            int r0 = r3.bitField0_
            r0 = r0 & 32
            if (r0 == 0) goto L45
            r0 = 6
            boolean r1 = r3.userInitiated_
            r4.x(r0, r1)
        L45:
            com.google.protobuf.M0 r3 = r3.getUnknownFields()
            r3.writeTo(r4)
            return
    }
}
