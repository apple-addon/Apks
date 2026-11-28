package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class ErrorProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder {
    public static final int CODE_FIELD_NUMBER = 2;
    private static final com.apple.android.music.remoteclient.generated.ErrorProtobuf DEFAULT_INSTANCE = null;
    public static final int DOMAIN_FIELD_NUMBER = 1;
    public static final int LOCALIZEDDESCRIPTION_FIELD_NUMBER = 3;
    public static final int LOCALIZEDFAILUREREASON_FIELD_NUMBER = 4;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.ErrorProtobuf> PARSER = null;
    public static final int UNDERLYINGERRORS_FIELD_NUMBER = 5;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private int code_;
    private volatile java.lang.Object domain_;
    private volatile java.lang.Object localizedDescription_;
    private volatile java.lang.Object localizedFailureReason_;
    private byte memoizedIsInitialized;
    private java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> underlyingErrors_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder {
        private int bitField0_;
        private int code_;
        private java.lang.Object domain_;
        private java.lang.Object localizedDescription_;
        private java.lang.Object localizedFailureReason_;
        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> underlyingErrorsBuilder_;
        private java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> underlyingErrors_;

        private Builder() {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = ""
                r1.domain_ = r0
                r1.localizedDescription_ = r0
                r1.localizedFailureReason_ = r0
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.underlyingErrors_ = r0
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
                r0.domain_ = r1
                r0.localizedDescription_ = r1
                r0.localizedFailureReason_ = r1
                java.util.List r1 = java.util.Collections.EMPTY_LIST
                r0.underlyingErrors_ = r1
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.ErrorProtobuf r4) {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                java.lang.Object r1 = r3.domain_
                com.apple.android.music.remoteclient.generated.ErrorProtobuf.h(r4, r1)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 2
                if (r2 == 0) goto L19
                int r2 = r3.code_
                com.apple.android.music.remoteclient.generated.ErrorProtobuf.g(r2, r4)
                r1 = r1 | 2
            L19:
                r2 = r0 & 4
                if (r2 == 0) goto L24
                java.lang.Object r2 = r3.localizedDescription_
                com.apple.android.music.remoteclient.generated.ErrorProtobuf.i(r4, r2)
                r1 = r1 | 4
            L24:
                r0 = r0 & 8
                if (r0 == 0) goto L2f
                java.lang.Object r3 = r3.localizedFailureReason_
                com.apple.android.music.remoteclient.generated.ErrorProtobuf.j(r4, r3)
                r1 = r1 | 8
            L2f:
                int r3 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.a(r4)
                r3 = r3 | r1
                com.apple.android.music.remoteclient.generated.ErrorProtobuf.f(r3, r4)
                return
        }

        private void buildPartialRepeatedFields(com.apple.android.music.remoteclient.generated.ErrorProtobuf r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r1.underlyingErrorsBuilder_
                if (r0 != 0) goto L1e
                int r0 = r1.bitField0_
                r0 = r0 & 16
                if (r0 == 0) goto L18
                java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = r1.underlyingErrors_
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                r1.underlyingErrors_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-17)
                r1.bitField0_ = r0
            L18:
                java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r1 = r1.underlyingErrors_
                com.apple.android.music.remoteclient.generated.ErrorProtobuf.k(r2, r1)
                return
            L1e:
                java.util.List r1 = r0.g()
                com.apple.android.music.remoteclient.generated.ErrorProtobuf.k(r2, r1)
                return
        }

        private void ensureUnderlyingErrorsIsMutable() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & 16
                if (r0 != 0) goto L15
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r1 = r2.underlyingErrors_
                r0.<init>(r1)
                r2.underlyingErrors_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 16
                r2.bitField0_ = r0
            L15:
                return
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRErrorProto.internal_static_ErrorProtobuf_descriptor
                return r0
        }

        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> getUnderlyingErrorsFieldBuilder() {
                r5 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r5.underlyingErrorsBuilder_
                if (r0 != 0) goto L21
                com.google.protobuf.z0 r0 = new com.google.protobuf.z0
                java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r1 = r5.underlyingErrors_
                int r2 = r5.bitField0_
                r2 = r2 & 16
                if (r2 == 0) goto L10
                r2 = 1
                goto L11
            L10:
                r2 = 0
            L11:
                com.google.protobuf.I$c r3 = r5.getParentForChildren()
                boolean r4 = r5.isClean()
                r0.<init>(r1, r2, r3, r4)
                r5.underlyingErrorsBuilder_ = r0
                r0 = 0
                r5.underlyingErrors_ = r0
            L21:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r5 = r5.underlyingErrorsBuilder_
                return r5
        }

        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder addAllUnderlyingErrors(java.lang.Iterable<? extends com.apple.android.music.remoteclient.generated.ErrorProtobuf> r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r1.underlyingErrorsBuilder_
                if (r0 != 0) goto L10
                r1.ensureUnderlyingErrorsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = r1.underlyingErrors_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
            L10:
                r0.b(r2)
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder addUnderlyingErrors(int r2, com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r1.underlyingErrorsBuilder_
                if (r0 != 0) goto L14
                r1.ensureUnderlyingErrorsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = r1.underlyingErrors_
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r3 = r3.build()
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r3 = r3.build()
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder addUnderlyingErrors(int r2, com.apple.android.music.remoteclient.generated.ErrorProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r1.underlyingErrorsBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureUnderlyingErrorsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = r1.underlyingErrors_
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder addUnderlyingErrors(com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r1.underlyingErrorsBuilder_
                if (r0 != 0) goto L14
                r1.ensureUnderlyingErrorsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = r1.underlyingErrors_
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r2 = r2.build()
                r0.add(r2)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r2 = r2.build()
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder addUnderlyingErrors(com.apple.android.music.remoteclient.generated.ErrorProtobuf r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r1.underlyingErrorsBuilder_
                if (r0 != 0) goto L13
                r2.getClass()
                r1.ensureUnderlyingErrorsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = r1.underlyingErrors_
                r0.add(r2)
                r1.onChanged()
                return r1
            L13:
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder addUnderlyingErrorsBuilder() {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getUnderlyingErrorsFieldBuilder()
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.d(r0)
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder addUnderlyingErrorsBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getUnderlyingErrorsFieldBuilder()
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.c(r2, r0)
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder) r1
                return r1
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.ErrorProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.ErrorProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = new com.apple.android.music.remoteclient.generated.ErrorProtobuf
                r0.<init>(r2)
                r2.buildPartialRepeatedFields(r0)
                int r1 = r2.bitField0_
                if (r1 == 0) goto Lf
                r2.buildPartial0(r0)
            Lf:
                r2.onBuilt()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder clear() {
                r2 = this;
                super.clear()
                r0 = 0
                r2.bitField0_ = r0
                java.lang.String r1 = ""
                r2.domain_ = r1
                r2.code_ = r0
                r2.localizedDescription_ = r1
                r2.localizedFailureReason_ = r1
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r2.underlyingErrorsBuilder_
                if (r0 != 0) goto L19
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r2.underlyingErrors_ = r0
                goto L1f
            L19:
                r1 = 0
                r2.underlyingErrors_ = r1
                r0.h()
            L1f:
                int r0 = r2.bitField0_
                r0 = r0 & (-17)
                r2.bitField0_ = r0
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder clearCode() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
                r0 = 0
                r1.code_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder clearDomain() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getDomain()
                r1.domain_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder clearLocalizedDescription() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getLocalizedDescription()
                r1.localizedDescription_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder clearLocalizedFailureReason() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getLocalizedFailureReason()
                r1.localizedFailureReason_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-9)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder clearUnderlyingErrors() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r1.underlyingErrorsBuilder_
                if (r0 != 0) goto L12
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.underlyingErrors_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-17)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
            L12:
                r0.h()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public int getCode() {
                r0 = this;
                int r0 = r0.code_
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.ErrorProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRErrorProto.internal_static_ErrorProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public java.lang.String getDomain() {
                r2 = this;
                java.lang.Object r0 = r2.domain_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.domain_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getDomainBytes() {
                r2 = this;
                java.lang.Object r0 = r2.domain_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.domain_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public java.lang.String getLocalizedDescription() {
                r2 = this;
                java.lang.Object r0 = r2.localizedDescription_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.localizedDescription_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getLocalizedDescriptionBytes() {
                r2 = this;
                java.lang.Object r0 = r2.localizedDescription_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.localizedDescription_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public java.lang.String getLocalizedFailureReason() {
                r2 = this;
                java.lang.Object r0 = r2.localizedFailureReason_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.localizedFailureReason_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getLocalizedFailureReasonBytes() {
                r2 = this;
                java.lang.Object r0 = r2.localizedFailureReason_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.localizedFailureReason_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.ErrorProtobuf getUnderlyingErrors(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r1.underlyingErrorsBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r1 = r1.underlyingErrors_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf) r1
                return r1
            Ld:
                r1 = 0
                com.google.protobuf.a r1 = r0.m(r2, r1)
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder getUnderlyingErrorsBuilder(int r1) {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getUnderlyingErrorsFieldBuilder()
                com.google.protobuf.a$a r0 = r0.k(r1)
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder) r0
                return r0
        }

        public java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder> getUnderlyingErrorsBuilderList() {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getUnderlyingErrorsFieldBuilder()
                com.google.protobuf.z0$a r0 = r0.l()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public int getUnderlyingErrorsCount() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r1.underlyingErrorsBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r1 = r1.underlyingErrors_
                int r1 = r1.size()
                return r1
            Lb:
                java.util.List<MType extends com.google.protobuf.a> r1 = r0.f56488b
                int r1 = r1.size()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> getUnderlyingErrorsList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r1.underlyingErrorsBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r1 = r1.underlyingErrors_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
            Lb:
                com.google.protobuf.z0$b r1 = r0.n()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder getUnderlyingErrorsOrBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r1.underlyingErrorsBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r1 = r1.underlyingErrors_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder) r1
                return r1
            Ld:
                com.google.protobuf.j0 r1 = r0.o(r2)
                com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public java.util.List<? extends com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> getUnderlyingErrorsOrBuilderList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r1.underlyingErrorsBuilder_
                if (r0 == 0) goto L9
                com.google.protobuf.z0$c r1 = r0.p()
                return r1
            L9:
                java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r1 = r1.underlyingErrors_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public boolean hasCode() {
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

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public boolean hasDomain() {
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

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public boolean hasLocalizedDescription() {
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

        @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
        public boolean hasLocalizedFailureReason() {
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

        @Override // com.google.protobuf.I.b
        public com.google.protobuf.I.f internalGetFieldAccessorTable() {
                r2 = this;
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRErrorProto.internal_static_ErrorProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.ErrorProtobuf r3) {
                r2 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.getDefaultInstance()
                if (r3 != r0) goto L7
                return r2
            L7:
                boolean r0 = r3.hasDomain()
                if (r0 == 0) goto L1c
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.b(r3)
                r2.domain_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 1
                r2.bitField0_ = r0
                r2.onChanged()
            L1c:
                boolean r0 = r3.hasCode()
                if (r0 == 0) goto L29
                int r0 = r3.getCode()
                r2.setCode(r0)
            L29:
                boolean r0 = r3.hasLocalizedDescription()
                if (r0 == 0) goto L3e
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.c(r3)
                r2.localizedDescription_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 4
                r2.bitField0_ = r0
                r2.onChanged()
            L3e:
                boolean r0 = r3.hasLocalizedFailureReason()
                if (r0 == 0) goto L53
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.d(r3)
                r2.localizedFailureReason_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 8
                r2.bitField0_ = r0
                r2.onChanged()
            L53:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r2.underlyingErrorsBuilder_
                if (r0 != 0) goto L86
                java.util.List r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.e(r3)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto Lc3
                java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = r2.underlyingErrors_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L76
                java.util.List r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.e(r3)
                r2.underlyingErrors_ = r0
                int r0 = r2.bitField0_
                r0 = r0 & (-17)
                r2.bitField0_ = r0
                goto L82
            L76:
                r2.ensureUnderlyingErrorsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = r2.underlyingErrors_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.e(r3)
                r0.addAll(r1)
            L82:
                r2.onChanged()
                goto Lc3
            L86:
                java.util.List r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.e(r3)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto Lc3
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r2.underlyingErrorsBuilder_
                java.util.List<MType extends com.google.protobuf.a> r0 = r0.f56488b
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto Lba
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r2.underlyingErrorsBuilder_
                r1 = 0
                r0.f56487a = r1
                r2.underlyingErrorsBuilder_ = r1
                java.util.List r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.e(r3)
                r2.underlyingErrors_ = r0
                int r0 = r2.bitField0_
                r0 = r0 & (-17)
                r2.bitField0_ = r0
                boolean r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.access$000()
                if (r0 == 0) goto Lb7
                com.google.protobuf.z0 r1 = r2.getUnderlyingErrorsFieldBuilder()
            Lb7:
                r2.underlyingErrorsBuilder_ = r1
                goto Lc3
            Lba:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r2.underlyingErrorsBuilder_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.e(r3)
                r0.b(r1)
            Lc3:
                com.google.protobuf.M0 r3 = r3.getUnknownFields()
                r2.mergeUnknownFields(r3)
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.ErrorProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r2 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf) r2
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r5, com.google.protobuf.C4919x r6) throws java.io.IOException {
                r4 = this;
                r6.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto L82
                int r1 = r5.F()     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                r2 = 1
                if (r1 == 0) goto L27
                r3 = 10
                if (r1 == r3) goto L6d
                r3 = 16
                if (r1 == r3) goto L60
                r3 = 26
                if (r1 == r3) goto L53
                r3 = 34
                if (r1 == r3) goto L46
                r3 = 42
                if (r1 == r3) goto L2d
                boolean r1 = super.parseUnknownField(r5, r6, r1)     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                if (r1 != 0) goto L4
            L27:
                r0 = r2
                goto L4
            L29:
                r5 = move-exception
                goto L7e
            L2b:
                r5 = move-exception
                goto L79
            L2d:
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r1 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.PARSER     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                com.google.protobuf.g0 r1 = r5.v(r1, r6)     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf) r1     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r2 = r4.underlyingErrorsBuilder_     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                if (r2 != 0) goto L42
                r4.ensureUnderlyingErrorsIsMutable()     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r2 = r4.underlyingErrors_     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                r2.add(r1)     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                goto L4
            L42:
                r2.f(r1)     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                goto L4
            L46:
                com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                r4.localizedFailureReason_ = r1     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                r1 = r1 | 8
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                goto L4
            L53:
                com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                r4.localizedDescription_ = r1     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                r1 = r1 | 4
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                goto L4
            L60:
                int r1 = r5.t()     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                r4.code_ = r1     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                r1 = r1 | 2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                goto L4
            L6d:
                com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                r4.domain_ = r1     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                r1 = r1 | r2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                goto L4
            L79:
                java.io.IOException r5 = r5.i()     // Catch: java.lang.Throwable -> L29
                throw r5     // Catch: java.lang.Throwable -> L29
            L7e:
                r4.onChanged()
                throw r5
            L82:
                r4.onChanged()
                return r4
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder removeUnderlyingErrors(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r1.underlyingErrorsBuilder_
                if (r0 != 0) goto L10
                r1.ensureUnderlyingErrorsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = r1.underlyingErrors_
                r0.remove(r2)
                r1.onChanged()
                return r1
            L10:
                r0.s(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder setCode(int r1) {
                r0 = this;
                r0.code_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder setDomain(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.domain_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder setDomainBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.domain_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder setLocalizedDescription(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.localizedDescription_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder setLocalizedDescriptionBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.localizedDescription_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder setLocalizedFailureReason(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.localizedFailureReason_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder setLocalizedFailureReasonBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.localizedFailureReason_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder setUnderlyingErrors(int r2, com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r1.underlyingErrorsBuilder_
                if (r0 != 0) goto L14
                r1.ensureUnderlyingErrorsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = r1.underlyingErrors_
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r3 = r3.build()
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r3 = r3.build()
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder setUnderlyingErrors(int r2, com.apple.android.music.remoteclient.generated.ErrorProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r1.underlyingErrorsBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureUnderlyingErrorsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = r1.underlyingErrors_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.t(r2, r3)
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = new com.apple.android.music.remoteclient.generated.ErrorProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.ErrorProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.ErrorProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.ErrorProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.ErrorProtobuf.PARSER = r0
            return
    }

    private ErrorProtobuf() {
            r2 = this;
            r2.<init>()
            java.lang.String r0 = ""
            r2.domain_ = r0
            r1 = 0
            r2.code_ = r1
            r2.localizedDescription_ = r0
            r2.localizedFailureReason_ = r0
            r1 = -1
            r2.memoizedIsInitialized = r1
            r2.domain_ = r0
            r2.localizedDescription_ = r0
            r2.localizedFailureReason_ = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r2.underlyingErrors_ = r0
            return
    }

    public /* synthetic */ ErrorProtobuf(com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private ErrorProtobuf(com.google.protobuf.I.b<?> r2) {
            r1 = this;
            r1.<init>(r2)
            java.lang.String r2 = ""
            r1.domain_ = r2
            r0 = 0
            r1.code_ = r0
            r1.localizedDescription_ = r2
            r1.localizedFailureReason_ = r2
            r2 = -1
            r1.memoizedIsInitialized = r2
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.ErrorProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* synthetic */ boolean access$000() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object b(com.apple.android.music.remoteclient.generated.ErrorProtobuf r0) {
            java.lang.Object r0 = r0.domain_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object c(com.apple.android.music.remoteclient.generated.ErrorProtobuf r0) {
            java.lang.Object r0 = r0.localizedDescription_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object d(com.apple.android.music.remoteclient.generated.ErrorProtobuf r0) {
            java.lang.Object r0 = r0.localizedFailureReason_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.util.List e(com.apple.android.music.remoteclient.generated.ErrorProtobuf r0) {
            java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = r0.underlyingErrors_
            return r0
    }

    public static /* bridge */ /* synthetic */ void f(int r0, com.apple.android.music.remoteclient.generated.ErrorProtobuf r1) {
            r1.bitField0_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void g(int r0, com.apple.android.music.remoteclient.generated.ErrorProtobuf r1) {
            r1.code_ = r0
            return
    }

    public static com.apple.android.music.remoteclient.generated.ErrorProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRErrorProto.internal_static_ErrorProtobuf_descriptor
            return r0
    }

    public static /* bridge */ /* synthetic */ void h(com.apple.android.music.remoteclient.generated.ErrorProtobuf r0, java.lang.Object r1) {
            r0.domain_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void i(com.apple.android.music.remoteclient.generated.ErrorProtobuf r0, java.lang.Object r1) {
            r0.localizedDescription_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void j(com.apple.android.music.remoteclient.generated.ErrorProtobuf r0, java.lang.Object r1) {
            r0.localizedFailureReason_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void k(com.apple.android.music.remoteclient.generated.ErrorProtobuf r0, java.util.List r1) {
            r0.underlyingErrors_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.ErrorProtobuf r1) {
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ErrorProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ErrorProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ErrorProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ErrorProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ErrorProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ErrorProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ErrorProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ErrorProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ErrorProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ErrorProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ErrorProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ErrorProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.ErrorProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.ErrorProtobuf
            if (r1 != 0) goto Ld
            boolean r4 = super.equals(r5)
            return r4
        Ld:
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r5 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf) r5
            boolean r1 = r4.hasDomain()
            boolean r2 = r5.hasDomain()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r4.hasDomain()
            if (r1 == 0) goto L30
            java.lang.String r1 = r4.getDomain()
            java.lang.String r2 = r5.getDomain()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L30
            return r3
        L30:
            boolean r1 = r4.hasCode()
            boolean r2 = r5.hasCode()
            if (r1 == r2) goto L3b
            return r3
        L3b:
            boolean r1 = r4.hasCode()
            if (r1 == 0) goto L4c
            int r1 = r4.getCode()
            int r2 = r5.getCode()
            if (r1 == r2) goto L4c
            return r3
        L4c:
            boolean r1 = r4.hasLocalizedDescription()
            boolean r2 = r5.hasLocalizedDescription()
            if (r1 == r2) goto L57
            return r3
        L57:
            boolean r1 = r4.hasLocalizedDescription()
            if (r1 == 0) goto L6c
            java.lang.String r1 = r4.getLocalizedDescription()
            java.lang.String r2 = r5.getLocalizedDescription()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L6c
            return r3
        L6c:
            boolean r1 = r4.hasLocalizedFailureReason()
            boolean r2 = r5.hasLocalizedFailureReason()
            if (r1 == r2) goto L77
            return r3
        L77:
            boolean r1 = r4.hasLocalizedFailureReason()
            if (r1 == 0) goto L8c
            java.lang.String r1 = r4.getLocalizedFailureReason()
            java.lang.String r2 = r5.getLocalizedFailureReason()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L8c
            return r3
        L8c:
            java.util.List r1 = r4.getUnderlyingErrorsList()
            java.util.List r2 = r5.getUnderlyingErrorsList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L9b
            return r3
        L9b:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto Laa
            return r3
        Laa:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public int getCode() {
            r0 = this;
            int r0 = r0.code_
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.ErrorProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public java.lang.String getDomain() {
            r2 = this;
            java.lang.Object r0 = r2.domain_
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
            r2.domain_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getDomainBytes() {
            r2 = this;
            java.lang.Object r0 = r2.domain_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.domain_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public java.lang.String getLocalizedDescription() {
            r2 = this;
            java.lang.Object r0 = r2.localizedDescription_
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
            r2.localizedDescription_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getLocalizedDescriptionBytes() {
            r2 = this;
            java.lang.Object r0 = r2.localizedDescription_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.localizedDescription_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public java.lang.String getLocalizedFailureReason() {
            r2 = this;
            java.lang.Object r0 = r2.localizedFailureReason_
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
            r2.localizedFailureReason_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getLocalizedFailureReasonBytes() {
            r2 = this;
            java.lang.Object r0 = r2.localizedFailureReason_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.localizedFailureReason_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.ErrorProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
            r5 = this;
            int r0 = r5.memoizedSize
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            int r0 = r5.bitField0_
            r1 = 1
            r0 = r0 & r1
            r2 = 0
            if (r0 == 0) goto L14
            java.lang.Object r0 = r5.domain_
            int r0 = com.google.protobuf.I.computeStringSize(r1, r0)
            goto L15
        L14:
            r0 = r2
        L15:
            int r1 = r5.bitField0_
            r3 = 2
            r1 = r1 & r3
            if (r1 == 0) goto L22
            int r1 = r5.code_
            int r1 = com.google.protobuf.AbstractC4896k.k(r3, r1)
            int r0 = r0 + r1
        L22:
            int r1 = r5.bitField0_
            r3 = 4
            r1 = r1 & r3
            if (r1 == 0) goto L30
            r1 = 3
            java.lang.Object r4 = r5.localizedDescription_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r4)
            int r0 = r0 + r1
        L30:
            int r1 = r5.bitField0_
            r1 = r1 & 8
            if (r1 == 0) goto L3d
            java.lang.Object r1 = r5.localizedFailureReason_
            int r1 = com.google.protobuf.I.computeStringSize(r3, r1)
            int r0 = r0 + r1
        L3d:
            java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r1 = r5.underlyingErrors_
            int r1 = r1.size()
            if (r2 >= r1) goto L56
            java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r1 = r5.underlyingErrors_
            java.lang.Object r1 = r1.get(r2)
            com.google.protobuf.g0 r1 = (com.google.protobuf.InterfaceC4889g0) r1
            r3 = 5
            int r1 = com.google.protobuf.AbstractC4896k.o(r3, r1)
            int r0 = r0 + r1
            int r2 = r2 + 1
            goto L3d
        L56:
            com.google.protobuf.M0 r1 = r5.getUnknownFields()
            int r1 = r1.getSerializedSize()
            int r1 = r1 + r0
            r5.memoizedSize = r1
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.ErrorProtobuf getUnderlyingErrors(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = r0.underlyingErrors_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public int getUnderlyingErrorsCount() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = r0.underlyingErrors_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> getUnderlyingErrorsList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = r0.underlyingErrors_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder getUnderlyingErrorsOrBuilder(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = r0.underlyingErrors_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder r0 = (com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public java.util.List<? extends com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> getUnderlyingErrorsOrBuilderList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = r0.underlyingErrors_
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public boolean hasCode() {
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

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public boolean hasDomain() {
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

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public boolean hasLocalizedDescription() {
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

    @Override // com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder
    public boolean hasLocalizedFailureReason() {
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
            boolean r1 = r4.hasDomain()
            r2 = 53
            if (r1 == 0) goto L27
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getDomain()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L27:
            boolean r1 = r4.hasCode()
            if (r1 == 0) goto L39
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r4.getCode()
            int r0 = r0 + r1
        L39:
            boolean r1 = r4.hasLocalizedDescription()
            if (r1 == 0) goto L4f
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getLocalizedDescription()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L4f:
            boolean r1 = r4.hasLocalizedFailureReason()
            if (r1 == 0) goto L65
            r1 = 37
            r3 = 4
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getLocalizedFailureReason()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L65:
            int r1 = r4.getUnderlyingErrorsCount()
            if (r1 <= 0) goto L7b
            r1 = 37
            r3 = 5
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.util.List r1 = r4.getUnderlyingErrorsList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L7b:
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRErrorProto.internal_static_ErrorProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder.class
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
    public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = new com.apple.android.music.remoteclient.generated.ErrorProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r4) throws java.io.IOException {
            r3 = this;
            int r0 = r3.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            java.lang.Object r0 = r3.domain_
            com.google.protobuf.I.writeString(r4, r1, r0)
        Lb:
            int r0 = r3.bitField0_
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L16
            int r0 = r3.code_
            r4.H(r1, r0)
        L16:
            int r0 = r3.bitField0_
            r1 = 4
            r0 = r0 & r1
            if (r0 == 0) goto L22
            r0 = 3
            java.lang.Object r2 = r3.localizedDescription_
            com.google.protobuf.I.writeString(r4, r0, r2)
        L22:
            int r0 = r3.bitField0_
            r0 = r0 & 8
            if (r0 == 0) goto L2d
            java.lang.Object r0 = r3.localizedFailureReason_
            com.google.protobuf.I.writeString(r4, r1, r0)
        L2d:
            r0 = 0
        L2e:
            java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r1 = r3.underlyingErrors_
            int r1 = r1.size()
            if (r0 >= r1) goto L45
            java.util.List<com.apple.android.music.remoteclient.generated.ErrorProtobuf> r1 = r3.underlyingErrors_
            java.lang.Object r1 = r1.get(r0)
            com.google.protobuf.g0 r1 = (com.google.protobuf.InterfaceC4889g0) r1
            r2 = 5
            r4.J(r2, r1)
            int r0 = r0 + 1
            goto L2e
        L45:
            com.google.protobuf.M0 r3 = r3.getUnknownFields()
            r3.writeTo(r4)
            return
    }
}
