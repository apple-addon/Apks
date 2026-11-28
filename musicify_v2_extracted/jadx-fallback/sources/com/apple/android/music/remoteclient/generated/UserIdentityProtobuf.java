package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class UserIdentityProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder {
    private static final com.apple.android.music.remoteclient.generated.UserIdentityProtobuf DEFAULT_INSTANCE = null;
    public static final int DISPLAYNAME_FIELD_NUMBER = 2;
    public static final int IDENTIFIER_FIELD_NUMBER = 1;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.UserIdentityProtobuf> PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 3;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private volatile java.lang.Object displayName_;
    private volatile java.lang.Object identifier_;
    private byte memoizedIsInitialized;
    private int type_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder {
        private int bitField0_;
        private java.lang.Object displayName_;
        private java.lang.Object identifier_;
        private int type_;

        private Builder() {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = ""
                r1.identifier_ = r0
                r1.displayName_ = r0
                r0 = 0
                r1.type_ = r0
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
                r0.displayName_ = r1
                r1 = 0
                r0.type_ = r1
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r4) {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                java.lang.Object r1 = r3.identifier_
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.f(r4, r1)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 2
                if (r2 == 0) goto L19
                java.lang.Object r2 = r3.displayName_
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.e(r4, r2)
                r1 = r1 | 2
            L19:
                r0 = r0 & 4
                if (r0 == 0) goto L24
                int r3 = r3.type_
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.g(r4, r3)
                r1 = r1 | 4
            L24:
                int r3 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.a(r4)
                r3 = r3 | r1
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.d(r4, r3)
                return
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRUserIdentityProto.internal_static_UserIdentityProtobuf_descriptor
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.UserIdentityProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.UserIdentityProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r0 = new com.apple.android.music.remoteclient.generated.UserIdentityProtobuf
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
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder clear() {
                r2 = this;
                super.clear()
                r0 = 0
                r2.bitField0_ = r0
                java.lang.String r1 = ""
                r2.identifier_ = r1
                r2.displayName_ = r1
                r2.type_ = r0
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder clearDisplayName() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getDisplayName()
                r1.displayName_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder clearIdentifier() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getIdentifier()
                r1.identifier_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder clearType() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
                r0 = 0
                r1.type_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.UserIdentityProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRUserIdentityProto.internal_static_UserIdentityProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType getType() {
                r0 = this;
                int r0 = r0.type_
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$UserIdentityType r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$UserIdentityType r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType.BasicIdentity
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
        public boolean hasDisplayName() {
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

        @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
        public boolean hasType() {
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
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRUserIdentityProto.internal_static_UserIdentityProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.UserIdentityProtobuf> r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r2) {
                r1 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.getDefaultInstance()
                if (r2 != r0) goto L7
                return r1
            L7:
                boolean r0 = r2.hasIdentifier()
                if (r0 == 0) goto L1c
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.c(r2)
                r1.identifier_ = r0
                int r0 = r1.bitField0_
                r0 = r0 | 1
                r1.bitField0_ = r0
                r1.onChanged()
            L1c:
                boolean r0 = r2.hasDisplayName()
                if (r0 == 0) goto L31
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.b(r2)
                r1.displayName_ = r0
                int r0 = r1.bitField0_
                r0 = r0 | 2
                r1.bitField0_ = r0
                r1.onChanged()
            L31:
                boolean r0 = r2.hasType()
                if (r0 == 0) goto L3e
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$UserIdentityType r0 = r2.getType()
                r1.setType(r0)
            L3e:
                com.google.protobuf.M0 r2 = r2.getUnknownFields()
                r1.mergeUnknownFields(r2)
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.UserIdentityProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r2 = (com.apple.android.music.remoteclient.generated.UserIdentityProtobuf) r2
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r5, com.google.protobuf.C4919x r6) throws java.io.IOException {
                r4 = this;
                r6.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto L5f
                int r1 = r5.F()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r2 = 1
                if (r1 == 0) goto L1f
                r3 = 10
                if (r1 == r3) goto L4a
                r3 = 18
                if (r1 == r3) goto L3d
                r3 = 24
                if (r1 == r3) goto L25
                boolean r1 = super.parseUnknownField(r5, r6, r1)     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                if (r1 != 0) goto L4
            L1f:
                r0 = r2
                goto L4
            L21:
                r5 = move-exception
                goto L5b
            L23:
                r5 = move-exception
                goto L56
            L25:
                int r1 = r5.o()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$UserIdentityType r2 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType.forNumber(r1)     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                if (r2 != 0) goto L34
                r2 = 3
                r4.mergeUnknownVarintField(r2, r1)     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                goto L4
            L34:
                r4.type_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r1 = r1 | 4
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                goto L4
            L3d:
                com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r4.displayName_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r1 = r1 | 2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                goto L4
            L4a:
                com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r4.identifier_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r1 = r1 | r2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                goto L4
            L56:
                java.io.IOException r5 = r5.i()     // Catch: java.lang.Throwable -> L21
                throw r5     // Catch: java.lang.Throwable -> L21
            L5b:
                r4.onChanged()
                throw r5
            L5f:
                r4.onChanged()
                return r4
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder setDisplayName(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.displayName_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder setDisplayNameBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.displayName_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder setIdentifier(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.identifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder setIdentifierBytes(com.google.protobuf.AbstractC4890h r1) {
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
        public com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder setType(com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType r2) {
                r1 = this;
                r2.getClass()
                int r0 = r1.bitField0_
                r0 = r0 | 4
                r1.bitField0_ = r0
                int r2 = r2.getNumber()
                r1.type_ = r2
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum UserIdentityType extends java.lang.Enum<com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType> implements com.google.protobuf.K.c {
        private static final /* synthetic */ com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType[] $VALUES = null;
        public static final com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType BasicIdentity = null;
        public static final int BasicIdentity_VALUE = 0;
        public static final com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType ResolvableIdentity = null;
        public static final int ResolvableIdentity_VALUE = 1;
        private static final com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType[] VALUES = null;
        private static final com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType> internalValueMap = null;
        private final int value;


        private static /* synthetic */ com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType[] $values() {
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$UserIdentityType r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType.BasicIdentity
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$UserIdentityType r1 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType.ResolvableIdentity
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$UserIdentityType[] r0 = new com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType[]{r0, r1}
                return r0
        }

        static {
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$UserIdentityType r0 = new com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$UserIdentityType
                java.lang.String r1 = "BasicIdentity"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType.BasicIdentity = r0
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$UserIdentityType r0 = new com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$UserIdentityType
                java.lang.String r1 = "ResolvableIdentity"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType.ResolvableIdentity = r0
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$UserIdentityType[] r0 = $values()
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType.$VALUES = r0
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$UserIdentityType$1 r0 = new com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$UserIdentityType$1
                r0.<init>()
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType.internalValueMap = r0
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$UserIdentityType[] r0 = values()
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType.VALUES = r0
                return
        }

        private UserIdentityType(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType forNumber(int r1) {
                if (r1 == 0) goto La
                r0 = 1
                if (r1 == r0) goto L7
                r1 = 0
                return r1
            L7:
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$UserIdentityType r1 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType.ResolvableIdentity
                return r1
            La:
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$UserIdentityType r1 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType.BasicIdentity
                return r1
        }

        public static final com.google.protobuf.C4908q.e getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.getDescriptor()
                java.util.List r0 = r0.r()
                r1 = 0
                java.lang.Object r0 = r0.get(r1)
                com.google.protobuf.q$e r0 = (com.google.protobuf.C4908q.e) r0
                return r0
        }

        public static com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType> internalGetValueMap() {
                com.google.protobuf.K$d<com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$UserIdentityType> r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType.internalValueMap
                return r0
        }

        @java.lang.Deprecated
        public static com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType valueOf(int r0) {
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$UserIdentityType r0 = forNumber(r0)
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType valueOf(com.google.protobuf.C4908q.f r2) {
                com.google.protobuf.q$e r0 = r2.f56416d
                com.google.protobuf.q$e r1 = getDescriptor()
                if (r0 != r1) goto Lf
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$UserIdentityType[] r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType.VALUES
                int r2 = r2.f56413a
                r2 = r0[r2]
                return r2
            Lf:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "EnumValueDescriptor is not for this type."
                r2.<init>(r0)
                throw r2
        }

        public static com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$UserIdentityType> r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$UserIdentityType r1 = (com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType[] values() {
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$UserIdentityType[] r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$UserIdentityType[] r0 = (com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType[]) r0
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
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r0 = new com.apple.android.music.remoteclient.generated.UserIdentityProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.PARSER = r0
            return
    }

    private UserIdentityProtobuf() {
            r3 = this;
            r3.<init>()
            java.lang.String r0 = ""
            r3.identifier_ = r0
            r3.displayName_ = r0
            r1 = 0
            r3.type_ = r1
            r2 = -1
            r3.memoizedIsInitialized = r2
            r3.identifier_ = r0
            r3.displayName_ = r0
            r3.type_ = r1
            return
    }

    public /* synthetic */ UserIdentityProtobuf(com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private UserIdentityProtobuf(com.google.protobuf.I.b<?> r1) {
            r0 = this;
            r0.<init>(r1)
            java.lang.String r1 = ""
            r0.identifier_ = r1
            r0.displayName_ = r1
            r1 = 0
            r0.type_ = r1
            r1 = -1
            r0.memoizedIsInitialized = r1
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object b(com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r0) {
            java.lang.Object r0 = r0.displayName_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object c(com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r0) {
            java.lang.Object r0 = r0.identifier_
            return r0
    }

    public static /* bridge */ /* synthetic */ void d(com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r0, int r1) {
            r0.bitField0_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void e(com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r0, java.lang.Object r1) {
            r0.displayName_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void f(com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r0, java.lang.Object r1) {
            r0.identifier_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void g(com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r0, int r1) {
            r0.type_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.UserIdentityProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRUserIdentityProto.internal_static_UserIdentityProtobuf_descriptor
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r1) {
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.UserIdentityProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.UserIdentityProtobuf> r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r1 = (com.apple.android.music.remoteclient.generated.UserIdentityProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.UserIdentityProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.UserIdentityProtobuf> r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r1 = (com.apple.android.music.remoteclient.generated.UserIdentityProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.UserIdentityProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.UserIdentityProtobuf> r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r1 = (com.apple.android.music.remoteclient.generated.UserIdentityProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.UserIdentityProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.UserIdentityProtobuf> r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r1 = (com.apple.android.music.remoteclient.generated.UserIdentityProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.UserIdentityProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.UserIdentityProtobuf> r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r1 = (com.apple.android.music.remoteclient.generated.UserIdentityProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.UserIdentityProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.UserIdentityProtobuf> r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r1 = (com.apple.android.music.remoteclient.generated.UserIdentityProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.UserIdentityProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.UserIdentityProtobuf> r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r1 = (com.apple.android.music.remoteclient.generated.UserIdentityProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.UserIdentityProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.UserIdentityProtobuf> r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r1 = (com.apple.android.music.remoteclient.generated.UserIdentityProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.UserIdentityProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.UserIdentityProtobuf> r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r1 = (com.apple.android.music.remoteclient.generated.UserIdentityProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.UserIdentityProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.UserIdentityProtobuf> r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r1 = (com.apple.android.music.remoteclient.generated.UserIdentityProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.UserIdentityProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.UserIdentityProtobuf> r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r1 = (com.apple.android.music.remoteclient.generated.UserIdentityProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.UserIdentityProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.UserIdentityProtobuf> r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r1 = (com.apple.android.music.remoteclient.generated.UserIdentityProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.UserIdentityProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.UserIdentityProtobuf> r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.UserIdentityProtobuf
            if (r1 != 0) goto Ld
            boolean r4 = super.equals(r5)
            return r4
        Ld:
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r5 = (com.apple.android.music.remoteclient.generated.UserIdentityProtobuf) r5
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
            boolean r1 = r4.hasDisplayName()
            boolean r2 = r5.hasDisplayName()
            if (r1 == r2) goto L3b
            return r3
        L3b:
            boolean r1 = r4.hasDisplayName()
            if (r1 == 0) goto L50
            java.lang.String r1 = r4.getDisplayName()
            java.lang.String r2 = r5.getDisplayName()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L50
            return r3
        L50:
            boolean r1 = r4.hasType()
            boolean r2 = r5.hasType()
            if (r1 == r2) goto L5b
            return r3
        L5b:
            boolean r1 = r4.hasType()
            if (r1 == 0) goto L68
            int r1 = r4.type_
            int r2 = r5.type_
            if (r1 == r2) goto L68
            return r3
        L68:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L77
            return r3
        L77:
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.UserIdentityProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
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
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.UserIdentityProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.UserIdentityProtobuf> r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.PARSER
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
            java.lang.Object r1 = r3.displayName_
            int r1 = com.google.protobuf.I.computeStringSize(r2, r1)
            int r0 = r0 + r1
        L21:
            int r1 = r3.bitField0_
            r1 = r1 & 4
            if (r1 == 0) goto L2f
            r1 = 3
            int r2 = r3.type_
            int r1 = com.google.protobuf.AbstractC4896k.f(r1, r2)
            int r0 = r0 + r1
        L2f:
            com.google.protobuf.M0 r1 = r3.getUnknownFields()
            int r1 = r1.getSerializedSize()
            int r1 = r1 + r0
            r3.memoizedSize = r1
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType getType() {
            r0 = this;
            int r0 = r0.type_
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$UserIdentityType r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$UserIdentityType r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.UserIdentityType.BasicIdentity
        La:
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
    public boolean hasDisplayName() {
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

    @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.UserIdentityProtobufOrBuilder
    public boolean hasType() {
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
            boolean r1 = r4.hasDisplayName()
            if (r1 == 0) goto L3d
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getDisplayName()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L3d:
            boolean r1 = r4.hasType()
            if (r1 == 0) goto L4d
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r4.type_
            int r0 = r0 + r1
        L4d:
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRUserIdentityProto.internal_static_UserIdentityProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.UserIdentityProtobuf> r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder.class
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
    public com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r0 = new com.apple.android.music.remoteclient.generated.UserIdentityProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf r0 = com.apple.android.music.remoteclient.generated.UserIdentityProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.UserIdentityProtobuf$Builder r0 = r0.toBuilder()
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
            java.lang.Object r0 = r2.displayName_
            com.google.protobuf.I.writeString(r3, r1, r0)
        L16:
            int r0 = r2.bitField0_
            r0 = r0 & 4
            if (r0 == 0) goto L22
            int r0 = r2.type_
            r1 = 3
            r3.H(r1, r0)
        L22:
            com.google.protobuf.M0 r2 = r2.getUnknownFields()
            r2.writeTo(r3)
            return
    }
}
