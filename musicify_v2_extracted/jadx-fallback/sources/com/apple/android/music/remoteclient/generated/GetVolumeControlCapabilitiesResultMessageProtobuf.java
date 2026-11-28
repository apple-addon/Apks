package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class GetVolumeControlCapabilitiesResultMessageProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobufOrBuilder {
    public static final int CAPABILITIES_FIELD_NUMBER = 1;
    private static final com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf DEFAULT_INSTANCE = null;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf> PARSER = null;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf capabilities_;
    private byte memoizedIsInitialized;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobufOrBuilder {
        private int bitField0_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf, com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf.Builder, com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder> capabilitiesBuilder_;
        private com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf capabilities_;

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

        private void buildPartial0(com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r3) {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = 1
                r0 = r0 & r1
                if (r0 == 0) goto L17
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf, com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf$Builder, com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder> r0 = r2.capabilitiesBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r2 = r2.capabilities_
                goto L13
            Ld:
                com.google.protobuf.a r2 = r0.b()
                com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r2 = (com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf) r2
            L13:
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.c(r3, r2)
                goto L18
            L17:
                r1 = 0
            L18:
                int r2 = com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.a(r3)
                r2 = r2 | r1
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.b(r3, r2)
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
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_GetVolumeControlCapabilitiesResultMessageProtobuf_descriptor
                return r0
        }

        private void maybeForceBuilderInitialization() {
                r1 = this;
                boolean r0 = com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.access$000()
                if (r0 == 0) goto L9
                r1.getCapabilitiesFieldBuilder()
            L9:
                return
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf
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
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder clear() {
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
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder clearCapabilities() {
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

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobufOrBuilder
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
        public com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_GetVolumeControlCapabilitiesResultMessageProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobufOrBuilder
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

        @Override // com.google.protobuf.I.b
        public com.google.protobuf.I.f internalGetFieldAccessorTable() {
                r2 = this;
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_GetVolumeControlCapabilitiesResultMessageProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder mergeCapabilities(com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r3) {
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

        public com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r2) {
                r1 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.getDefaultInstance()
                if (r2 != r0) goto L7
                return r1
            L7:
                boolean r0 = r2.hasCapabilities()
                if (r0 == 0) goto L14
                com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r0 = r2.getCapabilities()
                r1.mergeCapabilities(r0)
            L14:
                com.google.protobuf.M0 r2 = r2.getUnknownFields()
                r1.mergeUnknownFields(r2)
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r2 = (com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf) r2
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r5, com.google.protobuf.C4919x r6) throws java.io.IOException {
                r4 = this;
                r6.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto L37
                int r1 = r5.F()     // Catch: java.lang.Throwable -> L19 com.google.protobuf.L -> L1b
                r2 = 1
                if (r1 == 0) goto L17
                r3 = 10
                if (r1 == r3) goto L1d
                boolean r1 = super.parseUnknownField(r5, r6, r1)     // Catch: java.lang.Throwable -> L19 com.google.protobuf.L -> L1b
                if (r1 != 0) goto L4
            L17:
                r0 = r2
                goto L4
            L19:
                r5 = move-exception
                goto L33
            L1b:
                r5 = move-exception
                goto L2e
            L1d:
                com.google.protobuf.C0 r1 = r4.getCapabilitiesFieldBuilder()     // Catch: java.lang.Throwable -> L19 com.google.protobuf.L -> L1b
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L19 com.google.protobuf.L -> L1b
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L19 com.google.protobuf.L -> L1b
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L19 com.google.protobuf.L -> L1b
                r1 = r1 | r2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L19 com.google.protobuf.L -> L1b
                goto L4
            L2e:
                java.io.IOException r5 = r5.i()     // Catch: java.lang.Throwable -> L19
                throw r5     // Catch: java.lang.Throwable -> L19
            L33:
                r4.onChanged()
                throw r5
            L37:
                r4.onChanged()
                return r4
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder setCapabilities(com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf.Builder r2) {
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

        public com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder setCapabilities(com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r2) {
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

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.PARSER = r0
            return
    }

    private GetVolumeControlCapabilitiesResultMessageProtobuf() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.memoizedIsInitialized = r0
            return
    }

    public /* synthetic */ GetVolumeControlCapabilitiesResultMessageProtobuf(com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private GetVolumeControlCapabilitiesResultMessageProtobuf(com.google.protobuf.I.b<?> r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = -1
            r0.memoizedIsInitialized = r1
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* synthetic */ boolean access$000() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* bridge */ /* synthetic */ void b(com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r0, int r1) {
            r0.bitField0_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void c(com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r0, com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r1) {
            r0.capabilities_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_GetVolumeControlCapabilitiesResultMessageProtobuf_descriptor
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r1) {
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf
            if (r1 != 0) goto Ld
            boolean r4 = super.equals(r5)
            return r4
        Ld:
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r5 = (com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf) r5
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
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L3f
            return r3
        L3f:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf getCapabilities() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r0 = r0.capabilities_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r0 = com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobufOrBuilder getCapabilitiesOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r0 = r0.capabilities_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r0 = com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
            r2 = this;
            int r0 = r2.memoizedSize
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            int r0 = r2.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto L15
            com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r0 = r2.getCapabilities()
            int r0 = com.google.protobuf.AbstractC4896k.o(r1, r0)
            goto L16
        L15:
            r0 = 0
        L16:
            com.google.protobuf.M0 r1 = r2.getUnknownFields()
            int r1 = r1.getSerializedSize()
            int r1 = r1 + r0
            r2.memoizedSize = r1
            return r1
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobufOrBuilder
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
            if (r1 == 0) goto L27
            r1 = 37
            r2 = 1
            r3 = 53
            int r0 = H4.b.a(r0, r1, r2, r3)
            com.apple.android.music.remoteclient.generated.VolumeControlAvailabilityProtobuf r1 = r4.getCapabilities()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L27:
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_GetVolumeControlCapabilitiesResultMessageProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder.class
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
    public com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GetVolumeControlCapabilitiesResultMessageProtobuf$Builder r0 = r0.toBuilder()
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
            com.google.protobuf.M0 r2 = r2.getUnknownFields()
            r2.writeTo(r3)
            return
    }
}
