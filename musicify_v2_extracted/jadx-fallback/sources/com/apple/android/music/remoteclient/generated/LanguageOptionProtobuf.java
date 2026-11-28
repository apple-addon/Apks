package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class LanguageOptionProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder {
    public static final int CHARACTERISTICS_FIELD_NUMBER = 3;
    private static final com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf DEFAULT_INSTANCE = null;
    public static final int DISPLAYNAME_FIELD_NUMBER = 4;
    public static final int IDENTIFIER_FIELD_NUMBER = 5;
    public static final int LANGUAGETAG_FIELD_NUMBER = 2;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private com.google.protobuf.Q characteristics_;
    private volatile java.lang.Object displayName_;
    private volatile java.lang.Object identifier_;
    private volatile java.lang.Object languageTag_;
    private byte memoizedIsInitialized;
    private int type_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder {
        private int bitField0_;
        private com.google.protobuf.Q characteristics_;
        private java.lang.Object displayName_;
        private java.lang.Object identifier_;
        private java.lang.Object languageTag_;
        private int type_;

        private Builder() {
                r2 = this;
                r2.<init>()
                java.lang.String r0 = ""
                r2.languageTag_ = r0
                com.google.protobuf.P r1 = com.google.protobuf.P.f55801c
                r2.characteristics_ = r1
                r2.displayName_ = r0
                r2.identifier_ = r0
                return
        }

        public /* synthetic */ Builder(int r1) {
                r0 = this;
                r0.<init>()
                return
        }

        private Builder(com.google.protobuf.I.c r2) {
                r1 = this;
                r1.<init>(r2)
                java.lang.String r2 = ""
                r1.languageTag_ = r2
                com.google.protobuf.P r0 = com.google.protobuf.P.f55801c
                r1.characteristics_ = r0
                r1.displayName_ = r2
                r1.identifier_ = r2
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r4) {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                int r1 = r3.type_
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.k(r1, r4)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 2
                if (r2 == 0) goto L19
                java.lang.Object r2 = r3.languageTag_
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.j(r4, r2)
                r1 = r1 | 2
            L19:
                r2 = r0 & 8
                if (r2 == 0) goto L24
                java.lang.Object r2 = r3.displayName_
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.h(r4, r2)
                r1 = r1 | 4
            L24:
                r0 = r0 & 16
                if (r0 == 0) goto L2f
                java.lang.Object r3 = r3.identifier_
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.i(r4, r3)
                r1 = r1 | 8
            L2f:
                int r3 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.a(r4)
                r3 = r3 | r1
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.f(r3, r4)
                return
        }

        private void buildPartialRepeatedFields(com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r2) {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & 4
                if (r0 == 0) goto L14
                com.google.protobuf.Q r0 = r1.characteristics_
                com.google.protobuf.Q r0 = r0.o()
                r1.characteristics_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
            L14:
                com.google.protobuf.Q r1 = r1.characteristics_
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.g(r2, r1)
                return
        }

        private void ensureCharacteristicsIsMutable() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & 4
                if (r0 != 0) goto L15
                com.google.protobuf.P r0 = new com.google.protobuf.P
                com.google.protobuf.Q r1 = r2.characteristics_
                r0.<init>(r1)
                r2.characteristics_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 4
                r2.bitField0_ = r0
            L15:
                return
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_LanguageOptionProtobuf_descriptor
                return r0
        }

        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder addAllCharacteristics(java.lang.Iterable<java.lang.String> r2) {
                r1 = this;
                r1.ensureCharacteristicsIsMutable()
                com.google.protobuf.Q r0 = r1.characteristics_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder addCharacteristics(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.ensureCharacteristicsIsMutable()
                com.google.protobuf.Q r0 = r1.characteristics_
                r0.add(r2)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder addCharacteristicsBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.ensureCharacteristicsIsMutable()
                com.google.protobuf.Q r0 = r1.characteristics_
                r0.G(r2)
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0 = new com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf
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
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder clear() {
                r3 = this;
                super.clear()
                r0 = 0
                r3.bitField0_ = r0
                r3.type_ = r0
                java.lang.String r1 = ""
                r3.languageTag_ = r1
                com.google.protobuf.P r2 = com.google.protobuf.P.f55801c
                r3.characteristics_ = r2
                r3.bitField0_ = r0
                r3.displayName_ = r1
                r3.identifier_ = r1
                return r3
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder clearCharacteristics() {
                r1 = this;
                com.google.protobuf.P r0 = com.google.protobuf.P.f55801c
                r1.characteristics_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder clearDisplayName() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getDisplayName()
                r1.displayName_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-9)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder clearIdentifier() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getIdentifier()
                r1.identifier_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-17)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder clearLanguageTag() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getLanguageTag()
                r1.languageTag_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder clearType() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r0 = 0
                r1.type_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public java.lang.String getCharacteristics(int r1) {
                r0 = this;
                com.google.protobuf.Q r0 = r0.characteristics_
                java.lang.Object r0 = r0.get(r1)
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getCharacteristicsBytes(int r1) {
                r0 = this;
                com.google.protobuf.Q r0 = r0.characteristics_
                com.google.protobuf.h r0 = r0.t(r1)
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public int getCharacteristicsCount() {
                r0 = this;
                com.google.protobuf.Q r0 = r0.characteristics_
                int r0 = r0.size()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public com.google.protobuf.w0 getCharacteristicsList() {
                r0 = this;
                com.google.protobuf.Q r0 = r0.characteristics_
                com.google.protobuf.Q r0 = r0.o()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public /* bridge */ /* synthetic */ java.util.List getCharacteristicsList() {
                r0 = this;
                com.google.protobuf.w0 r0 = r0.getCharacteristicsList()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_LanguageOptionProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public java.lang.String getLanguageTag() {
                r2 = this;
                java.lang.Object r0 = r2.languageTag_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.languageTag_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getLanguageTagBytes() {
                r2 = this;
                java.lang.Object r0 = r2.languageTag_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.languageTag_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public int getType() {
                r0 = this;
                int r0 = r0.type_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public boolean hasDisplayName() {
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

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public boolean hasIdentifier() {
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

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public boolean hasLanguageTag() {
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

        @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
        public boolean hasType() {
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
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_LanguageOptionProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r3) {
                r2 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.getDefaultInstance()
                if (r3 != r0) goto L7
                return r2
            L7:
                boolean r0 = r3.hasType()
                if (r0 == 0) goto L14
                int r0 = r3.getType()
                r2.setType(r0)
            L14:
                boolean r0 = r3.hasLanguageTag()
                if (r0 == 0) goto L29
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.e(r3)
                r2.languageTag_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 2
                r2.bitField0_ = r0
                r2.onChanged()
            L29:
                com.google.protobuf.Q r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.b(r3)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L57
                com.google.protobuf.Q r0 = r2.characteristics_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L48
                com.google.protobuf.Q r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.b(r3)
                r2.characteristics_ = r0
                int r0 = r2.bitField0_
                r0 = r0 & (-5)
                r2.bitField0_ = r0
                goto L54
            L48:
                r2.ensureCharacteristicsIsMutable()
                com.google.protobuf.Q r0 = r2.characteristics_
                com.google.protobuf.Q r1 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.b(r3)
                r0.addAll(r1)
            L54:
                r2.onChanged()
            L57:
                boolean r0 = r3.hasDisplayName()
                if (r0 == 0) goto L6c
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.c(r3)
                r2.displayName_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 8
                r2.bitField0_ = r0
                r2.onChanged()
            L6c:
                boolean r0 = r3.hasIdentifier()
                if (r0 == 0) goto L81
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.d(r3)
                r2.identifier_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 16
                r2.bitField0_ = r0
                r2.onChanged()
            L81:
                com.google.protobuf.M0 r3 = r3.getUnknownFields()
                r2.mergeUnknownFields(r3)
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r2 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf) r2
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r6, com.google.protobuf.C4919x r7) throws java.io.IOException {
                r5 = this;
                r7.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto L75
                int r1 = r6.F()     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                r2 = 1
                if (r1 == 0) goto L27
                r3 = 8
                if (r1 == r3) goto L60
                r4 = 18
                if (r1 == r4) goto L53
                r4 = 26
                if (r1 == r4) goto L46
                r4 = 34
                if (r1 == r4) goto L3a
                r3 = 42
                if (r1 == r3) goto L2d
                boolean r1 = super.parseUnknownField(r6, r7, r1)     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                if (r1 != 0) goto L4
            L27:
                r0 = r2
                goto L4
            L29:
                r6 = move-exception
                goto L71
            L2b:
                r6 = move-exception
                goto L6c
            L2d:
                com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                r5.identifier_ = r1     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                r1 = r1 | 16
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                goto L4
            L3a:
                com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                r5.displayName_ = r1     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                r1 = r1 | r3
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                goto L4
            L46:
                com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                r5.ensureCharacteristicsIsMutable()     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                com.google.protobuf.Q r2 = r5.characteristics_     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                r2.G(r1)     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                goto L4
            L53:
                com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                r5.languageTag_ = r1     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                r1 = r1 | 2
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                goto L4
            L60:
                int r1 = r6.t()     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                r5.type_ = r1     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                r1 = r1 | r2
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                goto L4
            L6c:
                java.io.IOException r6 = r6.i()     // Catch: java.lang.Throwable -> L29
                throw r6     // Catch: java.lang.Throwable -> L29
            L71:
                r5.onChanged()
                throw r6
            L75:
                r5.onChanged()
                return r5
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder setCharacteristics(int r2, java.lang.String r3) {
                r1 = this;
                r3.getClass()
                r1.ensureCharacteristicsIsMutable()
                com.google.protobuf.Q r0 = r1.characteristics_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder setDisplayName(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.displayName_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder setDisplayNameBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.displayName_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder setIdentifier(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.identifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder setIdentifierBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.identifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder setLanguageTag(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.languageTag_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder setLanguageTagBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.languageTag_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder setType(int r1) {
                r0 = this;
                r0.type_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0 = new com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.PARSER = r0
            return
    }

    private LanguageOptionProtobuf() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.type_ = r0
            java.lang.String r0 = ""
            r2.languageTag_ = r0
            r2.displayName_ = r0
            r2.identifier_ = r0
            r1 = -1
            r2.memoizedIsInitialized = r1
            r2.languageTag_ = r0
            com.google.protobuf.P r1 = com.google.protobuf.P.f55801c
            r2.characteristics_ = r1
            r2.displayName_ = r0
            r2.identifier_ = r0
            return
    }

    public /* synthetic */ LanguageOptionProtobuf(com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private LanguageOptionProtobuf(com.google.protobuf.I.b<?> r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 0
            r0.type_ = r1
            java.lang.String r1 = ""
            r0.languageTag_ = r1
            r0.displayName_ = r1
            r0.identifier_ = r1
            r1 = -1
            r0.memoizedIsInitialized = r1
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* bridge */ /* synthetic */ com.google.protobuf.Q b(com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0) {
            com.google.protobuf.Q r0 = r0.characteristics_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object c(com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0) {
            java.lang.Object r0 = r0.displayName_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object d(com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0) {
            java.lang.Object r0 = r0.identifier_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object e(com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0) {
            java.lang.Object r0 = r0.languageTag_
            return r0
    }

    public static /* bridge */ /* synthetic */ void f(int r0, com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r1) {
            r1.bitField0_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void g(com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0, com.google.protobuf.Q r1) {
            r0.characteristics_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_LanguageOptionProtobuf_descriptor
            return r0
    }

    public static /* bridge */ /* synthetic */ void h(com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0, java.lang.Object r1) {
            r0.displayName_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void i(com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0, java.lang.Object r1) {
            r0.identifier_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void j(com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0, java.lang.Object r1) {
            r0.languageTag_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void k(int r0, com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r1) {
            r1.type_ = r0
            return
    }

    public static com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r1) {
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r1 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r1 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r1 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r1 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r1 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r1 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r1 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r1 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r1 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r1 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r1 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r1 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf
            if (r1 != 0) goto Ld
            boolean r4 = super.equals(r5)
            return r4
        Ld:
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r5 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf) r5
            boolean r1 = r4.hasType()
            boolean r2 = r5.hasType()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r4.hasType()
            if (r1 == 0) goto L2c
            int r1 = r4.getType()
            int r2 = r5.getType()
            if (r1 == r2) goto L2c
            return r3
        L2c:
            boolean r1 = r4.hasLanguageTag()
            boolean r2 = r5.hasLanguageTag()
            if (r1 == r2) goto L37
            return r3
        L37:
            boolean r1 = r4.hasLanguageTag()
            if (r1 == 0) goto L4c
            java.lang.String r1 = r4.getLanguageTag()
            java.lang.String r2 = r5.getLanguageTag()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L4c
            return r3
        L4c:
            com.google.protobuf.w0 r1 = r4.getCharacteristicsList()
            com.google.protobuf.w0 r2 = r5.getCharacteristicsList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L5b
            return r3
        L5b:
            boolean r1 = r4.hasDisplayName()
            boolean r2 = r5.hasDisplayName()
            if (r1 == r2) goto L66
            return r3
        L66:
            boolean r1 = r4.hasDisplayName()
            if (r1 == 0) goto L7b
            java.lang.String r1 = r4.getDisplayName()
            java.lang.String r2 = r5.getDisplayName()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L7b
            return r3
        L7b:
            boolean r1 = r4.hasIdentifier()
            boolean r2 = r5.hasIdentifier()
            if (r1 == r2) goto L86
            return r3
        L86:
            boolean r1 = r4.hasIdentifier()
            if (r1 == 0) goto L9b
            java.lang.String r1 = r4.getIdentifier()
            java.lang.String r2 = r5.getIdentifier()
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

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public java.lang.String getCharacteristics(int r1) {
            r0 = this;
            com.google.protobuf.Q r0 = r0.characteristics_
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getCharacteristicsBytes(int r1) {
            r0 = this;
            com.google.protobuf.Q r0 = r0.characteristics_
            com.google.protobuf.h r0 = r0.t(r1)
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public int getCharacteristicsCount() {
            r0 = this;
            com.google.protobuf.Q r0 = r0.characteristics_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public com.google.protobuf.w0 getCharacteristicsList() {
            r0 = this;
            com.google.protobuf.Q r0 = r0.characteristics_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public /* bridge */ /* synthetic */ java.util.List getCharacteristicsList() {
            r0 = this;
            com.google.protobuf.w0 r0 = r0.getCharacteristicsList()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public java.lang.String getLanguageTag() {
            r2 = this;
            java.lang.Object r0 = r2.languageTag_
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
            r2.languageTag_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getLanguageTagBytes() {
            r2 = this;
            java.lang.Object r0 = r2.languageTag_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.languageTag_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.PARSER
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
            r2 = 0
            if (r0 == 0) goto L14
            int r0 = r4.type_
            int r0 = com.google.protobuf.AbstractC4896k.k(r1, r0)
            goto L15
        L14:
            r0 = r2
        L15:
            int r1 = r4.bitField0_
            r3 = 2
            r1 = r1 & r3
            if (r1 == 0) goto L22
            java.lang.Object r1 = r4.languageTag_
            int r1 = com.google.protobuf.I.computeStringSize(r3, r1)
            int r0 = r0 + r1
        L22:
            r1 = r2
        L23:
            com.google.protobuf.Q r3 = r4.characteristics_
            int r3 = r3.size()
            if (r2 >= r3) goto L39
            com.google.protobuf.Q r3 = r4.characteristics_
            java.lang.Object r3 = r3.C(r2)
            int r3 = com.google.protobuf.I.computeStringSizeNoTag(r3)
            int r1 = r1 + r3
            int r2 = r2 + 1
            goto L23
        L39:
            int r0 = r0 + r1
            com.google.protobuf.w0 r1 = r4.getCharacteristicsList()
            int r1 = r1.size()
            int r1 = r1 + r0
            int r0 = r4.bitField0_
            r2 = 4
            r0 = r0 & r2
            if (r0 == 0) goto L50
            java.lang.Object r0 = r4.displayName_
            int r0 = com.google.protobuf.I.computeStringSize(r2, r0)
            int r1 = r1 + r0
        L50:
            int r0 = r4.bitField0_
            r0 = r0 & 8
            if (r0 == 0) goto L5e
            r0 = 5
            java.lang.Object r2 = r4.identifier_
            int r0 = com.google.protobuf.I.computeStringSize(r0, r2)
            int r1 = r1 + r0
        L5e:
            com.google.protobuf.M0 r0 = r4.getUnknownFields()
            int r0 = r0.getSerializedSize()
            int r0 = r0 + r1
            r4.memoizedSize = r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public int getType() {
            r0 = this;
            int r0 = r0.type_
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public boolean hasDisplayName() {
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

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public boolean hasIdentifier() {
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

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public boolean hasLanguageTag() {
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

    @Override // com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder
    public boolean hasType() {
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
            boolean r1 = r4.hasType()
            r2 = 53
            if (r1 == 0) goto L23
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r4.getType()
            int r0 = r0 + r1
        L23:
            boolean r1 = r4.hasLanguageTag()
            if (r1 == 0) goto L39
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getLanguageTag()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L39:
            int r1 = r4.getCharacteristicsCount()
            if (r1 <= 0) goto L4f
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.google.protobuf.w0 r1 = r4.getCharacteristicsList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L4f:
            boolean r1 = r4.hasDisplayName()
            if (r1 == 0) goto L65
            r1 = 37
            r3 = 4
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getDisplayName()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L65:
            boolean r1 = r4.hasIdentifier()
            if (r1 == 0) goto L7b
            r1 = 37
            r3 = 5
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getIdentifier()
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_LanguageOptionProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder.class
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
    public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0 = new com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r4) throws java.io.IOException {
            r3 = this;
            int r0 = r3.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            int r0 = r3.type_
            r4.H(r1, r0)
        Lb:
            int r0 = r3.bitField0_
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L16
            java.lang.Object r0 = r3.languageTag_
            com.google.protobuf.I.writeString(r4, r1, r0)
        L16:
            r0 = 0
        L17:
            com.google.protobuf.Q r1 = r3.characteristics_
            int r1 = r1.size()
            if (r0 >= r1) goto L2c
            com.google.protobuf.Q r1 = r3.characteristics_
            java.lang.Object r1 = r1.C(r0)
            r2 = 3
            com.google.protobuf.I.writeString(r4, r2, r1)
            int r0 = r0 + 1
            goto L17
        L2c:
            int r0 = r3.bitField0_
            r1 = 4
            r0 = r0 & r1
            if (r0 == 0) goto L37
            java.lang.Object r0 = r3.displayName_
            com.google.protobuf.I.writeString(r4, r1, r0)
        L37:
            int r0 = r3.bitField0_
            r0 = r0 & 8
            if (r0 == 0) goto L43
            r0 = 5
            java.lang.Object r1 = r3.identifier_
            com.google.protobuf.I.writeString(r4, r0, r1)
        L43:
            com.google.protobuf.M0 r3 = r3.getUnknownFields()
            r3.writeTo(r4)
            return
    }
}
