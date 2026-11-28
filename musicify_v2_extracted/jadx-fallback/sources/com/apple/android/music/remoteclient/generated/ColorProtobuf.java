package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class ColorProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder {
    public static final int ALPHA_FIELD_NUMBER = 4;
    public static final int BLUE_FIELD_NUMBER = 3;
    private static final com.apple.android.music.remoteclient.generated.ColorProtobuf DEFAULT_INSTANCE = null;
    public static final int GREEN_FIELD_NUMBER = 2;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.ColorProtobuf> PARSER = null;
    public static final int RED_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private float alpha_;
    private int bitField0_;
    private float blue_;
    private float green_;
    private byte memoizedIsInitialized;
    private float red_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder {
        private float alpha_;
        private int bitField0_;
        private float blue_;
        private float green_;
        private float red_;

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

        private void buildPartial0(com.apple.android.music.remoteclient.generated.ColorProtobuf r4) {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                float r1 = r3.red_
                com.apple.android.music.remoteclient.generated.ColorProtobuf.f(r4, r1)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 2
                if (r2 == 0) goto L19
                float r2 = r3.green_
                com.apple.android.music.remoteclient.generated.ColorProtobuf.e(r4, r2)
                r1 = r1 | 2
            L19:
                r2 = r0 & 4
                if (r2 == 0) goto L24
                float r2 = r3.blue_
                com.apple.android.music.remoteclient.generated.ColorProtobuf.d(r4, r2)
                r1 = r1 | 4
            L24:
                r0 = r0 & 8
                if (r0 == 0) goto L2f
                float r3 = r3.alpha_
                com.apple.android.music.remoteclient.generated.ColorProtobuf.b(r4, r3)
                r1 = r1 | 8
            L2f:
                int r3 = com.apple.android.music.remoteclient.generated.ColorProtobuf.a(r4)
                r3 = r3 | r1
                com.apple.android.music.remoteclient.generated.ColorProtobuf.c(r4, r3)
                return
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRColorProto.internal_static_ColorProtobuf_descriptor
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.ColorProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.ColorProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.ColorProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf r0 = new com.apple.android.music.remoteclient.generated.ColorProtobuf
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
                com.apple.android.music.remoteclient.generated.ColorProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder clear() {
                r1 = this;
                super.clear()
                r0 = 0
                r1.bitField0_ = r0
                r0 = 0
                r1.red_ = r0
                r1.green_ = r0
                r1.blue_ = r0
                r1.alpha_ = r0
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder clearAlpha() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-9)
                r1.bitField0_ = r0
                r0 = 0
                r1.alpha_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder clearBlue() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
                r0 = 0
                r1.blue_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder clearGreen() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
                r0 = 0
                r1.green_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder clearRed() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r0 = 0
                r1.red_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
        public float getAlpha() {
                r0 = this;
                float r0 = r0.alpha_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
        public float getBlue() {
                r0 = this;
                float r0 = r0.blue_
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.ColorProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf r0 = com.apple.android.music.remoteclient.generated.ColorProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRColorProto.internal_static_ColorProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
        public float getGreen() {
                r0 = this;
                float r0 = r0.green_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
        public float getRed() {
                r0 = this;
                float r0 = r0.red_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
        public boolean hasAlpha() {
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

        @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
        public boolean hasBlue() {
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

        @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
        public boolean hasGreen() {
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

        @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
        public boolean hasRed() {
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
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRColorProto.internal_static_ColorProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.ColorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ColorProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.ColorProtobuf r2) {
                r1 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf r0 = com.apple.android.music.remoteclient.generated.ColorProtobuf.getDefaultInstance()
                if (r2 != r0) goto L7
                return r1
            L7:
                boolean r0 = r2.hasRed()
                if (r0 == 0) goto L14
                float r0 = r2.getRed()
                r1.setRed(r0)
            L14:
                boolean r0 = r2.hasGreen()
                if (r0 == 0) goto L21
                float r0 = r2.getGreen()
                r1.setGreen(r0)
            L21:
                boolean r0 = r2.hasBlue()
                if (r0 == 0) goto L2e
                float r0 = r2.getBlue()
                r1.setBlue(r0)
            L2e:
                boolean r0 = r2.hasAlpha()
                if (r0 == 0) goto L3b
                float r0 = r2.getAlpha()
                r1.setAlpha(r0)
            L3b:
                com.google.protobuf.M0 r2 = r2.getUnknownFields()
                r1.mergeUnknownFields(r2)
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.ColorProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.ColorProtobuf r2 = (com.apple.android.music.remoteclient.generated.ColorProtobuf) r2
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r5, com.google.protobuf.C4919x r6) throws java.io.IOException {
                r4 = this;
                r6.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto L65
                int r1 = r5.F()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r2 = 1
                if (r1 == 0) goto L23
                r3 = 13
                if (r1 == r3) goto L50
                r3 = 21
                if (r1 == r3) goto L43
                r3 = 29
                if (r1 == r3) goto L36
                r3 = 37
                if (r1 == r3) goto L29
                boolean r1 = super.parseUnknownField(r5, r6, r1)     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                if (r1 != 0) goto L4
            L23:
                r0 = r2
                goto L4
            L25:
                r5 = move-exception
                goto L61
            L27:
                r5 = move-exception
                goto L5c
            L29:
                float r1 = r5.r()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r4.alpha_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r1 = r1 | 8
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                goto L4
            L36:
                float r1 = r5.r()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r4.blue_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r1 = r1 | 4
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                goto L4
            L43:
                float r1 = r5.r()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r4.green_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r1 = r1 | 2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                goto L4
            L50:
                float r1 = r5.r()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r4.red_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r1 = r1 | r2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                goto L4
            L5c:
                java.io.IOException r5 = r5.i()     // Catch: java.lang.Throwable -> L25
                throw r5     // Catch: java.lang.Throwable -> L25
            L61:
                r4.onChanged()
                throw r5
            L65:
                r4.onChanged()
                return r4
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder setAlpha(float r1) {
                r0 = this;
                r0.alpha_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder setBlue(float r1) {
                r0 = this;
                r0.blue_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder setGreen(float r1) {
                r0 = this;
                r0.green_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder setRed(float r1) {
                r0 = this;
                r0.red_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.ColorProtobuf r0 = new com.apple.android.music.remoteclient.generated.ColorProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.ColorProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.ColorProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.ColorProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.ColorProtobuf.PARSER = r0
            return
    }

    private ColorProtobuf() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.red_ = r0
            r1.green_ = r0
            r1.blue_ = r0
            r1.alpha_ = r0
            r0 = -1
            r1.memoizedIsInitialized = r0
            return
    }

    public /* synthetic */ ColorProtobuf(com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private ColorProtobuf(com.google.protobuf.I.b<?> r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 0
            r0.red_ = r1
            r0.green_ = r1
            r0.blue_ = r1
            r0.alpha_ = r1
            r1 = -1
            r0.memoizedIsInitialized = r1
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.ColorProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* bridge */ /* synthetic */ void b(com.apple.android.music.remoteclient.generated.ColorProtobuf r0, float r1) {
            r0.alpha_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void c(com.apple.android.music.remoteclient.generated.ColorProtobuf r0, int r1) {
            r0.bitField0_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void d(com.apple.android.music.remoteclient.generated.ColorProtobuf r0, float r1) {
            r0.blue_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void e(com.apple.android.music.remoteclient.generated.ColorProtobuf r0, float r1) {
            r0.green_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void f(com.apple.android.music.remoteclient.generated.ColorProtobuf r0, float r1) {
            r0.red_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.ColorProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.ColorProtobuf r0 = com.apple.android.music.remoteclient.generated.ColorProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRColorProto.internal_static_ColorProtobuf_descriptor
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.ColorProtobuf r0 = com.apple.android.music.remoteclient.generated.ColorProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.ColorProtobuf r1) {
            com.apple.android.music.remoteclient.generated.ColorProtobuf r0 = com.apple.android.music.remoteclient.generated.ColorProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ColorProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ColorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ColorProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.ColorProtobuf r1 = (com.apple.android.music.remoteclient.generated.ColorProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ColorProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ColorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ColorProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.ColorProtobuf r1 = (com.apple.android.music.remoteclient.generated.ColorProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ColorProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ColorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ColorProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.ColorProtobuf r1 = (com.apple.android.music.remoteclient.generated.ColorProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ColorProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ColorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ColorProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.ColorProtobuf r1 = (com.apple.android.music.remoteclient.generated.ColorProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ColorProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ColorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ColorProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.ColorProtobuf r1 = (com.apple.android.music.remoteclient.generated.ColorProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ColorProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ColorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ColorProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.ColorProtobuf r1 = (com.apple.android.music.remoteclient.generated.ColorProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ColorProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ColorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ColorProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.ColorProtobuf r1 = (com.apple.android.music.remoteclient.generated.ColorProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ColorProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ColorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ColorProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.ColorProtobuf r1 = (com.apple.android.music.remoteclient.generated.ColorProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ColorProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ColorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ColorProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.ColorProtobuf r1 = (com.apple.android.music.remoteclient.generated.ColorProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ColorProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ColorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ColorProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.ColorProtobuf r1 = (com.apple.android.music.remoteclient.generated.ColorProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ColorProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ColorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ColorProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.ColorProtobuf r1 = (com.apple.android.music.remoteclient.generated.ColorProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ColorProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ColorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ColorProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.ColorProtobuf r1 = (com.apple.android.music.remoteclient.generated.ColorProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.ColorProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ColorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ColorProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.ColorProtobuf
            if (r1 != 0) goto Ld
            boolean r4 = super.equals(r5)
            return r4
        Ld:
            com.apple.android.music.remoteclient.generated.ColorProtobuf r5 = (com.apple.android.music.remoteclient.generated.ColorProtobuf) r5
            boolean r1 = r4.hasRed()
            boolean r2 = r5.hasRed()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r4.hasRed()
            if (r1 == 0) goto L34
            float r1 = r4.getRed()
            int r1 = java.lang.Float.floatToIntBits(r1)
            float r2 = r5.getRed()
            int r2 = java.lang.Float.floatToIntBits(r2)
            if (r1 == r2) goto L34
            return r3
        L34:
            boolean r1 = r4.hasGreen()
            boolean r2 = r5.hasGreen()
            if (r1 == r2) goto L3f
            return r3
        L3f:
            boolean r1 = r4.hasGreen()
            if (r1 == 0) goto L58
            float r1 = r4.getGreen()
            int r1 = java.lang.Float.floatToIntBits(r1)
            float r2 = r5.getGreen()
            int r2 = java.lang.Float.floatToIntBits(r2)
            if (r1 == r2) goto L58
            return r3
        L58:
            boolean r1 = r4.hasBlue()
            boolean r2 = r5.hasBlue()
            if (r1 == r2) goto L63
            return r3
        L63:
            boolean r1 = r4.hasBlue()
            if (r1 == 0) goto L7c
            float r1 = r4.getBlue()
            int r1 = java.lang.Float.floatToIntBits(r1)
            float r2 = r5.getBlue()
            int r2 = java.lang.Float.floatToIntBits(r2)
            if (r1 == r2) goto L7c
            return r3
        L7c:
            boolean r1 = r4.hasAlpha()
            boolean r2 = r5.hasAlpha()
            if (r1 == r2) goto L87
            return r3
        L87:
            boolean r1 = r4.hasAlpha()
            if (r1 == 0) goto La0
            float r1 = r4.getAlpha()
            int r1 = java.lang.Float.floatToIntBits(r1)
            float r2 = r5.getAlpha()
            int r2 = java.lang.Float.floatToIntBits(r2)
            if (r1 == r2) goto La0
            return r3
        La0:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto Laf
            return r3
        Laf:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
    public float getAlpha() {
            r0 = this;
            float r0 = r0.alpha_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
    public float getBlue() {
            r0 = this;
            float r0 = r0.blue_
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.ColorProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ColorProtobuf r0 = com.apple.android.music.remoteclient.generated.ColorProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ColorProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ColorProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
    public float getGreen() {
            r0 = this;
            float r0 = r0.green_
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.ColorProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ColorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ColorProtobuf.PARSER
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
    public float getRed() {
            r0 = this;
            float r0 = r0.red_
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
            if (r1 == 0) goto L1d
            int r1 = com.google.protobuf.AbstractC4896k.i(r2)
            int r0 = r0 + r1
        L1d:
            int r1 = r3.bitField0_
            r2 = 4
            r1 = r1 & r2
            if (r1 == 0) goto L29
            r1 = 3
            int r1 = com.google.protobuf.AbstractC4896k.i(r1)
            int r0 = r0 + r1
        L29:
            int r1 = r3.bitField0_
            r1 = r1 & 8
            if (r1 == 0) goto L34
            int r1 = com.google.protobuf.AbstractC4896k.i(r2)
            int r0 = r0 + r1
        L34:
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

    @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
    public boolean hasAlpha() {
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

    @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
    public boolean hasBlue() {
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

    @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
    public boolean hasGreen() {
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

    @Override // com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder
    public boolean hasRed() {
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
            boolean r1 = r4.hasRed()
            r2 = 53
            if (r1 == 0) goto L27
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            float r1 = r4.getRed()
            int r1 = java.lang.Float.floatToIntBits(r1)
            int r0 = r0 + r1
        L27:
            boolean r1 = r4.hasGreen()
            if (r1 == 0) goto L3d
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            float r1 = r4.getGreen()
            int r1 = java.lang.Float.floatToIntBits(r1)
            int r0 = r0 + r1
        L3d:
            boolean r1 = r4.hasBlue()
            if (r1 == 0) goto L53
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            float r1 = r4.getBlue()
            int r1 = java.lang.Float.floatToIntBits(r1)
            int r0 = r0 + r1
        L53:
            boolean r1 = r4.hasAlpha()
            if (r1 == 0) goto L69
            r1 = 37
            r3 = 4
            int r0 = H4.b.a(r0, r1, r3, r2)
            float r1 = r4.getAlpha()
            int r1 = java.lang.Float.floatToIntBits(r1)
            int r0 = r0 + r1
        L69:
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRColorProto.internal_static_ColorProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.ColorProtobuf> r0 = com.apple.android.music.remoteclient.generated.ColorProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder.class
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
    public com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ColorProtobuf r0 = new com.apple.android.music.remoteclient.generated.ColorProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.ColorProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.ColorProtobuf r0 = com.apple.android.music.remoteclient.generated.ColorProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ColorProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r4) throws java.io.IOException {
            r3 = this;
            int r0 = r3.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            float r0 = r3.red_
            r4.G(r0, r1)
        Lb:
            int r0 = r3.bitField0_
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L16
            float r0 = r3.green_
            r4.G(r0, r1)
        L16:
            int r0 = r3.bitField0_
            r1 = 4
            r0 = r0 & r1
            if (r0 == 0) goto L22
            r0 = 3
            float r2 = r3.blue_
            r4.G(r2, r0)
        L22:
            int r0 = r3.bitField0_
            r0 = r0 & 8
            if (r0 == 0) goto L2d
            float r0 = r3.alpha_
            r4.G(r0, r1)
        L2d:
            com.google.protobuf.M0 r3 = r3.getUnknownFields()
            r3.writeTo(r4)
            return
    }
}
