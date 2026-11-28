package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class VolumeControlCapabilitiesDidChangeMessageProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder {
    public static final int CAPABILITIES_FIELD_NUMBER = 1;
    private static final com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf DEFAULT_INSTANCE = null;
    public static final int ENDPOINTUID_FIELD_NUMBER = 3;
    public static final int OUTPUTDEVICEUID_FIELD_NUMBER = 4;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf> PARSER = null;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf capabilities_;
    private volatile java.lang.Object endpointUID_;
    private byte memoizedIsInitialized;
    private volatile java.lang.Object outputDeviceUID_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder {
        private int bitField0_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf, com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf.Builder, com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder> capabilitiesBuilder_;
        private com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf capabilities_;
        private java.lang.Object endpointUID_;
        private java.lang.Object outputDeviceUID_;

        private Builder() {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = ""
                r1.endpointUID_ = r0
                r1.outputDeviceUID_ = r0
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
                r0.endpointUID_ = r1
                r0.outputDeviceUID_ = r1
                r0.maybeForceBuilderInitialization()
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r4) {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto L18
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf, com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf$Builder, com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder> r1 = r3.capabilitiesBuilder_
                if (r1 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r1 = r3.capabilities_
                goto L13
            Ld:
                com.google.protobuf.a r1 = r1.b()
                com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r1 = (com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf) r1
            L13:
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.e(r4, r1)
                r1 = 1
                goto L19
            L18:
                r1 = 0
            L19:
                r2 = r0 & 2
                if (r2 == 0) goto L24
                java.lang.Object r2 = r3.endpointUID_
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.f(r4, r2)
                r1 = r1 | 2
            L24:
                r0 = r0 & 4
                if (r0 == 0) goto L2f
                java.lang.Object r3 = r3.outputDeviceUID_
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.g(r4, r3)
                r1 = r1 | 4
            L2f:
                int r3 = com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.a(r4)
                r3 = r3 | r1
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.d(r4, r3)
                return
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf, com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf.Builder, com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder> getCapabilitiesFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf, com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf$Builder, com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder> r0 = r4.capabilitiesBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r1 = r4.getCapabilities()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.capabilitiesBuilder_ = r0
                r0 = 0
                r4.capabilities_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf, com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf$Builder, com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder> r4 = r4.capabilitiesBuilder_
                return r4
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_VolumeControlCapabilitiesDidChangeMessageProtobuf_descriptor
                return r0
        }

        private void maybeForceBuilderInitialization() {
                r1 = this;
                boolean r0 = com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.access$000()
                if (r0 == 0) goto L9
                r1.getCapabilitiesFieldBuilder()
            L9:
                return
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf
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
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder clear() {
                r2 = this;
                super.clear()
                r0 = 0
                r2.bitField0_ = r0
                r0 = 0
                r2.capabilities_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf, com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf$Builder, com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder> r1 = r2.capabilitiesBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.capabilitiesBuilder_ = r0
            L11:
                java.lang.String r0 = ""
                r2.endpointUID_ = r0
                r2.outputDeviceUID_ = r0
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder clearCapabilities() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-2)
                r2.bitField0_ = r0
                r0 = 0
                r2.capabilities_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf, com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf$Builder, com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder> r1 = r2.capabilitiesBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.capabilitiesBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder clearEndpointUID() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getEndpointUID()
                r1.endpointUID_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder clearOutputDeviceUID() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getOutputDeviceUID()
                r1.outputDeviceUID_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf getCapabilities() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf, com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf$Builder, com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder> r0 = r1.capabilitiesBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r1 = r1.capabilities_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r1 = com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r1 = (com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf.Builder getCapabilitiesBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 1
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getCapabilitiesFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder getCapabilitiesOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf, com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf$Builder, com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder> r0 = r1.capabilitiesBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r1 = r1.capabilities_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r1 = com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_VolumeControlCapabilitiesDidChangeMessageProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
        public java.lang.String getEndpointUID() {
                r2 = this;
                java.lang.Object r0 = r2.endpointUID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.endpointUID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getEndpointUIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.endpointUID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.endpointUID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
        public java.lang.String getOutputDeviceUID() {
                r2 = this;
                java.lang.Object r0 = r2.outputDeviceUID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.outputDeviceUID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getOutputDeviceUIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.outputDeviceUID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.outputDeviceUID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
        public boolean hasCapabilities() {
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

        @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
        public boolean hasEndpointUID() {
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

        @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
        public boolean hasOutputDeviceUID() {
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
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_VolumeControlCapabilitiesDidChangeMessageProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder mergeCapabilities(com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf, com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf$Builder, com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder> r0 = r2.capabilitiesBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 1
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r0 = r2.capabilities_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r1 = com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf$Builder r0 = r2.getCapabilitiesBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.capabilities_ = r3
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

        public com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r2) {
                r1 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.getDefaultInstance()
                if (r2 != r0) goto L7
                return r1
            L7:
                boolean r0 = r2.hasCapabilities()
                if (r0 == 0) goto L14
                com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r0 = r2.getCapabilities()
                r1.mergeCapabilities(r0)
            L14:
                boolean r0 = r2.hasEndpointUID()
                if (r0 == 0) goto L29
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.b(r2)
                r1.endpointUID_ = r0
                int r0 = r1.bitField0_
                r0 = r0 | 2
                r1.bitField0_ = r0
                r1.onChanged()
            L29:
                boolean r0 = r2.hasOutputDeviceUID()
                if (r0 == 0) goto L3e
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.c(r2)
                r1.outputDeviceUID_ = r0
                int r0 = r1.bitField0_
                r0 = r0 | 4
                r1.bitField0_ = r0
                r1.onChanged()
            L3e:
                com.google.protobuf.M0 r2 = r2.getUnknownFields()
                r1.mergeUnknownFields(r2)
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r2 = (com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf) r2
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r5, com.google.protobuf.C4919x r6) throws java.io.IOException {
                r4 = this;
                r6.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto L59
                int r1 = r5.F()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r2 = 1
                if (r1 == 0) goto L1f
                r3 = 10
                if (r1 == r3) goto L3f
                r3 = 26
                if (r1 == r3) goto L32
                r3 = 34
                if (r1 == r3) goto L25
                boolean r1 = super.parseUnknownField(r5, r6, r1)     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                if (r1 != 0) goto L4
            L1f:
                r0 = r2
                goto L4
            L21:
                r5 = move-exception
                goto L55
            L23:
                r5 = move-exception
                goto L50
            L25:
                com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r4.outputDeviceUID_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r1 = r1 | 4
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                goto L4
            L32:
                com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r4.endpointUID_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r1 = r1 | 2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                goto L4
            L3f:
                com.google.protobuf.C0 r1 = r4.getCapabilitiesFieldBuilder()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r1 = r1 | r2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                goto L4
            L50:
                java.io.IOException r5 = r5.i()     // Catch: java.lang.Throwable -> L21
                throw r5     // Catch: java.lang.Throwable -> L21
            L55:
                r4.onChanged()
                throw r5
            L59:
                r4.onChanged()
                return r4
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder setCapabilities(com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf, com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf$Builder, com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder> r0 = r1.capabilitiesBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r2 = r2.build()
                r1.capabilities_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 1
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder setCapabilities(com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf, com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf$Builder, com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder> r0 = r1.capabilitiesBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.capabilities_ = r2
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

        public com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder setEndpointUID(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.endpointUID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder setEndpointUIDBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.endpointUID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder setOutputDeviceUID(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.outputDeviceUID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder setOutputDeviceUIDBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.outputDeviceUID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.PARSER = r0
            return
    }

    private VolumeControlCapabilitiesDidChangeMessageProtobuf() {
            r2 = this;
            r2.<init>()
            java.lang.String r0 = ""
            r2.endpointUID_ = r0
            r2.outputDeviceUID_ = r0
            r1 = -1
            r2.memoizedIsInitialized = r1
            r2.endpointUID_ = r0
            r2.outputDeviceUID_ = r0
            return
    }

    public /* synthetic */ VolumeControlCapabilitiesDidChangeMessageProtobuf(com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private VolumeControlCapabilitiesDidChangeMessageProtobuf(com.google.protobuf.I.b<?> r1) {
            r0 = this;
            r0.<init>(r1)
            java.lang.String r1 = ""
            r0.endpointUID_ = r1
            r0.outputDeviceUID_ = r1
            r1 = -1
            r0.memoizedIsInitialized = r1
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* synthetic */ boolean access$000() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object b(com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r0) {
            java.lang.Object r0 = r0.endpointUID_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object c(com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r0) {
            java.lang.Object r0 = r0.outputDeviceUID_
            return r0
    }

    public static /* bridge */ /* synthetic */ void d(com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r0, int r1) {
            r0.bitField0_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void e(com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r0, com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r1) {
            r0.capabilities_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void f(com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r0, java.lang.Object r1) {
            r0.endpointUID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void g(com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r0, java.lang.Object r1) {
            r0.outputDeviceUID_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_VolumeControlCapabilitiesDidChangeMessageProtobuf_descriptor
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r1) {
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf
            if (r1 != 0) goto Ld
            boolean r4 = super.equals(r5)
            return r4
        Ld:
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r5 = (com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf) r5
            boolean r1 = r4.hasCapabilities()
            boolean r2 = r5.hasCapabilities()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r4.hasCapabilities()
            if (r1 == 0) goto L30
            com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r1 = r4.getCapabilities()
            com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r2 = r5.getCapabilities()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L30
            return r3
        L30:
            boolean r1 = r4.hasEndpointUID()
            boolean r2 = r5.hasEndpointUID()
            if (r1 == r2) goto L3b
            return r3
        L3b:
            boolean r1 = r4.hasEndpointUID()
            if (r1 == 0) goto L50
            java.lang.String r1 = r4.getEndpointUID()
            java.lang.String r2 = r5.getEndpointUID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L50
            return r3
        L50:
            boolean r1 = r4.hasOutputDeviceUID()
            boolean r2 = r5.hasOutputDeviceUID()
            if (r1 == r2) goto L5b
            return r3
        L5b:
            boolean r1 = r4.hasOutputDeviceUID()
            if (r1 == 0) goto L70
            java.lang.String r1 = r4.getOutputDeviceUID()
            java.lang.String r2 = r5.getOutputDeviceUID()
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

    @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf getCapabilities() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r0 = r0.capabilities_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r0 = com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder getCapabilitiesOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r0 = r0.capabilities_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r0 = com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
    public java.lang.String getEndpointUID() {
            r2 = this;
            java.lang.Object r0 = r2.endpointUID_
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
            r2.endpointUID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getEndpointUIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.endpointUID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.endpointUID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
    public java.lang.String getOutputDeviceUID() {
            r2 = this;
            java.lang.Object r0 = r2.outputDeviceUID_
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
            r2.outputDeviceUID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getOutputDeviceUIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.outputDeviceUID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.outputDeviceUID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.PARSER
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
            com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r0 = r3.getCapabilities()
            int r0 = com.google.protobuf.AbstractC4896k.o(r1, r0)
            goto L16
        L15:
            r0 = 0
        L16:
            int r1 = r3.bitField0_
            r1 = r1 & 2
            if (r1 == 0) goto L24
            r1 = 3
            java.lang.Object r2 = r3.endpointUID_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r2)
            int r0 = r0 + r1
        L24:
            int r1 = r3.bitField0_
            r2 = 4
            r1 = r1 & r2
            if (r1 == 0) goto L31
            java.lang.Object r1 = r3.outputDeviceUID_
            int r1 = com.google.protobuf.I.computeStringSize(r2, r1)
            int r0 = r0 + r1
        L31:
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

    @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
    public boolean hasCapabilities() {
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

    @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
    public boolean hasEndpointUID() {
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

    @Override // com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobufOrBuilder
    public boolean hasOutputDeviceUID() {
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
            boolean r1 = r4.hasCapabilities()
            r2 = 53
            if (r1 == 0) goto L27
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r1 = r4.getCapabilities()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L27:
            boolean r1 = r4.hasEndpointUID()
            if (r1 == 0) goto L3d
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getEndpointUID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L3d:
            boolean r1 = r4.hasOutputDeviceUID()
            if (r1 == 0) goto L53
            r1 = 37
            r3 = 4
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getOutputDeviceUID()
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_VolumeControlCapabilitiesDidChangeMessageProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder.class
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
    public com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.VolumeControlCapabilitiesDidChangeMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r3) throws java.io.IOException {
            r2 = this;
            int r0 = r2.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Ld
            com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r0 = r2.getCapabilities()
            r3.J(r1, r0)
        Ld:
            int r0 = r2.bitField0_
            r0 = r0 & 2
            if (r0 == 0) goto L19
            r0 = 3
            java.lang.Object r1 = r2.endpointUID_
            com.google.protobuf.I.writeString(r3, r0, r1)
        L19:
            int r0 = r2.bitField0_
            r1 = 4
            r0 = r0 & r1
            if (r0 == 0) goto L24
            java.lang.Object r0 = r2.outputDeviceUID_
            com.google.protobuf.I.writeString(r3, r1, r0)
        L24:
            com.google.protobuf.M0 r2 = r2.getUnknownFields()
            r2.writeTo(r3)
            return
    }
}
