package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class GetVolumeMutedResultMessageProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobufOrBuilder {
    private static final com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf DEFAULT_INSTANCE = null;
    public static final int ISMUTED_FIELD_NUMBER = 1;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf> PARSER = null;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private boolean isMuted_;
    private byte memoizedIsInitialized;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobufOrBuilder {
        private int bitField0_;
        private boolean isMuted_;

        private Builder() {
                r0 = this;
                r0.<init>()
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
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r3) {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = 1
                r0 = r0 & r1
                if (r0 == 0) goto Lc
                boolean r2 = r2.isMuted_
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.c(r3, r2)
                goto Ld
            Lc:
                r1 = 0
            Ld:
                int r2 = com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.a(r3)
                r2 = r2 | r1
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.b(r3, r2)
                return
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_GetVolumeMutedResultMessageProtobuf_descriptor
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf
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
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder clear() {
                r1 = this;
                super.clear()
                r0 = 0
                r1.bitField0_ = r0
                r1.isMuted_ = r0
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder clearIsMuted() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r0 = 0
                r1.isMuted_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_GetVolumeMutedResultMessageProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobufOrBuilder
        public boolean getIsMuted() {
                r0 = this;
                boolean r0 = r0.isMuted_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobufOrBuilder
        public boolean hasIsMuted() {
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
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_GetVolumeMutedResultMessageProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r2) {
                r1 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.getDefaultInstance()
                if (r2 != r0) goto L7
                return r1
            L7:
                boolean r0 = r2.hasIsMuted()
                if (r0 == 0) goto L14
                boolean r0 = r2.getIsMuted()
                r1.setIsMuted(r0)
            L14:
                com.google.protobuf.M0 r2 = r2.getUnknownFields()
                r1.mergeUnknownFields(r2)
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r2 = (com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf) r2
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r5, com.google.protobuf.C4919x r6) throws java.io.IOException {
                r4 = this;
                r6.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto L32
                int r1 = r5.F()     // Catch: java.lang.Throwable -> L19 com.google.protobuf.L -> L1b
                r2 = 1
                if (r1 == 0) goto L17
                r3 = 8
                if (r1 == r3) goto L1d
                boolean r1 = super.parseUnknownField(r5, r6, r1)     // Catch: java.lang.Throwable -> L19 com.google.protobuf.L -> L1b
                if (r1 != 0) goto L4
            L17:
                r0 = r2
                goto L4
            L19:
                r5 = move-exception
                goto L2e
            L1b:
                r5 = move-exception
                goto L29
            L1d:
                boolean r1 = r5.l()     // Catch: java.lang.Throwable -> L19 com.google.protobuf.L -> L1b
                r4.isMuted_ = r1     // Catch: java.lang.Throwable -> L19 com.google.protobuf.L -> L1b
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L19 com.google.protobuf.L -> L1b
                r1 = r1 | r2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L19 com.google.protobuf.L -> L1b
                goto L4
            L29:
                java.io.IOException r5 = r5.i()     // Catch: java.lang.Throwable -> L19
                throw r5     // Catch: java.lang.Throwable -> L19
            L2e:
                r4.onChanged()
                throw r5
            L32:
                r4.onChanged()
                return r4
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder setIsMuted(boolean r1) {
                r0 = this;
                r0.isMuted_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.PARSER = r0
            return
    }

    private GetVolumeMutedResultMessageProtobuf() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.isMuted_ = r0
            r0 = -1
            r1.memoizedIsInitialized = r0
            return
    }

    public /* synthetic */ GetVolumeMutedResultMessageProtobuf(com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private GetVolumeMutedResultMessageProtobuf(com.google.protobuf.I.b<?> r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 0
            r0.isMuted_ = r1
            r1 = -1
            r0.memoizedIsInitialized = r1
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* bridge */ /* synthetic */ void b(com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r0, int r1) {
            r0.bitField0_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void c(com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r0, boolean r1) {
            r0.isMuted_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_GetVolumeMutedResultMessageProtobuf_descriptor
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r1) {
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf
            if (r1 != 0) goto Ld
            boolean r4 = super.equals(r5)
            return r4
        Ld:
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r5 = (com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf) r5
            boolean r1 = r4.hasIsMuted()
            boolean r2 = r5.hasIsMuted()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r4.hasIsMuted()
            if (r1 == 0) goto L2c
            boolean r1 = r4.getIsMuted()
            boolean r2 = r5.getIsMuted()
            if (r1 == r2) goto L2c
            return r3
        L2c:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L3b
            return r3
        L3b:
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobufOrBuilder
    public boolean getIsMuted() {
            r0 = this;
            boolean r0 = r0.isMuted_
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.PARSER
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
            if (r0 == 0) goto L11
            int r0 = com.google.protobuf.AbstractC4896k.b(r1)
            goto L12
        L11:
            r0 = 0
        L12:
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

    @Override // com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobufOrBuilder
    public boolean hasIsMuted() {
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
            boolean r1 = r4.hasIsMuted()
            if (r1 == 0) goto L27
            r1 = 37
            r2 = 1
            r3 = 53
            int r0 = H4.b.a(r0, r1, r2, r3)
            boolean r1 = r4.getIsMuted()
            int r1 = com.google.protobuf.K.b(r1)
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRVolumeMessageProto.internal_static_GetVolumeMutedResultMessageProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder.class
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
    public com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r3) throws java.io.IOException {
            r2 = this;
            int r0 = r2.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            boolean r0 = r2.isMuted_
            r3.x(r1, r0)
        Lb:
            com.google.protobuf.M0 r2 = r2.getUnknownFields()
            r2.writeTo(r3)
            return
    }
}
