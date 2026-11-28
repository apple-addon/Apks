package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class LyricsItemProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder {
    private static final com.apple.android.music.remoteclient.generated.LyricsItemProtobuf DEFAULT_INSTANCE = null;
    public static final int LYRICS_FIELD_NUMBER = 1;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf> PARSER = null;
    public static final int TOKEN_FIELD_NUMBER = 3;
    public static final int USERPROVIDED_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private volatile java.lang.Object lyrics_;
    private byte memoizedIsInitialized;
    private com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf token_;
    private boolean userProvided_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder {
        private int bitField0_;
        private java.lang.Object lyrics_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf, com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf.Builder, com.apple.android.music.remoteclient.generated.LyricsTokenProtobufOrBuilder> tokenBuilder_;
        private com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf token_;
        private boolean userProvided_;

        private Builder() {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = ""
                r1.lyrics_ = r0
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
                r0.lyrics_ = r1
                r0.maybeForceBuilderInitialization()
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r4) {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                java.lang.Object r1 = r3.lyrics_
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.d(r4, r1)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 2
                if (r2 == 0) goto L19
                boolean r2 = r3.userProvided_
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.f(r4, r2)
                r1 = r1 | 2
            L19:
                r0 = r0 & 4
                if (r0 == 0) goto L2f
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf, com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf$Builder, com.apple.android.music.remoteclient.generated.LyricsTokenProtobufOrBuilder> r0 = r3.tokenBuilder_
                if (r0 != 0) goto L24
                com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf r3 = r3.token_
                goto L2a
            L24:
                com.google.protobuf.a r3 = r0.b()
                com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf r3 = (com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf) r3
            L2a:
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.e(r4, r3)
                r1 = r1 | 4
            L2f:
                int r3 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.a(r4)
                r3 = r3 | r1
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.c(r4, r3)
                return
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_LyricsItemProtobuf_descriptor
                return r0
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf, com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf.Builder, com.apple.android.music.remoteclient.generated.LyricsTokenProtobufOrBuilder> getTokenFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf, com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf$Builder, com.apple.android.music.remoteclient.generated.LyricsTokenProtobufOrBuilder> r0 = r4.tokenBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf r1 = r4.getToken()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.tokenBuilder_ = r0
                r0 = 0
                r4.token_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf, com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf$Builder, com.apple.android.music.remoteclient.generated.LyricsTokenProtobufOrBuilder> r4 = r4.tokenBuilder_
                return r4
        }

        private void maybeForceBuilderInitialization() {
                r1 = this;
                boolean r0 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.access$000()
                if (r0 == 0) goto L9
                r1.getTokenFieldBuilder()
            L9:
                return
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.LyricsItemProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.LyricsItemProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r0 = new com.apple.android.music.remoteclient.generated.LyricsItemProtobuf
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
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder clear() {
                r2 = this;
                super.clear()
                r0 = 0
                r2.bitField0_ = r0
                java.lang.String r1 = ""
                r2.lyrics_ = r1
                r2.userProvided_ = r0
                r0 = 0
                r2.token_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf, com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf$Builder, com.apple.android.music.remoteclient.generated.LyricsTokenProtobufOrBuilder> r1 = r2.tokenBuilder_
                if (r1 == 0) goto L17
                r1.f55632a = r0
                r2.tokenBuilder_ = r0
            L17:
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder clearLyrics() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r0 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getLyrics()
                r1.lyrics_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder clearToken() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-5)
                r2.bitField0_ = r0
                r0 = 0
                r2.token_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf, com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf$Builder, com.apple.android.music.remoteclient.generated.LyricsTokenProtobufOrBuilder> r1 = r2.tokenBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.tokenBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder clearUserProvided() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
                r0 = 0
                r1.userProvided_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.LyricsItemProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r0 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_LyricsItemProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
        public java.lang.String getLyrics() {
                r2 = this;
                java.lang.Object r0 = r2.lyrics_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.lyrics_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getLyricsBytes() {
                r2 = this;
                java.lang.Object r0 = r2.lyrics_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.lyrics_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf getToken() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf, com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf$Builder, com.apple.android.music.remoteclient.generated.LyricsTokenProtobufOrBuilder> r0 = r1.tokenBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf r1 = r1.token_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf r1 = com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf r1 = (com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf.Builder getTokenBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 4
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getTokenFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.LyricsTokenProtobufOrBuilder getTokenOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf, com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf$Builder, com.apple.android.music.remoteclient.generated.LyricsTokenProtobufOrBuilder> r0 = r1.tokenBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.LyricsTokenProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.LyricsTokenProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf r1 = r1.token_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf r1 = com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
        public boolean getUserProvided() {
                r0 = this;
                boolean r0 = r0.userProvided_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
        public boolean hasLyrics() {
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

        @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
        public boolean hasToken() {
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

        @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
        public boolean hasUserProvided() {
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

        @Override // com.google.protobuf.I.b
        public com.google.protobuf.I.f internalGetFieldAccessorTable() {
                r2 = this;
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_LyricsItemProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r2) {
                r1 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r0 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.getDefaultInstance()
                if (r2 != r0) goto L7
                return r1
            L7:
                boolean r0 = r2.hasLyrics()
                if (r0 == 0) goto L1c
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.b(r2)
                r1.lyrics_ = r0
                int r0 = r1.bitField0_
                r0 = r0 | 1
                r1.bitField0_ = r0
                r1.onChanged()
            L1c:
                boolean r0 = r2.hasUserProvided()
                if (r0 == 0) goto L29
                boolean r0 = r2.getUserProvided()
                r1.setUserProvided(r0)
            L29:
                boolean r0 = r2.hasToken()
                if (r0 == 0) goto L36
                com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf r0 = r2.getToken()
                r1.mergeToken(r0)
            L36:
                com.google.protobuf.M0 r2 = r2.getUnknownFields()
                r1.mergeUnknownFields(r2)
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.LyricsItemProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r2 = (com.apple.android.music.remoteclient.generated.LyricsItemProtobuf) r2
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r5, com.google.protobuf.C4919x r6) throws java.io.IOException {
                r4 = this;
                r6.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto L59
                int r1 = r5.F()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r2 = 1
                if (r1 == 0) goto L1f
                r3 = 10
                if (r1 == r3) goto L44
                r3 = 16
                if (r1 == r3) goto L37
                r3 = 26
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
                com.google.protobuf.C0 r1 = r4.getTokenFieldBuilder()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r1 = r1 | 4
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                goto L4
            L37:
                boolean r1 = r5.l()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r4.userProvided_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r1 = r1 | 2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                goto L4
            L44:
                com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r4.lyrics_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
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
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder mergeToken(com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf, com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf$Builder, com.apple.android.music.remoteclient.generated.LyricsTokenProtobufOrBuilder> r0 = r2.tokenBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 4
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf r0 = r2.token_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf r1 = com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf$Builder r0 = r2.getTokenBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.token_ = r3
                goto L22
            L1f:
                r0.g(r3)
            L22:
                int r3 = r2.bitField0_
                r3 = r3 | 4
                r2.bitField0_ = r3
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder setLyrics(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.lyrics_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder setLyricsBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.lyrics_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder setToken(com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf, com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf$Builder, com.apple.android.music.remoteclient.generated.LyricsTokenProtobufOrBuilder> r0 = r1.tokenBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf r2 = r2.build()
                r1.token_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 4
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder setToken(com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf, com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf$Builder, com.apple.android.music.remoteclient.generated.LyricsTokenProtobufOrBuilder> r0 = r1.tokenBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.token_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r2 = r2 | 4
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder setUserProvided(boolean r1) {
                r0 = this;
                r0.userProvided_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r0 = new com.apple.android.music.remoteclient.generated.LyricsItemProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.PARSER = r0
            return
    }

    private LyricsItemProtobuf() {
            r2 = this;
            r2.<init>()
            java.lang.String r0 = ""
            r2.lyrics_ = r0
            r1 = 0
            r2.userProvided_ = r1
            r1 = -1
            r2.memoizedIsInitialized = r1
            r2.lyrics_ = r0
            return
    }

    public /* synthetic */ LyricsItemProtobuf(com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private LyricsItemProtobuf(com.google.protobuf.I.b<?> r1) {
            r0 = this;
            r0.<init>(r1)
            java.lang.String r1 = ""
            r0.lyrics_ = r1
            r1 = 0
            r0.userProvided_ = r1
            r1 = -1
            r0.memoizedIsInitialized = r1
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* synthetic */ boolean access$000() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object b(com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r0) {
            java.lang.Object r0 = r0.lyrics_
            return r0
    }

    public static /* bridge */ /* synthetic */ void c(com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r0, int r1) {
            r0.bitField0_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void d(com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r0, java.lang.Object r1) {
            r0.lyrics_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void e(com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r0, com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf r1) {
            r0.token_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void f(com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r0, boolean r1) {
            r0.userProvided_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.LyricsItemProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r0 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_LyricsItemProtobuf_descriptor
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r0 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r1) {
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r0 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.LyricsItemProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.LyricsItemProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.LyricsItemProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.LyricsItemProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.LyricsItemProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.LyricsItemProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.LyricsItemProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.LyricsItemProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.LyricsItemProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.LyricsItemProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.LyricsItemProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.LyricsItemProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.LyricsItemProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.LyricsItemProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.LyricsItemProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.LyricsItemProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.LyricsItemProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.LyricsItemProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.LyricsItemProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.LyricsItemProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.LyricsItemProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.LyricsItemProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.LyricsItemProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.LyricsItemProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.LyricsItemProtobuf
            if (r1 != 0) goto Ld
            boolean r4 = super.equals(r5)
            return r4
        Ld:
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r5 = (com.apple.android.music.remoteclient.generated.LyricsItemProtobuf) r5
            boolean r1 = r4.hasLyrics()
            boolean r2 = r5.hasLyrics()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r4.hasLyrics()
            if (r1 == 0) goto L30
            java.lang.String r1 = r4.getLyrics()
            java.lang.String r2 = r5.getLyrics()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L30
            return r3
        L30:
            boolean r1 = r4.hasUserProvided()
            boolean r2 = r5.hasUserProvided()
            if (r1 == r2) goto L3b
            return r3
        L3b:
            boolean r1 = r4.hasUserProvided()
            if (r1 == 0) goto L4c
            boolean r1 = r4.getUserProvided()
            boolean r2 = r5.getUserProvided()
            if (r1 == r2) goto L4c
            return r3
        L4c:
            boolean r1 = r4.hasToken()
            boolean r2 = r5.hasToken()
            if (r1 == r2) goto L57
            return r3
        L57:
            boolean r1 = r4.hasToken()
            if (r1 == 0) goto L6c
            com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf r1 = r4.getToken()
            com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf r2 = r5.getToken()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L6c
            return r3
        L6c:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L7b
            return r3
        L7b:
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.LyricsItemProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r0 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
    public java.lang.String getLyrics() {
            r2 = this;
            java.lang.Object r0 = r2.lyrics_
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
            r2.lyrics_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getLyricsBytes() {
            r2 = this;
            java.lang.Object r0 = r2.lyrics_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.lyrics_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.PARSER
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
            java.lang.Object r0 = r3.lyrics_
            int r0 = com.google.protobuf.I.computeStringSize(r1, r0)
            goto L14
        L13:
            r0 = 0
        L14:
            int r1 = r3.bitField0_
            r2 = 2
            r1 = r1 & r2
            if (r1 == 0) goto L1f
            int r1 = com.google.protobuf.AbstractC4896k.b(r2)
            int r0 = r0 + r1
        L1f:
            int r1 = r3.bitField0_
            r1 = r1 & 4
            if (r1 == 0) goto L2f
            r1 = 3
            com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf r2 = r3.getToken()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r2)
            int r0 = r0 + r1
        L2f:
            com.google.protobuf.M0 r1 = r3.getUnknownFields()
            int r1 = r1.getSerializedSize()
            int r1 = r1 + r0
            r3.memoizedSize = r1
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf getToken() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf r0 = r0.token_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf r0 = com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.LyricsTokenProtobufOrBuilder getTokenOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf r0 = r0.token_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf r0 = com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
    public boolean getUserProvided() {
            r0 = this;
            boolean r0 = r0.userProvided_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
    public boolean hasLyrics() {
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

    @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
    public boolean hasToken() {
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

    @Override // com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder
    public boolean hasUserProvided() {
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
            boolean r1 = r4.hasLyrics()
            r2 = 53
            if (r1 == 0) goto L27
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getLyrics()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L27:
            boolean r1 = r4.hasUserProvided()
            if (r1 == 0) goto L3d
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r4.getUserProvided()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L3d:
            boolean r1 = r4.hasToken()
            if (r1 == 0) goto L53
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf r1 = r4.getToken()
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_LyricsItemProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder.class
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
    public com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r0 = new com.apple.android.music.remoteclient.generated.LyricsItemProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r0 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r3) throws java.io.IOException {
            r2 = this;
            int r0 = r2.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            java.lang.Object r0 = r2.lyrics_
            com.google.protobuf.I.writeString(r3, r1, r0)
        Lb:
            int r0 = r2.bitField0_
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L16
            boolean r0 = r2.userProvided_
            r3.x(r1, r0)
        L16:
            int r0 = r2.bitField0_
            r0 = r0 & 4
            if (r0 == 0) goto L24
            r0 = 3
            com.apple.android.music.remoteclient.generated.LyricsTokenProtobuf r1 = r2.getToken()
            r3.J(r0, r1)
        L24:
            com.google.protobuf.M0 r2 = r2.getUnknownFields()
            r2.writeTo(r3)
            return
    }
}
