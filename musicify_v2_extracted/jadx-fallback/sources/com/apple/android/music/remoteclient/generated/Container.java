package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Container extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.ContainerOrBuilder {
    public static final int CONTAINERTYPE_FIELD_NUMBER = 1;
    private static final com.apple.android.music.remoteclient.generated.Container DEFAULT_INSTANCE = null;
    public static final int IDENTIFIERSET_FIELD_NUMBER = 2;
    public static final int ITEM_FIELD_NUMBER = 3;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.Container> PARSER = null;
    public static final int PLAYACTIVITYFEATURENAME_FIELD_NUMBER = 4;
    public static final int PLAYACTIVITYQUEUEGROUPINGID_FIELD_NUMBER = 5;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private int containerType_;
    private com.apple.android.music.remoteclient.generated.ContainerIdentifierSet identifierSet_;
    private java.util.List<com.apple.android.music.remoteclient.generated.Item> item_;
    private byte memoizedIsInitialized;
    private volatile java.lang.Object playActivityFeatureName_;
    private volatile java.lang.Object playActivityQueueGroupingID_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.Container.Builder> implements com.apple.android.music.remoteclient.generated.ContainerOrBuilder {
        private int bitField0_;
        private int containerType_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet, com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder, com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder> identifierSetBuilder_;
        private com.apple.android.music.remoteclient.generated.ContainerIdentifierSet identifierSet_;
        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Item, com.apple.android.music.remoteclient.generated.Item.Builder, com.apple.android.music.remoteclient.generated.ItemOrBuilder> itemBuilder_;
        private java.util.List<com.apple.android.music.remoteclient.generated.Item> item_;
        private java.lang.Object playActivityFeatureName_;
        private java.lang.Object playActivityQueueGroupingID_;

        private Builder() {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.containerType_ = r0
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.item_ = r0
                java.lang.String r0 = ""
                r1.playActivityFeatureName_ = r0
                r1.playActivityQueueGroupingID_ = r0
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
                r0.containerType_ = r1
                java.util.List r1 = java.util.Collections.EMPTY_LIST
                r0.item_ = r1
                java.lang.String r1 = ""
                r0.playActivityFeatureName_ = r1
                r0.playActivityQueueGroupingID_ = r1
                r0.maybeForceBuilderInitialization()
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.Container r4) {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                int r1 = r3.containerType_
                com.apple.android.music.remoteclient.generated.Container.f(r1, r4)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 2
                if (r2 == 0) goto L24
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet, com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder, com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder> r2 = r3.identifierSetBuilder_
                if (r2 != 0) goto L19
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r2 = r3.identifierSet_
                goto L1f
            L19:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r2 = (com.apple.android.music.remoteclient.generated.ContainerIdentifierSet) r2
            L1f:
                com.apple.android.music.remoteclient.generated.Container.g(r4, r2)
                r1 = r1 | 2
            L24:
                r2 = r0 & 8
                if (r2 == 0) goto L2f
                java.lang.Object r2 = r3.playActivityFeatureName_
                com.apple.android.music.remoteclient.generated.Container.i(r4, r2)
                r1 = r1 | 4
            L2f:
                r0 = r0 & 16
                if (r0 == 0) goto L3a
                java.lang.Object r3 = r3.playActivityQueueGroupingID_
                com.apple.android.music.remoteclient.generated.Container.j(r4, r3)
                r1 = r1 | 8
            L3a:
                int r3 = com.apple.android.music.remoteclient.generated.Container.a(r4)
                r3 = r3 | r1
                com.apple.android.music.remoteclient.generated.Container.e(r3, r4)
                return
        }

        private void buildPartialRepeatedFields(com.apple.android.music.remoteclient.generated.Container r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Item, com.apple.android.music.remoteclient.generated.Item$Builder, com.apple.android.music.remoteclient.generated.ItemOrBuilder> r0 = r1.itemBuilder_
                if (r0 != 0) goto L1e
                int r0 = r1.bitField0_
                r0 = r0 & 4
                if (r0 == 0) goto L18
                java.util.List<com.apple.android.music.remoteclient.generated.Item> r0 = r1.item_
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                r1.item_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
            L18:
                java.util.List<com.apple.android.music.remoteclient.generated.Item> r1 = r1.item_
                com.apple.android.music.remoteclient.generated.Container.h(r2, r1)
                return
            L1e:
                java.util.List r1 = r0.g()
                com.apple.android.music.remoteclient.generated.Container.h(r2, r1)
                return
        }

        private void ensureItemIsMutable() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & 4
                if (r0 != 0) goto L15
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<com.apple.android.music.remoteclient.generated.Item> r1 = r2.item_
                r0.<init>(r1)
                r2.item_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 4
                r2.bitField0_ = r0
            L15:
                return
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_Container_descriptor
                return r0
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet, com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder, com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder> getIdentifierSetFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet, com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder, com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder> r0 = r4.identifierSetBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r1 = r4.getIdentifierSet()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.identifierSetBuilder_ = r0
                r0 = 0
                r4.identifierSet_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet, com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder, com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder> r4 = r4.identifierSetBuilder_
                return r4
        }

        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Item, com.apple.android.music.remoteclient.generated.Item.Builder, com.apple.android.music.remoteclient.generated.ItemOrBuilder> getItemFieldBuilder() {
                r5 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Item, com.apple.android.music.remoteclient.generated.Item$Builder, com.apple.android.music.remoteclient.generated.ItemOrBuilder> r0 = r5.itemBuilder_
                if (r0 != 0) goto L21
                com.google.protobuf.z0 r0 = new com.google.protobuf.z0
                java.util.List<com.apple.android.music.remoteclient.generated.Item> r1 = r5.item_
                int r2 = r5.bitField0_
                r2 = r2 & 4
                if (r2 == 0) goto L10
                r2 = 1
                goto L11
            L10:
                r2 = 0
            L11:
                com.google.protobuf.I$c r3 = r5.getParentForChildren()
                boolean r4 = r5.isClean()
                r0.<init>(r1, r2, r3, r4)
                r5.itemBuilder_ = r0
                r0 = 0
                r5.item_ = r0
            L21:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Item, com.apple.android.music.remoteclient.generated.Item$Builder, com.apple.android.music.remoteclient.generated.ItemOrBuilder> r5 = r5.itemBuilder_
                return r5
        }

        private void maybeForceBuilderInitialization() {
                r1 = this;
                boolean r0 = com.apple.android.music.remoteclient.generated.Container.access$000()
                if (r0 == 0) goto Lc
                r1.getIdentifierSetFieldBuilder()
                r1.getItemFieldBuilder()
            Lc:
                return
        }

        public com.apple.android.music.remoteclient.generated.Container.Builder addAllItem(java.lang.Iterable<? extends com.apple.android.music.remoteclient.generated.Item> r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Item, com.apple.android.music.remoteclient.generated.Item$Builder, com.apple.android.music.remoteclient.generated.ItemOrBuilder> r0 = r1.itemBuilder_
                if (r0 != 0) goto L10
                r1.ensureItemIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.Item> r0 = r1.item_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
            L10:
                r0.b(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Container.Builder addItem(int r2, com.apple.android.music.remoteclient.generated.Item.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Item, com.apple.android.music.remoteclient.generated.Item$Builder, com.apple.android.music.remoteclient.generated.ItemOrBuilder> r0 = r1.itemBuilder_
                if (r0 != 0) goto L14
                r1.ensureItemIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.Item> r0 = r1.item_
                com.apple.android.music.remoteclient.generated.Item r3 = r3.build()
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.Item r3 = r3.build()
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Container.Builder addItem(int r2, com.apple.android.music.remoteclient.generated.Item r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Item, com.apple.android.music.remoteclient.generated.Item$Builder, com.apple.android.music.remoteclient.generated.ItemOrBuilder> r0 = r1.itemBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureItemIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.Item> r0 = r1.item_
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Container.Builder addItem(com.apple.android.music.remoteclient.generated.Item.Builder r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Item, com.apple.android.music.remoteclient.generated.Item$Builder, com.apple.android.music.remoteclient.generated.ItemOrBuilder> r0 = r1.itemBuilder_
                if (r0 != 0) goto L14
                r1.ensureItemIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.Item> r0 = r1.item_
                com.apple.android.music.remoteclient.generated.Item r2 = r2.build()
                r0.add(r2)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.Item r2 = r2.build()
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Container.Builder addItem(com.apple.android.music.remoteclient.generated.Item r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Item, com.apple.android.music.remoteclient.generated.Item$Builder, com.apple.android.music.remoteclient.generated.ItemOrBuilder> r0 = r1.itemBuilder_
                if (r0 != 0) goto L13
                r2.getClass()
                r1.ensureItemIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.Item> r0 = r1.item_
                r0.add(r2)
                r1.onChanged()
                return r1
            L13:
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Item.Builder addItemBuilder() {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getItemFieldBuilder()
                com.apple.android.music.remoteclient.generated.Item r0 = com.apple.android.music.remoteclient.generated.Item.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.d(r0)
                com.apple.android.music.remoteclient.generated.Item$Builder r1 = (com.apple.android.music.remoteclient.generated.Item.Builder) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Item.Builder addItemBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getItemFieldBuilder()
                com.apple.android.music.remoteclient.generated.Item r0 = com.apple.android.music.remoteclient.generated.Item.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.c(r2, r0)
                com.apple.android.music.remoteclient.generated.Item$Builder r1 = (com.apple.android.music.remoteclient.generated.Item.Builder) r1
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.Container.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = (com.apple.android.music.remoteclient.generated.Container.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.Container build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.Container r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.Container r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.Container buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.Container r0 = new com.apple.android.music.remoteclient.generated.Container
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
                com.apple.android.music.remoteclient.generated.Container r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.Container.Builder clear() {
                r2 = this;
                super.clear()
                r0 = 0
                r2.bitField0_ = r0
                r2.containerType_ = r0
                r0 = 0
                r2.identifierSet_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet, com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder, com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder> r1 = r2.identifierSetBuilder_
                if (r1 == 0) goto L13
                r1.f55632a = r0
                r2.identifierSetBuilder_ = r0
            L13:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Item, com.apple.android.music.remoteclient.generated.Item$Builder, com.apple.android.music.remoteclient.generated.ItemOrBuilder> r1 = r2.itemBuilder_
                if (r1 != 0) goto L1c
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r2.item_ = r0
                goto L21
            L1c:
                r2.item_ = r0
                r1.h()
            L21:
                int r0 = r2.bitField0_
                r0 = r0 & (-5)
                r2.bitField0_ = r0
                java.lang.String r0 = ""
                r2.playActivityFeatureName_ = r0
                r2.playActivityQueueGroupingID_ = r0
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.Container.Builder clearContainerType() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r0 = 0
                r1.containerType_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.Container.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = (com.apple.android.music.remoteclient.generated.Container.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.clearField(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.Container.Builder clearIdentifierSet() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-3)
                r2.bitField0_ = r0
                r0 = 0
                r2.identifierSet_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet, com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder, com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder> r1 = r2.identifierSetBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.identifierSetBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.Container.Builder clearItem() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Item, com.apple.android.music.remoteclient.generated.Item$Builder, com.apple.android.music.remoteclient.generated.ItemOrBuilder> r0 = r1.itemBuilder_
                if (r0 != 0) goto L12
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.item_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
            L12:
                r0.h()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.Container.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = (com.apple.android.music.remoteclient.generated.Container.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.Container.Builder clearPlayActivityFeatureName() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.Container r0 = com.apple.android.music.remoteclient.generated.Container.getDefaultInstance()
                java.lang.String r0 = r0.getPlayActivityFeatureName()
                r1.playActivityFeatureName_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-9)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Container.Builder clearPlayActivityQueueGroupingID() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.Container r0 = com.apple.android.music.remoteclient.generated.Container.getDefaultInstance()
                java.lang.String r0 = r0.getPlayActivityQueueGroupingID()
                r1.playActivityQueueGroupingID_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-17)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.Container.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = (com.apple.android.music.remoteclient.generated.Container.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public com.apple.android.music.remoteclient.generated.Container.ContainerType getContainerType() {
                r0 = this;
                int r0 = r0.containerType_
                com.apple.android.music.remoteclient.generated.Container$ContainerType r0 = com.apple.android.music.remoteclient.generated.Container.ContainerType.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.Container$ContainerType r0 = com.apple.android.music.remoteclient.generated.Container.ContainerType.UNKNOWN
            La:
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.Container getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container r0 = com.apple.android.music.remoteclient.generated.Container.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_Container_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet getIdentifierSet() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet, com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder, com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder> r0 = r1.identifierSetBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r1 = r1.identifierSet_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r1 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r1 = (com.apple.android.music.remoteclient.generated.ContainerIdentifierSet) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder getIdentifierSetBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 2
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getIdentifierSetFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r1 = (com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder getIdentifierSetOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet, com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder, com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder> r0 = r1.identifierSetBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder r1 = (com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r1 = r1.identifierSet_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r1 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public com.apple.android.music.remoteclient.generated.Item getItem(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Item, com.apple.android.music.remoteclient.generated.Item$Builder, com.apple.android.music.remoteclient.generated.ItemOrBuilder> r0 = r1.itemBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.Item> r1 = r1.item_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.Item r1 = (com.apple.android.music.remoteclient.generated.Item) r1
                return r1
            Ld:
                r1 = 0
                com.google.protobuf.a r1 = r0.m(r2, r1)
                com.apple.android.music.remoteclient.generated.Item r1 = (com.apple.android.music.remoteclient.generated.Item) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Item.Builder getItemBuilder(int r1) {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getItemFieldBuilder()
                com.google.protobuf.a$a r0 = r0.k(r1)
                com.apple.android.music.remoteclient.generated.Item$Builder r0 = (com.apple.android.music.remoteclient.generated.Item.Builder) r0
                return r0
        }

        public java.util.List<com.apple.android.music.remoteclient.generated.Item.Builder> getItemBuilderList() {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getItemFieldBuilder()
                com.google.protobuf.z0$a r0 = r0.l()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public int getItemCount() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Item, com.apple.android.music.remoteclient.generated.Item$Builder, com.apple.android.music.remoteclient.generated.ItemOrBuilder> r0 = r1.itemBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.Item> r1 = r1.item_
                int r1 = r1.size()
                return r1
            Lb:
                java.util.List<MType extends com.google.protobuf.a> r1 = r0.f56488b
                int r1 = r1.size()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public java.util.List<com.apple.android.music.remoteclient.generated.Item> getItemList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Item, com.apple.android.music.remoteclient.generated.Item$Builder, com.apple.android.music.remoteclient.generated.ItemOrBuilder> r0 = r1.itemBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.Item> r1 = r1.item_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
            Lb:
                com.google.protobuf.z0$b r1 = r0.n()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public com.apple.android.music.remoteclient.generated.ItemOrBuilder getItemOrBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Item, com.apple.android.music.remoteclient.generated.Item$Builder, com.apple.android.music.remoteclient.generated.ItemOrBuilder> r0 = r1.itemBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.Item> r1 = r1.item_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.ItemOrBuilder r1 = (com.apple.android.music.remoteclient.generated.ItemOrBuilder) r1
                return r1
            Ld:
                com.google.protobuf.j0 r1 = r0.o(r2)
                com.apple.android.music.remoteclient.generated.ItemOrBuilder r1 = (com.apple.android.music.remoteclient.generated.ItemOrBuilder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public java.util.List<? extends com.apple.android.music.remoteclient.generated.ItemOrBuilder> getItemOrBuilderList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Item, com.apple.android.music.remoteclient.generated.Item$Builder, com.apple.android.music.remoteclient.generated.ItemOrBuilder> r0 = r1.itemBuilder_
                if (r0 == 0) goto L9
                com.google.protobuf.z0$c r1 = r0.p()
                return r1
            L9:
                java.util.List<com.apple.android.music.remoteclient.generated.Item> r1 = r1.item_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public java.lang.String getPlayActivityFeatureName() {
                r2 = this;
                java.lang.Object r0 = r2.playActivityFeatureName_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.playActivityFeatureName_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public com.google.protobuf.AbstractC4890h getPlayActivityFeatureNameBytes() {
                r2 = this;
                java.lang.Object r0 = r2.playActivityFeatureName_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.playActivityFeatureName_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public java.lang.String getPlayActivityQueueGroupingID() {
                r2 = this;
                java.lang.Object r0 = r2.playActivityQueueGroupingID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.playActivityQueueGroupingID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public com.google.protobuf.AbstractC4890h getPlayActivityQueueGroupingIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.playActivityQueueGroupingID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.playActivityQueueGroupingID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public boolean hasContainerType() {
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

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public boolean hasPlayActivityFeatureName() {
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

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public boolean hasPlayActivityQueueGroupingID() {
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

        @Override // com.google.protobuf.I.b
        public com.google.protobuf.I.f internalGetFieldAccessorTable() {
                r2 = this;
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_Container_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.Container> r0 = com.apple.android.music.remoteclient.generated.Container.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.Container$Builder> r1 = com.apple.android.music.remoteclient.generated.Container.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.Container.Builder mergeFrom(com.apple.android.music.remoteclient.generated.Container r3) {
                r2 = this;
                com.apple.android.music.remoteclient.generated.Container r0 = com.apple.android.music.remoteclient.generated.Container.getDefaultInstance()
                if (r3 != r0) goto L7
                return r2
            L7:
                boolean r0 = r3.hasContainerType()
                if (r0 == 0) goto L14
                com.apple.android.music.remoteclient.generated.Container$ContainerType r0 = r3.getContainerType()
                r2.setContainerType(r0)
            L14:
                boolean r0 = r3.hasIdentifierSet()
                if (r0 == 0) goto L21
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0 = r3.getIdentifierSet()
                r2.mergeIdentifierSet(r0)
            L21:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Item, com.apple.android.music.remoteclient.generated.Item$Builder, com.apple.android.music.remoteclient.generated.ItemOrBuilder> r0 = r2.itemBuilder_
                if (r0 != 0) goto L54
                java.util.List r0 = com.apple.android.music.remoteclient.generated.Container.b(r3)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L91
                java.util.List<com.apple.android.music.remoteclient.generated.Item> r0 = r2.item_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L44
                java.util.List r0 = com.apple.android.music.remoteclient.generated.Container.b(r3)
                r2.item_ = r0
                int r0 = r2.bitField0_
                r0 = r0 & (-5)
                r2.bitField0_ = r0
                goto L50
            L44:
                r2.ensureItemIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.Item> r0 = r2.item_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.Container.b(r3)
                r0.addAll(r1)
            L50:
                r2.onChanged()
                goto L91
            L54:
                java.util.List r0 = com.apple.android.music.remoteclient.generated.Container.b(r3)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L91
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Item, com.apple.android.music.remoteclient.generated.Item$Builder, com.apple.android.music.remoteclient.generated.ItemOrBuilder> r0 = r2.itemBuilder_
                java.util.List<MType extends com.google.protobuf.a> r0 = r0.f56488b
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L88
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Item, com.apple.android.music.remoteclient.generated.Item$Builder, com.apple.android.music.remoteclient.generated.ItemOrBuilder> r0 = r2.itemBuilder_
                r1 = 0
                r0.f56487a = r1
                r2.itemBuilder_ = r1
                java.util.List r0 = com.apple.android.music.remoteclient.generated.Container.b(r3)
                r2.item_ = r0
                int r0 = r2.bitField0_
                r0 = r0 & (-5)
                r2.bitField0_ = r0
                boolean r0 = com.apple.android.music.remoteclient.generated.Container.access$100()
                if (r0 == 0) goto L85
                com.google.protobuf.z0 r1 = r2.getItemFieldBuilder()
            L85:
                r2.itemBuilder_ = r1
                goto L91
            L88:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Item, com.apple.android.music.remoteclient.generated.Item$Builder, com.apple.android.music.remoteclient.generated.ItemOrBuilder> r0 = r2.itemBuilder_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.Container.b(r3)
                r0.b(r1)
            L91:
                boolean r0 = r3.hasPlayActivityFeatureName()
                if (r0 == 0) goto La6
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.Container.c(r3)
                r2.playActivityFeatureName_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 8
                r2.bitField0_ = r0
                r2.onChanged()
            La6:
                boolean r0 = r3.hasPlayActivityQueueGroupingID()
                if (r0 == 0) goto Lbb
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.Container.d(r3)
                r2.playActivityQueueGroupingID_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 16
                r2.bitField0_ = r0
                r2.onChanged()
            Lbb:
                com.google.protobuf.M0 r3 = r3.getUnknownFields()
                r2.mergeUnknownFields(r3)
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.Container.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.Container
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.Container r2 = (com.apple.android.music.remoteclient.generated.Container) r2
                com.apple.android.music.remoteclient.generated.Container$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.Container.Builder mergeFrom(com.google.protobuf.AbstractC4892i r6, com.google.protobuf.C4919x r7) throws java.io.IOException {
                r5 = this;
                r7.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto L91
                int r1 = r6.F()     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                r2 = 1
                if (r1 == 0) goto L27
                r3 = 8
                if (r1 == r3) goto L71
                r4 = 18
                if (r1 == r4) goto L5f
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
                goto L8d
            L2b:
                r6 = move-exception
                goto L88
            L2d:
                com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                r5.playActivityQueueGroupingID_ = r1     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                r1 = r1 | 16
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                goto L4
            L3a:
                com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                r5.playActivityFeatureName_ = r1     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                r1 = r1 | r3
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                goto L4
            L46:
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Item> r1 = com.apple.android.music.remoteclient.generated.Item.PARSER     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                com.google.protobuf.g0 r1 = r6.v(r1, r7)     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                com.apple.android.music.remoteclient.generated.Item r1 = (com.apple.android.music.remoteclient.generated.Item) r1     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Item, com.apple.android.music.remoteclient.generated.Item$Builder, com.apple.android.music.remoteclient.generated.ItemOrBuilder> r2 = r5.itemBuilder_     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                if (r2 != 0) goto L5b
                r5.ensureItemIsMutable()     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                java.util.List<com.apple.android.music.remoteclient.generated.Item> r2 = r5.item_     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                r2.add(r1)     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                goto L4
            L5b:
                r2.f(r1)     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                goto L4
            L5f:
                com.google.protobuf.C0 r1 = r5.getIdentifierSetFieldBuilder()     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                r6.w(r1, r7)     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                r1 = r1 | 2
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                goto L4
            L71:
                int r1 = r6.o()     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                com.apple.android.music.remoteclient.generated.Container$ContainerType r3 = com.apple.android.music.remoteclient.generated.Container.ContainerType.forNumber(r1)     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                if (r3 != 0) goto L7f
                r5.mergeUnknownVarintField(r2, r1)     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                goto L4
            L7f:
                r5.containerType_ = r1     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                r1 = r1 | r2
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L29 com.google.protobuf.L -> L2b
                goto L4
            L88:
                java.io.IOException r6 = r6.i()     // Catch: java.lang.Throwable -> L29
                throw r6     // Catch: java.lang.Throwable -> L29
            L8d:
                r5.onChanged()
                throw r6
            L91:
                r5.onChanged()
                return r5
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.Container.Builder mergeIdentifierSet(com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet, com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder, com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder> r0 = r2.identifierSetBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 2
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0 = r2.identifierSet_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r1 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r0 = r2.getIdentifierSetBuilder()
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
        public final com.apple.android.music.remoteclient.generated.Container.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = (com.apple.android.music.remoteclient.generated.Container.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.Container.Builder removeItem(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Item, com.apple.android.music.remoteclient.generated.Item$Builder, com.apple.android.music.remoteclient.generated.ItemOrBuilder> r0 = r1.itemBuilder_
                if (r0 != 0) goto L10
                r1.ensureItemIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.Item> r0 = r1.item_
                r0.remove(r2)
                r1.onChanged()
                return r1
            L10:
                r0.s(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Container.Builder setContainerType(com.apple.android.music.remoteclient.generated.Container.ContainerType r2) {
                r1 = this;
                r2.getClass()
                int r0 = r1.bitField0_
                r0 = r0 | 1
                r1.bitField0_ = r0
                int r2 = r2.getNumber()
                r1.containerType_ = r2
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.Container.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = (com.apple.android.music.remoteclient.generated.Container.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.Container.Builder setIdentifierSet(com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet, com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder, com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder> r0 = r1.identifierSetBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r2 = r2.build()
                r1.identifierSet_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 2
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Container.Builder setIdentifierSet(com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ContainerIdentifierSet, com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder, com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder> r0 = r1.identifierSetBuilder_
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

        public com.apple.android.music.remoteclient.generated.Container.Builder setItem(int r2, com.apple.android.music.remoteclient.generated.Item.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Item, com.apple.android.music.remoteclient.generated.Item$Builder, com.apple.android.music.remoteclient.generated.ItemOrBuilder> r0 = r1.itemBuilder_
                if (r0 != 0) goto L14
                r1.ensureItemIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.Item> r0 = r1.item_
                com.apple.android.music.remoteclient.generated.Item r3 = r3.build()
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.Item r3 = r3.build()
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Container.Builder setItem(int r2, com.apple.android.music.remoteclient.generated.Item r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Item, com.apple.android.music.remoteclient.generated.Item$Builder, com.apple.android.music.remoteclient.generated.ItemOrBuilder> r0 = r1.itemBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureItemIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.Item> r0 = r1.item_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Container.Builder setPlayActivityFeatureName(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.playActivityFeatureName_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.Container.Builder setPlayActivityFeatureNameBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.playActivityFeatureName_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.Container.Builder setPlayActivityQueueGroupingID(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.playActivityQueueGroupingID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.Container.Builder setPlayActivityQueueGroupingIDBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.playActivityQueueGroupingID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.Container.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = (com.apple.android.music.remoteclient.generated.Container.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.Container.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = (com.apple.android.music.remoteclient.generated.Container.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum ContainerType extends java.lang.Enum<com.apple.android.music.remoteclient.generated.Container.ContainerType> implements com.google.protobuf.K.c {
        private static final /* synthetic */ com.apple.android.music.remoteclient.generated.Container.ContainerType[] $VALUES = null;
        public static final com.apple.android.music.remoteclient.generated.Container.ContainerType ALBUM = null;
        public static final int ALBUM_VALUE = 1;
        public static final com.apple.android.music.remoteclient.generated.Container.ContainerType ARTIST = null;
        public static final int ARTIST_VALUE = 2;
        public static final com.apple.android.music.remoteclient.generated.Container.ContainerType COMPOSER = null;
        public static final int COMPOSER_VALUE = 4;
        public static final com.apple.android.music.remoteclient.generated.Container.ContainerType GENRE = null;
        public static final int GENRE_VALUE = 3;
        public static final com.apple.android.music.remoteclient.generated.Container.ContainerType PLAYLIST = null;
        public static final int PLAYLIST_VALUE = 5;
        public static final com.apple.android.music.remoteclient.generated.Container.ContainerType RADIO_STATION = null;
        public static final int RADIO_STATION_VALUE = 8;
        public static final com.apple.android.music.remoteclient.generated.Container.ContainerType SEASON = null;
        public static final int SEASON_VALUE = 7;
        public static final com.apple.android.music.remoteclient.generated.Container.ContainerType SHOW = null;
        public static final int SHOW_VALUE = 6;
        public static final com.apple.android.music.remoteclient.generated.Container.ContainerType UNKNOWN = null;
        public static final int UNKNOWN_VALUE = 0;
        private static final com.apple.android.music.remoteclient.generated.Container.ContainerType[] VALUES = null;
        private static final com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.Container.ContainerType> internalValueMap = null;
        private final int value;


        private static /* synthetic */ com.apple.android.music.remoteclient.generated.Container.ContainerType[] $values() {
                com.apple.android.music.remoteclient.generated.Container$ContainerType r0 = com.apple.android.music.remoteclient.generated.Container.ContainerType.UNKNOWN
                com.apple.android.music.remoteclient.generated.Container$ContainerType r1 = com.apple.android.music.remoteclient.generated.Container.ContainerType.ALBUM
                com.apple.android.music.remoteclient.generated.Container$ContainerType r2 = com.apple.android.music.remoteclient.generated.Container.ContainerType.ARTIST
                com.apple.android.music.remoteclient.generated.Container$ContainerType r3 = com.apple.android.music.remoteclient.generated.Container.ContainerType.GENRE
                com.apple.android.music.remoteclient.generated.Container$ContainerType r4 = com.apple.android.music.remoteclient.generated.Container.ContainerType.COMPOSER
                com.apple.android.music.remoteclient.generated.Container$ContainerType r5 = com.apple.android.music.remoteclient.generated.Container.ContainerType.PLAYLIST
                com.apple.android.music.remoteclient.generated.Container$ContainerType r6 = com.apple.android.music.remoteclient.generated.Container.ContainerType.SHOW
                com.apple.android.music.remoteclient.generated.Container$ContainerType r7 = com.apple.android.music.remoteclient.generated.Container.ContainerType.SEASON
                com.apple.android.music.remoteclient.generated.Container$ContainerType r8 = com.apple.android.music.remoteclient.generated.Container.ContainerType.RADIO_STATION
                com.apple.android.music.remoteclient.generated.Container$ContainerType[] r0 = new com.apple.android.music.remoteclient.generated.Container.ContainerType[]{r0, r1, r2, r3, r4, r5, r6, r7, r8}
                return r0
        }

        static {
                com.apple.android.music.remoteclient.generated.Container$ContainerType r0 = new com.apple.android.music.remoteclient.generated.Container$ContainerType
                java.lang.String r1 = "UNKNOWN"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.Container.ContainerType.UNKNOWN = r0
                com.apple.android.music.remoteclient.generated.Container$ContainerType r0 = new com.apple.android.music.remoteclient.generated.Container$ContainerType
                java.lang.String r1 = "ALBUM"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.Container.ContainerType.ALBUM = r0
                com.apple.android.music.remoteclient.generated.Container$ContainerType r0 = new com.apple.android.music.remoteclient.generated.Container$ContainerType
                java.lang.String r1 = "ARTIST"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.Container.ContainerType.ARTIST = r0
                com.apple.android.music.remoteclient.generated.Container$ContainerType r0 = new com.apple.android.music.remoteclient.generated.Container$ContainerType
                java.lang.String r1 = "GENRE"
                r2 = 3
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.Container.ContainerType.GENRE = r0
                com.apple.android.music.remoteclient.generated.Container$ContainerType r0 = new com.apple.android.music.remoteclient.generated.Container$ContainerType
                java.lang.String r1 = "COMPOSER"
                r2 = 4
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.Container.ContainerType.COMPOSER = r0
                com.apple.android.music.remoteclient.generated.Container$ContainerType r0 = new com.apple.android.music.remoteclient.generated.Container$ContainerType
                java.lang.String r1 = "PLAYLIST"
                r2 = 5
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.Container.ContainerType.PLAYLIST = r0
                com.apple.android.music.remoteclient.generated.Container$ContainerType r0 = new com.apple.android.music.remoteclient.generated.Container$ContainerType
                java.lang.String r1 = "SHOW"
                r2 = 6
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.Container.ContainerType.SHOW = r0
                com.apple.android.music.remoteclient.generated.Container$ContainerType r0 = new com.apple.android.music.remoteclient.generated.Container$ContainerType
                java.lang.String r1 = "SEASON"
                r2 = 7
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.Container.ContainerType.SEASON = r0
                com.apple.android.music.remoteclient.generated.Container$ContainerType r0 = new com.apple.android.music.remoteclient.generated.Container$ContainerType
                java.lang.String r1 = "RADIO_STATION"
                r2 = 8
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.Container.ContainerType.RADIO_STATION = r0
                com.apple.android.music.remoteclient.generated.Container$ContainerType[] r0 = $values()
                com.apple.android.music.remoteclient.generated.Container.ContainerType.$VALUES = r0
                com.apple.android.music.remoteclient.generated.Container$ContainerType$1 r0 = new com.apple.android.music.remoteclient.generated.Container$ContainerType$1
                r0.<init>()
                com.apple.android.music.remoteclient.generated.Container.ContainerType.internalValueMap = r0
                com.apple.android.music.remoteclient.generated.Container$ContainerType[] r0 = values()
                com.apple.android.music.remoteclient.generated.Container.ContainerType.VALUES = r0
                return
        }

        private ContainerType(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static com.apple.android.music.remoteclient.generated.Container.ContainerType forNumber(int r0) {
                switch(r0) {
                    case 0: goto L1d;
                    case 1: goto L1a;
                    case 2: goto L17;
                    case 3: goto L14;
                    case 4: goto L11;
                    case 5: goto Le;
                    case 6: goto Lb;
                    case 7: goto L8;
                    case 8: goto L5;
                    default: goto L3;
                }
            L3:
                r0 = 0
                return r0
            L5:
                com.apple.android.music.remoteclient.generated.Container$ContainerType r0 = com.apple.android.music.remoteclient.generated.Container.ContainerType.RADIO_STATION
                return r0
            L8:
                com.apple.android.music.remoteclient.generated.Container$ContainerType r0 = com.apple.android.music.remoteclient.generated.Container.ContainerType.SEASON
                return r0
            Lb:
                com.apple.android.music.remoteclient.generated.Container$ContainerType r0 = com.apple.android.music.remoteclient.generated.Container.ContainerType.SHOW
                return r0
            Le:
                com.apple.android.music.remoteclient.generated.Container$ContainerType r0 = com.apple.android.music.remoteclient.generated.Container.ContainerType.PLAYLIST
                return r0
            L11:
                com.apple.android.music.remoteclient.generated.Container$ContainerType r0 = com.apple.android.music.remoteclient.generated.Container.ContainerType.COMPOSER
                return r0
            L14:
                com.apple.android.music.remoteclient.generated.Container$ContainerType r0 = com.apple.android.music.remoteclient.generated.Container.ContainerType.GENRE
                return r0
            L17:
                com.apple.android.music.remoteclient.generated.Container$ContainerType r0 = com.apple.android.music.remoteclient.generated.Container.ContainerType.ARTIST
                return r0
            L1a:
                com.apple.android.music.remoteclient.generated.Container$ContainerType r0 = com.apple.android.music.remoteclient.generated.Container.ContainerType.ALBUM
                return r0
            L1d:
                com.apple.android.music.remoteclient.generated.Container$ContainerType r0 = com.apple.android.music.remoteclient.generated.Container.ContainerType.UNKNOWN
                return r0
        }

        public static final com.google.protobuf.C4908q.e getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.Container.getDescriptor()
                java.util.List r0 = r0.r()
                r1 = 0
                java.lang.Object r0 = r0.get(r1)
                com.google.protobuf.q$e r0 = (com.google.protobuf.C4908q.e) r0
                return r0
        }

        public static com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.Container.ContainerType> internalGetValueMap() {
                com.google.protobuf.K$d<com.apple.android.music.remoteclient.generated.Container$ContainerType> r0 = com.apple.android.music.remoteclient.generated.Container.ContainerType.internalValueMap
                return r0
        }

        @java.lang.Deprecated
        public static com.apple.android.music.remoteclient.generated.Container.ContainerType valueOf(int r0) {
                com.apple.android.music.remoteclient.generated.Container$ContainerType r0 = forNumber(r0)
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.Container.ContainerType valueOf(com.google.protobuf.C4908q.f r2) {
                com.google.protobuf.q$e r0 = r2.f56416d
                com.google.protobuf.q$e r1 = getDescriptor()
                if (r0 != r1) goto Lf
                com.apple.android.music.remoteclient.generated.Container$ContainerType[] r0 = com.apple.android.music.remoteclient.generated.Container.ContainerType.VALUES
                int r2 = r2.f56413a
                r2 = r0[r2]
                return r2
            Lf:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "EnumValueDescriptor is not for this type."
                r2.<init>(r0)
                throw r2
        }

        public static com.apple.android.music.remoteclient.generated.Container.ContainerType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.remoteclient.generated.Container$ContainerType> r0 = com.apple.android.music.remoteclient.generated.Container.ContainerType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.remoteclient.generated.Container$ContainerType r1 = (com.apple.android.music.remoteclient.generated.Container.ContainerType) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.Container.ContainerType[] values() {
                com.apple.android.music.remoteclient.generated.Container$ContainerType[] r0 = com.apple.android.music.remoteclient.generated.Container.ContainerType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.remoteclient.generated.Container$ContainerType[] r0 = (com.apple.android.music.remoteclient.generated.Container.ContainerType[]) r0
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
            com.apple.android.music.remoteclient.generated.Container r0 = new com.apple.android.music.remoteclient.generated.Container
            r0.<init>()
            com.apple.android.music.remoteclient.generated.Container.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.Container$1 r0 = new com.apple.android.music.remoteclient.generated.Container$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.Container.PARSER = r0
            return
    }

    private Container() {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.containerType_ = r0
            java.lang.String r1 = ""
            r3.playActivityFeatureName_ = r1
            r3.playActivityQueueGroupingID_ = r1
            r2 = -1
            r3.memoizedIsInitialized = r2
            r3.containerType_ = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r3.item_ = r0
            r3.playActivityFeatureName_ = r1
            r3.playActivityQueueGroupingID_ = r1
            return
    }

    public /* synthetic */ Container(com.apple.android.music.remoteclient.generated.Container.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private Container(com.google.protobuf.I.b<?> r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 0
            r0.containerType_ = r1
            java.lang.String r1 = ""
            r0.playActivityFeatureName_ = r1
            r0.playActivityQueueGroupingID_ = r1
            r1 = -1
            r0.memoizedIsInitialized = r1
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.Container r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* synthetic */ boolean access$000() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* synthetic */ boolean access$100() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* bridge */ /* synthetic */ java.util.List b(com.apple.android.music.remoteclient.generated.Container r0) {
            java.util.List<com.apple.android.music.remoteclient.generated.Item> r0 = r0.item_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object c(com.apple.android.music.remoteclient.generated.Container r0) {
            java.lang.Object r0 = r0.playActivityFeatureName_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object d(com.apple.android.music.remoteclient.generated.Container r0) {
            java.lang.Object r0 = r0.playActivityQueueGroupingID_
            return r0
    }

    public static /* bridge */ /* synthetic */ void e(int r0, com.apple.android.music.remoteclient.generated.Container r1) {
            r1.bitField0_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void f(int r0, com.apple.android.music.remoteclient.generated.Container r1) {
            r1.containerType_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void g(com.apple.android.music.remoteclient.generated.Container r0, com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r1) {
            r0.identifierSet_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.Container getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.Container r0 = com.apple.android.music.remoteclient.generated.Container.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_Container_descriptor
            return r0
    }

    public static /* bridge */ /* synthetic */ void h(com.apple.android.music.remoteclient.generated.Container r0, java.util.List r1) {
            r0.item_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void i(com.apple.android.music.remoteclient.generated.Container r0, java.lang.Object r1) {
            r0.playActivityFeatureName_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void j(com.apple.android.music.remoteclient.generated.Container r0, java.lang.Object r1) {
            r0.playActivityQueueGroupingID_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.Container.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.Container r0 = com.apple.android.music.remoteclient.generated.Container.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.Container.Builder newBuilder(com.apple.android.music.remoteclient.generated.Container r1) {
            com.apple.android.music.remoteclient.generated.Container r0 = com.apple.android.music.remoteclient.generated.Container.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.Container$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Container parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Container> r0 = com.apple.android.music.remoteclient.generated.Container.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.Container r1 = (com.apple.android.music.remoteclient.generated.Container) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Container parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Container> r0 = com.apple.android.music.remoteclient.generated.Container.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.Container r1 = (com.apple.android.music.remoteclient.generated.Container) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Container parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Container> r0 = com.apple.android.music.remoteclient.generated.Container.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.Container r1 = (com.apple.android.music.remoteclient.generated.Container) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Container parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Container> r0 = com.apple.android.music.remoteclient.generated.Container.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.Container r1 = (com.apple.android.music.remoteclient.generated.Container) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Container parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Container> r0 = com.apple.android.music.remoteclient.generated.Container.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.Container r1 = (com.apple.android.music.remoteclient.generated.Container) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Container parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Container> r0 = com.apple.android.music.remoteclient.generated.Container.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.Container r1 = (com.apple.android.music.remoteclient.generated.Container) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Container parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Container> r0 = com.apple.android.music.remoteclient.generated.Container.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.Container r1 = (com.apple.android.music.remoteclient.generated.Container) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Container parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Container> r0 = com.apple.android.music.remoteclient.generated.Container.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.Container r1 = (com.apple.android.music.remoteclient.generated.Container) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Container parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Container> r0 = com.apple.android.music.remoteclient.generated.Container.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.Container r1 = (com.apple.android.music.remoteclient.generated.Container) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Container parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Container> r0 = com.apple.android.music.remoteclient.generated.Container.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.Container r1 = (com.apple.android.music.remoteclient.generated.Container) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Container parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Container> r0 = com.apple.android.music.remoteclient.generated.Container.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.Container r1 = (com.apple.android.music.remoteclient.generated.Container) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Container parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Container> r0 = com.apple.android.music.remoteclient.generated.Container.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.Container r1 = (com.apple.android.music.remoteclient.generated.Container) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.Container> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Container> r0 = com.apple.android.music.remoteclient.generated.Container.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.Container
            if (r1 != 0) goto Ld
            boolean r4 = super.equals(r5)
            return r4
        Ld:
            com.apple.android.music.remoteclient.generated.Container r5 = (com.apple.android.music.remoteclient.generated.Container) r5
            boolean r1 = r4.hasContainerType()
            boolean r2 = r5.hasContainerType()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r4.hasContainerType()
            if (r1 == 0) goto L28
            int r1 = r4.containerType_
            int r2 = r5.containerType_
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
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r1 = r4.getIdentifierSet()
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r2 = r5.getIdentifierSet()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L48
            return r3
        L48:
            java.util.List r1 = r4.getItemList()
            java.util.List r2 = r5.getItemList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L57
            return r3
        L57:
            boolean r1 = r4.hasPlayActivityFeatureName()
            boolean r2 = r5.hasPlayActivityFeatureName()
            if (r1 == r2) goto L62
            return r3
        L62:
            boolean r1 = r4.hasPlayActivityFeatureName()
            if (r1 == 0) goto L77
            java.lang.String r1 = r4.getPlayActivityFeatureName()
            java.lang.String r2 = r5.getPlayActivityFeatureName()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L77
            return r3
        L77:
            boolean r1 = r4.hasPlayActivityQueueGroupingID()
            boolean r2 = r5.hasPlayActivityQueueGroupingID()
            if (r1 == r2) goto L82
            return r3
        L82:
            boolean r1 = r4.hasPlayActivityQueueGroupingID()
            if (r1 == 0) goto L97
            java.lang.String r1 = r4.getPlayActivityQueueGroupingID()
            java.lang.String r2 = r5.getPlayActivityQueueGroupingID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L97
            return r3
        L97:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto La6
            return r3
        La6:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public com.apple.android.music.remoteclient.generated.Container.ContainerType getContainerType() {
            r0 = this;
            int r0 = r0.containerType_
            com.apple.android.music.remoteclient.generated.Container$ContainerType r0 = com.apple.android.music.remoteclient.generated.Container.ContainerType.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.Container$ContainerType r0 = com.apple.android.music.remoteclient.generated.Container.ContainerType.UNKNOWN
        La:
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.Container getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Container r0 = com.apple.android.music.remoteclient.generated.Container.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Container r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Container r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public com.apple.android.music.remoteclient.generated.ContainerIdentifierSet getIdentifierSet() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0 = r0.identifierSet_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder getIdentifierSetOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0 = r0.identifierSet_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public com.apple.android.music.remoteclient.generated.Item getItem(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.Item> r0 = r0.item_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.Item r0 = (com.apple.android.music.remoteclient.generated.Item) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public int getItemCount() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.Item> r0 = r0.item_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public java.util.List<com.apple.android.music.remoteclient.generated.Item> getItemList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.Item> r0 = r0.item_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public com.apple.android.music.remoteclient.generated.ItemOrBuilder getItemOrBuilder(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.Item> r0 = r0.item_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.ItemOrBuilder r0 = (com.apple.android.music.remoteclient.generated.ItemOrBuilder) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public java.util.List<? extends com.apple.android.music.remoteclient.generated.ItemOrBuilder> getItemOrBuilderList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.Item> r0 = r0.item_
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.Container> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Container> r0 = com.apple.android.music.remoteclient.generated.Container.PARSER
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public java.lang.String getPlayActivityFeatureName() {
            r2 = this;
            java.lang.Object r0 = r2.playActivityFeatureName_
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
            r2.playActivityFeatureName_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public com.google.protobuf.AbstractC4890h getPlayActivityFeatureNameBytes() {
            r2 = this;
            java.lang.Object r0 = r2.playActivityFeatureName_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.playActivityFeatureName_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public java.lang.String getPlayActivityQueueGroupingID() {
            r2 = this;
            java.lang.Object r0 = r2.playActivityQueueGroupingID_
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
            r2.playActivityQueueGroupingID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public com.google.protobuf.AbstractC4890h getPlayActivityQueueGroupingIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.playActivityQueueGroupingID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.playActivityQueueGroupingID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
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
            int r0 = r4.containerType_
            int r0 = com.google.protobuf.AbstractC4896k.f(r1, r0)
            goto L15
        L14:
            r0 = r2
        L15:
            int r1 = r4.bitField0_
            r3 = 2
            r1 = r1 & r3
            if (r1 == 0) goto L24
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r1 = r4.getIdentifierSet()
            int r1 = com.google.protobuf.AbstractC4896k.o(r3, r1)
            int r0 = r0 + r1
        L24:
            java.util.List<com.apple.android.music.remoteclient.generated.Item> r1 = r4.item_
            int r1 = r1.size()
            if (r2 >= r1) goto L3d
            java.util.List<com.apple.android.music.remoteclient.generated.Item> r1 = r4.item_
            java.lang.Object r1 = r1.get(r2)
            com.google.protobuf.g0 r1 = (com.google.protobuf.InterfaceC4889g0) r1
            r3 = 3
            int r1 = com.google.protobuf.AbstractC4896k.o(r3, r1)
            int r0 = r0 + r1
            int r2 = r2 + 1
            goto L24
        L3d:
            int r1 = r4.bitField0_
            r2 = 4
            r1 = r1 & r2
            if (r1 == 0) goto L4a
            java.lang.Object r1 = r4.playActivityFeatureName_
            int r1 = com.google.protobuf.I.computeStringSize(r2, r1)
            int r0 = r0 + r1
        L4a:
            int r1 = r4.bitField0_
            r1 = r1 & 8
            if (r1 == 0) goto L58
            r1 = 5
            java.lang.Object r2 = r4.playActivityQueueGroupingID_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r2)
            int r0 = r0 + r1
        L58:
            com.google.protobuf.M0 r1 = r4.getUnknownFields()
            int r1 = r1.getSerializedSize()
            int r1 = r1 + r0
            r4.memoizedSize = r1
            return r1
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public boolean hasContainerType() {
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

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public boolean hasPlayActivityFeatureName() {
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

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public boolean hasPlayActivityQueueGroupingID() {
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
            boolean r1 = r4.hasContainerType()
            r2 = 53
            if (r1 == 0) goto L21
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r4.containerType_
            int r0 = r0 + r1
        L21:
            boolean r1 = r4.hasIdentifierSet()
            if (r1 == 0) goto L37
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r1 = r4.getIdentifierSet()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L37:
            int r1 = r4.getItemCount()
            if (r1 <= 0) goto L4d
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.util.List r1 = r4.getItemList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L4d:
            boolean r1 = r4.hasPlayActivityFeatureName()
            if (r1 == 0) goto L63
            r1 = 37
            r3 = 4
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getPlayActivityFeatureName()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L63:
            boolean r1 = r4.hasPlayActivityQueueGroupingID()
            if (r1 == 0) goto L79
            r1 = 37
            r3 = 5
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getPlayActivityQueueGroupingID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L79:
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_Container_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.Container> r0 = com.apple.android.music.remoteclient.generated.Container.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.Container$Builder> r1 = com.apple.android.music.remoteclient.generated.Container.Builder.class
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
    public com.apple.android.music.remoteclient.generated.Container.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Container$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.Container.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.Container$Builder r1 = new com.apple.android.music.remoteclient.generated.Container$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Container r0 = new com.apple.android.music.remoteclient.generated.Container
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.Container.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.Container r0 = com.apple.android.music.remoteclient.generated.Container.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.Container$Builder r2 = new com.apple.android.music.remoteclient.generated.Container$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.Container$Builder r0 = new com.apple.android.music.remoteclient.generated.Container$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.Container$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Container$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r4) throws java.io.IOException {
            r3 = this;
            int r0 = r3.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            int r0 = r3.containerType_
            r4.H(r1, r0)
        Lb:
            int r0 = r3.bitField0_
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L18
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r0 = r3.getIdentifierSet()
            r4.J(r1, r0)
        L18:
            r0 = 0
        L19:
            java.util.List<com.apple.android.music.remoteclient.generated.Item> r1 = r3.item_
            int r1 = r1.size()
            if (r0 >= r1) goto L30
            java.util.List<com.apple.android.music.remoteclient.generated.Item> r1 = r3.item_
            java.lang.Object r1 = r1.get(r0)
            com.google.protobuf.g0 r1 = (com.google.protobuf.InterfaceC4889g0) r1
            r2 = 3
            r4.J(r2, r1)
            int r0 = r0 + 1
            goto L19
        L30:
            int r0 = r3.bitField0_
            r1 = 4
            r0 = r0 & r1
            if (r0 == 0) goto L3b
            java.lang.Object r0 = r3.playActivityFeatureName_
            com.google.protobuf.I.writeString(r4, r1, r0)
        L3b:
            int r0 = r3.bitField0_
            r0 = r0 & 8
            if (r0 == 0) goto L47
            r0 = 5
            java.lang.Object r1 = r3.playActivityQueueGroupingID_
            com.google.protobuf.I.writeString(r4, r0, r1)
        L47:
            com.google.protobuf.M0 r3 = r3.getUnknownFields()
            r3.writeTo(r4)
            return
    }
}
