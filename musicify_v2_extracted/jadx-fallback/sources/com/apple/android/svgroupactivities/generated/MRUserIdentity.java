package com.apple.android.svgroupactivities.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MRUserIdentity {
    private static com.google.protobuf.C4908q.h descriptor;
    private static final com.google.protobuf.C4908q.b internal_static_UserIdentityProtobuf_descriptor = null;
    private static final com.google.protobuf.I.f internal_static_UserIdentityProtobuf_fieldAccessorTable = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class UserIdentityProtobuf extends com.google.protobuf.I implements com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder {
        private static final com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf DEFAULT_INSTANCE = null;
        public static final int DISPLAYNAME_FIELD_NUMBER = 2;
        public static final int IDENTIFIER_FIELD_NUMBER = 1;

        @java.lang.Deprecated
        public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf> PARSER = null;
        public static final int TYPE_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private volatile java.lang.Object displayName_;
        private volatile java.lang.Object identifier_;
        private byte memoizedIsInitialized;
        private int type_;


        /* JADX INFO: compiled from: MusicApp */
        public static final class Builder extends com.google.protobuf.I.b<com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder> implements com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder {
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
                    r0.identifier_ = r1
                    r0.displayName_ = r1
                    r1 = 0
                    r0.type_ = r1
                    r0.maybeForceBuilderInitialization()
                    return
            }

            public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                    r0 = this;
                    r0.<init>(r1)
                    return
            }

            public static final com.google.protobuf.C4908q.b getDescriptor() {
                    com.google.protobuf.q$b r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.a()
                    return r0
            }

            private void maybeForceBuilderInitialization() {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.access$000()
                    return
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = (com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf build() {
                    r1 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r1 = r1.buildPartial()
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
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r0 = r0.build()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r0 = r0.build()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf buildPartial() {
                    r4 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r0 = new com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf
                    r0.<init>(r4)
                    int r1 = r4.bitField0_
                    r2 = r1 & 1
                    if (r2 == 0) goto Ld
                    r2 = 1
                    goto Le
                Ld:
                    r2 = 0
                Le:
                    java.lang.Object r3 = r4.identifier_
                    com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.e(r0, r3)
                    r3 = r1 & 2
                    if (r3 == 0) goto L19
                    r2 = r2 | 2
                L19:
                    java.lang.Object r3 = r4.displayName_
                    com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.d(r0, r3)
                    r1 = r1 & 4
                    if (r1 == 0) goto L24
                    r2 = r2 | 4
                L24:
                    int r1 = r4.type_
                    com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.f(r1, r0)
                    com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.c(r2, r0)
                    r4.onBuilt()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 buildPartial() {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r0 = r0.buildPartial()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r0 = r0.buildPartial()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder clear() {
                    r2 = this;
                    super.clear()
                    java.lang.String r0 = ""
                    r2.identifier_ = r0
                    int r1 = r2.bitField0_
                    r2.displayName_ = r0
                    r0 = 0
                    r2.type_ = r0
                    r0 = r1 & (-8)
                    r2.bitField0_ = r0
                    return r2
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.clear()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.clear()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.clear()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.clear()
                    return r0
            }

            public com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder clearDisplayName() {
                    r1 = this;
                    int r0 = r1.bitField0_
                    r0 = r0 & (-3)
                    r1.bitField0_ = r0
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.getDefaultInstance()
                    java.lang.String r0 = r0.getDisplayName()
                    r1.displayName_ = r0
                    r1.onChanged()
                    return r1
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.clearField(r1)
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = (com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.clearField(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.clearField(r1)
                    return r0
            }

            public com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder clearIdentifier() {
                    r1 = this;
                    int r0 = r1.bitField0_
                    r0 = r0 & (-2)
                    r1.bitField0_ = r0
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.getDefaultInstance()
                    java.lang.String r0 = r0.getIdentifier()
                    r1.identifier_ = r0
                    r1.onChanged()
                    return r1
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.clearOneof(r1)
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = (com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.clearOneof(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.clearOneof(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.clearOneof(r1)
                    return r0
            }

            public com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder clearType() {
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
            public com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder clone() {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.clone()
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = (com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf getDefaultInstanceForType() {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.getDefaultInstance()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r0 = r0.getDefaultInstanceForType()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r0 = r0.getDefaultInstanceForType()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public com.google.protobuf.C4908q.b getDescriptorForType() {
                    r0 = this;
                    com.google.protobuf.q$b r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.a()
                    return r0
            }

            @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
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

            @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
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

            @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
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

            @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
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

            @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
            public com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType getType() {
                    r0 = this;
                    int r0 = r0.type_
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$UserIdentityType r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType.valueOf(r0)
                    if (r0 != 0) goto La
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$UserIdentityType r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType.BasicIdentity
                La:
                    return r0
            }

            @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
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

            @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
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

            @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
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
                    com.google.protobuf.I$f r2 = com.apple.android.svgroupactivities.generated.MRUserIdentity.b()
                    java.lang.Class<com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf> r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.class
                    java.lang.Class<com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder> r1 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder.class
                    r2.c(r0, r1)
                    return r2
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                    r0 = this;
                    r0 = 1
                    return r0
            }

            public com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder mergeFrom(com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf r2) {
                    r1 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.getDefaultInstance()
                    if (r2 != r0) goto L7
                    return r1
                L7:
                    boolean r0 = r2.hasIdentifier()
                    if (r0 == 0) goto L1c
                    int r0 = r1.bitField0_
                    r0 = r0 | 1
                    r1.bitField0_ = r0
                    java.lang.Object r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.b(r2)
                    r1.identifier_ = r0
                    r1.onChanged()
                L1c:
                    boolean r0 = r2.hasDisplayName()
                    if (r0 == 0) goto L31
                    int r0 = r1.bitField0_
                    r0 = r0 | 2
                    r1.bitField0_ = r0
                    java.lang.Object r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.a(r2)
                    r1.displayName_ = r0
                    r1.onChanged()
                L31:
                    boolean r0 = r2.hasType()
                    if (r0 == 0) goto L3e
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$UserIdentityType r0 = r2.getType()
                    r1.setType(r0)
                L3e:
                    com.google.protobuf.M0 r2 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.access$100(r2)
                    r1.mergeUnknownFields(r2)
                    r1.onChanged()
                    return r1
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                    r1 = this;
                    boolean r0 = r2 instanceof com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf
                    if (r0 == 0) goto Lb
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r2 = (com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf) r2
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r1 = r1.mergeFrom(r2)
                    return r1
                Lb:
                    super.mergeFrom(r2)
                    return r1
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r3, com.google.protobuf.C4919x r4) throws java.io.IOException {
                    r2 = this;
                    r0 = 0
                    com.google.protobuf.s0<com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf> r1 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.PARSER     // Catch: java.lang.Throwable -> Lf com.google.protobuf.L -> L11
                    java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.L -> L11
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r3 = (com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.L -> L11
                    if (r3 == 0) goto Le
                    r2.mergeFrom(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1d
                L11:
                    r3 = move-exception
                    com.google.protobuf.g0 r4 = r3.f55777a     // Catch: java.lang.Throwable -> Lf
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r4 = (com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf) r4     // Catch: java.lang.Throwable -> Lf
                    java.io.IOException r3 = r3.i()     // Catch: java.lang.Throwable -> L1b
                    throw r3     // Catch: java.lang.Throwable -> L1b
                L1b:
                    r3 = move-exception
                    r0 = r4
                L1d:
                    if (r0 == 0) goto L22
                    r2.mergeFrom(r0)
                L22:
                    throw r3
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.mergeFrom(r1)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.mergeFrom(r1)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public final com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = (com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                    return r0
            }

            public com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder setDisplayName(java.lang.String r2) {
                    r1 = this;
                    r2.getClass()
                    int r0 = r1.bitField0_
                    r0 = r0 | 2
                    r1.bitField0_ = r0
                    r1.displayName_ = r2
                    r1.onChanged()
                    return r1
            }

            public com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder setDisplayNameBytes(com.google.protobuf.AbstractC4890h r2) {
                    r1 = this;
                    r2.getClass()
                    int r0 = r1.bitField0_
                    r0 = r0 | 2
                    r1.bitField0_ = r0
                    r1.displayName_ = r2
                    r1.onChanged()
                    return r1
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.setField(r1, r2)
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = (com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.setField(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.setField(r1, r2)
                    return r0
            }

            public com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder setIdentifier(java.lang.String r2) {
                    r1 = this;
                    r2.getClass()
                    int r0 = r1.bitField0_
                    r0 = r0 | 1
                    r1.bitField0_ = r0
                    r1.identifier_ = r2
                    r1.onChanged()
                    return r1
            }

            public com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder setIdentifierBytes(com.google.protobuf.AbstractC4890h r2) {
                    r1 = this;
                    r2.getClass()
                    int r0 = r1.bitField0_
                    r0 = r0 | 1
                    r1.bitField0_ = r0
                    r1.identifier_ = r2
                    r1.onChanged()
                    return r1
            }

            @Override // com.google.protobuf.I.b
            public com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = (com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                    return r0
            }

            @Override // com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                    return r0
            }

            public com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder setType(com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType r2) {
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
            public final com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = (com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.setUnknownFields(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.setUnknownFields(r1)
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final enum UserIdentityType extends java.lang.Enum<com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType> implements com.google.protobuf.K.c {
            private static final /* synthetic */ com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType[] $VALUES = null;
            public static final com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType BasicIdentity = null;
            public static final int BasicIdentity_VALUE = 0;
            public static final com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType ResolvableIdentity = null;
            public static final int ResolvableIdentity_VALUE = 1;
            private static final com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType[] VALUES = null;
            private static final com.google.protobuf.K.d<com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType> internalValueMap = null;
            private final int value;


            private static /* synthetic */ com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType[] $values() {
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$UserIdentityType r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType.BasicIdentity
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$UserIdentityType r1 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType.ResolvableIdentity
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$UserIdentityType[] r0 = new com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType[]{r0, r1}
                    return r0
            }

            static {
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$UserIdentityType r0 = new com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$UserIdentityType
                    java.lang.String r1 = "BasicIdentity"
                    r2 = 0
                    r0.<init>(r1, r2, r2)
                    com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType.BasicIdentity = r0
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$UserIdentityType r0 = new com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$UserIdentityType
                    java.lang.String r1 = "ResolvableIdentity"
                    r2 = 1
                    r0.<init>(r1, r2, r2)
                    com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType.ResolvableIdentity = r0
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$UserIdentityType[] r0 = $values()
                    com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType.$VALUES = r0
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$UserIdentityType$1 r0 = new com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$UserIdentityType$1
                    r0.<init>()
                    com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType.internalValueMap = r0
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$UserIdentityType[] r0 = values()
                    com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType.VALUES = r0
                    return
            }

            private UserIdentityType(java.lang.String r1, int r2, int r3) {
                    r0 = this;
                    r0.<init>(r1, r2)
                    r0.value = r3
                    return
            }

            public static com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType forNumber(int r1) {
                    if (r1 == 0) goto La
                    r0 = 1
                    if (r1 == r0) goto L7
                    r1 = 0
                    return r1
                L7:
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$UserIdentityType r1 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType.ResolvableIdentity
                    return r1
                La:
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$UserIdentityType r1 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType.BasicIdentity
                    return r1
            }

            public static final com.google.protobuf.C4908q.e getDescriptor() {
                    com.google.protobuf.q$b r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.getDescriptor()
                    java.util.List r0 = r0.r()
                    r1 = 0
                    java.lang.Object r0 = r0.get(r1)
                    com.google.protobuf.q$e r0 = (com.google.protobuf.C4908q.e) r0
                    return r0
            }

            public static com.google.protobuf.K.d<com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType> internalGetValueMap() {
                    com.google.protobuf.K$d<com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$UserIdentityType> r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType.internalValueMap
                    return r0
            }

            @java.lang.Deprecated
            public static com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType valueOf(int r0) {
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$UserIdentityType r0 = forNumber(r0)
                    return r0
            }

            public static com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType valueOf(com.google.protobuf.C4908q.f r2) {
                    com.google.protobuf.q$e r0 = r2.f56416d
                    com.google.protobuf.q$e r1 = getDescriptor()
                    if (r0 != r1) goto Lf
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$UserIdentityType[] r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType.VALUES
                    int r2 = r2.f56413a
                    r2 = r0[r2]
                    return r2
                Lf:
                    java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                    java.lang.String r0 = "EnumValueDescriptor is not for this type."
                    r2.<init>(r0)
                    throw r2
            }

            public static com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType valueOf(java.lang.String r1) {
                    java.lang.Class<com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$UserIdentityType> r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType.class
                    java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$UserIdentityType r1 = (com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType) r1
                    return r1
            }

            public static com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType[] values() {
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$UserIdentityType[] r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType.$VALUES
                    java.lang.Object r0 = r0.clone()
                    com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$UserIdentityType[] r0 = (com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType[]) r0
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
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r0 = new com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf
                r0.<init>()
                com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.DEFAULT_INSTANCE = r0
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$1 r0 = new com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$1
                r0.<init>()
                com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.PARSER = r0
                return
        }

        private UserIdentityProtobuf() {
                r1 = this;
                r1.<init>()
                r0 = -1
                r1.memoizedIsInitialized = r0
                java.lang.String r0 = ""
                r1.identifier_ = r0
                r1.displayName_ = r0
                r0 = 0
                r1.type_ = r0
                return
        }

        public /* synthetic */ UserIdentityProtobuf(com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private UserIdentityProtobuf(com.google.protobuf.I.b<?> r1) {
                r0 = this;
                r0.<init>(r1)
                r1 = -1
                r0.memoizedIsInitialized = r1
                return
        }

        private UserIdentityProtobuf(com.google.protobuf.AbstractC4892i r6, com.google.protobuf.C4919x r7) throws com.google.protobuf.L {
                r5 = this;
                r5.<init>()
                r7.getClass()
                com.google.protobuf.M0 r0 = com.google.protobuf.M0.f55778b
                com.google.protobuf.M0$a r0 = new com.google.protobuf.M0$a
                r0.<init>()
                r1 = 0
            Le:
                if (r1 != 0) goto L77
                int r2 = r6.F()     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2d com.google.protobuf.L -> L2f
                r3 = 1
                if (r2 == 0) goto L29
                r4 = 10
                if (r2 == r4) goto L56
                r4 = 18
                if (r2 == r4) goto L49
                r4 = 24
                if (r2 == r4) goto L31
                boolean r2 = r5.parseUnknownField(r6, r0, r7, r2)     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2d com.google.protobuf.L -> L2f
                if (r2 != 0) goto Le
            L29:
                r1 = r3
                goto Le
            L2b:
                r6 = move-exception
                goto L6d
            L2d:
                r6 = move-exception
                goto L62
            L2f:
                r6 = move-exception
                goto L6a
            L31:
                int r2 = r6.o()     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2d com.google.protobuf.L -> L2f
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$UserIdentityType r3 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType.valueOf(r2)     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2d com.google.protobuf.L -> L2f
                if (r3 != 0) goto L40
                r3 = 3
                r0.h(r3, r2)     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2d com.google.protobuf.L -> L2f
                goto Le
            L40:
                int r3 = r5.bitField0_     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2d com.google.protobuf.L -> L2f
                r3 = r3 | 4
                r5.bitField0_ = r3     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2d com.google.protobuf.L -> L2f
                r5.type_ = r2     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2d com.google.protobuf.L -> L2f
                goto Le
            L49:
                com.google.protobuf.h$h r2 = r6.m()     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2d com.google.protobuf.L -> L2f
                int r3 = r5.bitField0_     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2d com.google.protobuf.L -> L2f
                r3 = r3 | 2
                r5.bitField0_ = r3     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2d com.google.protobuf.L -> L2f
                r5.displayName_ = r2     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2d com.google.protobuf.L -> L2f
                goto Le
            L56:
                com.google.protobuf.h$h r2 = r6.m()     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2d com.google.protobuf.L -> L2f
                int r4 = r5.bitField0_     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2d com.google.protobuf.L -> L2f
                r3 = r3 | r4
                r5.bitField0_ = r3     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2d com.google.protobuf.L -> L2f
                r5.identifier_ = r2     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2d com.google.protobuf.L -> L2f
                goto Le
            L62:
                com.google.protobuf.L r7 = new com.google.protobuf.L     // Catch: java.lang.Throwable -> L2b
                r7.<init>(r6)     // Catch: java.lang.Throwable -> L2b
                r7.f55777a = r5     // Catch: java.lang.Throwable -> L2b
                throw r7     // Catch: java.lang.Throwable -> L2b
            L6a:
                r6.f55777a = r5     // Catch: java.lang.Throwable -> L2b
                throw r6     // Catch: java.lang.Throwable -> L2b
            L6d:
                com.google.protobuf.M0 r7 = r0.a()
                r5.unknownFields = r7
                r5.makeExtensionsImmutable()
                throw r6
            L77:
                com.google.protobuf.M0 r6 = r0.a()
                r5.unknownFields = r6
                r5.makeExtensionsImmutable()
                return
        }

        public /* synthetic */ UserIdentityProtobuf(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static /* bridge */ /* synthetic */ java.lang.Object a(com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf r0) {
                java.lang.Object r0 = r0.displayName_
                return r0
        }

        public static /* synthetic */ boolean access$000() {
                boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
                return r0
        }

        public static /* synthetic */ com.google.protobuf.M0 access$100(com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf r0) {
                com.google.protobuf.M0 r0 = r0.unknownFields
                return r0
        }

        public static /* bridge */ /* synthetic */ java.lang.Object b(com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf r0) {
                java.lang.Object r0 = r0.identifier_
                return r0
        }

        public static /* bridge */ /* synthetic */ void c(int r0, com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf r1) {
                r1.bitField0_ = r0
                return
        }

        public static /* bridge */ /* synthetic */ void d(com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf r0, java.lang.Object r1) {
                r0.displayName_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void e(com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf r0, java.lang.Object r1) {
                r0.identifier_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void f(int r0, com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf r1) {
                r1.type_ = r0
                return
        }

        public static com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf getDefaultInstance() {
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.DEFAULT_INSTANCE
                return r0
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.a()
                return r0
        }

        public static com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder newBuilder() {
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.DEFAULT_INSTANCE
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.toBuilder()
                return r0
        }

        public static com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder newBuilder(com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf r1) {
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.DEFAULT_INSTANCE
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.toBuilder()
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r1 = r0.mergeFrom(r1)
                return r1
        }

        public static com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf> r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r1 = (com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf) r1
                return r1
        }

        public static com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf> r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r1 = (com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf) r1
                return r1
        }

        public static com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf> r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.PARSER
                java.lang.Object r1 = r0.parseFrom(r1)
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r1 = (com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf) r1
                return r1
        }

        public static com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf> r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.PARSER
                java.lang.Object r1 = r0.parseFrom(r1, r2)
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r1 = (com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf) r1
                return r1
        }

        public static com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf> r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r1 = (com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf) r1
                return r1
        }

        public static com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf> r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r1 = (com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf) r1
                return r1
        }

        public static com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf> r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r1 = (com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf) r1
                return r1
        }

        public static com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf> r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r1 = (com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf) r1
                return r1
        }

        public static com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf> r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.PARSER
                java.lang.Object r1 = r0.parseFrom(r1)
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r1 = (com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf) r1
                return r1
        }

        public static com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf> r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.PARSER
                java.lang.Object r1 = r0.parseFrom(r1, r2)
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r1 = (com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf) r1
                return r1
        }

        public static com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf> r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.PARSER
                java.lang.Object r1 = r0.parseFrom(r1)
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r1 = (com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf) r1
                return r1
        }

        public static com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf> r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.PARSER
                java.lang.Object r1 = r0.parseFrom(r1, r2)
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r1 = (com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf) r1
                return r1
        }

        public static com.google.protobuf.InterfaceC4912s0<com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf> parser() {
                com.google.protobuf.s0<com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf> r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.PARSER
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a
        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r5 != r4) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf
                if (r1 != 0) goto Ld
                boolean r4 = super.equals(r5)
                return r4
            Ld:
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r5 = (com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf) r5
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
                com.google.protobuf.M0 r4 = r4.unknownFields
                com.google.protobuf.M0 r5 = r5.unknownFields
                boolean r4 = r4.equals(r5)
                if (r4 != 0) goto L73
                return r3
            L73:
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.DEFAULT_INSTANCE
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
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

        @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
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

        @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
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

        @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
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
        public com.google.protobuf.InterfaceC4912s0<com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf> getParserForType() {
                r0 = this;
                com.google.protobuf.s0<com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf> r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.PARSER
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
                com.google.protobuf.M0 r1 = r3.unknownFields
                int r1 = r1.getSerializedSize()
                int r1 = r1 + r0
                r3.memoizedSize = r1
                return r1
        }

        @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
        public com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType getType() {
                r0 = this;
                int r0 = r0.type_
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$UserIdentityType r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType.valueOf(r0)
                if (r0 != 0) goto La
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$UserIdentityType r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType.BasicIdentity
            La:
                return r0
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final com.google.protobuf.M0 getUnknownFields() {
                r0 = this;
                com.google.protobuf.M0 r0 = r0.unknownFields
                return r0
        }

        @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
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

        @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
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

        @Override // com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobufOrBuilder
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
                com.google.protobuf.M0 r1 = r4.unknownFields
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                r4.memoizedHashCode = r1
                return r1
        }

        @Override // com.google.protobuf.I
        public com.google.protobuf.I.f internalGetFieldAccessorTable() {
                r2 = this;
                com.google.protobuf.I$f r2 = com.apple.android.svgroupactivities.generated.MRUserIdentity.b()
                java.lang.Class<com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf> r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.class
                java.lang.Class<com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder> r1 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder.class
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
        public com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder newBuilderForType() {
                r0 = this;
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = newBuilder()
                return r0
        }

        @Override // com.google.protobuf.I
        public com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
                r1 = this;
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r1 = new com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder
                r0 = 0
                r1.<init>(r2, r0)
                return r1
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
                r0 = this;
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.newBuilderForType()
                return r0
        }

        @Override // com.google.protobuf.I
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
                r0 = this;
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.newBuilderForType(r1)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
                r0 = this;
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.newBuilderForType()
                return r0
        }

        @Override // com.google.protobuf.I
        public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
                r0 = this;
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r0 = new com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf
                r0.<init>()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.Builder toBuilder() {
                r2 = this;
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.DEFAULT_INSTANCE
                r1 = 0
                if (r2 != r0) goto Lb
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r2 = new com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder
                r2.<init>(r1)
                return r2
            Lb:
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = new com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder
                r0.<init>(r1)
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r2 = r0.mergeFrom(r2)
                return r2
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
                r0 = this;
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.toBuilder()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
                r0 = this;
                com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$Builder r0 = r0.toBuilder()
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
                com.google.protobuf.M0 r2 = r2.unknownFields
                r2.writeTo(r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface UserIdentityProtobufOrBuilder extends com.google.protobuf.InterfaceC4895j0 {
        /* synthetic */ java.util.List findInitializationErrors();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ java.util.Map getAllFields();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.C4908q.b getDescriptorForType();

        java.lang.String getDisplayName();

        com.google.protobuf.AbstractC4890h getDisplayNameBytes();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ java.lang.Object getField(com.google.protobuf.C4908q.g r1);

        java.lang.String getIdentifier();

        com.google.protobuf.AbstractC4890h getIdentifierBytes();

        /* synthetic */ java.lang.String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.C4908q.g getOneofFieldDescriptor(com.google.protobuf.C4908q.k r1);

        /* synthetic */ java.lang.Object getRepeatedField(com.google.protobuf.C4908q.g r1, int r2);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.C4908q.g r1);

        com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType getType();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.M0 getUnknownFields();

        boolean hasDisplayName();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ boolean hasField(com.google.protobuf.C4908q.g r1);

        boolean hasIdentifier();

        /* synthetic */ boolean hasOneof(com.google.protobuf.C4908q.k r1);

        boolean hasType();

        @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    static {
            java.lang.String r0 = "\n\u0014MRUserIdentity.proto\"´\u0001\n\u0014UserIdentityProtobuf\u0012\u0012\n\nidentifier\u0018\u0001 \u0001(\t\u0012\u0013\n\u000bdisplayName\u0018\u0002 \u0001(\t\u00124\n\u0004type\u0018\u0003 \u0001(\u000e2&.UserIdentityProtobuf.UserIdentityType\"=\n\u0010UserIdentityType\u0012\u0011\n\rBasicIdentity\u0010\u0000\u0012\u0016\n\u0012ResolvableIdentity\u0010\u0001B/\n-com.apple.android.svgroupactivities.generated"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r1 = 0
            com.google.protobuf.q$h[] r2 = new com.google.protobuf.C4908q.h[r1]
            com.google.protobuf.q$h r0 = com.google.protobuf.C4908q.h.s(r0, r2)
            com.apple.android.svgroupactivities.generated.MRUserIdentity.descriptor = r0
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.svgroupactivities.generated.MRUserIdentity.internal_static_UserIdentityProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r2 = "DisplayName"
            java.lang.String r3 = "Type"
            java.lang.String r4 = "Identifier"
            java.lang.String[] r2 = new java.lang.String[]{r4, r2, r3}
            r1.<init>(r0, r2)
            com.apple.android.svgroupactivities.generated.MRUserIdentity.internal_static_UserIdentityProtobuf_fieldAccessorTable = r1
            return
    }

    private MRUserIdentity() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* bridge */ /* synthetic */ com.google.protobuf.C4908q.b a() {
            com.google.protobuf.q$b r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.internal_static_UserIdentityProtobuf_descriptor
            return r0
    }

    public static /* bridge */ /* synthetic */ com.google.protobuf.I.f b() {
            com.google.protobuf.I$f r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.internal_static_UserIdentityProtobuf_fieldAccessorTable
            return r0
    }

    public static com.google.protobuf.C4908q.h getDescriptor() {
            com.google.protobuf.q$h r0 = com.apple.android.svgroupactivities.generated.MRUserIdentity.descriptor
            return r0
    }

    public static void registerAllExtensions(com.google.protobuf.C4917v r0) {
            registerAllExtensions(r0)
            return
    }

    public static void registerAllExtensions(com.google.protobuf.C4919x r0) {
            return
    }
}
