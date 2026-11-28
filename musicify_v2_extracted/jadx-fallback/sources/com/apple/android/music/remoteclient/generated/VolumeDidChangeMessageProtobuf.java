package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class VolumeDidChangeMessageProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder {
    private static final com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf DEFAULT_INSTANCE = null;
    public static final int ENDPOINTUID_FIELD_NUMBER = 2;
    public static final int OUTPUTDEVICEUID_FIELD_NUMBER = 3;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf> PARSER = null;
    public static final int VOLUME_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private volatile java.lang.Object endpointUID_;
    private byte memoizedIsInitialized;
    private volatile java.lang.Object outputDeviceUID_;
    private float volume_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder {
        private int bitField0_;
        private java.lang.Object endpointUID_;
        private java.lang.Object outputDeviceUID_;
        private float volume_;

        private Builder() {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = ""
                r1.endpointUID_ = r0
                r1.outputDeviceUID_ = r0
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
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r4) {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                float r1 = r3.volume_
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.g(r4, r1)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 2
                if (r2 == 0) goto L19
                java.lang.Object r2 = r3.endpointUID_
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.e(r4, r2)
                r1 = r1 | 2
            L19:
                r0 = r0 & 4
                if (r0 == 0) goto L24
                java.lang.Object r3 = r3.outputDeviceUID_
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.f(r4, r3)
                r1 = r1 | 4
            L24:
                int r3 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.a(r4)
                r3 = r3 | r1
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.d(r4, r3)
                return
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_VolumeDidChangeMessageProtobuf_descriptor
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf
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
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder clear() {
                r1 = this;
                super.clear()
                r0 = 0
                r1.bitField0_ = r0
                r0 = 0
                r1.volume_ = r0
                java.lang.String r0 = ""
                r1.endpointUID_ = r0
                r1.outputDeviceUID_ = r0
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder clearEndpointUID() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getEndpointUID()
                r1.endpointUID_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder clearOutputDeviceUID() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getOutputDeviceUID()
                r1.outputDeviceUID_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder clearVolume() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r0 = 0
                r1.volume_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_VolumeDidChangeMessageProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
        public float getVolume() {
                r0 = this;
                float r0 = r0.volume_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
        public boolean hasVolume() {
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
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_VolumeDidChangeMessageProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r2) {
                r1 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.getDefaultInstance()
                if (r2 != r0) goto L7
                return r1
            L7:
                boolean r0 = r2.hasVolume()
                if (r0 == 0) goto L14
                float r0 = r2.getVolume()
                r1.setVolume(r0)
            L14:
                boolean r0 = r2.hasEndpointUID()
                if (r0 == 0) goto L29
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.b(r2)
                r1.endpointUID_ = r0
                int r0 = r1.bitField0_
                r0 = r0 | 2
                r1.bitField0_ = r0
                r1.onChanged()
            L29:
                boolean r0 = r2.hasOutputDeviceUID()
                if (r0 == 0) goto L3e
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.c(r2)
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
        public com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r2 = (com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf) r2
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r5, com.google.protobuf.C4919x r6) throws java.io.IOException {
                r4 = this;
                r6.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto L54
                int r1 = r5.F()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r2 = 1
                if (r1 == 0) goto L1f
                r3 = 13
                if (r1 == r3) goto L3f
                r3 = 18
                if (r1 == r3) goto L32
                r3 = 26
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
                float r1 = r5.r()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r4.volume_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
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
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder setEndpointUID(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.endpointUID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder setEndpointUIDBytes(com.google.protobuf.AbstractC4890h r1) {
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
        public com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder setOutputDeviceUID(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.outputDeviceUID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder setOutputDeviceUIDBytes(com.google.protobuf.AbstractC4890h r1) {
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
        public com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder setVolume(float r1) {
                r0 = this;
                r0.volume_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.PARSER = r0
            return
    }

    private VolumeDidChangeMessageProtobuf() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.volume_ = r0
            java.lang.String r0 = ""
            r2.endpointUID_ = r0
            r2.outputDeviceUID_ = r0
            r1 = -1
            r2.memoizedIsInitialized = r1
            r2.endpointUID_ = r0
            r2.outputDeviceUID_ = r0
            return
    }

    public /* synthetic */ VolumeDidChangeMessageProtobuf(com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private VolumeDidChangeMessageProtobuf(com.google.protobuf.I.b<?> r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 0
            r0.volume_ = r1
            java.lang.String r1 = ""
            r0.endpointUID_ = r1
            r0.outputDeviceUID_ = r1
            r1 = -1
            r0.memoizedIsInitialized = r1
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object b(com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0) {
            java.lang.Object r0 = r0.endpointUID_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object c(com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0) {
            java.lang.Object r0 = r0.outputDeviceUID_
            return r0
    }

    public static /* bridge */ /* synthetic */ void d(com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0, int r1) {
            r0.bitField0_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void e(com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0, java.lang.Object r1) {
            r0.endpointUID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void f(com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0, java.lang.Object r1) {
            r0.outputDeviceUID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void g(com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0, float r1) {
            r0.volume_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_VolumeDidChangeMessageProtobuf_descriptor
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r1) {
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf
            if (r1 != 0) goto Ld
            boolean r4 = super.equals(r5)
            return r4
        Ld:
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r5 = (com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf) r5
            boolean r1 = r4.hasVolume()
            boolean r2 = r5.hasVolume()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r4.hasVolume()
            if (r1 == 0) goto L34
            float r1 = r4.getVolume()
            int r1 = java.lang.Float.floatToIntBits(r1)
            float r2 = r5.getVolume()
            int r2 = java.lang.Float.floatToIntBits(r2)
            if (r1 == r2) goto L34
            return r3
        L34:
            boolean r1 = r4.hasEndpointUID()
            boolean r2 = r5.hasEndpointUID()
            if (r1 == r2) goto L3f
            return r3
        L3f:
            boolean r1 = r4.hasEndpointUID()
            if (r1 == 0) goto L54
            java.lang.String r1 = r4.getEndpointUID()
            java.lang.String r2 = r5.getEndpointUID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L54
            return r3
        L54:
            boolean r1 = r4.hasOutputDeviceUID()
            boolean r2 = r5.hasOutputDeviceUID()
            if (r1 == r2) goto L5f
            return r3
        L5f:
            boolean r1 = r4.hasOutputDeviceUID()
            if (r1 == 0) goto L74
            java.lang.String r1 = r4.getOutputDeviceUID()
            java.lang.String r2 = r5.getOutputDeviceUID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L74
            return r3
        L74:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L83
            return r3
        L83:
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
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
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.PARSER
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
            int r0 = com.google.protobuf.AbstractC4896k.i(r1)
            goto L12
        L11:
            r0 = 0
        L12:
            int r1 = r3.bitField0_
            r2 = 2
            r1 = r1 & r2
            if (r1 == 0) goto L1f
            java.lang.Object r1 = r3.endpointUID_
            int r1 = com.google.protobuf.I.computeStringSize(r2, r1)
            int r0 = r0 + r1
        L1f:
            int r1 = r3.bitField0_
            r1 = r1 & 4
            if (r1 == 0) goto L2d
            r1 = 3
            java.lang.Object r2 = r3.outputDeviceUID_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r2)
            int r0 = r0 + r1
        L2d:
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

    @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
    public float getVolume() {
            r0 = this;
            float r0 = r0.volume_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder
    public boolean hasVolume() {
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
            boolean r1 = r4.hasVolume()
            r2 = 53
            if (r1 == 0) goto L27
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            float r1 = r4.getVolume()
            int r1 = java.lang.Float.floatToIntBits(r1)
            int r0 = r0 + r1
        L27:
            boolean r1 = r4.hasEndpointUID()
            if (r1 == 0) goto L3d
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getEndpointUID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L3d:
            boolean r1 = r4.hasOutputDeviceUID()
            if (r1 == 0) goto L53
            r1 = 37
            r3 = 3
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_VolumeDidChangeMessageProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder.class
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
    public com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r3) throws java.io.IOException {
            r2 = this;
            int r0 = r2.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            float r0 = r2.volume_
            r3.G(r0, r1)
        Lb:
            int r0 = r2.bitField0_
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L16
            java.lang.Object r0 = r2.endpointUID_
            com.google.protobuf.I.writeString(r3, r1, r0)
        L16:
            int r0 = r2.bitField0_
            r0 = r0 & 4
            if (r0 == 0) goto L22
            r0 = 3
            java.lang.Object r1 = r2.outputDeviceUID_
            com.google.protobuf.I.writeString(r3, r0, r1)
        L22:
            com.google.protobuf.M0 r2 = r2.getUnknownFields()
            r2.writeTo(r3)
            return
    }
}
