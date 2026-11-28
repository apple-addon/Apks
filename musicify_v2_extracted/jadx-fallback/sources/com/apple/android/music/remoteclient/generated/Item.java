package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Item extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.ItemOrBuilder {
    private static final com.apple.android.music.remoteclient.generated.Item DEFAULT_INSTANCE = null;
    public static final int EXCLUDEFROMSHUFFLE_FIELD_NUMBER = 3;
    public static final int IDENTIFIERSET_FIELD_NUMBER = 2;
    public static final int MEDIATYPE_FIELD_NUMBER = 1;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.Item> PARSER = null;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private boolean excludeFromShuffle_;
    private com.apple.android.music.remoteclient.generated.ItemIdentifierSet identifierSet_;
    private int mediaType_;
    private byte memoizedIsInitialized;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.Item.Builder> implements com.apple.android.music.remoteclient.generated.ItemOrBuilder {
        private int bitField0_;
        private boolean excludeFromShuffle_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ItemIdentifierSet, com.apple.android.music.remoteclient.generated.ItemIdentifierSet.Builder, com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder> identifierSetBuilder_;
        private com.apple.android.music.remoteclient.generated.ItemIdentifierSet identifierSet_;
        private int mediaType_;

        private Builder() {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.mediaType_ = r0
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
                r1 = 0
                r0.mediaType_ = r1
                r0.maybeForceBuilderInitialization()
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.Item r4) {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                int r1 = r3.mediaType_
                com.apple.android.music.remoteclient.generated.Item.e(r1, r4)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 2
                if (r2 == 0) goto L24
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ItemIdentifierSet, com.apple.android.music.remoteclient.generated.ItemIdentifierSet$Builder, com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder> r2 = r3.identifierSetBuilder_
                if (r2 != 0) goto L19
                com.apple.android.music.remoteclient.generated.ItemIdentifierSet r2 = r3.identifierSet_
                goto L1f
            L19:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.ItemIdentifierSet r2 = (com.apple.android.music.remoteclient.generated.ItemIdentifierSet) r2
            L1f:
                com.apple.android.music.remoteclient.generated.Item.d(r4, r2)
                r1 = r1 | 2
            L24:
                r0 = r0 & 4
                if (r0 == 0) goto L2f
                boolean r3 = r3.excludeFromShuffle_
                com.apple.android.music.remoteclient.generated.Item.c(r4, r3)
                r1 = r1 | 4
            L2f:
                int r3 = com.apple.android.music.remoteclient.generated.Item.a(r4)
                r3 = r3 | r1
                com.apple.android.music.remoteclient.generated.Item.b(r3, r4)
                return
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_Item_descriptor
                return r0
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ItemIdentifierSet, com.apple.android.music.remoteclient.generated.ItemIdentifierSet.Builder, com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder> getIdentifierSetFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ItemIdentifierSet, com.apple.android.music.remoteclient.generated.ItemIdentifierSet$Builder, com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder> r0 = r4.identifierSetBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.ItemIdentifierSet r1 = r4.getIdentifierSet()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.identifierSetBuilder_ = r0
                r0 = 0
                r4.identifierSet_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ItemIdentifierSet, com.apple.android.music.remoteclient.generated.ItemIdentifierSet$Builder, com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder> r4 = r4.identifierSetBuilder_
                return r4
        }

        private void maybeForceBuilderInitialization() {
                r1 = this;
                boolean r0 = com.apple.android.music.remoteclient.generated.Item.access$000()
                if (r0 == 0) goto L9
                r1.getIdentifierSetFieldBuilder()
            L9:
                return
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.Item.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = (com.apple.android.music.remoteclient.generated.Item.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.Item build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.Item r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.Item r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.Item buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.Item r0 = new com.apple.android.music.remoteclient.generated.Item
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
                com.apple.android.music.remoteclient.generated.Item r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.Item.Builder clear() {
                r3 = this;
                super.clear()
                r0 = 0
                r3.bitField0_ = r0
                r3.mediaType_ = r0
                r1 = 0
                r3.identifierSet_ = r1
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ItemIdentifierSet, com.apple.android.music.remoteclient.generated.ItemIdentifierSet$Builder, com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder> r2 = r3.identifierSetBuilder_
                if (r2 == 0) goto L13
                r2.f55632a = r1
                r3.identifierSetBuilder_ = r1
            L13:
                r3.excludeFromShuffle_ = r0
                return r3
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.Item.Builder clearExcludeFromShuffle() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
                r0 = 0
                r1.excludeFromShuffle_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.Item.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = (com.apple.android.music.remoteclient.generated.Item.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.clearField(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.Item.Builder clearIdentifierSet() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-3)
                r2.bitField0_ = r0
                r0 = 0
                r2.identifierSet_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ItemIdentifierSet, com.apple.android.music.remoteclient.generated.ItemIdentifierSet$Builder, com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder> r1 = r2.identifierSetBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.identifierSetBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.Item.Builder clearMediaType() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r0 = 0
                r1.mediaType_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.Item.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = (com.apple.android.music.remoteclient.generated.Item.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.Item.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = (com.apple.android.music.remoteclient.generated.Item.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.Item getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item r0 = com.apple.android.music.remoteclient.generated.Item.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_Item_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemOrBuilder
        public boolean getExcludeFromShuffle() {
                r0 = this;
                boolean r0 = r0.excludeFromShuffle_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemOrBuilder
        public com.apple.android.music.remoteclient.generated.ItemIdentifierSet getIdentifierSet() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ItemIdentifierSet, com.apple.android.music.remoteclient.generated.ItemIdentifierSet$Builder, com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder> r0 = r1.identifierSetBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.ItemIdentifierSet r1 = r1.identifierSet_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.ItemIdentifierSet r1 = com.apple.android.music.remoteclient.generated.ItemIdentifierSet.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.ItemIdentifierSet r1 = (com.apple.android.music.remoteclient.generated.ItemIdentifierSet) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ItemIdentifierSet.Builder getIdentifierSetBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 2
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getIdentifierSetFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.ItemIdentifierSet$Builder r1 = (com.apple.android.music.remoteclient.generated.ItemIdentifierSet.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemOrBuilder
        public com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder getIdentifierSetOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ItemIdentifierSet, com.apple.android.music.remoteclient.generated.ItemIdentifierSet$Builder, com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder> r0 = r1.identifierSetBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder r1 = (com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.ItemIdentifierSet r1 = r1.identifierSet_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.ItemIdentifierSet r1 = com.apple.android.music.remoteclient.generated.ItemIdentifierSet.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemOrBuilder
        public com.apple.android.music.remoteclient.generated.Item.MediaType getMediaType() {
                r0 = this;
                int r0 = r0.mediaType_
                com.apple.android.music.remoteclient.generated.Item$MediaType r0 = com.apple.android.music.remoteclient.generated.Item.MediaType.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.Item$MediaType r0 = com.apple.android.music.remoteclient.generated.Item.MediaType.UNKNOWN
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemOrBuilder
        public boolean hasExcludeFromShuffle() {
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

        @Override // com.apple.android.music.remoteclient.generated.ItemOrBuilder
        public boolean hasIdentifierSet() {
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

        @Override // com.apple.android.music.remoteclient.generated.ItemOrBuilder
        public boolean hasMediaType() {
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
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_Item_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.Item> r0 = com.apple.android.music.remoteclient.generated.Item.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.Item$Builder> r1 = com.apple.android.music.remoteclient.generated.Item.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.Item.Builder mergeFrom(com.apple.android.music.remoteclient.generated.Item r2) {
                r1 = this;
                com.apple.android.music.remoteclient.generated.Item r0 = com.apple.android.music.remoteclient.generated.Item.getDefaultInstance()
                if (r2 != r0) goto L7
                return r1
            L7:
                boolean r0 = r2.hasMediaType()
                if (r0 == 0) goto L14
                com.apple.android.music.remoteclient.generated.Item$MediaType r0 = r2.getMediaType()
                r1.setMediaType(r0)
            L14:
                boolean r0 = r2.hasIdentifierSet()
                if (r0 == 0) goto L21
                com.apple.android.music.remoteclient.generated.ItemIdentifierSet r0 = r2.getIdentifierSet()
                r1.mergeIdentifierSet(r0)
            L21:
                boolean r0 = r2.hasExcludeFromShuffle()
                if (r0 == 0) goto L2e
                boolean r0 = r2.getExcludeFromShuffle()
                r1.setExcludeFromShuffle(r0)
            L2e:
                com.google.protobuf.M0 r2 = r2.getUnknownFields()
                r1.mergeUnknownFields(r2)
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.Item.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.Item
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.Item r2 = (com.apple.android.music.remoteclient.generated.Item) r2
                com.apple.android.music.remoteclient.generated.Item$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.Item.Builder mergeFrom(com.google.protobuf.AbstractC4892i r5, com.google.protobuf.C4919x r6) throws java.io.IOException {
                r4 = this;
                r6.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto L63
                int r1 = r5.F()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r2 = 1
                if (r1 == 0) goto L1f
                r3 = 8
                if (r1 == r3) goto L44
                r3 = 18
                if (r1 == r3) goto L32
                r3 = 24
                if (r1 == r3) goto L25
                boolean r1 = super.parseUnknownField(r5, r6, r1)     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                if (r1 != 0) goto L4
            L1f:
                r0 = r2
                goto L4
            L21:
                r5 = move-exception
                goto L5f
            L23:
                r5 = move-exception
                goto L5a
            L25:
                boolean r1 = r5.l()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r4.excludeFromShuffle_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r1 = r1 | 4
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                goto L4
            L32:
                com.google.protobuf.C0 r1 = r4.getIdentifierSetFieldBuilder()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r1 = r1 | 2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                goto L4
            L44:
                int r1 = r5.o()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                com.apple.android.music.remoteclient.generated.Item$MediaType r3 = com.apple.android.music.remoteclient.generated.Item.MediaType.forNumber(r1)     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                if (r3 != 0) goto L52
                r4.mergeUnknownVarintField(r2, r1)     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                goto L4
            L52:
                r4.mediaType_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r1 = r1 | r2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                goto L4
            L5a:
                java.io.IOException r5 = r5.i()     // Catch: java.lang.Throwable -> L21
                throw r5     // Catch: java.lang.Throwable -> L21
            L5f:
                r4.onChanged()
                throw r5
            L63:
                r4.onChanged()
                return r4
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.Item.Builder mergeIdentifierSet(com.apple.android.music.remoteclient.generated.ItemIdentifierSet r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ItemIdentifierSet, com.apple.android.music.remoteclient.generated.ItemIdentifierSet$Builder, com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder> r0 = r2.identifierSetBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 2
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.ItemIdentifierSet r0 = r2.identifierSet_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.ItemIdentifierSet r1 = com.apple.android.music.remoteclient.generated.ItemIdentifierSet.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.ItemIdentifierSet$Builder r0 = r2.getIdentifierSetBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.identifierSet_ = r3
                goto L22
            L1f:
                r0.g(r3)
            L22:
                int r3 = r2.bitField0_
                r3 = r3 | 2
                r2.bitField0_ = r3
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.Item.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = (com.apple.android.music.remoteclient.generated.Item.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.Item.Builder setExcludeFromShuffle(boolean r1) {
                r0 = this;
                r0.excludeFromShuffle_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.Item.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = (com.apple.android.music.remoteclient.generated.Item.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.Item.Builder setIdentifierSet(com.apple.android.music.remoteclient.generated.ItemIdentifierSet.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ItemIdentifierSet, com.apple.android.music.remoteclient.generated.ItemIdentifierSet$Builder, com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder> r0 = r1.identifierSetBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.ItemIdentifierSet r2 = r2.build()
                r1.identifierSet_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.ItemIdentifierSet r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 2
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Item.Builder setIdentifierSet(com.apple.android.music.remoteclient.generated.ItemIdentifierSet r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ItemIdentifierSet, com.apple.android.music.remoteclient.generated.ItemIdentifierSet$Builder, com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder> r0 = r1.identifierSetBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.identifierSet_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r2 = r2 | 2
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Item.Builder setMediaType(com.apple.android.music.remoteclient.generated.Item.MediaType r2) {
                r1 = this;
                r2.getClass()
                int r0 = r1.bitField0_
                r0 = r0 | 1
                r1.bitField0_ = r0
                int r2 = r2.getNumber()
                r1.mediaType_ = r2
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.Item.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = (com.apple.android.music.remoteclient.generated.Item.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.Item.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = (com.apple.android.music.remoteclient.generated.Item.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum MediaType extends java.lang.Enum<com.apple.android.music.remoteclient.generated.Item.MediaType> implements com.google.protobuf.K.c {
        private static final /* synthetic */ com.apple.android.music.remoteclient.generated.Item.MediaType[] $VALUES = null;
        public static final com.apple.android.music.remoteclient.generated.Item.MediaType AUDIOBOOK = null;
        public static final int AUDIOBOOK_VALUE = 4;
        public static final com.apple.android.music.remoteclient.generated.Item.MediaType AUDIO_PODCAST = null;
        public static final int AUDIO_PODCAST_VALUE = 3;
        public static final com.apple.android.music.remoteclient.generated.Item.MediaType MOVIE = null;
        public static final int MOVIE_VALUE = 5;
        public static final com.apple.android.music.remoteclient.generated.Item.MediaType MUSIC_VIDEO = null;
        public static final int MUSIC_VIDEO_VALUE = 2;
        public static final com.apple.android.music.remoteclient.generated.Item.MediaType SONG = null;
        public static final int SONG_VALUE = 1;
        public static final com.apple.android.music.remoteclient.generated.Item.MediaType TV_EPISODE = null;
        public static final int TV_EPISODE_VALUE = 6;
        public static final com.apple.android.music.remoteclient.generated.Item.MediaType UNKNOWN = null;
        public static final int UNKNOWN_VALUE = 0;
        private static final com.apple.android.music.remoteclient.generated.Item.MediaType[] VALUES = null;
        public static final com.apple.android.music.remoteclient.generated.Item.MediaType VIDEO_PODCAST = null;
        public static final int VIDEO_PODCAST_VALUE = 7;
        private static final com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.Item.MediaType> internalValueMap = null;
        private final int value;


        private static /* synthetic */ com.apple.android.music.remoteclient.generated.Item.MediaType[] $values() {
                com.apple.android.music.remoteclient.generated.Item$MediaType r0 = com.apple.android.music.remoteclient.generated.Item.MediaType.UNKNOWN
                com.apple.android.music.remoteclient.generated.Item$MediaType r1 = com.apple.android.music.remoteclient.generated.Item.MediaType.SONG
                com.apple.android.music.remoteclient.generated.Item$MediaType r2 = com.apple.android.music.remoteclient.generated.Item.MediaType.MUSIC_VIDEO
                com.apple.android.music.remoteclient.generated.Item$MediaType r3 = com.apple.android.music.remoteclient.generated.Item.MediaType.AUDIO_PODCAST
                com.apple.android.music.remoteclient.generated.Item$MediaType r4 = com.apple.android.music.remoteclient.generated.Item.MediaType.AUDIOBOOK
                com.apple.android.music.remoteclient.generated.Item$MediaType r5 = com.apple.android.music.remoteclient.generated.Item.MediaType.MOVIE
                com.apple.android.music.remoteclient.generated.Item$MediaType r6 = com.apple.android.music.remoteclient.generated.Item.MediaType.TV_EPISODE
                com.apple.android.music.remoteclient.generated.Item$MediaType r7 = com.apple.android.music.remoteclient.generated.Item.MediaType.VIDEO_PODCAST
                com.apple.android.music.remoteclient.generated.Item$MediaType[] r0 = new com.apple.android.music.remoteclient.generated.Item.MediaType[]{r0, r1, r2, r3, r4, r5, r6, r7}
                return r0
        }

        static {
                com.apple.android.music.remoteclient.generated.Item$MediaType r0 = new com.apple.android.music.remoteclient.generated.Item$MediaType
                java.lang.String r1 = "UNKNOWN"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.Item.MediaType.UNKNOWN = r0
                com.apple.android.music.remoteclient.generated.Item$MediaType r0 = new com.apple.android.music.remoteclient.generated.Item$MediaType
                java.lang.String r1 = "SONG"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.Item.MediaType.SONG = r0
                com.apple.android.music.remoteclient.generated.Item$MediaType r0 = new com.apple.android.music.remoteclient.generated.Item$MediaType
                java.lang.String r1 = "MUSIC_VIDEO"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.Item.MediaType.MUSIC_VIDEO = r0
                com.apple.android.music.remoteclient.generated.Item$MediaType r0 = new com.apple.android.music.remoteclient.generated.Item$MediaType
                java.lang.String r1 = "AUDIO_PODCAST"
                r2 = 3
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.Item.MediaType.AUDIO_PODCAST = r0
                com.apple.android.music.remoteclient.generated.Item$MediaType r0 = new com.apple.android.music.remoteclient.generated.Item$MediaType
                java.lang.String r1 = "AUDIOBOOK"
                r2 = 4
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.Item.MediaType.AUDIOBOOK = r0
                com.apple.android.music.remoteclient.generated.Item$MediaType r0 = new com.apple.android.music.remoteclient.generated.Item$MediaType
                java.lang.String r1 = "MOVIE"
                r2 = 5
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.Item.MediaType.MOVIE = r0
                com.apple.android.music.remoteclient.generated.Item$MediaType r0 = new com.apple.android.music.remoteclient.generated.Item$MediaType
                java.lang.String r1 = "TV_EPISODE"
                r2 = 6
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.Item.MediaType.TV_EPISODE = r0
                com.apple.android.music.remoteclient.generated.Item$MediaType r0 = new com.apple.android.music.remoteclient.generated.Item$MediaType
                java.lang.String r1 = "VIDEO_PODCAST"
                r2 = 7
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.Item.MediaType.VIDEO_PODCAST = r0
                com.apple.android.music.remoteclient.generated.Item$MediaType[] r0 = $values()
                com.apple.android.music.remoteclient.generated.Item.MediaType.$VALUES = r0
                com.apple.android.music.remoteclient.generated.Item$MediaType$1 r0 = new com.apple.android.music.remoteclient.generated.Item$MediaType$1
                r0.<init>()
                com.apple.android.music.remoteclient.generated.Item.MediaType.internalValueMap = r0
                com.apple.android.music.remoteclient.generated.Item$MediaType[] r0 = values()
                com.apple.android.music.remoteclient.generated.Item.MediaType.VALUES = r0
                return
        }

        private MediaType(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static com.apple.android.music.remoteclient.generated.Item.MediaType forNumber(int r0) {
                switch(r0) {
                    case 0: goto L1a;
                    case 1: goto L17;
                    case 2: goto L14;
                    case 3: goto L11;
                    case 4: goto Le;
                    case 5: goto Lb;
                    case 6: goto L8;
                    case 7: goto L5;
                    default: goto L3;
                }
            L3:
                r0 = 0
                return r0
            L5:
                com.apple.android.music.remoteclient.generated.Item$MediaType r0 = com.apple.android.music.remoteclient.generated.Item.MediaType.VIDEO_PODCAST
                return r0
            L8:
                com.apple.android.music.remoteclient.generated.Item$MediaType r0 = com.apple.android.music.remoteclient.generated.Item.MediaType.TV_EPISODE
                return r0
            Lb:
                com.apple.android.music.remoteclient.generated.Item$MediaType r0 = com.apple.android.music.remoteclient.generated.Item.MediaType.MOVIE
                return r0
            Le:
                com.apple.android.music.remoteclient.generated.Item$MediaType r0 = com.apple.android.music.remoteclient.generated.Item.MediaType.AUDIOBOOK
                return r0
            L11:
                com.apple.android.music.remoteclient.generated.Item$MediaType r0 = com.apple.android.music.remoteclient.generated.Item.MediaType.AUDIO_PODCAST
                return r0
            L14:
                com.apple.android.music.remoteclient.generated.Item$MediaType r0 = com.apple.android.music.remoteclient.generated.Item.MediaType.MUSIC_VIDEO
                return r0
            L17:
                com.apple.android.music.remoteclient.generated.Item$MediaType r0 = com.apple.android.music.remoteclient.generated.Item.MediaType.SONG
                return r0
            L1a:
                com.apple.android.music.remoteclient.generated.Item$MediaType r0 = com.apple.android.music.remoteclient.generated.Item.MediaType.UNKNOWN
                return r0
        }

        public static final com.google.protobuf.C4908q.e getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.Item.getDescriptor()
                java.util.List r0 = r0.r()
                r1 = 0
                java.lang.Object r0 = r0.get(r1)
                com.google.protobuf.q$e r0 = (com.google.protobuf.C4908q.e) r0
                return r0
        }

        public static com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.Item.MediaType> internalGetValueMap() {
                com.google.protobuf.K$d<com.apple.android.music.remoteclient.generated.Item$MediaType> r0 = com.apple.android.music.remoteclient.generated.Item.MediaType.internalValueMap
                return r0
        }

        @java.lang.Deprecated
        public static com.apple.android.music.remoteclient.generated.Item.MediaType valueOf(int r0) {
                com.apple.android.music.remoteclient.generated.Item$MediaType r0 = forNumber(r0)
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.Item.MediaType valueOf(com.google.protobuf.C4908q.f r2) {
                com.google.protobuf.q$e r0 = r2.f56416d
                com.google.protobuf.q$e r1 = getDescriptor()
                if (r0 != r1) goto Lf
                com.apple.android.music.remoteclient.generated.Item$MediaType[] r0 = com.apple.android.music.remoteclient.generated.Item.MediaType.VALUES
                int r2 = r2.f56413a
                r2 = r0[r2]
                return r2
            Lf:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "EnumValueDescriptor is not for this type."
                r2.<init>(r0)
                throw r2
        }

        public static com.apple.android.music.remoteclient.generated.Item.MediaType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.remoteclient.generated.Item$MediaType> r0 = com.apple.android.music.remoteclient.generated.Item.MediaType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.remoteclient.generated.Item$MediaType r1 = (com.apple.android.music.remoteclient.generated.Item.MediaType) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.Item.MediaType[] values() {
                com.apple.android.music.remoteclient.generated.Item$MediaType[] r0 = com.apple.android.music.remoteclient.generated.Item.MediaType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.remoteclient.generated.Item$MediaType[] r0 = (com.apple.android.music.remoteclient.generated.Item.MediaType[]) r0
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
            com.apple.android.music.remoteclient.generated.Item r0 = new com.apple.android.music.remoteclient.generated.Item
            r0.<init>()
            com.apple.android.music.remoteclient.generated.Item.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.Item$1 r0 = new com.apple.android.music.remoteclient.generated.Item$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.Item.PARSER = r0
            return
    }

    private Item() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.excludeFromShuffle_ = r0
            r1 = -1
            r2.memoizedIsInitialized = r1
            r2.mediaType_ = r0
            return
    }

    public /* synthetic */ Item(com.apple.android.music.remoteclient.generated.Item.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private Item(com.google.protobuf.I.b<?> r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 0
            r0.mediaType_ = r1
            r0.excludeFromShuffle_ = r1
            r1 = -1
            r0.memoizedIsInitialized = r1
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.Item r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* synthetic */ boolean access$000() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* bridge */ /* synthetic */ void b(int r0, com.apple.android.music.remoteclient.generated.Item r1) {
            r1.bitField0_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void c(com.apple.android.music.remoteclient.generated.Item r0, boolean r1) {
            r0.excludeFromShuffle_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void d(com.apple.android.music.remoteclient.generated.Item r0, com.apple.android.music.remoteclient.generated.ItemIdentifierSet r1) {
            r0.identifierSet_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void e(int r0, com.apple.android.music.remoteclient.generated.Item r1) {
            r1.mediaType_ = r0
            return
    }

    public static com.apple.android.music.remoteclient.generated.Item getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.Item r0 = com.apple.android.music.remoteclient.generated.Item.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_Item_descriptor
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.Item.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.Item r0 = com.apple.android.music.remoteclient.generated.Item.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.Item.Builder newBuilder(com.apple.android.music.remoteclient.generated.Item r1) {
            com.apple.android.music.remoteclient.generated.Item r0 = com.apple.android.music.remoteclient.generated.Item.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.Item$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Item parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Item> r0 = com.apple.android.music.remoteclient.generated.Item.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.Item r1 = (com.apple.android.music.remoteclient.generated.Item) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Item parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Item> r0 = com.apple.android.music.remoteclient.generated.Item.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.Item r1 = (com.apple.android.music.remoteclient.generated.Item) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Item parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Item> r0 = com.apple.android.music.remoteclient.generated.Item.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.Item r1 = (com.apple.android.music.remoteclient.generated.Item) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Item parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Item> r0 = com.apple.android.music.remoteclient.generated.Item.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.Item r1 = (com.apple.android.music.remoteclient.generated.Item) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Item parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Item> r0 = com.apple.android.music.remoteclient.generated.Item.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.Item r1 = (com.apple.android.music.remoteclient.generated.Item) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Item parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Item> r0 = com.apple.android.music.remoteclient.generated.Item.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.Item r1 = (com.apple.android.music.remoteclient.generated.Item) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Item parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Item> r0 = com.apple.android.music.remoteclient.generated.Item.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.Item r1 = (com.apple.android.music.remoteclient.generated.Item) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Item parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Item> r0 = com.apple.android.music.remoteclient.generated.Item.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.Item r1 = (com.apple.android.music.remoteclient.generated.Item) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Item parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Item> r0 = com.apple.android.music.remoteclient.generated.Item.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.Item r1 = (com.apple.android.music.remoteclient.generated.Item) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Item parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Item> r0 = com.apple.android.music.remoteclient.generated.Item.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.Item r1 = (com.apple.android.music.remoteclient.generated.Item) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Item parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Item> r0 = com.apple.android.music.remoteclient.generated.Item.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.Item r1 = (com.apple.android.music.remoteclient.generated.Item) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Item parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Item> r0 = com.apple.android.music.remoteclient.generated.Item.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.Item r1 = (com.apple.android.music.remoteclient.generated.Item) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.Item> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Item> r0 = com.apple.android.music.remoteclient.generated.Item.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.Item
            if (r1 != 0) goto Ld
            boolean r4 = super.equals(r5)
            return r4
        Ld:
            com.apple.android.music.remoteclient.generated.Item r5 = (com.apple.android.music.remoteclient.generated.Item) r5
            boolean r1 = r4.hasMediaType()
            boolean r2 = r5.hasMediaType()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r4.hasMediaType()
            if (r1 == 0) goto L28
            int r1 = r4.mediaType_
            int r2 = r5.mediaType_
            if (r1 == r2) goto L28
            return r3
        L28:
            boolean r1 = r4.hasIdentifierSet()
            boolean r2 = r5.hasIdentifierSet()
            if (r1 == r2) goto L33
            return r3
        L33:
            boolean r1 = r4.hasIdentifierSet()
            if (r1 == 0) goto L48
            com.apple.android.music.remoteclient.generated.ItemIdentifierSet r1 = r4.getIdentifierSet()
            com.apple.android.music.remoteclient.generated.ItemIdentifierSet r2 = r5.getIdentifierSet()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L48
            return r3
        L48:
            boolean r1 = r4.hasExcludeFromShuffle()
            boolean r2 = r5.hasExcludeFromShuffle()
            if (r1 == r2) goto L53
            return r3
        L53:
            boolean r1 = r4.hasExcludeFromShuffle()
            if (r1 == 0) goto L64
            boolean r1 = r4.getExcludeFromShuffle()
            boolean r2 = r5.getExcludeFromShuffle()
            if (r1 == r2) goto L64
            return r3
        L64:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L73
            return r3
        L73:
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.Item getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Item r0 = com.apple.android.music.remoteclient.generated.Item.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Item r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Item r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemOrBuilder
    public boolean getExcludeFromShuffle() {
            r0 = this;
            boolean r0 = r0.excludeFromShuffle_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemOrBuilder
    public com.apple.android.music.remoteclient.generated.ItemIdentifierSet getIdentifierSet() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ItemIdentifierSet r0 = r0.identifierSet_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.ItemIdentifierSet r0 = com.apple.android.music.remoteclient.generated.ItemIdentifierSet.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemOrBuilder
    public com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder getIdentifierSetOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ItemIdentifierSet r0 = r0.identifierSet_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.ItemIdentifierSet r0 = com.apple.android.music.remoteclient.generated.ItemIdentifierSet.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemOrBuilder
    public com.apple.android.music.remoteclient.generated.Item.MediaType getMediaType() {
            r0 = this;
            int r0 = r0.mediaType_
            com.apple.android.music.remoteclient.generated.Item$MediaType r0 = com.apple.android.music.remoteclient.generated.Item.MediaType.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.Item$MediaType r0 = com.apple.android.music.remoteclient.generated.Item.MediaType.UNKNOWN
        La:
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.Item> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Item> r0 = com.apple.android.music.remoteclient.generated.Item.PARSER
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
            int r0 = r3.mediaType_
            int r0 = com.google.protobuf.AbstractC4896k.f(r1, r0)
            goto L14
        L13:
            r0 = 0
        L14:
            int r1 = r3.bitField0_
            r2 = 2
            r1 = r1 & r2
            if (r1 == 0) goto L23
            com.apple.android.music.remoteclient.generated.ItemIdentifierSet r1 = r3.getIdentifierSet()
            int r1 = com.google.protobuf.AbstractC4896k.o(r2, r1)
            int r0 = r0 + r1
        L23:
            int r1 = r3.bitField0_
            r1 = r1 & 4
            if (r1 == 0) goto L2f
            r1 = 3
            int r1 = com.google.protobuf.AbstractC4896k.b(r1)
            int r0 = r0 + r1
        L2f:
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

    @Override // com.apple.android.music.remoteclient.generated.ItemOrBuilder
    public boolean hasExcludeFromShuffle() {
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

    @Override // com.apple.android.music.remoteclient.generated.ItemOrBuilder
    public boolean hasIdentifierSet() {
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

    @Override // com.apple.android.music.remoteclient.generated.ItemOrBuilder
    public boolean hasMediaType() {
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
            boolean r1 = r4.hasMediaType()
            r2 = 53
            if (r1 == 0) goto L21
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r4.mediaType_
            int r0 = r0 + r1
        L21:
            boolean r1 = r4.hasIdentifierSet()
            if (r1 == 0) goto L37
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.ItemIdentifierSet r1 = r4.getIdentifierSet()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L37:
            boolean r1 = r4.hasExcludeFromShuffle()
            if (r1 == 0) goto L4d
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r4.getExcludeFromShuffle()
            int r1 = com.google.protobuf.K.b(r1)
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_Item_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.Item> r0 = com.apple.android.music.remoteclient.generated.Item.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.Item$Builder> r1 = com.apple.android.music.remoteclient.generated.Item.Builder.class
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
    public com.apple.android.music.remoteclient.generated.Item.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Item$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.Item.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.Item$Builder r1 = new com.apple.android.music.remoteclient.generated.Item$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Item r0 = new com.apple.android.music.remoteclient.generated.Item
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.Item.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.Item r0 = com.apple.android.music.remoteclient.generated.Item.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.Item$Builder r2 = new com.apple.android.music.remoteclient.generated.Item$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.Item$Builder r0 = new com.apple.android.music.remoteclient.generated.Item$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.Item$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Item$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r3) throws java.io.IOException {
            r2 = this;
            int r0 = r2.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            int r0 = r2.mediaType_
            r3.H(r1, r0)
        Lb:
            int r0 = r2.bitField0_
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L18
            com.apple.android.music.remoteclient.generated.ItemIdentifierSet r0 = r2.getIdentifierSet()
            r3.J(r1, r0)
        L18:
            int r0 = r2.bitField0_
            r0 = r0 & 4
            if (r0 == 0) goto L24
            r0 = 3
            boolean r1 = r2.excludeFromShuffle_
            r3.x(r0, r1)
        L24:
            com.google.protobuf.M0 r2 = r2.getUnknownFields()
            r2.writeTo(r3)
            return
    }
}
