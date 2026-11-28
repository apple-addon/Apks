package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class RadioContentReference extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder {
    private static final com.apple.android.music.remoteclient.generated.RadioContentReference DEFAULT_INSTANCE = null;
    public static final int LIBRARYALBUMCONTENTREFERENCE_FIELD_NUMBER = 1;
    public static final int LIBRARYARTISTCONTENTREFERENCE_FIELD_NUMBER = 2;
    public static final int LIBRARYITEMCONTENTREFERENCE_FIELD_NUMBER = 3;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.RadioContentReference> PARSER = null;
    public static final int STORECONTENTREFERENCE_FIELD_NUMBER = 4;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference libraryAlbumContentReference_;
    private com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference libraryArtistContentReference_;
    private com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference libraryItemContentReference_;
    private byte memoizedIsInitialized;
    private com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference storeContentReference_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.RadioContentReference.Builder> implements com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder {
        private int bitField0_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder, com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder> libraryAlbumContentReferenceBuilder_;
        private com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference libraryAlbumContentReference_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder, com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder> libraryArtistContentReferenceBuilder_;
        private com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference libraryArtistContentReference_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder, com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder> libraryItemContentReferenceBuilder_;
        private com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference libraryItemContentReference_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder, com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReferenceOrBuilder> storeContentReferenceBuilder_;
        private com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference storeContentReference_;

        private Builder() {
                r0 = this;
                r0.<init>()
                r0.maybeForceBuilderInitialization()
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
                r0.maybeForceBuilderInitialization()
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.RadioContentReference r4) {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto L18
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReferenceOrBuilder> r1 = r3.libraryAlbumContentReferenceBuilder_
                if (r1 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r1 = r3.libraryAlbumContentReference_
                goto L13
            Ld:
                com.google.protobuf.a r1 = r1.b()
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference) r1
            L13:
                com.apple.android.music.remoteclient.generated.RadioContentReference.c(r4, r1)
                r1 = 1
                goto L19
            L18:
                r1 = 0
            L19:
                r2 = r0 & 2
                if (r2 == 0) goto L2f
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReferenceOrBuilder> r2 = r3.libraryArtistContentReferenceBuilder_
                if (r2 != 0) goto L24
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r2 = r3.libraryArtistContentReference_
                goto L2a
            L24:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r2 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference) r2
            L2a:
                com.apple.android.music.remoteclient.generated.RadioContentReference.d(r4, r2)
                r1 = r1 | 2
            L2f:
                r2 = r0 & 4
                if (r2 == 0) goto L45
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReferenceOrBuilder> r2 = r3.libraryItemContentReferenceBuilder_
                if (r2 != 0) goto L3a
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r2 = r3.libraryItemContentReference_
                goto L40
            L3a:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r2 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference) r2
            L40:
                com.apple.android.music.remoteclient.generated.RadioContentReference.e(r4, r2)
                r1 = r1 | 4
            L45:
                r0 = r0 & 8
                if (r0 == 0) goto L5b
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReferenceOrBuilder> r0 = r3.storeContentReferenceBuilder_
                if (r0 != 0) goto L50
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r3 = r3.storeContentReference_
                goto L56
            L50:
                com.google.protobuf.a r3 = r0.b()
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r3 = (com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference) r3
            L56:
                com.apple.android.music.remoteclient.generated.RadioContentReference.f(r4, r3)
                r1 = r1 | 8
            L5b:
                int r3 = com.apple.android.music.remoteclient.generated.RadioContentReference.a(r4)
                r3 = r3 | r1
                com.apple.android.music.remoteclient.generated.RadioContentReference.b(r4, r3)
                return
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_descriptor
                return r0
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder, com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder> getLibraryAlbumContentReferenceFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReferenceOrBuilder> r0 = r4.libraryAlbumContentReferenceBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r1 = r4.getLibraryAlbumContentReference()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.libraryAlbumContentReferenceBuilder_ = r0
                r0 = 0
                r4.libraryAlbumContentReference_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReferenceOrBuilder> r4 = r4.libraryAlbumContentReferenceBuilder_
                return r4
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder, com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder> getLibraryArtistContentReferenceFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReferenceOrBuilder> r0 = r4.libraryArtistContentReferenceBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r1 = r4.getLibraryArtistContentReference()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.libraryArtistContentReferenceBuilder_ = r0
                r0 = 0
                r4.libraryArtistContentReference_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReferenceOrBuilder> r4 = r4.libraryArtistContentReferenceBuilder_
                return r4
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder, com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder> getLibraryItemContentReferenceFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReferenceOrBuilder> r0 = r4.libraryItemContentReferenceBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r1 = r4.getLibraryItemContentReference()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.libraryItemContentReferenceBuilder_ = r0
                r0 = 0
                r4.libraryItemContentReference_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReferenceOrBuilder> r4 = r4.libraryItemContentReferenceBuilder_
                return r4
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder, com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReferenceOrBuilder> getStoreContentReferenceFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReferenceOrBuilder> r0 = r4.storeContentReferenceBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r1 = r4.getStoreContentReference()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.storeContentReferenceBuilder_ = r0
                r0 = 0
                r4.storeContentReference_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReferenceOrBuilder> r4 = r4.storeContentReferenceBuilder_
                return r4
        }

        private void maybeForceBuilderInitialization() {
                r1 = this;
                boolean r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.access$000()
                if (r0 == 0) goto L12
                r1.getLibraryAlbumContentReferenceFieldBuilder()
                r1.getLibraryArtistContentReferenceFieldBuilder()
                r1.getLibraryItemContentReferenceFieldBuilder()
                r1.getStoreContentReferenceFieldBuilder()
            L12:
                return
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.RadioContentReference.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.RadioContentReference build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.RadioContentReference r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.RadioContentReference buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference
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
                com.apple.android.music.remoteclient.generated.RadioContentReference r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.RadioContentReference.Builder clear() {
                r2 = this;
                super.clear()
                r0 = 0
                r2.bitField0_ = r0
                r0 = 0
                r2.libraryAlbumContentReference_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReferenceOrBuilder> r1 = r2.libraryAlbumContentReferenceBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.libraryAlbumContentReferenceBuilder_ = r0
            L11:
                r2.libraryArtistContentReference_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReferenceOrBuilder> r1 = r2.libraryArtistContentReferenceBuilder_
                if (r1 == 0) goto L1b
                r1.f55632a = r0
                r2.libraryArtistContentReferenceBuilder_ = r0
            L1b:
                r2.libraryItemContentReference_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReferenceOrBuilder> r1 = r2.libraryItemContentReferenceBuilder_
                if (r1 == 0) goto L25
                r1.f55632a = r0
                r2.libraryItemContentReferenceBuilder_ = r0
            L25:
                r2.storeContentReference_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReferenceOrBuilder> r1 = r2.storeContentReferenceBuilder_
                if (r1 == 0) goto L2f
                r1.f55632a = r0
                r2.storeContentReferenceBuilder_ = r0
            L2f:
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.RadioContentReference.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.clearField(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RadioContentReference.Builder clearLibraryAlbumContentReference() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-2)
                r2.bitField0_ = r0
                r0 = 0
                r2.libraryAlbumContentReference_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReferenceOrBuilder> r1 = r2.libraryAlbumContentReferenceBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.libraryAlbumContentReferenceBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.RadioContentReference.Builder clearLibraryArtistContentReference() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-3)
                r2.bitField0_ = r0
                r0 = 0
                r2.libraryArtistContentReference_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReferenceOrBuilder> r1 = r2.libraryArtistContentReferenceBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.libraryArtistContentReferenceBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.RadioContentReference.Builder clearLibraryItemContentReference() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-5)
                r2.bitField0_ = r0
                r0 = 0
                r2.libraryItemContentReference_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReferenceOrBuilder> r1 = r2.libraryItemContentReferenceBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.libraryItemContentReferenceBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.RadioContentReference.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RadioContentReference.Builder clearStoreContentReference() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-9)
                r2.bitField0_ = r0
                r0 = 0
                r2.storeContentReference_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReferenceOrBuilder> r1 = r2.storeContentReferenceBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.storeContentReferenceBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.RadioContentReference.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.RadioContentReference getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
        public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference getLibraryAlbumContentReference() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReferenceOrBuilder> r0 = r1.libraryAlbumContentReferenceBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r1 = r1.libraryAlbumContentReference_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder getLibraryAlbumContentReferenceBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 1
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getLibraryAlbumContentReferenceFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
        public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder getLibraryAlbumContentReferenceOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReferenceOrBuilder> r0 = r1.libraryAlbumContentReferenceBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReferenceOrBuilder r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r1 = r1.libraryAlbumContentReference_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
        public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference getLibraryArtistContentReference() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReferenceOrBuilder> r0 = r1.libraryArtistContentReferenceBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r1 = r1.libraryArtistContentReference_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder getLibraryArtistContentReferenceBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 2
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getLibraryArtistContentReferenceFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
        public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder getLibraryArtistContentReferenceOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReferenceOrBuilder> r0 = r1.libraryArtistContentReferenceBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReferenceOrBuilder r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r1 = r1.libraryArtistContentReference_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
        public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference getLibraryItemContentReference() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReferenceOrBuilder> r0 = r1.libraryItemContentReferenceBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r1 = r1.libraryItemContentReference_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder getLibraryItemContentReferenceBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 4
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getLibraryItemContentReferenceFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
        public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder getLibraryItemContentReferenceOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReferenceOrBuilder> r0 = r1.libraryItemContentReferenceBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReferenceOrBuilder r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r1 = r1.libraryItemContentReference_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
        public com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference getStoreContentReference() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReferenceOrBuilder> r0 = r1.storeContentReferenceBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r1 = r1.storeContentReference_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder getStoreContentReferenceBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 8
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getStoreContentReferenceFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
        public com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReferenceOrBuilder getStoreContentReferenceOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReferenceOrBuilder> r0 = r1.storeContentReferenceBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReferenceOrBuilder r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReferenceOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r1 = r1.storeContentReference_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
        public boolean hasLibraryAlbumContentReference() {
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

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
        public boolean hasLibraryArtistContentReference() {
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

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
        public boolean hasLibraryItemContentReference() {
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

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
        public boolean hasStoreContentReference() {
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
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.RadioContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.RadioContentReference$Builder> r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RadioContentReference.Builder mergeFrom(com.apple.android.music.remoteclient.generated.RadioContentReference r2) {
                r1 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.getDefaultInstance()
                if (r2 != r0) goto L7
                return r1
            L7:
                boolean r0 = r2.hasLibraryAlbumContentReference()
                if (r0 == 0) goto L14
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r0 = r2.getLibraryAlbumContentReference()
                r1.mergeLibraryAlbumContentReference(r0)
            L14:
                boolean r0 = r2.hasLibraryArtistContentReference()
                if (r0 == 0) goto L21
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r0 = r2.getLibraryArtistContentReference()
                r1.mergeLibraryArtistContentReference(r0)
            L21:
                boolean r0 = r2.hasLibraryItemContentReference()
                if (r0 == 0) goto L2e
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = r2.getLibraryItemContentReference()
                r1.mergeLibraryItemContentReference(r0)
            L2e:
                boolean r0 = r2.hasStoreContentReference()
                if (r0 == 0) goto L3b
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r0 = r2.getStoreContentReference()
                r1.mergeStoreContentReference(r0)
            L3b:
                com.google.protobuf.M0 r2 = r2.getUnknownFields()
                r1.mergeUnknownFields(r2)
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.RadioContentReference.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.RadioContentReference
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.RadioContentReference r2 = (com.apple.android.music.remoteclient.generated.RadioContentReference) r2
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.RadioContentReference.Builder mergeFrom(com.google.protobuf.AbstractC4892i r5, com.google.protobuf.C4919x r6) throws java.io.IOException {
                r4 = this;
                r6.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto L79
                int r1 = r5.F()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r2 = 1
                if (r1 == 0) goto L23
                r3 = 10
                if (r1 == r3) goto L5f
                r3 = 18
                if (r1 == r3) goto L4d
                r3 = 26
                if (r1 == r3) goto L3b
                r3 = 34
                if (r1 == r3) goto L29
                boolean r1 = super.parseUnknownField(r5, r6, r1)     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                if (r1 != 0) goto L4
            L23:
                r0 = r2
                goto L4
            L25:
                r5 = move-exception
                goto L75
            L27:
                r5 = move-exception
                goto L70
            L29:
                com.google.protobuf.C0 r1 = r4.getStoreContentReferenceFieldBuilder()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r1 = r1 | 8
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                goto L4
            L3b:
                com.google.protobuf.C0 r1 = r4.getLibraryItemContentReferenceFieldBuilder()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r1 = r1 | 4
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                goto L4
            L4d:
                com.google.protobuf.C0 r1 = r4.getLibraryArtistContentReferenceFieldBuilder()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r1 = r1 | 2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                goto L4
            L5f:
                com.google.protobuf.C0 r1 = r4.getLibraryAlbumContentReferenceFieldBuilder()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r1 = r1 | r2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                goto L4
            L70:
                java.io.IOException r5 = r5.i()     // Catch: java.lang.Throwable -> L25
                throw r5     // Catch: java.lang.Throwable -> L25
            L75:
                r4.onChanged()
                throw r5
            L79:
                r4.onChanged()
                return r4
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RadioContentReference.Builder mergeLibraryAlbumContentReference(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReferenceOrBuilder> r0 = r2.libraryAlbumContentReferenceBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 1
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r0 = r2.libraryAlbumContentReference_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r2.getLibraryAlbumContentReferenceBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.libraryAlbumContentReference_ = r3
                goto L22
            L1f:
                r0.g(r3)
            L22:
                int r3 = r2.bitField0_
                r3 = r3 | 1
                r2.bitField0_ = r3
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.RadioContentReference.Builder mergeLibraryArtistContentReference(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReferenceOrBuilder> r0 = r2.libraryArtistContentReferenceBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 2
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r0 = r2.libraryArtistContentReference_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r2.getLibraryArtistContentReferenceBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.libraryArtistContentReference_ = r3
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

        public com.apple.android.music.remoteclient.generated.RadioContentReference.Builder mergeLibraryItemContentReference(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReferenceOrBuilder> r0 = r2.libraryItemContentReferenceBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 4
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = r2.libraryItemContentReference_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r2.getLibraryItemContentReferenceBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.libraryItemContentReference_ = r3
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

        public com.apple.android.music.remoteclient.generated.RadioContentReference.Builder mergeStoreContentReference(com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReferenceOrBuilder> r0 = r2.storeContentReferenceBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 8
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r0 = r2.storeContentReference_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r2.getStoreContentReferenceBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.storeContentReference_ = r3
                goto L22
            L1f:
                r0.g(r3)
            L22:
                int r3 = r2.bitField0_
                r3 = r3 | 8
                r2.bitField0_ = r3
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.RadioContentReference.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.RadioContentReference.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RadioContentReference.Builder setLibraryAlbumContentReference(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReferenceOrBuilder> r0 = r1.libraryAlbumContentReferenceBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r2 = r2.build()
                r1.libraryAlbumContentReference_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 1
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.RadioContentReference.Builder setLibraryAlbumContentReference(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReferenceOrBuilder> r0 = r1.libraryAlbumContentReferenceBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.libraryAlbumContentReference_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r2 = r2 | 1
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.RadioContentReference.Builder setLibraryArtistContentReference(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReferenceOrBuilder> r0 = r1.libraryArtistContentReferenceBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r2 = r2.build()
                r1.libraryArtistContentReference_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 2
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.RadioContentReference.Builder setLibraryArtistContentReference(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReferenceOrBuilder> r0 = r1.libraryArtistContentReferenceBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.libraryArtistContentReference_ = r2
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

        public com.apple.android.music.remoteclient.generated.RadioContentReference.Builder setLibraryItemContentReference(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReferenceOrBuilder> r0 = r1.libraryItemContentReferenceBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r2 = r2.build()
                r1.libraryItemContentReference_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 4
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.RadioContentReference.Builder setLibraryItemContentReference(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReferenceOrBuilder> r0 = r1.libraryItemContentReferenceBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.libraryItemContentReference_ = r2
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

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.RadioContentReference.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.RadioContentReference.Builder setStoreContentReference(com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReferenceOrBuilder> r0 = r1.storeContentReferenceBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r2 = r2.build()
                r1.storeContentReference_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 8
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.RadioContentReference.Builder setStoreContentReference(com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference, com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder, com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReferenceOrBuilder> r0 = r1.storeContentReferenceBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.storeContentReference_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r2 = r2 | 8
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.RadioContentReference.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class LibraryAlbumContentReference extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder {
        public static final int ALBUMNAME_FIELD_NUMBER = 1;
        private static final com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference DEFAULT_INSTANCE = null;

        @java.lang.Deprecated
        public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference> PARSER = null;
        public static final int PLAYBACKAUTHORIZATIONTOKEN_FIELD_NUMBER = 4;
        public static final int REPRESENTATIVEITEMCLOUDID_FIELD_NUMBER = 2;
        public static final int STOREADAMID_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private volatile java.lang.Object albumName_;
        private int bitField0_;
        private byte memoizedIsInitialized;
        private volatile java.lang.Object playbackAuthorizationToken_;
        private long representativeItemCloudID_;
        private long storeAdamID_;


        /* JADX INFO: compiled from: MusicApp */
        public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder> implements com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder {
            private java.lang.Object albumName_;
            private int bitField0_;
            private java.lang.Object playbackAuthorizationToken_;
            private long representativeItemCloudID_;
            private long storeAdamID_;

            private Builder() {
                    r1 = this;
                    r1.<init>()
                    java.lang.String r0 = ""
                    r1.albumName_ = r0
                    r1.playbackAuthorizationToken_ = r0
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
                    r0.albumName_ = r1
                    r0.playbackAuthorizationToken_ = r1
                    return
            }

            public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                    r0 = this;
                    r0.<init>(r1)
                    return
            }

            private void buildPartial0(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference r5) {
                    r4 = this;
                    int r0 = r4.bitField0_
                    r1 = r0 & 1
                    if (r1 == 0) goto Ld
                    java.lang.Object r1 = r4.albumName_
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.d(r5, r1)
                    r1 = 1
                    goto Le
                Ld:
                    r1 = 0
                Le:
                    r2 = r0 & 2
                    if (r2 == 0) goto L19
                    long r2 = r4.representativeItemCloudID_
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.g(r5, r2)
                    r1 = r1 | 2
                L19:
                    r2 = r0 & 4
                    if (r2 == 0) goto L24
                    long r2 = r4.storeAdamID_
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.h(r5, r2)
                    r1 = r1 | 4
                L24:
                    r0 = r0 & 8
                    if (r0 == 0) goto L2f
                    java.lang.Object r4 = r4.playbackAuthorizationToken_
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.f(r5, r4)
                    r1 = r1 | 8
                L2f:
                    int r4 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.b(r5)
                    r4 = r4 | r1
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.e(r5, r4)
                    return
            }

            public static final com.google.protobuf.C4908q.b getDescriptor() {
                    com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryAlbumContentReference_descriptor
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.addRepeatedField(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.addRepeatedField(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference build() {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r1 = r1.buildPartial()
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
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r0 = r0.build()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r0 = r0.build()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference buildPartial() {
                    r2 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference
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
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r0 = r0.buildPartial()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r0 = r0.buildPartial()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder clear() {
                    r3 = this;
                    super.clear()
                    r0 = 0
                    r3.bitField0_ = r0
                    java.lang.String r0 = ""
                    r3.albumName_ = r0
                    r1 = 0
                    r3.representativeItemCloudID_ = r1
                    r3.storeAdamID_ = r1
                    r3.playbackAuthorizationToken_ = r0
                    return r3
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.clear()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.clear()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.clear()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.clear()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder clearAlbumName() {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.getDefaultInstance()
                    java.lang.String r0 = r0.getAlbumName()
                    r1.albumName_ = r0
                    int r0 = r1.bitField0_
                    r0 = r0 & (-2)
                    r1.bitField0_ = r0
                    r1.onChanged()
                    return r1
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder clearField(com.google.protobuf.C4908q.g r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.clearField(r1)
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.clearField(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.clearField(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.clearOneof(r1)
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.clearOneof(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.clearOneof(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.clearOneof(r1)
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder clearPlaybackAuthorizationToken() {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.getDefaultInstance()
                    java.lang.String r0 = r0.getPlaybackAuthorizationToken()
                    r1.playbackAuthorizationToken_ = r0
                    int r0 = r1.bitField0_
                    r0 = r0 & (-9)
                    r1.bitField0_ = r0
                    r1.onChanged()
                    return r1
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder clearRepresentativeItemCloudID() {
                    r2 = this;
                    int r0 = r2.bitField0_
                    r0 = r0 & (-3)
                    r2.bitField0_ = r0
                    r0 = 0
                    r2.representativeItemCloudID_ = r0
                    r2.onChanged()
                    return r2
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder clearStoreAdamID() {
                    r2 = this;
                    int r0 = r2.bitField0_
                    r0 = r0 & (-5)
                    r2.bitField0_ = r0
                    r0 = 0
                    r2.storeAdamID_ = r0
                    r2.onChanged()
                    return r2
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder clone() {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.clone()
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
            public java.lang.String getAlbumName() {
                    r2 = this;
                    java.lang.Object r0 = r2.albumName_
                    boolean r1 = r0 instanceof java.lang.String
                    if (r1 != 0) goto L1a
                    com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                    r0.getClass()
                    java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                    java.lang.String r1 = r0.B(r1)
                    boolean r0 = r0.r()
                    if (r0 == 0) goto L19
                    r2.albumName_ = r1
                L19:
                    return r1
                L1a:
                    java.lang.String r0 = (java.lang.String) r0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
            public com.google.protobuf.AbstractC4890h getAlbumNameBytes() {
                    r2 = this;
                    java.lang.Object r0 = r2.albumName_
                    boolean r1 = r0 instanceof java.lang.String
                    if (r1 == 0) goto Lf
                    java.lang.String r0 = (java.lang.String) r0
                    com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                    r2.albumName_ = r0
                    return r0
                Lf:
                    com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference getDefaultInstanceForType() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.getDefaultInstance()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r0 = r0.getDefaultInstanceForType()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r0 = r0.getDefaultInstanceForType()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public com.google.protobuf.C4908q.b getDescriptorForType() {
                    r0 = this;
                    com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryAlbumContentReference_descriptor
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
            public java.lang.String getPlaybackAuthorizationToken() {
                    r2 = this;
                    java.lang.Object r0 = r2.playbackAuthorizationToken_
                    boolean r1 = r0 instanceof java.lang.String
                    if (r1 != 0) goto L1a
                    com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                    r0.getClass()
                    java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                    java.lang.String r1 = r0.B(r1)
                    boolean r0 = r0.r()
                    if (r0 == 0) goto L19
                    r2.playbackAuthorizationToken_ = r1
                L19:
                    return r1
                L1a:
                    java.lang.String r0 = (java.lang.String) r0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
            public com.google.protobuf.AbstractC4890h getPlaybackAuthorizationTokenBytes() {
                    r2 = this;
                    java.lang.Object r0 = r2.playbackAuthorizationToken_
                    boolean r1 = r0 instanceof java.lang.String
                    if (r1 == 0) goto Lf
                    java.lang.String r0 = (java.lang.String) r0
                    com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                    r2.playbackAuthorizationToken_ = r0
                    return r0
                Lf:
                    com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
            public long getRepresentativeItemCloudID() {
                    r2 = this;
                    long r0 = r2.representativeItemCloudID_
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
            public long getStoreAdamID() {
                    r2 = this;
                    long r0 = r2.storeAdamID_
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
            public boolean hasAlbumName() {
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

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
            public boolean hasPlaybackAuthorizationToken() {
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

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
            public boolean hasRepresentativeItemCloudID() {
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

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
            public boolean hasStoreAdamID() {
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
                    com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryAlbumContentReference_fieldAccessorTable
                    java.lang.Class<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.class
                    java.lang.Class<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder> r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder.class
                    r2.c(r0, r1)
                    return r2
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                    r0 = this;
                    r0 = 1
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder mergeFrom(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference r3) {
                    r2 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.getDefaultInstance()
                    if (r3 != r0) goto L7
                    return r2
                L7:
                    boolean r0 = r3.hasAlbumName()
                    if (r0 == 0) goto L1c
                    java.lang.Object r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.a(r3)
                    r2.albumName_ = r0
                    int r0 = r2.bitField0_
                    r0 = r0 | 1
                    r2.bitField0_ = r0
                    r2.onChanged()
                L1c:
                    boolean r0 = r3.hasRepresentativeItemCloudID()
                    if (r0 == 0) goto L29
                    long r0 = r3.getRepresentativeItemCloudID()
                    r2.setRepresentativeItemCloudID(r0)
                L29:
                    boolean r0 = r3.hasStoreAdamID()
                    if (r0 == 0) goto L36
                    long r0 = r3.getStoreAdamID()
                    r2.setStoreAdamID(r0)
                L36:
                    boolean r0 = r3.hasPlaybackAuthorizationToken()
                    if (r0 == 0) goto L4b
                    java.lang.Object r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.c(r3)
                    r2.playbackAuthorizationToken_ = r0
                    int r0 = r2.bitField0_
                    r0 = r0 | 8
                    r2.bitField0_ = r0
                    r2.onChanged()
                L4b:
                    com.google.protobuf.M0 r3 = r3.getUnknownFields()
                    r2.mergeUnknownFields(r3)
                    r2.onChanged()
                    return r2
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                    r1 = this;
                    boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference
                    if (r0 == 0) goto Lb
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r2 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference) r2
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r1 = r1.mergeFrom(r2)
                    return r1
                Lb:
                    super.mergeFrom(r2)
                    return r1
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder mergeFrom(com.google.protobuf.AbstractC4892i r5, com.google.protobuf.C4919x r6) throws java.io.IOException {
                    r4 = this;
                    r6.getClass()
                    r0 = 0
                L4:
                    if (r0 != 0) goto L65
                    int r1 = r5.F()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                    r2 = 1
                    if (r1 == 0) goto L23
                    r3 = 10
                    if (r1 == r3) goto L50
                    r3 = 16
                    if (r1 == r3) goto L43
                    r3 = 24
                    if (r1 == r3) goto L36
                    r3 = 34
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
                    com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                    r4.playbackAuthorizationToken_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                    int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                    r1 = r1 | 8
                    r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                    goto L4
                L36:
                    long r1 = r5.u()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                    r4.storeAdamID_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                    int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                    r1 = r1 | 4
                    r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                    goto L4
                L43:
                    long r1 = r5.u()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                    r4.representativeItemCloudID_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                    int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                    r1 = r1 | 2
                    r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                    goto L4
                L50:
                    com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                    r4.albumName_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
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
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.mergeFrom(r1)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.mergeFrom(r1)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public final com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.mergeUnknownFields(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.mergeUnknownFields(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.mergeUnknownFields(r1)
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder setAlbumName(java.lang.String r1) {
                    r0 = this;
                    r1.getClass()
                    r0.albumName_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 1
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder setAlbumNameBytes(com.google.protobuf.AbstractC4890h r1) {
                    r0 = this;
                    r1.getClass()
                    r0.albumName_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 1
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.setField(r1, r2)
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.setField(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.setField(r1, r2)
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder setPlaybackAuthorizationToken(java.lang.String r1) {
                    r0 = this;
                    r1.getClass()
                    r0.playbackAuthorizationToken_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 8
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder setPlaybackAuthorizationTokenBytes(com.google.protobuf.AbstractC4890h r1) {
                    r0 = this;
                    r1.getClass()
                    r0.playbackAuthorizationToken_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 8
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            @Override // com.google.protobuf.I.b
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                    return r0
            }

            @Override // com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder setRepresentativeItemCloudID(long r1) {
                    r0 = this;
                    r0.representativeItemCloudID_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 2
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder setStoreAdamID(long r1) {
                    r0 = this;
                    r0.storeAdamID_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 4
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.setUnknownFields(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.setUnknownFields(r1)
                    return r0
            }
        }

        static {
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference
                r0.<init>()
                com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.DEFAULT_INSTANCE = r0
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$1 r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$1
                r0.<init>()
                com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.PARSER = r0
                return
        }

        private LibraryAlbumContentReference() {
                r3 = this;
                r3.<init>()
                java.lang.String r0 = ""
                r3.albumName_ = r0
                r1 = 0
                r3.representativeItemCloudID_ = r1
                r3.storeAdamID_ = r1
                r3.playbackAuthorizationToken_ = r0
                r1 = -1
                r3.memoizedIsInitialized = r1
                r3.albumName_ = r0
                r3.playbackAuthorizationToken_ = r0
                return
        }

        public /* synthetic */ LibraryAlbumContentReference(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private LibraryAlbumContentReference(com.google.protobuf.I.b<?> r3) {
                r2 = this;
                r2.<init>(r3)
                java.lang.String r3 = ""
                r2.albumName_ = r3
                r0 = 0
                r2.representativeItemCloudID_ = r0
                r2.storeAdamID_ = r0
                r2.playbackAuthorizationToken_ = r3
                r3 = -1
                r2.memoizedIsInitialized = r3
                return
        }

        public static /* bridge */ /* synthetic */ java.lang.Object a(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference r0) {
                java.lang.Object r0 = r0.albumName_
                return r0
        }

        public static /* bridge */ /* synthetic */ int b(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference r0) {
                int r0 = r0.bitField0_
                return r0
        }

        public static /* bridge */ /* synthetic */ java.lang.Object c(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference r0) {
                java.lang.Object r0 = r0.playbackAuthorizationToken_
                return r0
        }

        public static /* bridge */ /* synthetic */ void d(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference r0, java.lang.Object r1) {
                r0.albumName_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void e(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference r0, int r1) {
                r0.bitField0_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void f(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference r0, java.lang.Object r1) {
                r0.playbackAuthorizationToken_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void g(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference r0, long r1) {
                r0.representativeItemCloudID_ = r1
                return
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference getDefaultInstance() {
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.DEFAULT_INSTANCE
                return r0
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryAlbumContentReference_descriptor
                return r0
        }

        public static /* bridge */ /* synthetic */ void h(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference r0, long r1) {
                r0.storeAdamID_ = r1
                return
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder newBuilder() {
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.DEFAULT_INSTANCE
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.toBuilder()
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder newBuilder(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference r1) {
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.DEFAULT_INSTANCE
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.toBuilder()
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r1 = r0.mergeFrom(r1)
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.PARSER
                java.lang.Object r1 = r0.parseFrom(r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.PARSER
                java.lang.Object r1 = r0.parseFrom(r1, r2)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference parseFrom(java.io.InputStream r1) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.PARSER
                java.lang.Object r1 = r0.parseFrom(r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.PARSER
                java.lang.Object r1 = r0.parseFrom(r1, r2)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference parseFrom(byte[] r1) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.PARSER
                java.lang.Object r1 = r0.parseFrom(r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.PARSER
                java.lang.Object r1 = r0.parseFrom(r1, r2)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference) r1
                return r1
        }

        public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference> parser() {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.PARSER
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a
        public boolean equals(java.lang.Object r7) {
                r6 = this;
                r0 = 1
                if (r7 != r6) goto L4
                return r0
            L4:
                boolean r1 = r7 instanceof com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference
                if (r1 != 0) goto Ld
                boolean r6 = super.equals(r7)
                return r6
            Ld:
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r7 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference) r7
                boolean r1 = r6.hasAlbumName()
                boolean r2 = r7.hasAlbumName()
                r3 = 0
                if (r1 == r2) goto L1b
                return r3
            L1b:
                boolean r1 = r6.hasAlbumName()
                if (r1 == 0) goto L30
                java.lang.String r1 = r6.getAlbumName()
                java.lang.String r2 = r7.getAlbumName()
                boolean r1 = r1.equals(r2)
                if (r1 != 0) goto L30
                return r3
            L30:
                boolean r1 = r6.hasRepresentativeItemCloudID()
                boolean r2 = r7.hasRepresentativeItemCloudID()
                if (r1 == r2) goto L3b
                return r3
            L3b:
                boolean r1 = r6.hasRepresentativeItemCloudID()
                if (r1 == 0) goto L4e
                long r1 = r6.getRepresentativeItemCloudID()
                long r4 = r7.getRepresentativeItemCloudID()
                int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                if (r1 == 0) goto L4e
                return r3
            L4e:
                boolean r1 = r6.hasStoreAdamID()
                boolean r2 = r7.hasStoreAdamID()
                if (r1 == r2) goto L59
                return r3
            L59:
                boolean r1 = r6.hasStoreAdamID()
                if (r1 == 0) goto L6c
                long r1 = r6.getStoreAdamID()
                long r4 = r7.getStoreAdamID()
                int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                if (r1 == 0) goto L6c
                return r3
            L6c:
                boolean r1 = r6.hasPlaybackAuthorizationToken()
                boolean r2 = r7.hasPlaybackAuthorizationToken()
                if (r1 == r2) goto L77
                return r3
            L77:
                boolean r1 = r6.hasPlaybackAuthorizationToken()
                if (r1 == 0) goto L8c
                java.lang.String r1 = r6.getPlaybackAuthorizationToken()
                java.lang.String r2 = r7.getPlaybackAuthorizationToken()
                boolean r1 = r1.equals(r2)
                if (r1 != 0) goto L8c
                return r3
            L8c:
                com.google.protobuf.M0 r6 = r6.getUnknownFields()
                com.google.protobuf.M0 r7 = r7.getUnknownFields()
                boolean r6 = r6.equals(r7)
                if (r6 != 0) goto L9b
                return r3
            L9b:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
        public java.lang.String getAlbumName() {
                r2 = this;
                java.lang.Object r0 = r2.albumName_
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
                r2.albumName_ = r1
            L1c:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
        public com.google.protobuf.AbstractC4890h getAlbumNameBytes() {
                r2 = this;
                java.lang.Object r0 = r2.albumName_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.albumName_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.DEFAULT_INSTANCE
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference> getParserForType() {
                r0 = this;
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.PARSER
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
        public java.lang.String getPlaybackAuthorizationToken() {
                r2 = this;
                java.lang.Object r0 = r2.playbackAuthorizationToken_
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
                r2.playbackAuthorizationToken_ = r1
            L1c:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
        public com.google.protobuf.AbstractC4890h getPlaybackAuthorizationTokenBytes() {
                r2 = this;
                java.lang.Object r0 = r2.playbackAuthorizationToken_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.playbackAuthorizationToken_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
        public long getRepresentativeItemCloudID() {
                r2 = this;
                long r0 = r2.representativeItemCloudID_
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
                if (r0 == 0) goto L13
                java.lang.Object r0 = r5.albumName_
                int r0 = com.google.protobuf.I.computeStringSize(r1, r0)
                goto L14
            L13:
                r0 = 0
            L14:
                int r1 = r5.bitField0_
                r2 = 2
                r1 = r1 & r2
                if (r1 == 0) goto L21
                long r3 = r5.representativeItemCloudID_
                int r1 = com.google.protobuf.AbstractC4896k.m(r2, r3)
                int r0 = r0 + r1
            L21:
                int r1 = r5.bitField0_
                r2 = 4
                r1 = r1 & r2
                if (r1 == 0) goto L2f
                r1 = 3
                long r3 = r5.storeAdamID_
                int r1 = com.google.protobuf.AbstractC4896k.m(r1, r3)
                int r0 = r0 + r1
            L2f:
                int r1 = r5.bitField0_
                r1 = r1 & 8
                if (r1 == 0) goto L3c
                java.lang.Object r1 = r5.playbackAuthorizationToken_
                int r1 = com.google.protobuf.I.computeStringSize(r2, r1)
                int r0 = r0 + r1
            L3c:
                com.google.protobuf.M0 r1 = r5.getUnknownFields()
                int r1 = r1.getSerializedSize()
                int r1 = r1 + r0
                r5.memoizedSize = r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
        public long getStoreAdamID() {
                r2 = this;
                long r0 = r2.storeAdamID_
                return r0
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final com.google.protobuf.M0 getUnknownFields() {
                r0 = this;
                com.google.protobuf.M0 r0 = r0.unknownFields
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
        public boolean hasAlbumName() {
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

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
        public boolean hasPlaybackAuthorizationToken() {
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

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
        public boolean hasRepresentativeItemCloudID() {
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

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
        public boolean hasStoreAdamID() {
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
                r5 = this;
                int r0 = r5.memoizedHashCode
                if (r0 == 0) goto L5
                return r0
            L5:
                com.google.protobuf.q$b r0 = getDescriptor()
                int r0 = r0.hashCode()
                int r0 = r0 + 779
                boolean r1 = r5.hasAlbumName()
                r2 = 53
                if (r1 == 0) goto L27
                r1 = 37
                r3 = 1
                int r0 = H4.b.a(r0, r1, r3, r2)
                java.lang.String r1 = r5.getAlbumName()
                int r1 = r1.hashCode()
                int r0 = r0 + r1
            L27:
                boolean r1 = r5.hasRepresentativeItemCloudID()
                if (r1 == 0) goto L3d
                r1 = 37
                r3 = 2
                int r0 = H4.b.a(r0, r1, r3, r2)
                long r3 = r5.getRepresentativeItemCloudID()
                int r1 = com.google.protobuf.K.c(r3)
                int r0 = r0 + r1
            L3d:
                boolean r1 = r5.hasStoreAdamID()
                if (r1 == 0) goto L53
                r1 = 37
                r3 = 3
                int r0 = H4.b.a(r0, r1, r3, r2)
                long r3 = r5.getStoreAdamID()
                int r1 = com.google.protobuf.K.c(r3)
                int r0 = r0 + r1
            L53:
                boolean r1 = r5.hasPlaybackAuthorizationToken()
                if (r1 == 0) goto L69
                r1 = 37
                r3 = 4
                int r0 = H4.b.a(r0, r1, r3, r2)
                java.lang.String r1 = r5.getPlaybackAuthorizationToken()
                int r1 = r1.hashCode()
                int r0 = r0 + r1
            L69:
                int r0 = r0 * 29
                com.google.protobuf.M0 r1 = r5.getUnknownFields()
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                r5.memoizedHashCode = r1
                return r1
        }

        @Override // com.google.protobuf.I
        public com.google.protobuf.I.f internalGetFieldAccessorTable() {
                r2 = this;
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryAlbumContentReference_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder> r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder.class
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
        public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder newBuilderForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = newBuilder()
                return r0
        }

        @Override // com.google.protobuf.I
        public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder newBuilderForType(com.google.protobuf.I.c r2) {
                r1 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r1 = new com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder
                r0 = 0
                r1.<init>(r2, r0)
                return r1
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.newBuilderForType()
                return r0
        }

        @Override // com.google.protobuf.I
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.newBuilderForType(r1)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.newBuilderForType()
                return r0
        }

        @Override // com.google.protobuf.I
        public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference
                r0.<init>()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.Builder toBuilder() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.DEFAULT_INSTANCE
                r1 = 0
                if (r2 != r0) goto Lb
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r2 = new com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder
                r2.<init>(r1)
                return r2
            Lb:
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder
                r0.<init>(r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r2 = r0.mergeFrom(r2)
                return r2
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.toBuilder()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference$Builder r0 = r0.toBuilder()
                return r0
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public void writeTo(com.google.protobuf.AbstractC4896k r5) throws java.io.IOException {
                r4 = this;
                int r0 = r4.bitField0_
                r1 = 1
                r0 = r0 & r1
                if (r0 == 0) goto Lb
                java.lang.Object r0 = r4.albumName_
                com.google.protobuf.I.writeString(r5, r1, r0)
            Lb:
                int r0 = r4.bitField0_
                r1 = 2
                r0 = r0 & r1
                if (r0 == 0) goto L16
                long r2 = r4.representativeItemCloudID_
                r5.T(r1, r2)
            L16:
                int r0 = r4.bitField0_
                r1 = 4
                r0 = r0 & r1
                if (r0 == 0) goto L22
                long r2 = r4.storeAdamID_
                r0 = 3
                r5.T(r0, r2)
            L22:
                int r0 = r4.bitField0_
                r0 = r0 & 8
                if (r0 == 0) goto L2d
                java.lang.Object r0 = r4.playbackAuthorizationToken_
                com.google.protobuf.I.writeString(r5, r1, r0)
            L2d:
                com.google.protobuf.M0 r4 = r4.getUnknownFields()
                r4.writeTo(r5)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface LibraryAlbumContentReferenceOrBuilder extends com.google.protobuf.InterfaceC4895j0 {
        /* synthetic */ java.util.List findInitializationErrors();

        java.lang.String getAlbumName();

        com.google.protobuf.AbstractC4890h getAlbumNameBytes();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ java.util.Map getAllFields();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.C4908q.b getDescriptorForType();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ java.lang.Object getField(com.google.protobuf.C4908q.g r1);

        /* synthetic */ java.lang.String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.C4908q.g getOneofFieldDescriptor(com.google.protobuf.C4908q.k r1);

        java.lang.String getPlaybackAuthorizationToken();

        com.google.protobuf.AbstractC4890h getPlaybackAuthorizationTokenBytes();

        /* synthetic */ java.lang.Object getRepeatedField(com.google.protobuf.C4908q.g r1, int r2);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.C4908q.g r1);

        long getRepresentativeItemCloudID();

        long getStoreAdamID();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.M0 getUnknownFields();

        boolean hasAlbumName();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ boolean hasField(com.google.protobuf.C4908q.g r1);

        /* synthetic */ boolean hasOneof(com.google.protobuf.C4908q.k r1);

        boolean hasPlaybackAuthorizationToken();

        boolean hasRepresentativeItemCloudID();

        boolean hasStoreAdamID();

        @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class LibraryArtistContentReference extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder {
        public static final int ARTISTNAME_FIELD_NUMBER = 1;
        private static final com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference DEFAULT_INSTANCE = null;

        @java.lang.Deprecated
        public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference> PARSER = null;
        public static final int PLAYBACKAUTHORIZATIONTOKEN_FIELD_NUMBER = 4;
        public static final int REPRESENTATIVEITEMCLOUDID_FIELD_NUMBER = 2;
        public static final int STOREADAMID_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private volatile java.lang.Object artistName_;
        private int bitField0_;
        private byte memoizedIsInitialized;
        private volatile java.lang.Object playbackAuthorizationToken_;
        private long representativeItemCloudID_;
        private long storeAdamID_;


        /* JADX INFO: compiled from: MusicApp */
        public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder> implements com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder {
            private java.lang.Object artistName_;
            private int bitField0_;
            private java.lang.Object playbackAuthorizationToken_;
            private long representativeItemCloudID_;
            private long storeAdamID_;

            private Builder() {
                    r1 = this;
                    r1.<init>()
                    java.lang.String r0 = ""
                    r1.artistName_ = r0
                    r1.playbackAuthorizationToken_ = r0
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
                    r0.artistName_ = r1
                    r0.playbackAuthorizationToken_ = r1
                    return
            }

            public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                    r0 = this;
                    r0.<init>(r1)
                    return
            }

            private void buildPartial0(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference r5) {
                    r4 = this;
                    int r0 = r4.bitField0_
                    r1 = r0 & 1
                    if (r1 == 0) goto Ld
                    java.lang.Object r1 = r4.artistName_
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.d(r5, r1)
                    r1 = 1
                    goto Le
                Ld:
                    r1 = 0
                Le:
                    r2 = r0 & 2
                    if (r2 == 0) goto L19
                    long r2 = r4.representativeItemCloudID_
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.g(r5, r2)
                    r1 = r1 | 2
                L19:
                    r2 = r0 & 4
                    if (r2 == 0) goto L24
                    long r2 = r4.storeAdamID_
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.h(r5, r2)
                    r1 = r1 | 4
                L24:
                    r0 = r0 & 8
                    if (r0 == 0) goto L2f
                    java.lang.Object r4 = r4.playbackAuthorizationToken_
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.f(r5, r4)
                    r1 = r1 | 8
                L2f:
                    int r4 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.b(r5)
                    r4 = r4 | r1
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.e(r5, r4)
                    return
            }

            public static final com.google.protobuf.C4908q.b getDescriptor() {
                    com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryArtistContentReference_descriptor
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.addRepeatedField(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.addRepeatedField(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference build() {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r1 = r1.buildPartial()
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
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r0 = r0.build()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r0 = r0.build()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference buildPartial() {
                    r2 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference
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
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r0 = r0.buildPartial()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r0 = r0.buildPartial()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder clear() {
                    r3 = this;
                    super.clear()
                    r0 = 0
                    r3.bitField0_ = r0
                    java.lang.String r0 = ""
                    r3.artistName_ = r0
                    r1 = 0
                    r3.representativeItemCloudID_ = r1
                    r3.storeAdamID_ = r1
                    r3.playbackAuthorizationToken_ = r0
                    return r3
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.clear()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.clear()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.clear()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.clear()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder clearArtistName() {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.getDefaultInstance()
                    java.lang.String r0 = r0.getArtistName()
                    r1.artistName_ = r0
                    int r0 = r1.bitField0_
                    r0 = r0 & (-2)
                    r1.bitField0_ = r0
                    r1.onChanged()
                    return r1
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder clearField(com.google.protobuf.C4908q.g r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.clearField(r1)
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.clearField(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.clearField(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.clearOneof(r1)
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.clearOneof(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.clearOneof(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.clearOneof(r1)
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder clearPlaybackAuthorizationToken() {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.getDefaultInstance()
                    java.lang.String r0 = r0.getPlaybackAuthorizationToken()
                    r1.playbackAuthorizationToken_ = r0
                    int r0 = r1.bitField0_
                    r0 = r0 & (-9)
                    r1.bitField0_ = r0
                    r1.onChanged()
                    return r1
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder clearRepresentativeItemCloudID() {
                    r2 = this;
                    int r0 = r2.bitField0_
                    r0 = r0 & (-3)
                    r2.bitField0_ = r0
                    r0 = 0
                    r2.representativeItemCloudID_ = r0
                    r2.onChanged()
                    return r2
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder clearStoreAdamID() {
                    r2 = this;
                    int r0 = r2.bitField0_
                    r0 = r0 & (-5)
                    r2.bitField0_ = r0
                    r0 = 0
                    r2.storeAdamID_ = r0
                    r2.onChanged()
                    return r2
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder clone() {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.clone()
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
            public java.lang.String getArtistName() {
                    r2 = this;
                    java.lang.Object r0 = r2.artistName_
                    boolean r1 = r0 instanceof java.lang.String
                    if (r1 != 0) goto L1a
                    com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                    r0.getClass()
                    java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                    java.lang.String r1 = r0.B(r1)
                    boolean r0 = r0.r()
                    if (r0 == 0) goto L19
                    r2.artistName_ = r1
                L19:
                    return r1
                L1a:
                    java.lang.String r0 = (java.lang.String) r0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
            public com.google.protobuf.AbstractC4890h getArtistNameBytes() {
                    r2 = this;
                    java.lang.Object r0 = r2.artistName_
                    boolean r1 = r0 instanceof java.lang.String
                    if (r1 == 0) goto Lf
                    java.lang.String r0 = (java.lang.String) r0
                    com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                    r2.artistName_ = r0
                    return r0
                Lf:
                    com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference getDefaultInstanceForType() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.getDefaultInstance()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r0 = r0.getDefaultInstanceForType()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r0 = r0.getDefaultInstanceForType()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public com.google.protobuf.C4908q.b getDescriptorForType() {
                    r0 = this;
                    com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryArtistContentReference_descriptor
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
            public java.lang.String getPlaybackAuthorizationToken() {
                    r2 = this;
                    java.lang.Object r0 = r2.playbackAuthorizationToken_
                    boolean r1 = r0 instanceof java.lang.String
                    if (r1 != 0) goto L1a
                    com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                    r0.getClass()
                    java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                    java.lang.String r1 = r0.B(r1)
                    boolean r0 = r0.r()
                    if (r0 == 0) goto L19
                    r2.playbackAuthorizationToken_ = r1
                L19:
                    return r1
                L1a:
                    java.lang.String r0 = (java.lang.String) r0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
            public com.google.protobuf.AbstractC4890h getPlaybackAuthorizationTokenBytes() {
                    r2 = this;
                    java.lang.Object r0 = r2.playbackAuthorizationToken_
                    boolean r1 = r0 instanceof java.lang.String
                    if (r1 == 0) goto Lf
                    java.lang.String r0 = (java.lang.String) r0
                    com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                    r2.playbackAuthorizationToken_ = r0
                    return r0
                Lf:
                    com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
            public long getRepresentativeItemCloudID() {
                    r2 = this;
                    long r0 = r2.representativeItemCloudID_
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
            public long getStoreAdamID() {
                    r2 = this;
                    long r0 = r2.storeAdamID_
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
            public boolean hasArtistName() {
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

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
            public boolean hasPlaybackAuthorizationToken() {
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

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
            public boolean hasRepresentativeItemCloudID() {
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

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
            public boolean hasStoreAdamID() {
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
                    com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryArtistContentReference_fieldAccessorTable
                    java.lang.Class<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.class
                    java.lang.Class<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder> r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder.class
                    r2.c(r0, r1)
                    return r2
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                    r0 = this;
                    r0 = 1
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder mergeFrom(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference r3) {
                    r2 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.getDefaultInstance()
                    if (r3 != r0) goto L7
                    return r2
                L7:
                    boolean r0 = r3.hasArtistName()
                    if (r0 == 0) goto L1c
                    java.lang.Object r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.a(r3)
                    r2.artistName_ = r0
                    int r0 = r2.bitField0_
                    r0 = r0 | 1
                    r2.bitField0_ = r0
                    r2.onChanged()
                L1c:
                    boolean r0 = r3.hasRepresentativeItemCloudID()
                    if (r0 == 0) goto L29
                    long r0 = r3.getRepresentativeItemCloudID()
                    r2.setRepresentativeItemCloudID(r0)
                L29:
                    boolean r0 = r3.hasStoreAdamID()
                    if (r0 == 0) goto L36
                    long r0 = r3.getStoreAdamID()
                    r2.setStoreAdamID(r0)
                L36:
                    boolean r0 = r3.hasPlaybackAuthorizationToken()
                    if (r0 == 0) goto L4b
                    java.lang.Object r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.c(r3)
                    r2.playbackAuthorizationToken_ = r0
                    int r0 = r2.bitField0_
                    r0 = r0 | 8
                    r2.bitField0_ = r0
                    r2.onChanged()
                L4b:
                    com.google.protobuf.M0 r3 = r3.getUnknownFields()
                    r2.mergeUnknownFields(r3)
                    r2.onChanged()
                    return r2
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                    r1 = this;
                    boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference
                    if (r0 == 0) goto Lb
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r2 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference) r2
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r1 = r1.mergeFrom(r2)
                    return r1
                Lb:
                    super.mergeFrom(r2)
                    return r1
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder mergeFrom(com.google.protobuf.AbstractC4892i r5, com.google.protobuf.C4919x r6) throws java.io.IOException {
                    r4 = this;
                    r6.getClass()
                    r0 = 0
                L4:
                    if (r0 != 0) goto L65
                    int r1 = r5.F()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                    r2 = 1
                    if (r1 == 0) goto L23
                    r3 = 10
                    if (r1 == r3) goto L50
                    r3 = 16
                    if (r1 == r3) goto L43
                    r3 = 24
                    if (r1 == r3) goto L36
                    r3 = 34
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
                    com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                    r4.playbackAuthorizationToken_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                    int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                    r1 = r1 | 8
                    r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                    goto L4
                L36:
                    long r1 = r5.u()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                    r4.storeAdamID_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                    int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                    r1 = r1 | 4
                    r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                    goto L4
                L43:
                    long r1 = r5.u()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                    r4.representativeItemCloudID_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                    int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                    r1 = r1 | 2
                    r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                    goto L4
                L50:
                    com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                    r4.artistName_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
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
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.mergeFrom(r1)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.mergeFrom(r1)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public final com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.mergeUnknownFields(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.mergeUnknownFields(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.mergeUnknownFields(r1)
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder setArtistName(java.lang.String r1) {
                    r0 = this;
                    r1.getClass()
                    r0.artistName_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 1
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder setArtistNameBytes(com.google.protobuf.AbstractC4890h r1) {
                    r0 = this;
                    r1.getClass()
                    r0.artistName_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 1
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.setField(r1, r2)
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.setField(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.setField(r1, r2)
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder setPlaybackAuthorizationToken(java.lang.String r1) {
                    r0 = this;
                    r1.getClass()
                    r0.playbackAuthorizationToken_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 8
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder setPlaybackAuthorizationTokenBytes(com.google.protobuf.AbstractC4890h r1) {
                    r0 = this;
                    r1.getClass()
                    r0.playbackAuthorizationToken_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 8
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            @Override // com.google.protobuf.I.b
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                    return r0
            }

            @Override // com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder setRepresentativeItemCloudID(long r1) {
                    r0 = this;
                    r0.representativeItemCloudID_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 2
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder setStoreAdamID(long r1) {
                    r0 = this;
                    r0.storeAdamID_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 4
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.setUnknownFields(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.setUnknownFields(r1)
                    return r0
            }
        }

        static {
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference
                r0.<init>()
                com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.DEFAULT_INSTANCE = r0
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$1 r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$1
                r0.<init>()
                com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.PARSER = r0
                return
        }

        private LibraryArtistContentReference() {
                r3 = this;
                r3.<init>()
                java.lang.String r0 = ""
                r3.artistName_ = r0
                r1 = 0
                r3.representativeItemCloudID_ = r1
                r3.storeAdamID_ = r1
                r3.playbackAuthorizationToken_ = r0
                r1 = -1
                r3.memoizedIsInitialized = r1
                r3.artistName_ = r0
                r3.playbackAuthorizationToken_ = r0
                return
        }

        public /* synthetic */ LibraryArtistContentReference(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private LibraryArtistContentReference(com.google.protobuf.I.b<?> r3) {
                r2 = this;
                r2.<init>(r3)
                java.lang.String r3 = ""
                r2.artistName_ = r3
                r0 = 0
                r2.representativeItemCloudID_ = r0
                r2.storeAdamID_ = r0
                r2.playbackAuthorizationToken_ = r3
                r3 = -1
                r2.memoizedIsInitialized = r3
                return
        }

        public static /* bridge */ /* synthetic */ java.lang.Object a(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference r0) {
                java.lang.Object r0 = r0.artistName_
                return r0
        }

        public static /* bridge */ /* synthetic */ int b(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference r0) {
                int r0 = r0.bitField0_
                return r0
        }

        public static /* bridge */ /* synthetic */ java.lang.Object c(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference r0) {
                java.lang.Object r0 = r0.playbackAuthorizationToken_
                return r0
        }

        public static /* bridge */ /* synthetic */ void d(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference r0, java.lang.Object r1) {
                r0.artistName_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void e(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference r0, int r1) {
                r0.bitField0_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void f(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference r0, java.lang.Object r1) {
                r0.playbackAuthorizationToken_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void g(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference r0, long r1) {
                r0.representativeItemCloudID_ = r1
                return
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference getDefaultInstance() {
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.DEFAULT_INSTANCE
                return r0
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryArtistContentReference_descriptor
                return r0
        }

        public static /* bridge */ /* synthetic */ void h(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference r0, long r1) {
                r0.storeAdamID_ = r1
                return
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder newBuilder() {
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.DEFAULT_INSTANCE
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.toBuilder()
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder newBuilder(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference r1) {
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.DEFAULT_INSTANCE
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.toBuilder()
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r1 = r0.mergeFrom(r1)
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.PARSER
                java.lang.Object r1 = r0.parseFrom(r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.PARSER
                java.lang.Object r1 = r0.parseFrom(r1, r2)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference parseFrom(java.io.InputStream r1) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.PARSER
                java.lang.Object r1 = r0.parseFrom(r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.PARSER
                java.lang.Object r1 = r0.parseFrom(r1, r2)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference parseFrom(byte[] r1) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.PARSER
                java.lang.Object r1 = r0.parseFrom(r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.PARSER
                java.lang.Object r1 = r0.parseFrom(r1, r2)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference) r1
                return r1
        }

        public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference> parser() {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.PARSER
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a
        public boolean equals(java.lang.Object r7) {
                r6 = this;
                r0 = 1
                if (r7 != r6) goto L4
                return r0
            L4:
                boolean r1 = r7 instanceof com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference
                if (r1 != 0) goto Ld
                boolean r6 = super.equals(r7)
                return r6
            Ld:
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r7 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference) r7
                boolean r1 = r6.hasArtistName()
                boolean r2 = r7.hasArtistName()
                r3 = 0
                if (r1 == r2) goto L1b
                return r3
            L1b:
                boolean r1 = r6.hasArtistName()
                if (r1 == 0) goto L30
                java.lang.String r1 = r6.getArtistName()
                java.lang.String r2 = r7.getArtistName()
                boolean r1 = r1.equals(r2)
                if (r1 != 0) goto L30
                return r3
            L30:
                boolean r1 = r6.hasRepresentativeItemCloudID()
                boolean r2 = r7.hasRepresentativeItemCloudID()
                if (r1 == r2) goto L3b
                return r3
            L3b:
                boolean r1 = r6.hasRepresentativeItemCloudID()
                if (r1 == 0) goto L4e
                long r1 = r6.getRepresentativeItemCloudID()
                long r4 = r7.getRepresentativeItemCloudID()
                int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                if (r1 == 0) goto L4e
                return r3
            L4e:
                boolean r1 = r6.hasStoreAdamID()
                boolean r2 = r7.hasStoreAdamID()
                if (r1 == r2) goto L59
                return r3
            L59:
                boolean r1 = r6.hasStoreAdamID()
                if (r1 == 0) goto L6c
                long r1 = r6.getStoreAdamID()
                long r4 = r7.getStoreAdamID()
                int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                if (r1 == 0) goto L6c
                return r3
            L6c:
                boolean r1 = r6.hasPlaybackAuthorizationToken()
                boolean r2 = r7.hasPlaybackAuthorizationToken()
                if (r1 == r2) goto L77
                return r3
            L77:
                boolean r1 = r6.hasPlaybackAuthorizationToken()
                if (r1 == 0) goto L8c
                java.lang.String r1 = r6.getPlaybackAuthorizationToken()
                java.lang.String r2 = r7.getPlaybackAuthorizationToken()
                boolean r1 = r1.equals(r2)
                if (r1 != 0) goto L8c
                return r3
            L8c:
                com.google.protobuf.M0 r6 = r6.getUnknownFields()
                com.google.protobuf.M0 r7 = r7.getUnknownFields()
                boolean r6 = r6.equals(r7)
                if (r6 != 0) goto L9b
                return r3
            L9b:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
        public java.lang.String getArtistName() {
                r2 = this;
                java.lang.Object r0 = r2.artistName_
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
                r2.artistName_ = r1
            L1c:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
        public com.google.protobuf.AbstractC4890h getArtistNameBytes() {
                r2 = this;
                java.lang.Object r0 = r2.artistName_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.artistName_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.DEFAULT_INSTANCE
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference> getParserForType() {
                r0 = this;
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.PARSER
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
        public java.lang.String getPlaybackAuthorizationToken() {
                r2 = this;
                java.lang.Object r0 = r2.playbackAuthorizationToken_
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
                r2.playbackAuthorizationToken_ = r1
            L1c:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
        public com.google.protobuf.AbstractC4890h getPlaybackAuthorizationTokenBytes() {
                r2 = this;
                java.lang.Object r0 = r2.playbackAuthorizationToken_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.playbackAuthorizationToken_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
        public long getRepresentativeItemCloudID() {
                r2 = this;
                long r0 = r2.representativeItemCloudID_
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
                if (r0 == 0) goto L13
                java.lang.Object r0 = r5.artistName_
                int r0 = com.google.protobuf.I.computeStringSize(r1, r0)
                goto L14
            L13:
                r0 = 0
            L14:
                int r1 = r5.bitField0_
                r2 = 2
                r1 = r1 & r2
                if (r1 == 0) goto L21
                long r3 = r5.representativeItemCloudID_
                int r1 = com.google.protobuf.AbstractC4896k.m(r2, r3)
                int r0 = r0 + r1
            L21:
                int r1 = r5.bitField0_
                r2 = 4
                r1 = r1 & r2
                if (r1 == 0) goto L2f
                r1 = 3
                long r3 = r5.storeAdamID_
                int r1 = com.google.protobuf.AbstractC4896k.m(r1, r3)
                int r0 = r0 + r1
            L2f:
                int r1 = r5.bitField0_
                r1 = r1 & 8
                if (r1 == 0) goto L3c
                java.lang.Object r1 = r5.playbackAuthorizationToken_
                int r1 = com.google.protobuf.I.computeStringSize(r2, r1)
                int r0 = r0 + r1
            L3c:
                com.google.protobuf.M0 r1 = r5.getUnknownFields()
                int r1 = r1.getSerializedSize()
                int r1 = r1 + r0
                r5.memoizedSize = r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
        public long getStoreAdamID() {
                r2 = this;
                long r0 = r2.storeAdamID_
                return r0
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final com.google.protobuf.M0 getUnknownFields() {
                r0 = this;
                com.google.protobuf.M0 r0 = r0.unknownFields
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
        public boolean hasArtistName() {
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

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
        public boolean hasPlaybackAuthorizationToken() {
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

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
        public boolean hasRepresentativeItemCloudID() {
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

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
        public boolean hasStoreAdamID() {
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
                r5 = this;
                int r0 = r5.memoizedHashCode
                if (r0 == 0) goto L5
                return r0
            L5:
                com.google.protobuf.q$b r0 = getDescriptor()
                int r0 = r0.hashCode()
                int r0 = r0 + 779
                boolean r1 = r5.hasArtistName()
                r2 = 53
                if (r1 == 0) goto L27
                r1 = 37
                r3 = 1
                int r0 = H4.b.a(r0, r1, r3, r2)
                java.lang.String r1 = r5.getArtistName()
                int r1 = r1.hashCode()
                int r0 = r0 + r1
            L27:
                boolean r1 = r5.hasRepresentativeItemCloudID()
                if (r1 == 0) goto L3d
                r1 = 37
                r3 = 2
                int r0 = H4.b.a(r0, r1, r3, r2)
                long r3 = r5.getRepresentativeItemCloudID()
                int r1 = com.google.protobuf.K.c(r3)
                int r0 = r0 + r1
            L3d:
                boolean r1 = r5.hasStoreAdamID()
                if (r1 == 0) goto L53
                r1 = 37
                r3 = 3
                int r0 = H4.b.a(r0, r1, r3, r2)
                long r3 = r5.getStoreAdamID()
                int r1 = com.google.protobuf.K.c(r3)
                int r0 = r0 + r1
            L53:
                boolean r1 = r5.hasPlaybackAuthorizationToken()
                if (r1 == 0) goto L69
                r1 = 37
                r3 = 4
                int r0 = H4.b.a(r0, r1, r3, r2)
                java.lang.String r1 = r5.getPlaybackAuthorizationToken()
                int r1 = r1.hashCode()
                int r0 = r0 + r1
            L69:
                int r0 = r0 * 29
                com.google.protobuf.M0 r1 = r5.getUnknownFields()
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                r5.memoizedHashCode = r1
                return r1
        }

        @Override // com.google.protobuf.I
        public com.google.protobuf.I.f internalGetFieldAccessorTable() {
                r2 = this;
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryArtistContentReference_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder> r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder.class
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
        public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder newBuilderForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = newBuilder()
                return r0
        }

        @Override // com.google.protobuf.I
        public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder newBuilderForType(com.google.protobuf.I.c r2) {
                r1 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r1 = new com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder
                r0 = 0
                r1.<init>(r2, r0)
                return r1
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.newBuilderForType()
                return r0
        }

        @Override // com.google.protobuf.I
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.newBuilderForType(r1)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.newBuilderForType()
                return r0
        }

        @Override // com.google.protobuf.I
        public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference
                r0.<init>()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.Builder toBuilder() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.DEFAULT_INSTANCE
                r1 = 0
                if (r2 != r0) goto Lb
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r2 = new com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder
                r2.<init>(r1)
                return r2
            Lb:
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder
                r0.<init>(r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r2 = r0.mergeFrom(r2)
                return r2
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.toBuilder()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference$Builder r0 = r0.toBuilder()
                return r0
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public void writeTo(com.google.protobuf.AbstractC4896k r5) throws java.io.IOException {
                r4 = this;
                int r0 = r4.bitField0_
                r1 = 1
                r0 = r0 & r1
                if (r0 == 0) goto Lb
                java.lang.Object r0 = r4.artistName_
                com.google.protobuf.I.writeString(r5, r1, r0)
            Lb:
                int r0 = r4.bitField0_
                r1 = 2
                r0 = r0 & r1
                if (r0 == 0) goto L16
                long r2 = r4.representativeItemCloudID_
                r5.T(r1, r2)
            L16:
                int r0 = r4.bitField0_
                r1 = 4
                r0 = r0 & r1
                if (r0 == 0) goto L22
                long r2 = r4.storeAdamID_
                r0 = 3
                r5.T(r0, r2)
            L22:
                int r0 = r4.bitField0_
                r0 = r0 & 8
                if (r0 == 0) goto L2d
                java.lang.Object r0 = r4.playbackAuthorizationToken_
                com.google.protobuf.I.writeString(r5, r1, r0)
            L2d:
                com.google.protobuf.M0 r4 = r4.getUnknownFields()
                r4.writeTo(r5)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface LibraryArtistContentReferenceOrBuilder extends com.google.protobuf.InterfaceC4895j0 {
        /* synthetic */ java.util.List findInitializationErrors();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ java.util.Map getAllFields();

        java.lang.String getArtistName();

        com.google.protobuf.AbstractC4890h getArtistNameBytes();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.C4908q.b getDescriptorForType();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ java.lang.Object getField(com.google.protobuf.C4908q.g r1);

        /* synthetic */ java.lang.String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.C4908q.g getOneofFieldDescriptor(com.google.protobuf.C4908q.k r1);

        java.lang.String getPlaybackAuthorizationToken();

        com.google.protobuf.AbstractC4890h getPlaybackAuthorizationTokenBytes();

        /* synthetic */ java.lang.Object getRepeatedField(com.google.protobuf.C4908q.g r1, int r2);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.C4908q.g r1);

        long getRepresentativeItemCloudID();

        long getStoreAdamID();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.M0 getUnknownFields();

        boolean hasArtistName();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ boolean hasField(com.google.protobuf.C4908q.g r1);

        /* synthetic */ boolean hasOneof(com.google.protobuf.C4908q.k r1);

        boolean hasPlaybackAuthorizationToken();

        boolean hasRepresentativeItemCloudID();

        boolean hasStoreAdamID();

        @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class LibraryItemContentReference extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder {
        public static final int ALBUMARTISTNAME_FIELD_NUMBER = 1;
        public static final int ALBUMDISCCOUNT_FIELD_NUMBER = 7;
        public static final int ALBUMNAME_FIELD_NUMBER = 2;
        public static final int ALBUMTRACKCOUNT_FIELD_NUMBER = 17;
        public static final int ARTISTNAME_FIELD_NUMBER = 3;
        public static final int CLOUDID_FIELD_NUMBER = 16;
        public static final int COMPOSERNAME_FIELD_NUMBER = 4;
        public static final int CONTENTTYPE_FIELD_NUMBER = 5;
        public static final int COPYRIGHTTEXT_FIELD_NUMBER = 6;
        private static final com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference DEFAULT_INSTANCE = null;
        public static final int DISCNUMBER_FIELD_NUMBER = 8;
        public static final int DURATION_FIELD_NUMBER = 12;
        public static final int FILESIZE_FIELD_NUMBER = 9;
        public static final int GENRENAME_FIELD_NUMBER = 10;
        public static final int ISCOMPILATION_FIELD_NUMBER = 11;

        @java.lang.Deprecated
        public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference> PARSER = null;
        public static final int PLAYBACKAUTHORIZATIONTOKEN_FIELD_NUMBER = 20;
        public static final int STOREADAMID_FIELD_NUMBER = 14;
        public static final int TITLE_FIELD_NUMBER = 13;
        public static final int TRACKNUMBER_FIELD_NUMBER = 18;
        public static final int YEAR_FIELD_NUMBER = 19;
        private static final long serialVersionUID = 0;
        private volatile java.lang.Object albumArtistName_;
        private int albumDiscCount_;
        private volatile java.lang.Object albumName_;
        private int albumTrackCount_;
        private volatile java.lang.Object artistName_;
        private int bitField0_;
        private long cloudID_;
        private volatile java.lang.Object composerName_;
        private int contentType_;
        private volatile java.lang.Object copyrightText_;
        private int discNumber_;
        private double duration_;
        private double fileSize_;
        private volatile java.lang.Object genreName_;
        private boolean isCompilation_;
        private byte memoizedIsInitialized;
        private volatile java.lang.Object playbackAuthorizationToken_;
        private long storeAdamID_;
        private volatile java.lang.Object title_;
        private int trackNumber_;
        private int year_;


        /* JADX INFO: compiled from: MusicApp */
        public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder> implements com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder {
            private java.lang.Object albumArtistName_;
            private int albumDiscCount_;
            private java.lang.Object albumName_;
            private int albumTrackCount_;
            private java.lang.Object artistName_;
            private int bitField0_;
            private long cloudID_;
            private java.lang.Object composerName_;
            private int contentType_;
            private java.lang.Object copyrightText_;
            private int discNumber_;
            private double duration_;
            private double fileSize_;
            private java.lang.Object genreName_;
            private boolean isCompilation_;
            private java.lang.Object playbackAuthorizationToken_;
            private long storeAdamID_;
            private java.lang.Object title_;
            private int trackNumber_;
            private int year_;

            private Builder() {
                    r2 = this;
                    r2.<init>()
                    java.lang.String r0 = ""
                    r2.albumArtistName_ = r0
                    r2.albumName_ = r0
                    r2.artistName_ = r0
                    r2.composerName_ = r0
                    r1 = 0
                    r2.contentType_ = r1
                    r2.copyrightText_ = r0
                    r2.genreName_ = r0
                    r2.title_ = r0
                    r2.playbackAuthorizationToken_ = r0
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
                    r1.albumArtistName_ = r2
                    r1.albumName_ = r2
                    r1.artistName_ = r2
                    r1.composerName_ = r2
                    r0 = 0
                    r1.contentType_ = r0
                    r1.copyrightText_ = r2
                    r1.genreName_ = r2
                    r1.title_ = r2
                    r1.playbackAuthorizationToken_ = r2
                    return
            }

            public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                    r0 = this;
                    r0.<init>(r1)
                    return
            }

            private void buildPartial0(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r5) {
                    r4 = this;
                    int r0 = r4.bitField0_
                    r1 = r0 & 1
                    if (r1 == 0) goto Ld
                    java.lang.Object r1 = r4.albumArtistName_
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.j(r5, r1)
                    r1 = 1
                    goto Le
                Ld:
                    r1 = 0
                Le:
                    r2 = r0 & 2
                    if (r2 == 0) goto L19
                    java.lang.Object r2 = r4.albumName_
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.l(r5, r2)
                    r1 = r1 | 2
                L19:
                    r2 = r0 & 4
                    if (r2 == 0) goto L24
                    java.lang.Object r2 = r4.artistName_
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.n(r5, r2)
                    r1 = r1 | 4
                L24:
                    r2 = r0 & 8
                    if (r2 == 0) goto L2f
                    java.lang.Object r2 = r4.composerName_
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.q(r5, r2)
                    r1 = r1 | 8
                L2f:
                    r2 = r0 & 16
                    if (r2 == 0) goto L3a
                    int r2 = r4.contentType_
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.r(r5, r2)
                    r1 = r1 | 16
                L3a:
                    r2 = r0 & 32
                    if (r2 == 0) goto L45
                    java.lang.Object r2 = r4.copyrightText_
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.s(r5, r2)
                    r1 = r1 | 32
                L45:
                    r2 = r0 & 64
                    if (r2 == 0) goto L50
                    int r2 = r4.albumDiscCount_
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.k(r5, r2)
                    r1 = r1 | 64
                L50:
                    r2 = r0 & 128(0x80, float:1.8E-43)
                    if (r2 == 0) goto L5b
                    int r2 = r4.discNumber_
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.t(r5, r2)
                    r1 = r1 | 128(0x80, float:1.8E-43)
                L5b:
                    r2 = r0 & 256(0x100, float:3.59E-43)
                    if (r2 == 0) goto L66
                    double r2 = r4.fileSize_
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.v(r5, r2)
                    r1 = r1 | 256(0x100, float:3.59E-43)
                L66:
                    r2 = r0 & 512(0x200, float:7.17E-43)
                    if (r2 == 0) goto L71
                    java.lang.Object r2 = r4.genreName_
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.w(r5, r2)
                    r1 = r1 | 512(0x200, float:7.17E-43)
                L71:
                    r2 = r0 & 1024(0x400, float:1.435E-42)
                    if (r2 == 0) goto L7c
                    boolean r2 = r4.isCompilation_
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.x(r5, r2)
                    r1 = r1 | 1024(0x400, float:1.435E-42)
                L7c:
                    r2 = r0 & 2048(0x800, float:2.87E-42)
                    if (r2 == 0) goto L87
                    double r2 = r4.duration_
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.u(r5, r2)
                    r1 = r1 | 2048(0x800, float:2.87E-42)
                L87:
                    r2 = r0 & 4096(0x1000, float:5.74E-42)
                    if (r2 == 0) goto L92
                    java.lang.Object r2 = r4.title_
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.A(r5, r2)
                    r1 = r1 | 4096(0x1000, float:5.74E-42)
                L92:
                    r2 = r0 & 8192(0x2000, float:1.148E-41)
                    if (r2 == 0) goto L9d
                    long r2 = r4.storeAdamID_
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.z(r5, r2)
                    r1 = r1 | 8192(0x2000, float:1.148E-41)
                L9d:
                    r2 = r0 & 16384(0x4000, float:2.2959E-41)
                    if (r2 == 0) goto La8
                    long r2 = r4.cloudID_
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.p(r5, r2)
                    r1 = r1 | 16384(0x4000, float:2.2959E-41)
                La8:
                    r2 = 32768(0x8000, float:4.5918E-41)
                    r3 = r0 & r2
                    if (r3 == 0) goto Lb5
                    int r3 = r4.albumTrackCount_
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.m(r5, r3)
                    r1 = r1 | r2
                Lb5:
                    r2 = 65536(0x10000, float:9.1835E-41)
                    r3 = r0 & r2
                    if (r3 == 0) goto Lc1
                    int r3 = r4.trackNumber_
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.B(r5, r3)
                    r1 = r1 | r2
                Lc1:
                    r2 = 131072(0x20000, float:1.83671E-40)
                    r3 = r0 & r2
                    if (r3 == 0) goto Lcd
                    int r3 = r4.year_
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.C(r5, r3)
                    r1 = r1 | r2
                Lcd:
                    r2 = 262144(0x40000, float:3.67342E-40)
                    r0 = r0 & r2
                    if (r0 == 0) goto Ld8
                    java.lang.Object r4 = r4.playbackAuthorizationToken_
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.y(r5, r4)
                    r1 = r1 | r2
                Ld8:
                    int r4 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.d(r5)
                    r4 = r4 | r1
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.o(r5, r4)
                    return
            }

            public static final com.google.protobuf.C4908q.b getDescriptor() {
                    com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryItemContentReference_descriptor
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.addRepeatedField(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.addRepeatedField(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference build() {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r1 = r1.buildPartial()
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
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = r0.build()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = r0.build()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference buildPartial() {
                    r2 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference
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
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = r0.buildPartial()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = r0.buildPartial()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder clear() {
                    r4 = this;
                    super.clear()
                    r0 = 0
                    r4.bitField0_ = r0
                    java.lang.String r1 = ""
                    r4.albumArtistName_ = r1
                    r4.albumName_ = r1
                    r4.artistName_ = r1
                    r4.composerName_ = r1
                    r4.contentType_ = r0
                    r4.copyrightText_ = r1
                    r4.albumDiscCount_ = r0
                    r4.discNumber_ = r0
                    r2 = 0
                    r4.fileSize_ = r2
                    r4.genreName_ = r1
                    r4.isCompilation_ = r0
                    r4.duration_ = r2
                    r4.title_ = r1
                    r2 = 0
                    r4.storeAdamID_ = r2
                    r4.cloudID_ = r2
                    r4.albumTrackCount_ = r0
                    r4.trackNumber_ = r0
                    r4.year_ = r0
                    r4.playbackAuthorizationToken_ = r1
                    return r4
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.clear()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.clear()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.clear()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.clear()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder clearAlbumArtistName() {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.getDefaultInstance()
                    java.lang.String r0 = r0.getAlbumArtistName()
                    r1.albumArtistName_ = r0
                    int r0 = r1.bitField0_
                    r0 = r0 & (-2)
                    r1.bitField0_ = r0
                    r1.onChanged()
                    return r1
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder clearAlbumDiscCount() {
                    r1 = this;
                    int r0 = r1.bitField0_
                    r0 = r0 & (-65)
                    r1.bitField0_ = r0
                    r0 = 0
                    r1.albumDiscCount_ = r0
                    r1.onChanged()
                    return r1
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder clearAlbumName() {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.getDefaultInstance()
                    java.lang.String r0 = r0.getAlbumName()
                    r1.albumName_ = r0
                    int r0 = r1.bitField0_
                    r0 = r0 & (-3)
                    r1.bitField0_ = r0
                    r1.onChanged()
                    return r1
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder clearAlbumTrackCount() {
                    r2 = this;
                    int r0 = r2.bitField0_
                    r1 = -32769(0xffffffffffff7fff, float:NaN)
                    r0 = r0 & r1
                    r2.bitField0_ = r0
                    r0 = 0
                    r2.albumTrackCount_ = r0
                    r2.onChanged()
                    return r2
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder clearArtistName() {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.getDefaultInstance()
                    java.lang.String r0 = r0.getArtistName()
                    r1.artistName_ = r0
                    int r0 = r1.bitField0_
                    r0 = r0 & (-5)
                    r1.bitField0_ = r0
                    r1.onChanged()
                    return r1
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder clearCloudID() {
                    r2 = this;
                    int r0 = r2.bitField0_
                    r0 = r0 & (-16385(0xffffffffffffbfff, float:NaN))
                    r2.bitField0_ = r0
                    r0 = 0
                    r2.cloudID_ = r0
                    r2.onChanged()
                    return r2
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder clearComposerName() {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.getDefaultInstance()
                    java.lang.String r0 = r0.getComposerName()
                    r1.composerName_ = r0
                    int r0 = r1.bitField0_
                    r0 = r0 & (-9)
                    r1.bitField0_ = r0
                    r1.onChanged()
                    return r1
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder clearContentType() {
                    r1 = this;
                    int r0 = r1.bitField0_
                    r0 = r0 & (-17)
                    r1.bitField0_ = r0
                    r0 = 0
                    r1.contentType_ = r0
                    r1.onChanged()
                    return r1
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder clearCopyrightText() {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.getDefaultInstance()
                    java.lang.String r0 = r0.getCopyrightText()
                    r1.copyrightText_ = r0
                    int r0 = r1.bitField0_
                    r0 = r0 & (-33)
                    r1.bitField0_ = r0
                    r1.onChanged()
                    return r1
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder clearDiscNumber() {
                    r1 = this;
                    int r0 = r1.bitField0_
                    r0 = r0 & (-129(0xffffffffffffff7f, float:NaN))
                    r1.bitField0_ = r0
                    r0 = 0
                    r1.discNumber_ = r0
                    r1.onChanged()
                    return r1
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder clearDuration() {
                    r2 = this;
                    int r0 = r2.bitField0_
                    r0 = r0 & (-2049(0xfffffffffffff7ff, float:NaN))
                    r2.bitField0_ = r0
                    r0 = 0
                    r2.duration_ = r0
                    r2.onChanged()
                    return r2
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder clearField(com.google.protobuf.C4908q.g r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.clearField(r1)
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.clearField(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.clearField(r1)
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder clearFileSize() {
                    r2 = this;
                    int r0 = r2.bitField0_
                    r0 = r0 & (-257(0xfffffffffffffeff, float:NaN))
                    r2.bitField0_ = r0
                    r0 = 0
                    r2.fileSize_ = r0
                    r2.onChanged()
                    return r2
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder clearGenreName() {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.getDefaultInstance()
                    java.lang.String r0 = r0.getGenreName()
                    r1.genreName_ = r0
                    int r0 = r1.bitField0_
                    r0 = r0 & (-513(0xfffffffffffffdff, float:NaN))
                    r1.bitField0_ = r0
                    r1.onChanged()
                    return r1
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder clearIsCompilation() {
                    r1 = this;
                    int r0 = r1.bitField0_
                    r0 = r0 & (-1025(0xfffffffffffffbff, float:NaN))
                    r1.bitField0_ = r0
                    r0 = 0
                    r1.isCompilation_ = r0
                    r1.onChanged()
                    return r1
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.clearOneof(r1)
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.clearOneof(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.clearOneof(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.clearOneof(r1)
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder clearPlaybackAuthorizationToken() {
                    r2 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.getDefaultInstance()
                    java.lang.String r0 = r0.getPlaybackAuthorizationToken()
                    r2.playbackAuthorizationToken_ = r0
                    int r0 = r2.bitField0_
                    r1 = -262145(0xfffffffffffbffff, float:NaN)
                    r0 = r0 & r1
                    r2.bitField0_ = r0
                    r2.onChanged()
                    return r2
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder clearStoreAdamID() {
                    r2 = this;
                    int r0 = r2.bitField0_
                    r0 = r0 & (-8193(0xffffffffffffdfff, float:NaN))
                    r2.bitField0_ = r0
                    r0 = 0
                    r2.storeAdamID_ = r0
                    r2.onChanged()
                    return r2
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder clearTitle() {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.getDefaultInstance()
                    java.lang.String r0 = r0.getTitle()
                    r1.title_ = r0
                    int r0 = r1.bitField0_
                    r0 = r0 & (-4097(0xffffffffffffefff, float:NaN))
                    r1.bitField0_ = r0
                    r1.onChanged()
                    return r1
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder clearTrackNumber() {
                    r2 = this;
                    int r0 = r2.bitField0_
                    r1 = -65537(0xfffffffffffeffff, float:NaN)
                    r0 = r0 & r1
                    r2.bitField0_ = r0
                    r0 = 0
                    r2.trackNumber_ = r0
                    r2.onChanged()
                    return r2
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder clearYear() {
                    r2 = this;
                    int r0 = r2.bitField0_
                    r1 = -131073(0xfffffffffffdffff, float:NaN)
                    r0 = r0 & r1
                    r2.bitField0_ = r0
                    r0 = 0
                    r2.year_ = r0
                    r2.onChanged()
                    return r2
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder clone() {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.clone()
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public java.lang.String getAlbumArtistName() {
                    r2 = this;
                    java.lang.Object r0 = r2.albumArtistName_
                    boolean r1 = r0 instanceof java.lang.String
                    if (r1 != 0) goto L1a
                    com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                    r0.getClass()
                    java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                    java.lang.String r1 = r0.B(r1)
                    boolean r0 = r0.r()
                    if (r0 == 0) goto L19
                    r2.albumArtistName_ = r1
                L19:
                    return r1
                L1a:
                    java.lang.String r0 = (java.lang.String) r0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public com.google.protobuf.AbstractC4890h getAlbumArtistNameBytes() {
                    r2 = this;
                    java.lang.Object r0 = r2.albumArtistName_
                    boolean r1 = r0 instanceof java.lang.String
                    if (r1 == 0) goto Lf
                    java.lang.String r0 = (java.lang.String) r0
                    com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                    r2.albumArtistName_ = r0
                    return r0
                Lf:
                    com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public int getAlbumDiscCount() {
                    r0 = this;
                    int r0 = r0.albumDiscCount_
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public java.lang.String getAlbumName() {
                    r2 = this;
                    java.lang.Object r0 = r2.albumName_
                    boolean r1 = r0 instanceof java.lang.String
                    if (r1 != 0) goto L1a
                    com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                    r0.getClass()
                    java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                    java.lang.String r1 = r0.B(r1)
                    boolean r0 = r0.r()
                    if (r0 == 0) goto L19
                    r2.albumName_ = r1
                L19:
                    return r1
                L1a:
                    java.lang.String r0 = (java.lang.String) r0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public com.google.protobuf.AbstractC4890h getAlbumNameBytes() {
                    r2 = this;
                    java.lang.Object r0 = r2.albumName_
                    boolean r1 = r0 instanceof java.lang.String
                    if (r1 == 0) goto Lf
                    java.lang.String r0 = (java.lang.String) r0
                    com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                    r2.albumName_ = r0
                    return r0
                Lf:
                    com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public int getAlbumTrackCount() {
                    r0 = this;
                    int r0 = r0.albumTrackCount_
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public java.lang.String getArtistName() {
                    r2 = this;
                    java.lang.Object r0 = r2.artistName_
                    boolean r1 = r0 instanceof java.lang.String
                    if (r1 != 0) goto L1a
                    com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                    r0.getClass()
                    java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                    java.lang.String r1 = r0.B(r1)
                    boolean r0 = r0.r()
                    if (r0 == 0) goto L19
                    r2.artistName_ = r1
                L19:
                    return r1
                L1a:
                    java.lang.String r0 = (java.lang.String) r0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public com.google.protobuf.AbstractC4890h getArtistNameBytes() {
                    r2 = this;
                    java.lang.Object r0 = r2.artistName_
                    boolean r1 = r0 instanceof java.lang.String
                    if (r1 == 0) goto Lf
                    java.lang.String r0 = (java.lang.String) r0
                    com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                    r2.artistName_ = r0
                    return r0
                Lf:
                    com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public long getCloudID() {
                    r2 = this;
                    long r0 = r2.cloudID_
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public java.lang.String getComposerName() {
                    r2 = this;
                    java.lang.Object r0 = r2.composerName_
                    boolean r1 = r0 instanceof java.lang.String
                    if (r1 != 0) goto L1a
                    com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                    r0.getClass()
                    java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                    java.lang.String r1 = r0.B(r1)
                    boolean r0 = r0.r()
                    if (r0 == 0) goto L19
                    r2.composerName_ = r1
                L19:
                    return r1
                L1a:
                    java.lang.String r0 = (java.lang.String) r0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public com.google.protobuf.AbstractC4890h getComposerNameBytes() {
                    r2 = this;
                    java.lang.Object r0 = r2.composerName_
                    boolean r1 = r0 instanceof java.lang.String
                    if (r1 == 0) goto Lf
                    java.lang.String r0 = (java.lang.String) r0
                    com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                    r2.composerName_ = r0
                    return r0
                Lf:
                    com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType getContentType() {
                    r0 = this;
                    int r0 = r0.contentType_
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType.forNumber(r0)
                    if (r0 != 0) goto La
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType.UNKNOWN
                La:
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public java.lang.String getCopyrightText() {
                    r2 = this;
                    java.lang.Object r0 = r2.copyrightText_
                    boolean r1 = r0 instanceof java.lang.String
                    if (r1 != 0) goto L1a
                    com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                    r0.getClass()
                    java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                    java.lang.String r1 = r0.B(r1)
                    boolean r0 = r0.r()
                    if (r0 == 0) goto L19
                    r2.copyrightText_ = r1
                L19:
                    return r1
                L1a:
                    java.lang.String r0 = (java.lang.String) r0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public com.google.protobuf.AbstractC4890h getCopyrightTextBytes() {
                    r2 = this;
                    java.lang.Object r0 = r2.copyrightText_
                    boolean r1 = r0 instanceof java.lang.String
                    if (r1 == 0) goto Lf
                    java.lang.String r0 = (java.lang.String) r0
                    com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                    r2.copyrightText_ = r0
                    return r0
                Lf:
                    com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference getDefaultInstanceForType() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.getDefaultInstance()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = r0.getDefaultInstanceForType()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = r0.getDefaultInstanceForType()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public com.google.protobuf.C4908q.b getDescriptorForType() {
                    r0 = this;
                    com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryItemContentReference_descriptor
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public int getDiscNumber() {
                    r0 = this;
                    int r0 = r0.discNumber_
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public double getDuration() {
                    r2 = this;
                    double r0 = r2.duration_
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public double getFileSize() {
                    r2 = this;
                    double r0 = r2.fileSize_
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public java.lang.String getGenreName() {
                    r2 = this;
                    java.lang.Object r0 = r2.genreName_
                    boolean r1 = r0 instanceof java.lang.String
                    if (r1 != 0) goto L1a
                    com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                    r0.getClass()
                    java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                    java.lang.String r1 = r0.B(r1)
                    boolean r0 = r0.r()
                    if (r0 == 0) goto L19
                    r2.genreName_ = r1
                L19:
                    return r1
                L1a:
                    java.lang.String r0 = (java.lang.String) r0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public com.google.protobuf.AbstractC4890h getGenreNameBytes() {
                    r2 = this;
                    java.lang.Object r0 = r2.genreName_
                    boolean r1 = r0 instanceof java.lang.String
                    if (r1 == 0) goto Lf
                    java.lang.String r0 = (java.lang.String) r0
                    com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                    r2.genreName_ = r0
                    return r0
                Lf:
                    com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean getIsCompilation() {
                    r0 = this;
                    boolean r0 = r0.isCompilation_
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public java.lang.String getPlaybackAuthorizationToken() {
                    r2 = this;
                    java.lang.Object r0 = r2.playbackAuthorizationToken_
                    boolean r1 = r0 instanceof java.lang.String
                    if (r1 != 0) goto L1a
                    com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                    r0.getClass()
                    java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                    java.lang.String r1 = r0.B(r1)
                    boolean r0 = r0.r()
                    if (r0 == 0) goto L19
                    r2.playbackAuthorizationToken_ = r1
                L19:
                    return r1
                L1a:
                    java.lang.String r0 = (java.lang.String) r0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public com.google.protobuf.AbstractC4890h getPlaybackAuthorizationTokenBytes() {
                    r2 = this;
                    java.lang.Object r0 = r2.playbackAuthorizationToken_
                    boolean r1 = r0 instanceof java.lang.String
                    if (r1 == 0) goto Lf
                    java.lang.String r0 = (java.lang.String) r0
                    com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                    r2.playbackAuthorizationToken_ = r0
                    return r0
                Lf:
                    com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public long getStoreAdamID() {
                    r2 = this;
                    long r0 = r2.storeAdamID_
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public java.lang.String getTitle() {
                    r2 = this;
                    java.lang.Object r0 = r2.title_
                    boolean r1 = r0 instanceof java.lang.String
                    if (r1 != 0) goto L1a
                    com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                    r0.getClass()
                    java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                    java.lang.String r1 = r0.B(r1)
                    boolean r0 = r0.r()
                    if (r0 == 0) goto L19
                    r2.title_ = r1
                L19:
                    return r1
                L1a:
                    java.lang.String r0 = (java.lang.String) r0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public com.google.protobuf.AbstractC4890h getTitleBytes() {
                    r2 = this;
                    java.lang.Object r0 = r2.title_
                    boolean r1 = r0 instanceof java.lang.String
                    if (r1 == 0) goto Lf
                    java.lang.String r0 = (java.lang.String) r0
                    com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                    r2.title_ = r0
                    return r0
                Lf:
                    com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public int getTrackNumber() {
                    r0 = this;
                    int r0 = r0.trackNumber_
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public int getYear() {
                    r0 = this;
                    int r0 = r0.year_
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasAlbumArtistName() {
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

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasAlbumDiscCount() {
                    r0 = this;
                    int r0 = r0.bitField0_
                    r0 = r0 & 64
                    if (r0 == 0) goto L8
                    r0 = 1
                    return r0
                L8:
                    r0 = 0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasAlbumName() {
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

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasAlbumTrackCount() {
                    r1 = this;
                    int r1 = r1.bitField0_
                    r0 = 32768(0x8000, float:4.5918E-41)
                    r1 = r1 & r0
                    if (r1 == 0) goto La
                    r1 = 1
                    return r1
                La:
                    r1 = 0
                    return r1
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasArtistName() {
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

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasCloudID() {
                    r0 = this;
                    int r0 = r0.bitField0_
                    r0 = r0 & 16384(0x4000, float:2.2959E-41)
                    if (r0 == 0) goto L8
                    r0 = 1
                    return r0
                L8:
                    r0 = 0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasComposerName() {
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

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasContentType() {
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

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasCopyrightText() {
                    r0 = this;
                    int r0 = r0.bitField0_
                    r0 = r0 & 32
                    if (r0 == 0) goto L8
                    r0 = 1
                    return r0
                L8:
                    r0 = 0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasDiscNumber() {
                    r0 = this;
                    int r0 = r0.bitField0_
                    r0 = r0 & 128(0x80, float:1.8E-43)
                    if (r0 == 0) goto L8
                    r0 = 1
                    return r0
                L8:
                    r0 = 0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasDuration() {
                    r0 = this;
                    int r0 = r0.bitField0_
                    r0 = r0 & 2048(0x800, float:2.87E-42)
                    if (r0 == 0) goto L8
                    r0 = 1
                    return r0
                L8:
                    r0 = 0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasFileSize() {
                    r0 = this;
                    int r0 = r0.bitField0_
                    r0 = r0 & 256(0x100, float:3.59E-43)
                    if (r0 == 0) goto L8
                    r0 = 1
                    return r0
                L8:
                    r0 = 0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasGenreName() {
                    r0 = this;
                    int r0 = r0.bitField0_
                    r0 = r0 & 512(0x200, float:7.17E-43)
                    if (r0 == 0) goto L8
                    r0 = 1
                    return r0
                L8:
                    r0 = 0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasIsCompilation() {
                    r0 = this;
                    int r0 = r0.bitField0_
                    r0 = r0 & 1024(0x400, float:1.435E-42)
                    if (r0 == 0) goto L8
                    r0 = 1
                    return r0
                L8:
                    r0 = 0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasPlaybackAuthorizationToken() {
                    r1 = this;
                    int r1 = r1.bitField0_
                    r0 = 262144(0x40000, float:3.67342E-40)
                    r1 = r1 & r0
                    if (r1 == 0) goto L9
                    r1 = 1
                    return r1
                L9:
                    r1 = 0
                    return r1
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasStoreAdamID() {
                    r0 = this;
                    int r0 = r0.bitField0_
                    r0 = r0 & 8192(0x2000, float:1.148E-41)
                    if (r0 == 0) goto L8
                    r0 = 1
                    return r0
                L8:
                    r0 = 0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasTitle() {
                    r0 = this;
                    int r0 = r0.bitField0_
                    r0 = r0 & 4096(0x1000, float:5.74E-42)
                    if (r0 == 0) goto L8
                    r0 = 1
                    return r0
                L8:
                    r0 = 0
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasTrackNumber() {
                    r1 = this;
                    int r1 = r1.bitField0_
                    r0 = 65536(0x10000, float:9.1835E-41)
                    r1 = r1 & r0
                    if (r1 == 0) goto L9
                    r1 = 1
                    return r1
                L9:
                    r1 = 0
                    return r1
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasYear() {
                    r1 = this;
                    int r1 = r1.bitField0_
                    r0 = 131072(0x20000, float:1.83671E-40)
                    r1 = r1 & r0
                    if (r1 == 0) goto L9
                    r1 = 1
                    return r1
                L9:
                    r1 = 0
                    return r1
            }

            @Override // com.google.protobuf.I.b
            public com.google.protobuf.I.f internalGetFieldAccessorTable() {
                    r2 = this;
                    com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryItemContentReference_fieldAccessorTable
                    java.lang.Class<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.class
                    java.lang.Class<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder> r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder.class
                    r2.c(r0, r1)
                    return r2
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                    r0 = this;
                    r0 = 1
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder mergeFrom(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r3) {
                    r2 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.getDefaultInstance()
                    if (r3 != r0) goto L7
                    return r2
                L7:
                    boolean r0 = r3.hasAlbumArtistName()
                    if (r0 == 0) goto L1c
                    java.lang.Object r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.a(r3)
                    r2.albumArtistName_ = r0
                    int r0 = r2.bitField0_
                    r0 = r0 | 1
                    r2.bitField0_ = r0
                    r2.onChanged()
                L1c:
                    boolean r0 = r3.hasAlbumName()
                    if (r0 == 0) goto L31
                    java.lang.Object r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.b(r3)
                    r2.albumName_ = r0
                    int r0 = r2.bitField0_
                    r0 = r0 | 2
                    r2.bitField0_ = r0
                    r2.onChanged()
                L31:
                    boolean r0 = r3.hasArtistName()
                    if (r0 == 0) goto L46
                    java.lang.Object r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.c(r3)
                    r2.artistName_ = r0
                    int r0 = r2.bitField0_
                    r0 = r0 | 4
                    r2.bitField0_ = r0
                    r2.onChanged()
                L46:
                    boolean r0 = r3.hasComposerName()
                    if (r0 == 0) goto L5b
                    java.lang.Object r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.e(r3)
                    r2.composerName_ = r0
                    int r0 = r2.bitField0_
                    r0 = r0 | 8
                    r2.bitField0_ = r0
                    r2.onChanged()
                L5b:
                    boolean r0 = r3.hasContentType()
                    if (r0 == 0) goto L68
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType r0 = r3.getContentType()
                    r2.setContentType(r0)
                L68:
                    boolean r0 = r3.hasCopyrightText()
                    if (r0 == 0) goto L7d
                    java.lang.Object r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.f(r3)
                    r2.copyrightText_ = r0
                    int r0 = r2.bitField0_
                    r0 = r0 | 32
                    r2.bitField0_ = r0
                    r2.onChanged()
                L7d:
                    boolean r0 = r3.hasAlbumDiscCount()
                    if (r0 == 0) goto L8a
                    int r0 = r3.getAlbumDiscCount()
                    r2.setAlbumDiscCount(r0)
                L8a:
                    boolean r0 = r3.hasDiscNumber()
                    if (r0 == 0) goto L97
                    int r0 = r3.getDiscNumber()
                    r2.setDiscNumber(r0)
                L97:
                    boolean r0 = r3.hasFileSize()
                    if (r0 == 0) goto La4
                    double r0 = r3.getFileSize()
                    r2.setFileSize(r0)
                La4:
                    boolean r0 = r3.hasGenreName()
                    if (r0 == 0) goto Lb9
                    java.lang.Object r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.g(r3)
                    r2.genreName_ = r0
                    int r0 = r2.bitField0_
                    r0 = r0 | 512(0x200, float:7.17E-43)
                    r2.bitField0_ = r0
                    r2.onChanged()
                Lb9:
                    boolean r0 = r3.hasIsCompilation()
                    if (r0 == 0) goto Lc6
                    boolean r0 = r3.getIsCompilation()
                    r2.setIsCompilation(r0)
                Lc6:
                    boolean r0 = r3.hasDuration()
                    if (r0 == 0) goto Ld3
                    double r0 = r3.getDuration()
                    r2.setDuration(r0)
                Ld3:
                    boolean r0 = r3.hasTitle()
                    if (r0 == 0) goto Le8
                    java.lang.Object r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.i(r3)
                    r2.title_ = r0
                    int r0 = r2.bitField0_
                    r0 = r0 | 4096(0x1000, float:5.74E-42)
                    r2.bitField0_ = r0
                    r2.onChanged()
                Le8:
                    boolean r0 = r3.hasStoreAdamID()
                    if (r0 == 0) goto Lf5
                    long r0 = r3.getStoreAdamID()
                    r2.setStoreAdamID(r0)
                Lf5:
                    boolean r0 = r3.hasCloudID()
                    if (r0 == 0) goto L102
                    long r0 = r3.getCloudID()
                    r2.setCloudID(r0)
                L102:
                    boolean r0 = r3.hasAlbumTrackCount()
                    if (r0 == 0) goto L10f
                    int r0 = r3.getAlbumTrackCount()
                    r2.setAlbumTrackCount(r0)
                L10f:
                    boolean r0 = r3.hasTrackNumber()
                    if (r0 == 0) goto L11c
                    int r0 = r3.getTrackNumber()
                    r2.setTrackNumber(r0)
                L11c:
                    boolean r0 = r3.hasYear()
                    if (r0 == 0) goto L129
                    int r0 = r3.getYear()
                    r2.setYear(r0)
                L129:
                    boolean r0 = r3.hasPlaybackAuthorizationToken()
                    if (r0 == 0) goto L13f
                    java.lang.Object r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.h(r3)
                    r2.playbackAuthorizationToken_ = r0
                    int r0 = r2.bitField0_
                    r1 = 262144(0x40000, float:3.67342E-40)
                    r0 = r0 | r1
                    r2.bitField0_ = r0
                    r2.onChanged()
                L13f:
                    com.google.protobuf.M0 r3 = r3.getUnknownFields()
                    r2.mergeUnknownFields(r3)
                    r2.onChanged()
                    return r2
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                    r1 = this;
                    boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference
                    if (r0 == 0) goto Lb
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r2 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference) r2
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r1 = r1.mergeFrom(r2)
                    return r1
                Lb:
                    super.mergeFrom(r2)
                    return r1
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder mergeFrom(com.google.protobuf.AbstractC4892i r4, com.google.protobuf.C4919x r5) throws java.io.IOException {
                    r3 = this;
                    r5.getClass()
                    r0 = 0
                L4:
                    if (r0 != 0) goto L138
                    int r1 = r4.F()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r2 = 1
                    switch(r1) {
                        case 0: goto L14;
                        case 10: goto L122;
                        case 18: goto L114;
                        case 26: goto L106;
                        case 34: goto Lf8;
                        case 40: goto Lde;
                        case 50: goto Ld0;
                        case 56: goto Lc2;
                        case 64: goto Lb4;
                        case 73: goto La6;
                        case 82: goto L98;
                        case 88: goto L8a;
                        case 97: goto L7c;
                        case 106: goto L6f;
                        case 112: goto L62;
                        case 128: goto L55;
                        case 136: goto L46;
                        case 144: goto L38;
                        case 152: goto L2a;
                        case 162: goto L1c;
                        default: goto Le;
                    }     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                Le:
                    boolean r1 = super.parseUnknownField(r4, r5, r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    if (r1 != 0) goto L4
                L14:
                    r0 = r2
                    goto L4
                L16:
                    r4 = move-exception
                    goto L134
                L19:
                    r4 = move-exception
                    goto L12f
                L1c:
                    com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r3.playbackAuthorizationToken_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r2 = 262144(0x40000, float:3.67342E-40)
                    r1 = r1 | r2
                    r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    goto L4
                L2a:
                    int r1 = r4.t()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r3.year_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r2 = 131072(0x20000, float:1.83671E-40)
                    r1 = r1 | r2
                    r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    goto L4
                L38:
                    int r1 = r4.t()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r3.trackNumber_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r2 = 65536(0x10000, float:9.1835E-41)
                    r1 = r1 | r2
                    r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    goto L4
                L46:
                    int r1 = r4.t()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r3.albumTrackCount_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r2 = 32768(0x8000, float:4.5918E-41)
                    r1 = r1 | r2
                    r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    goto L4
                L55:
                    long r1 = r4.u()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r3.cloudID_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r1 = r1 | 16384(0x4000, float:2.2959E-41)
                    r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    goto L4
                L62:
                    long r1 = r4.u()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r3.storeAdamID_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r1 = r1 | 8192(0x2000, float:1.148E-41)
                    r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    goto L4
                L6f:
                    com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r3.title_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r1 = r1 | 4096(0x1000, float:5.74E-42)
                    r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    goto L4
                L7c:
                    double r1 = r4.n()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r3.duration_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r1 = r1 | 2048(0x800, float:2.87E-42)
                    r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    goto L4
                L8a:
                    boolean r1 = r4.l()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r3.isCompilation_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r1 = r1 | 1024(0x400, float:1.435E-42)
                    r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    goto L4
                L98:
                    com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r3.genreName_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r1 = r1 | 512(0x200, float:7.17E-43)
                    r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    goto L4
                La6:
                    double r1 = r4.n()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r3.fileSize_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r1 = r1 | 256(0x100, float:3.59E-43)
                    r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    goto L4
                Lb4:
                    int r1 = r4.t()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r3.discNumber_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r1 = r1 | 128(0x80, float:1.8E-43)
                    r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    goto L4
                Lc2:
                    int r1 = r4.t()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r3.albumDiscCount_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r1 = r1 | 64
                    r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    goto L4
                Ld0:
                    com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r3.copyrightText_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r1 = r1 | 32
                    r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    goto L4
                Lde:
                    int r1 = r4.o()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType r2 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType.forNumber(r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    if (r2 != 0) goto Lee
                    r2 = 5
                    r3.mergeUnknownVarintField(r2, r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    goto L4
                Lee:
                    r3.contentType_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r1 = r1 | 16
                    r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    goto L4
                Lf8:
                    com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r3.composerName_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r1 = r1 | 8
                    r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    goto L4
                L106:
                    com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r3.artistName_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r1 = r1 | 4
                    r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    goto L4
                L114:
                    com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r3.albumName_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r1 = r1 | 2
                    r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    goto L4
                L122:
                    com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r3.albumArtistName_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    r1 = r1 | r2
                    r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                    goto L4
                L12f:
                    java.io.IOException r4 = r4.i()     // Catch: java.lang.Throwable -> L16
                    throw r4     // Catch: java.lang.Throwable -> L16
                L134:
                    r3.onChanged()
                    throw r4
                L138:
                    r3.onChanged()
                    return r3
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.mergeFrom(r1)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.mergeFrom(r1)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public final com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.mergeUnknownFields(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.mergeUnknownFields(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.mergeUnknownFields(r1)
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder setAlbumArtistName(java.lang.String r1) {
                    r0 = this;
                    r1.getClass()
                    r0.albumArtistName_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 1
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder setAlbumArtistNameBytes(com.google.protobuf.AbstractC4890h r1) {
                    r0 = this;
                    r1.getClass()
                    r0.albumArtistName_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 1
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder setAlbumDiscCount(int r1) {
                    r0 = this;
                    r0.albumDiscCount_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 64
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder setAlbumName(java.lang.String r1) {
                    r0 = this;
                    r1.getClass()
                    r0.albumName_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 2
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder setAlbumNameBytes(com.google.protobuf.AbstractC4890h r1) {
                    r0 = this;
                    r1.getClass()
                    r0.albumName_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 2
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder setAlbumTrackCount(int r2) {
                    r1 = this;
                    r1.albumTrackCount_ = r2
                    int r2 = r1.bitField0_
                    r0 = 32768(0x8000, float:4.5918E-41)
                    r2 = r2 | r0
                    r1.bitField0_ = r2
                    r1.onChanged()
                    return r1
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder setArtistName(java.lang.String r1) {
                    r0 = this;
                    r1.getClass()
                    r0.artistName_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 4
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder setArtistNameBytes(com.google.protobuf.AbstractC4890h r1) {
                    r0 = this;
                    r1.getClass()
                    r0.artistName_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 4
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder setCloudID(long r1) {
                    r0 = this;
                    r0.cloudID_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 16384(0x4000, float:2.2959E-41)
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder setComposerName(java.lang.String r1) {
                    r0 = this;
                    r1.getClass()
                    r0.composerName_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 8
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder setComposerNameBytes(com.google.protobuf.AbstractC4890h r1) {
                    r0 = this;
                    r1.getClass()
                    r0.composerName_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 8
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder setContentType(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType r2) {
                    r1 = this;
                    r2.getClass()
                    int r0 = r1.bitField0_
                    r0 = r0 | 16
                    r1.bitField0_ = r0
                    int r2 = r2.getNumber()
                    r1.contentType_ = r2
                    r1.onChanged()
                    return r1
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder setCopyrightText(java.lang.String r1) {
                    r0 = this;
                    r1.getClass()
                    r0.copyrightText_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 32
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder setCopyrightTextBytes(com.google.protobuf.AbstractC4890h r1) {
                    r0 = this;
                    r1.getClass()
                    r0.copyrightText_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 32
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder setDiscNumber(int r1) {
                    r0 = this;
                    r0.discNumber_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 128(0x80, float:1.8E-43)
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder setDuration(double r1) {
                    r0 = this;
                    r0.duration_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 2048(0x800, float:2.87E-42)
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.setField(r1, r2)
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.setField(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.setField(r1, r2)
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder setFileSize(double r1) {
                    r0 = this;
                    r0.fileSize_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 256(0x100, float:3.59E-43)
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder setGenreName(java.lang.String r1) {
                    r0 = this;
                    r1.getClass()
                    r0.genreName_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 512(0x200, float:7.17E-43)
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder setGenreNameBytes(com.google.protobuf.AbstractC4890h r1) {
                    r0 = this;
                    r1.getClass()
                    r0.genreName_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 512(0x200, float:7.17E-43)
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder setIsCompilation(boolean r1) {
                    r0 = this;
                    r0.isCompilation_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 1024(0x400, float:1.435E-42)
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder setPlaybackAuthorizationToken(java.lang.String r2) {
                    r1 = this;
                    r2.getClass()
                    r1.playbackAuthorizationToken_ = r2
                    int r2 = r1.bitField0_
                    r0 = 262144(0x40000, float:3.67342E-40)
                    r2 = r2 | r0
                    r1.bitField0_ = r2
                    r1.onChanged()
                    return r1
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder setPlaybackAuthorizationTokenBytes(com.google.protobuf.AbstractC4890h r2) {
                    r1 = this;
                    r2.getClass()
                    r1.playbackAuthorizationToken_ = r2
                    int r2 = r1.bitField0_
                    r0 = 262144(0x40000, float:3.67342E-40)
                    r2 = r2 | r0
                    r1.bitField0_ = r2
                    r1.onChanged()
                    return r1
            }

            @Override // com.google.protobuf.I.b
            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                    return r0
            }

            @Override // com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder setStoreAdamID(long r1) {
                    r0 = this;
                    r0.storeAdamID_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 8192(0x2000, float:1.148E-41)
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder setTitle(java.lang.String r1) {
                    r0 = this;
                    r1.getClass()
                    r0.title_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 4096(0x1000, float:5.74E-42)
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder setTitleBytes(com.google.protobuf.AbstractC4890h r1) {
                    r0 = this;
                    r1.getClass()
                    r0.title_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 4096(0x1000, float:5.74E-42)
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder setTrackNumber(int r2) {
                    r1 = this;
                    r1.trackNumber_ = r2
                    int r2 = r1.bitField0_
                    r0 = 65536(0x10000, float:9.1835E-41)
                    r2 = r2 | r0
                    r1.bitField0_ = r2
                    r1.onChanged()
                    return r1
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.setUnknownFields(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.setUnknownFields(r1)
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder setYear(int r2) {
                    r1 = this;
                    r1.year_ = r2
                    int r2 = r1.bitField0_
                    r0 = 131072(0x20000, float:1.83671E-40)
                    r2 = r2 | r0
                    r1.bitField0_ = r2
                    r1.onChanged()
                    return r1
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final enum ContentType extends java.lang.Enum<com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType> implements com.google.protobuf.K.c {
            private static final /* synthetic */ com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType[] $VALUES = null;
            public static final com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType MUSIC_VIDEO = null;
            public static final int MUSIC_VIDEO_VALUE = 2;
            public static final com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType SONG = null;
            public static final int SONG_VALUE = 1;
            public static final com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType UNKNOWN = null;
            public static final int UNKNOWN_VALUE = 0;
            public static final com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType UPLOADED_AUDIO = null;
            public static final int UPLOADED_AUDIO_VALUE = 3;
            public static final com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType UPLOADED_VIDEO = null;
            public static final int UPLOADED_VIDEO_VALUE = 4;
            private static final com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType[] VALUES = null;
            private static final com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType> internalValueMap = null;
            private final int value;


            private static /* synthetic */ com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType[] $values() {
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType.UNKNOWN
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType.SONG
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType r2 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType.MUSIC_VIDEO
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType r3 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType.UPLOADED_AUDIO
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType r4 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType.UPLOADED_VIDEO
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType[] r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType[]{r0, r1, r2, r3, r4}
                    return r0
            }

            static {
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType
                    java.lang.String r1 = "UNKNOWN"
                    r2 = 0
                    r0.<init>(r1, r2, r2)
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType.UNKNOWN = r0
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType
                    java.lang.String r1 = "SONG"
                    r2 = 1
                    r0.<init>(r1, r2, r2)
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType.SONG = r0
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType
                    java.lang.String r1 = "MUSIC_VIDEO"
                    r2 = 2
                    r0.<init>(r1, r2, r2)
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType.MUSIC_VIDEO = r0
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType
                    java.lang.String r1 = "UPLOADED_AUDIO"
                    r2 = 3
                    r0.<init>(r1, r2, r2)
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType.UPLOADED_AUDIO = r0
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType
                    java.lang.String r1 = "UPLOADED_VIDEO"
                    r2 = 4
                    r0.<init>(r1, r2, r2)
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType.UPLOADED_VIDEO = r0
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType[] r0 = $values()
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType.$VALUES = r0
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType$1 r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType$1
                    r0.<init>()
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType.internalValueMap = r0
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType[] r0 = values()
                    com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType.VALUES = r0
                    return
            }

            private ContentType(java.lang.String r1, int r2, int r3) {
                    r0 = this;
                    r0.<init>(r1, r2)
                    r0.value = r3
                    return
            }

            public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType forNumber(int r1) {
                    if (r1 == 0) goto L1c
                    r0 = 1
                    if (r1 == r0) goto L19
                    r0 = 2
                    if (r1 == r0) goto L16
                    r0 = 3
                    if (r1 == r0) goto L13
                    r0 = 4
                    if (r1 == r0) goto L10
                    r1 = 0
                    return r1
                L10:
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType.UPLOADED_VIDEO
                    return r1
                L13:
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType.UPLOADED_AUDIO
                    return r1
                L16:
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType.MUSIC_VIDEO
                    return r1
                L19:
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType.SONG
                    return r1
                L1c:
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType.UNKNOWN
                    return r1
            }

            public static final com.google.protobuf.C4908q.e getDescriptor() {
                    com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.getDescriptor()
                    java.util.List r0 = r0.r()
                    r1 = 0
                    java.lang.Object r0 = r0.get(r1)
                    com.google.protobuf.q$e r0 = (com.google.protobuf.C4908q.e) r0
                    return r0
            }

            public static com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType> internalGetValueMap() {
                    com.google.protobuf.K$d<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType.internalValueMap
                    return r0
            }

            @java.lang.Deprecated
            public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType valueOf(int r0) {
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType r0 = forNumber(r0)
                    return r0
            }

            public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType valueOf(com.google.protobuf.C4908q.f r2) {
                    com.google.protobuf.q$e r0 = r2.f56416d
                    com.google.protobuf.q$e r1 = getDescriptor()
                    if (r0 != r1) goto Lf
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType[] r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType.VALUES
                    int r2 = r2.f56413a
                    r2 = r0[r2]
                    return r2
                Lf:
                    java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                    java.lang.String r0 = "EnumValueDescriptor is not for this type."
                    r2.<init>(r0)
                    throw r2
            }

            public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType valueOf(java.lang.String r1) {
                    java.lang.Class<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType.class
                    java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType) r1
                    return r1
            }

            public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType[] values() {
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType[] r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType.$VALUES
                    java.lang.Object r0 = r0.clone()
                    com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType[] r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType[]) r0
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
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference
                r0.<init>()
                com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.DEFAULT_INSTANCE = r0
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$1 r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$1
                r0.<init>()
                com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.PARSER = r0
                return
        }

        private LibraryItemContentReference() {
                r4 = this;
                r4.<init>()
                java.lang.String r0 = ""
                r4.albumArtistName_ = r0
                r4.albumName_ = r0
                r4.artistName_ = r0
                r4.composerName_ = r0
                r1 = 0
                r4.contentType_ = r1
                r4.copyrightText_ = r0
                r4.albumDiscCount_ = r1
                r4.discNumber_ = r1
                r2 = 0
                r4.fileSize_ = r2
                r4.genreName_ = r0
                r4.isCompilation_ = r1
                r4.duration_ = r2
                r4.title_ = r0
                r2 = 0
                r4.storeAdamID_ = r2
                r4.cloudID_ = r2
                r4.albumTrackCount_ = r1
                r4.trackNumber_ = r1
                r4.year_ = r1
                r4.playbackAuthorizationToken_ = r0
                r2 = -1
                r4.memoizedIsInitialized = r2
                r4.albumArtistName_ = r0
                r4.albumName_ = r0
                r4.artistName_ = r0
                r4.composerName_ = r0
                r4.contentType_ = r1
                r4.copyrightText_ = r0
                r4.genreName_ = r0
                r4.title_ = r0
                r4.playbackAuthorizationToken_ = r0
                return
        }

        public /* synthetic */ LibraryItemContentReference(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private LibraryItemContentReference(com.google.protobuf.I.b<?> r4) {
                r3 = this;
                r3.<init>(r4)
                java.lang.String r4 = ""
                r3.albumArtistName_ = r4
                r3.albumName_ = r4
                r3.artistName_ = r4
                r3.composerName_ = r4
                r0 = 0
                r3.contentType_ = r0
                r3.copyrightText_ = r4
                r3.albumDiscCount_ = r0
                r3.discNumber_ = r0
                r1 = 0
                r3.fileSize_ = r1
                r3.genreName_ = r4
                r3.isCompilation_ = r0
                r3.duration_ = r1
                r3.title_ = r4
                r1 = 0
                r3.storeAdamID_ = r1
                r3.cloudID_ = r1
                r3.albumTrackCount_ = r0
                r3.trackNumber_ = r0
                r3.year_ = r0
                r3.playbackAuthorizationToken_ = r4
                r4 = -1
                r3.memoizedIsInitialized = r4
                return
        }

        public static /* bridge */ /* synthetic */ void A(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r0, java.lang.Object r1) {
                r0.title_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void B(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r0, int r1) {
                r0.trackNumber_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void C(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r0, int r1) {
                r0.year_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ java.lang.Object a(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r0) {
                java.lang.Object r0 = r0.albumArtistName_
                return r0
        }

        public static /* bridge */ /* synthetic */ java.lang.Object b(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r0) {
                java.lang.Object r0 = r0.albumName_
                return r0
        }

        public static /* bridge */ /* synthetic */ java.lang.Object c(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r0) {
                java.lang.Object r0 = r0.artistName_
                return r0
        }

        public static /* bridge */ /* synthetic */ int d(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r0) {
                int r0 = r0.bitField0_
                return r0
        }

        public static /* bridge */ /* synthetic */ java.lang.Object e(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r0) {
                java.lang.Object r0 = r0.composerName_
                return r0
        }

        public static /* bridge */ /* synthetic */ java.lang.Object f(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r0) {
                java.lang.Object r0 = r0.copyrightText_
                return r0
        }

        public static /* bridge */ /* synthetic */ java.lang.Object g(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r0) {
                java.lang.Object r0 = r0.genreName_
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference getDefaultInstance() {
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.DEFAULT_INSTANCE
                return r0
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryItemContentReference_descriptor
                return r0
        }

        public static /* bridge */ /* synthetic */ java.lang.Object h(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r0) {
                java.lang.Object r0 = r0.playbackAuthorizationToken_
                return r0
        }

        public static /* bridge */ /* synthetic */ java.lang.Object i(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r0) {
                java.lang.Object r0 = r0.title_
                return r0
        }

        public static /* bridge */ /* synthetic */ void j(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r0, java.lang.Object r1) {
                r0.albumArtistName_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void k(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r0, int r1) {
                r0.albumDiscCount_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void l(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r0, java.lang.Object r1) {
                r0.albumName_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void m(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r0, int r1) {
                r0.albumTrackCount_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void n(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r0, java.lang.Object r1) {
                r0.artistName_ = r1
                return
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder newBuilder() {
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.DEFAULT_INSTANCE
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.toBuilder()
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder newBuilder(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r1) {
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.DEFAULT_INSTANCE
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.toBuilder()
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r1 = r0.mergeFrom(r1)
                return r1
        }

        public static /* bridge */ /* synthetic */ void o(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r0, int r1) {
                r0.bitField0_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void p(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r0, long r1) {
                r0.cloudID_ = r1
                return
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.PARSER
                java.lang.Object r1 = r0.parseFrom(r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.PARSER
                java.lang.Object r1 = r0.parseFrom(r1, r2)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference parseFrom(java.io.InputStream r1) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.PARSER
                java.lang.Object r1 = r0.parseFrom(r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.PARSER
                java.lang.Object r1 = r0.parseFrom(r1, r2)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference parseFrom(byte[] r1) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.PARSER
                java.lang.Object r1 = r0.parseFrom(r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.PARSER
                java.lang.Object r1 = r0.parseFrom(r1, r2)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference) r1
                return r1
        }

        public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference> parser() {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.PARSER
                return r0
        }

        public static /* bridge */ /* synthetic */ void q(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r0, java.lang.Object r1) {
                r0.composerName_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void r(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r0, int r1) {
                r0.contentType_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void s(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r0, java.lang.Object r1) {
                r0.copyrightText_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void t(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r0, int r1) {
                r0.discNumber_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void u(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r0, double r1) {
                r0.duration_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void v(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r0, double r1) {
                r0.fileSize_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void w(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r0, java.lang.Object r1) {
                r0.genreName_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void x(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r0, boolean r1) {
                r0.isCompilation_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void y(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r0, java.lang.Object r1) {
                r0.playbackAuthorizationToken_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void z(com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r0, long r1) {
                r0.storeAdamID_ = r1
                return
        }

        @Override // com.google.protobuf.AbstractC4876a
        public boolean equals(java.lang.Object r7) {
                r6 = this;
                r0 = 1
                if (r7 != r6) goto L4
                return r0
            L4:
                boolean r1 = r7 instanceof com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference
                if (r1 != 0) goto Ld
                boolean r6 = super.equals(r7)
                return r6
            Ld:
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r7 = (com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference) r7
                boolean r1 = r6.hasAlbumArtistName()
                boolean r2 = r7.hasAlbumArtistName()
                r3 = 0
                if (r1 == r2) goto L1b
                return r3
            L1b:
                boolean r1 = r6.hasAlbumArtistName()
                if (r1 == 0) goto L30
                java.lang.String r1 = r6.getAlbumArtistName()
                java.lang.String r2 = r7.getAlbumArtistName()
                boolean r1 = r1.equals(r2)
                if (r1 != 0) goto L30
                return r3
            L30:
                boolean r1 = r6.hasAlbumName()
                boolean r2 = r7.hasAlbumName()
                if (r1 == r2) goto L3b
                return r3
            L3b:
                boolean r1 = r6.hasAlbumName()
                if (r1 == 0) goto L50
                java.lang.String r1 = r6.getAlbumName()
                java.lang.String r2 = r7.getAlbumName()
                boolean r1 = r1.equals(r2)
                if (r1 != 0) goto L50
                return r3
            L50:
                boolean r1 = r6.hasArtistName()
                boolean r2 = r7.hasArtistName()
                if (r1 == r2) goto L5b
                return r3
            L5b:
                boolean r1 = r6.hasArtistName()
                if (r1 == 0) goto L70
                java.lang.String r1 = r6.getArtistName()
                java.lang.String r2 = r7.getArtistName()
                boolean r1 = r1.equals(r2)
                if (r1 != 0) goto L70
                return r3
            L70:
                boolean r1 = r6.hasComposerName()
                boolean r2 = r7.hasComposerName()
                if (r1 == r2) goto L7b
                return r3
            L7b:
                boolean r1 = r6.hasComposerName()
                if (r1 == 0) goto L90
                java.lang.String r1 = r6.getComposerName()
                java.lang.String r2 = r7.getComposerName()
                boolean r1 = r1.equals(r2)
                if (r1 != 0) goto L90
                return r3
            L90:
                boolean r1 = r6.hasContentType()
                boolean r2 = r7.hasContentType()
                if (r1 == r2) goto L9b
                return r3
            L9b:
                boolean r1 = r6.hasContentType()
                if (r1 == 0) goto La8
                int r1 = r6.contentType_
                int r2 = r7.contentType_
                if (r1 == r2) goto La8
                return r3
            La8:
                boolean r1 = r6.hasCopyrightText()
                boolean r2 = r7.hasCopyrightText()
                if (r1 == r2) goto Lb3
                return r3
            Lb3:
                boolean r1 = r6.hasCopyrightText()
                if (r1 == 0) goto Lc8
                java.lang.String r1 = r6.getCopyrightText()
                java.lang.String r2 = r7.getCopyrightText()
                boolean r1 = r1.equals(r2)
                if (r1 != 0) goto Lc8
                return r3
            Lc8:
                boolean r1 = r6.hasAlbumDiscCount()
                boolean r2 = r7.hasAlbumDiscCount()
                if (r1 == r2) goto Ld3
                return r3
            Ld3:
                boolean r1 = r6.hasAlbumDiscCount()
                if (r1 == 0) goto Le4
                int r1 = r6.getAlbumDiscCount()
                int r2 = r7.getAlbumDiscCount()
                if (r1 == r2) goto Le4
                return r3
            Le4:
                boolean r1 = r6.hasDiscNumber()
                boolean r2 = r7.hasDiscNumber()
                if (r1 == r2) goto Lef
                return r3
            Lef:
                boolean r1 = r6.hasDiscNumber()
                if (r1 == 0) goto L100
                int r1 = r6.getDiscNumber()
                int r2 = r7.getDiscNumber()
                if (r1 == r2) goto L100
                return r3
            L100:
                boolean r1 = r6.hasFileSize()
                boolean r2 = r7.hasFileSize()
                if (r1 == r2) goto L10b
                return r3
            L10b:
                boolean r1 = r6.hasFileSize()
                if (r1 == 0) goto L126
                double r1 = r6.getFileSize()
                long r1 = java.lang.Double.doubleToLongBits(r1)
                double r4 = r7.getFileSize()
                long r4 = java.lang.Double.doubleToLongBits(r4)
                int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                if (r1 == 0) goto L126
                return r3
            L126:
                boolean r1 = r6.hasGenreName()
                boolean r2 = r7.hasGenreName()
                if (r1 == r2) goto L131
                return r3
            L131:
                boolean r1 = r6.hasGenreName()
                if (r1 == 0) goto L146
                java.lang.String r1 = r6.getGenreName()
                java.lang.String r2 = r7.getGenreName()
                boolean r1 = r1.equals(r2)
                if (r1 != 0) goto L146
                return r3
            L146:
                boolean r1 = r6.hasIsCompilation()
                boolean r2 = r7.hasIsCompilation()
                if (r1 == r2) goto L151
                return r3
            L151:
                boolean r1 = r6.hasIsCompilation()
                if (r1 == 0) goto L162
                boolean r1 = r6.getIsCompilation()
                boolean r2 = r7.getIsCompilation()
                if (r1 == r2) goto L162
                return r3
            L162:
                boolean r1 = r6.hasDuration()
                boolean r2 = r7.hasDuration()
                if (r1 == r2) goto L16d
                return r3
            L16d:
                boolean r1 = r6.hasDuration()
                if (r1 == 0) goto L188
                double r1 = r6.getDuration()
                long r1 = java.lang.Double.doubleToLongBits(r1)
                double r4 = r7.getDuration()
                long r4 = java.lang.Double.doubleToLongBits(r4)
                int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                if (r1 == 0) goto L188
                return r3
            L188:
                boolean r1 = r6.hasTitle()
                boolean r2 = r7.hasTitle()
                if (r1 == r2) goto L193
                return r3
            L193:
                boolean r1 = r6.hasTitle()
                if (r1 == 0) goto L1a8
                java.lang.String r1 = r6.getTitle()
                java.lang.String r2 = r7.getTitle()
                boolean r1 = r1.equals(r2)
                if (r1 != 0) goto L1a8
                return r3
            L1a8:
                boolean r1 = r6.hasStoreAdamID()
                boolean r2 = r7.hasStoreAdamID()
                if (r1 == r2) goto L1b3
                return r3
            L1b3:
                boolean r1 = r6.hasStoreAdamID()
                if (r1 == 0) goto L1c6
                long r1 = r6.getStoreAdamID()
                long r4 = r7.getStoreAdamID()
                int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                if (r1 == 0) goto L1c6
                return r3
            L1c6:
                boolean r1 = r6.hasCloudID()
                boolean r2 = r7.hasCloudID()
                if (r1 == r2) goto L1d1
                return r3
            L1d1:
                boolean r1 = r6.hasCloudID()
                if (r1 == 0) goto L1e4
                long r1 = r6.getCloudID()
                long r4 = r7.getCloudID()
                int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                if (r1 == 0) goto L1e4
                return r3
            L1e4:
                boolean r1 = r6.hasAlbumTrackCount()
                boolean r2 = r7.hasAlbumTrackCount()
                if (r1 == r2) goto L1ef
                return r3
            L1ef:
                boolean r1 = r6.hasAlbumTrackCount()
                if (r1 == 0) goto L200
                int r1 = r6.getAlbumTrackCount()
                int r2 = r7.getAlbumTrackCount()
                if (r1 == r2) goto L200
                return r3
            L200:
                boolean r1 = r6.hasTrackNumber()
                boolean r2 = r7.hasTrackNumber()
                if (r1 == r2) goto L20b
                return r3
            L20b:
                boolean r1 = r6.hasTrackNumber()
                if (r1 == 0) goto L21c
                int r1 = r6.getTrackNumber()
                int r2 = r7.getTrackNumber()
                if (r1 == r2) goto L21c
                return r3
            L21c:
                boolean r1 = r6.hasYear()
                boolean r2 = r7.hasYear()
                if (r1 == r2) goto L227
                return r3
            L227:
                boolean r1 = r6.hasYear()
                if (r1 == 0) goto L238
                int r1 = r6.getYear()
                int r2 = r7.getYear()
                if (r1 == r2) goto L238
                return r3
            L238:
                boolean r1 = r6.hasPlaybackAuthorizationToken()
                boolean r2 = r7.hasPlaybackAuthorizationToken()
                if (r1 == r2) goto L243
                return r3
            L243:
                boolean r1 = r6.hasPlaybackAuthorizationToken()
                if (r1 == 0) goto L258
                java.lang.String r1 = r6.getPlaybackAuthorizationToken()
                java.lang.String r2 = r7.getPlaybackAuthorizationToken()
                boolean r1 = r1.equals(r2)
                if (r1 != 0) goto L258
                return r3
            L258:
                com.google.protobuf.M0 r6 = r6.getUnknownFields()
                com.google.protobuf.M0 r7 = r7.getUnknownFields()
                boolean r6 = r6.equals(r7)
                if (r6 != 0) goto L267
                return r3
            L267:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public java.lang.String getAlbumArtistName() {
                r2 = this;
                java.lang.Object r0 = r2.albumArtistName_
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
                r2.albumArtistName_ = r1
            L1c:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public com.google.protobuf.AbstractC4890h getAlbumArtistNameBytes() {
                r2 = this;
                java.lang.Object r0 = r2.albumArtistName_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.albumArtistName_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public int getAlbumDiscCount() {
                r0 = this;
                int r0 = r0.albumDiscCount_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public java.lang.String getAlbumName() {
                r2 = this;
                java.lang.Object r0 = r2.albumName_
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
                r2.albumName_ = r1
            L1c:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public com.google.protobuf.AbstractC4890h getAlbumNameBytes() {
                r2 = this;
                java.lang.Object r0 = r2.albumName_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.albumName_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public int getAlbumTrackCount() {
                r0 = this;
                int r0 = r0.albumTrackCount_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public java.lang.String getArtistName() {
                r2 = this;
                java.lang.Object r0 = r2.artistName_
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
                r2.artistName_ = r1
            L1c:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public com.google.protobuf.AbstractC4890h getArtistNameBytes() {
                r2 = this;
                java.lang.Object r0 = r2.artistName_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.artistName_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public long getCloudID() {
                r2 = this;
                long r0 = r2.cloudID_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public java.lang.String getComposerName() {
                r2 = this;
                java.lang.Object r0 = r2.composerName_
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
                r2.composerName_ = r1
            L1c:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public com.google.protobuf.AbstractC4890h getComposerNameBytes() {
                r2 = this;
                java.lang.Object r0 = r2.composerName_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.composerName_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType getContentType() {
                r0 = this;
                int r0 = r0.contentType_
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$ContentType r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType.UNKNOWN
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public java.lang.String getCopyrightText() {
                r2 = this;
                java.lang.Object r0 = r2.copyrightText_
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
                r2.copyrightText_ = r1
            L1c:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public com.google.protobuf.AbstractC4890h getCopyrightTextBytes() {
                r2 = this;
                java.lang.Object r0 = r2.copyrightText_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.copyrightText_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.DEFAULT_INSTANCE
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public int getDiscNumber() {
                r0 = this;
                int r0 = r0.discNumber_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public double getDuration() {
                r2 = this;
                double r0 = r2.duration_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public double getFileSize() {
                r2 = this;
                double r0 = r2.fileSize_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public java.lang.String getGenreName() {
                r2 = this;
                java.lang.Object r0 = r2.genreName_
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
                r2.genreName_ = r1
            L1c:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public com.google.protobuf.AbstractC4890h getGenreNameBytes() {
                r2 = this;
                java.lang.Object r0 = r2.genreName_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.genreName_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean getIsCompilation() {
                r0 = this;
                boolean r0 = r0.isCompilation_
                return r0
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference> getParserForType() {
                r0 = this;
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.PARSER
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public java.lang.String getPlaybackAuthorizationToken() {
                r2 = this;
                java.lang.Object r0 = r2.playbackAuthorizationToken_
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
                r2.playbackAuthorizationToken_ = r1
            L1c:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public com.google.protobuf.AbstractC4890h getPlaybackAuthorizationTokenBytes() {
                r2 = this;
                java.lang.Object r0 = r2.playbackAuthorizationToken_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.playbackAuthorizationToken_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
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
                if (r0 == 0) goto L13
                java.lang.Object r0 = r5.albumArtistName_
                int r0 = com.google.protobuf.I.computeStringSize(r1, r0)
                goto L14
            L13:
                r0 = 0
            L14:
                int r1 = r5.bitField0_
                r2 = 2
                r1 = r1 & r2
                if (r1 == 0) goto L21
                java.lang.Object r1 = r5.albumName_
                int r1 = com.google.protobuf.I.computeStringSize(r2, r1)
                int r0 = r0 + r1
            L21:
                int r1 = r5.bitField0_
                r2 = 4
                r1 = r1 & r2
                if (r1 == 0) goto L2f
                r1 = 3
                java.lang.Object r3 = r5.artistName_
                int r1 = com.google.protobuf.I.computeStringSize(r1, r3)
                int r0 = r0 + r1
            L2f:
                int r1 = r5.bitField0_
                r3 = 8
                r1 = r1 & r3
                if (r1 == 0) goto L3d
                java.lang.Object r1 = r5.composerName_
                int r1 = com.google.protobuf.I.computeStringSize(r2, r1)
                int r0 = r0 + r1
            L3d:
                int r1 = r5.bitField0_
                r2 = 16
                r1 = r1 & r2
                if (r1 == 0) goto L4c
                r1 = 5
                int r4 = r5.contentType_
                int r1 = com.google.protobuf.AbstractC4896k.f(r1, r4)
                int r0 = r0 + r1
            L4c:
                int r1 = r5.bitField0_
                r1 = r1 & 32
                if (r1 == 0) goto L5a
                r1 = 6
                java.lang.Object r4 = r5.copyrightText_
                int r1 = com.google.protobuf.I.computeStringSize(r1, r4)
                int r0 = r0 + r1
            L5a:
                int r1 = r5.bitField0_
                r1 = r1 & 64
                if (r1 == 0) goto L68
                r1 = 7
                int r4 = r5.albumDiscCount_
                int r1 = com.google.protobuf.AbstractC4896k.k(r1, r4)
                int r0 = r0 + r1
            L68:
                int r1 = r5.bitField0_
                r1 = r1 & 128(0x80, float:1.8E-43)
                if (r1 == 0) goto L75
                int r1 = r5.discNumber_
                int r1 = com.google.protobuf.AbstractC4896k.k(r3, r1)
                int r0 = r0 + r1
            L75:
                int r1 = r5.bitField0_
                r1 = r1 & 256(0x100, float:3.59E-43)
                if (r1 == 0) goto L82
                r1 = 9
                int r1 = com.google.protobuf.AbstractC4896k.e(r1)
                int r0 = r0 + r1
            L82:
                int r1 = r5.bitField0_
                r1 = r1 & 512(0x200, float:7.17E-43)
                if (r1 == 0) goto L91
                r1 = 10
                java.lang.Object r3 = r5.genreName_
                int r1 = com.google.protobuf.I.computeStringSize(r1, r3)
                int r0 = r0 + r1
            L91:
                int r1 = r5.bitField0_
                r1 = r1 & 1024(0x400, float:1.435E-42)
                if (r1 == 0) goto L9e
                r1 = 11
                int r1 = com.google.protobuf.AbstractC4896k.b(r1)
                int r0 = r0 + r1
            L9e:
                int r1 = r5.bitField0_
                r1 = r1 & 2048(0x800, float:2.87E-42)
                if (r1 == 0) goto Lab
                r1 = 12
                int r1 = com.google.protobuf.AbstractC4896k.e(r1)
                int r0 = r0 + r1
            Lab:
                int r1 = r5.bitField0_
                r1 = r1 & 4096(0x1000, float:5.74E-42)
                if (r1 == 0) goto Lba
                r1 = 13
                java.lang.Object r3 = r5.title_
                int r1 = com.google.protobuf.I.computeStringSize(r1, r3)
                int r0 = r0 + r1
            Lba:
                int r1 = r5.bitField0_
                r1 = r1 & 8192(0x2000, float:1.148E-41)
                if (r1 == 0) goto Lc9
                r1 = 14
                long r3 = r5.storeAdamID_
                int r1 = com.google.protobuf.AbstractC4896k.m(r1, r3)
                int r0 = r0 + r1
            Lc9:
                int r1 = r5.bitField0_
                r1 = r1 & 16384(0x4000, float:2.2959E-41)
                if (r1 == 0) goto Ld6
                long r3 = r5.cloudID_
                int r1 = com.google.protobuf.AbstractC4896k.m(r2, r3)
                int r0 = r0 + r1
            Ld6:
                int r1 = r5.bitField0_
                r2 = 32768(0x8000, float:4.5918E-41)
                r1 = r1 & r2
                if (r1 == 0) goto Le7
                r1 = 17
                int r2 = r5.albumTrackCount_
                int r1 = com.google.protobuf.AbstractC4896k.k(r1, r2)
                int r0 = r0 + r1
            Le7:
                int r1 = r5.bitField0_
                r2 = 65536(0x10000, float:9.1835E-41)
                r1 = r1 & r2
                if (r1 == 0) goto Lf7
                r1 = 18
                int r2 = r5.trackNumber_
                int r1 = com.google.protobuf.AbstractC4896k.k(r1, r2)
                int r0 = r0 + r1
            Lf7:
                int r1 = r5.bitField0_
                r2 = 131072(0x20000, float:1.83671E-40)
                r1 = r1 & r2
                if (r1 == 0) goto L107
                r1 = 19
                int r2 = r5.year_
                int r1 = com.google.protobuf.AbstractC4896k.k(r1, r2)
                int r0 = r0 + r1
            L107:
                int r1 = r5.bitField0_
                r2 = 262144(0x40000, float:3.67342E-40)
                r1 = r1 & r2
                if (r1 == 0) goto L117
                r1 = 20
                java.lang.Object r2 = r5.playbackAuthorizationToken_
                int r1 = com.google.protobuf.I.computeStringSize(r1, r2)
                int r0 = r0 + r1
            L117:
                com.google.protobuf.M0 r1 = r5.getUnknownFields()
                int r1 = r1.getSerializedSize()
                int r1 = r1 + r0
                r5.memoizedSize = r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public long getStoreAdamID() {
                r2 = this;
                long r0 = r2.storeAdamID_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public java.lang.String getTitle() {
                r2 = this;
                java.lang.Object r0 = r2.title_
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
                r2.title_ = r1
            L1c:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public com.google.protobuf.AbstractC4890h getTitleBytes() {
                r2 = this;
                java.lang.Object r0 = r2.title_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.title_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public int getTrackNumber() {
                r0 = this;
                int r0 = r0.trackNumber_
                return r0
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final com.google.protobuf.M0 getUnknownFields() {
                r0 = this;
                com.google.protobuf.M0 r0 = r0.unknownFields
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public int getYear() {
                r0 = this;
                int r0 = r0.year_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasAlbumArtistName() {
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

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasAlbumDiscCount() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 64
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasAlbumName() {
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

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasAlbumTrackCount() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 32768(0x8000, float:4.5918E-41)
                r1 = r1 & r0
                if (r1 == 0) goto La
                r1 = 1
                return r1
            La:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasArtistName() {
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

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasCloudID() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 16384(0x4000, float:2.2959E-41)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasComposerName() {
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

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasContentType() {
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

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasCopyrightText() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 32
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasDiscNumber() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 128(0x80, float:1.8E-43)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasDuration() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 2048(0x800, float:2.87E-42)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasFileSize() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 256(0x100, float:3.59E-43)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasGenreName() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 512(0x200, float:7.17E-43)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasIsCompilation() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 1024(0x400, float:1.435E-42)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasPlaybackAuthorizationToken() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 262144(0x40000, float:3.67342E-40)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasStoreAdamID() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 8192(0x2000, float:1.148E-41)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasTitle() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 4096(0x1000, float:5.74E-42)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasTrackNumber() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 65536(0x10000, float:9.1835E-41)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasYear() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 131072(0x20000, float:1.83671E-40)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a
        public int hashCode() {
                r5 = this;
                int r0 = r5.memoizedHashCode
                if (r0 == 0) goto L5
                return r0
            L5:
                com.google.protobuf.q$b r0 = getDescriptor()
                int r0 = r0.hashCode()
                int r0 = r0 + 779
                boolean r1 = r5.hasAlbumArtistName()
                r2 = 53
                if (r1 == 0) goto L27
                r1 = 37
                r3 = 1
                int r0 = H4.b.a(r0, r1, r3, r2)
                java.lang.String r1 = r5.getAlbumArtistName()
                int r1 = r1.hashCode()
                int r0 = r0 + r1
            L27:
                boolean r1 = r5.hasAlbumName()
                if (r1 == 0) goto L3d
                r1 = 37
                r3 = 2
                int r0 = H4.b.a(r0, r1, r3, r2)
                java.lang.String r1 = r5.getAlbumName()
                int r1 = r1.hashCode()
                int r0 = r0 + r1
            L3d:
                boolean r1 = r5.hasArtistName()
                if (r1 == 0) goto L53
                r1 = 37
                r3 = 3
                int r0 = H4.b.a(r0, r1, r3, r2)
                java.lang.String r1 = r5.getArtistName()
                int r1 = r1.hashCode()
                int r0 = r0 + r1
            L53:
                boolean r1 = r5.hasComposerName()
                if (r1 == 0) goto L69
                r1 = 37
                r3 = 4
                int r0 = H4.b.a(r0, r1, r3, r2)
                java.lang.String r1 = r5.getComposerName()
                int r1 = r1.hashCode()
                int r0 = r0 + r1
            L69:
                boolean r1 = r5.hasContentType()
                if (r1 == 0) goto L79
                r1 = 37
                r3 = 5
                int r0 = H4.b.a(r0, r1, r3, r2)
                int r1 = r5.contentType_
                int r0 = r0 + r1
            L79:
                boolean r1 = r5.hasCopyrightText()
                if (r1 == 0) goto L8f
                r1 = 37
                r3 = 6
                int r0 = H4.b.a(r0, r1, r3, r2)
                java.lang.String r1 = r5.getCopyrightText()
                int r1 = r1.hashCode()
                int r0 = r0 + r1
            L8f:
                boolean r1 = r5.hasAlbumDiscCount()
                if (r1 == 0) goto La1
                r1 = 37
                r3 = 7
                int r0 = H4.b.a(r0, r1, r3, r2)
                int r1 = r5.getAlbumDiscCount()
                int r0 = r0 + r1
            La1:
                boolean r1 = r5.hasDiscNumber()
                if (r1 == 0) goto Lb4
                r1 = 37
                r3 = 8
                int r0 = H4.b.a(r0, r1, r3, r2)
                int r1 = r5.getDiscNumber()
                int r0 = r0 + r1
            Lb4:
                boolean r1 = r5.hasFileSize()
                if (r1 == 0) goto Lcf
                r1 = 37
                r3 = 9
                int r0 = H4.b.a(r0, r1, r3, r2)
                double r3 = r5.getFileSize()
                long r3 = java.lang.Double.doubleToLongBits(r3)
                int r1 = com.google.protobuf.K.c(r3)
                int r0 = r0 + r1
            Lcf:
                boolean r1 = r5.hasGenreName()
                if (r1 == 0) goto Le6
                r1 = 37
                r3 = 10
                int r0 = H4.b.a(r0, r1, r3, r2)
                java.lang.String r1 = r5.getGenreName()
                int r1 = r1.hashCode()
                int r0 = r0 + r1
            Le6:
                boolean r1 = r5.hasIsCompilation()
                if (r1 == 0) goto Lfd
                r1 = 37
                r3 = 11
                int r0 = H4.b.a(r0, r1, r3, r2)
                boolean r1 = r5.getIsCompilation()
                int r1 = com.google.protobuf.K.b(r1)
                int r0 = r0 + r1
            Lfd:
                boolean r1 = r5.hasDuration()
                if (r1 == 0) goto L118
                r1 = 37
                r3 = 12
                int r0 = H4.b.a(r0, r1, r3, r2)
                double r3 = r5.getDuration()
                long r3 = java.lang.Double.doubleToLongBits(r3)
                int r1 = com.google.protobuf.K.c(r3)
                int r0 = r0 + r1
            L118:
                boolean r1 = r5.hasTitle()
                if (r1 == 0) goto L12f
                r1 = 37
                r3 = 13
                int r0 = H4.b.a(r0, r1, r3, r2)
                java.lang.String r1 = r5.getTitle()
                int r1 = r1.hashCode()
                int r0 = r0 + r1
            L12f:
                boolean r1 = r5.hasStoreAdamID()
                if (r1 == 0) goto L146
                r1 = 37
                r3 = 14
                int r0 = H4.b.a(r0, r1, r3, r2)
                long r3 = r5.getStoreAdamID()
                int r1 = com.google.protobuf.K.c(r3)
                int r0 = r0 + r1
            L146:
                boolean r1 = r5.hasCloudID()
                if (r1 == 0) goto L15d
                r1 = 37
                r3 = 16
                int r0 = H4.b.a(r0, r1, r3, r2)
                long r3 = r5.getCloudID()
                int r1 = com.google.protobuf.K.c(r3)
                int r0 = r0 + r1
            L15d:
                boolean r1 = r5.hasAlbumTrackCount()
                if (r1 == 0) goto L170
                r1 = 37
                r3 = 17
                int r0 = H4.b.a(r0, r1, r3, r2)
                int r1 = r5.getAlbumTrackCount()
                int r0 = r0 + r1
            L170:
                boolean r1 = r5.hasTrackNumber()
                if (r1 == 0) goto L183
                r1 = 37
                r3 = 18
                int r0 = H4.b.a(r0, r1, r3, r2)
                int r1 = r5.getTrackNumber()
                int r0 = r0 + r1
            L183:
                boolean r1 = r5.hasYear()
                if (r1 == 0) goto L196
                r1 = 37
                r3 = 19
                int r0 = H4.b.a(r0, r1, r3, r2)
                int r1 = r5.getYear()
                int r0 = r0 + r1
            L196:
                boolean r1 = r5.hasPlaybackAuthorizationToken()
                if (r1 == 0) goto L1ad
                r1 = 37
                r3 = 20
                int r0 = H4.b.a(r0, r1, r3, r2)
                java.lang.String r1 = r5.getPlaybackAuthorizationToken()
                int r1 = r1.hashCode()
                int r0 = r0 + r1
            L1ad:
                int r0 = r0 * 29
                com.google.protobuf.M0 r1 = r5.getUnknownFields()
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                r5.memoizedHashCode = r1
                return r1
        }

        @Override // com.google.protobuf.I
        public com.google.protobuf.I.f internalGetFieldAccessorTable() {
                r2 = this;
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryItemContentReference_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder> r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder.class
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
        public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder newBuilderForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = newBuilder()
                return r0
        }

        @Override // com.google.protobuf.I
        public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder newBuilderForType(com.google.protobuf.I.c r2) {
                r1 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r1 = new com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder
                r0 = 0
                r1.<init>(r2, r0)
                return r1
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.newBuilderForType()
                return r0
        }

        @Override // com.google.protobuf.I
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.newBuilderForType(r1)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.newBuilderForType()
                return r0
        }

        @Override // com.google.protobuf.I
        public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference
                r0.<init>()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.Builder toBuilder() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.DEFAULT_INSTANCE
                r1 = 0
                if (r2 != r0) goto Lb
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r2 = new com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder
                r2.<init>(r1)
                return r2
            Lb:
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder
                r0.<init>(r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r2 = r0.mergeFrom(r2)
                return r2
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.toBuilder()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference$Builder r0 = r0.toBuilder()
                return r0
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public void writeTo(com.google.protobuf.AbstractC4896k r5) throws java.io.IOException {
                r4 = this;
                int r0 = r4.bitField0_
                r1 = 1
                r0 = r0 & r1
                if (r0 == 0) goto Lb
                java.lang.Object r0 = r4.albumArtistName_
                com.google.protobuf.I.writeString(r5, r1, r0)
            Lb:
                int r0 = r4.bitField0_
                r1 = 2
                r0 = r0 & r1
                if (r0 == 0) goto L16
                java.lang.Object r0 = r4.albumName_
                com.google.protobuf.I.writeString(r5, r1, r0)
            L16:
                int r0 = r4.bitField0_
                r1 = 4
                r0 = r0 & r1
                if (r0 == 0) goto L22
                r0 = 3
                java.lang.Object r2 = r4.artistName_
                com.google.protobuf.I.writeString(r5, r0, r2)
            L22:
                int r0 = r4.bitField0_
                r2 = 8
                r0 = r0 & r2
                if (r0 == 0) goto L2e
                java.lang.Object r0 = r4.composerName_
                com.google.protobuf.I.writeString(r5, r1, r0)
            L2e:
                int r0 = r4.bitField0_
                r1 = 16
                r0 = r0 & r1
                if (r0 == 0) goto L3b
                int r0 = r4.contentType_
                r3 = 5
                r5.H(r3, r0)
            L3b:
                int r0 = r4.bitField0_
                r0 = r0 & 32
                if (r0 == 0) goto L47
                r0 = 6
                java.lang.Object r3 = r4.copyrightText_
                com.google.protobuf.I.writeString(r5, r0, r3)
            L47:
                int r0 = r4.bitField0_
                r0 = r0 & 64
                if (r0 == 0) goto L53
                r0 = 7
                int r3 = r4.albumDiscCount_
                r5.H(r0, r3)
            L53:
                int r0 = r4.bitField0_
                r0 = r0 & 128(0x80, float:1.8E-43)
                if (r0 == 0) goto L5e
                int r0 = r4.discNumber_
                r5.H(r2, r0)
            L5e:
                int r0 = r4.bitField0_
                r0 = r0 & 256(0x100, float:3.59E-43)
                if (r0 == 0) goto L6b
                r0 = 9
                double r2 = r4.fileSize_
                r5.B(r0, r2)
            L6b:
                int r0 = r4.bitField0_
                r0 = r0 & 512(0x200, float:7.17E-43)
                if (r0 == 0) goto L78
                r0 = 10
                java.lang.Object r2 = r4.genreName_
                com.google.protobuf.I.writeString(r5, r0, r2)
            L78:
                int r0 = r4.bitField0_
                r0 = r0 & 1024(0x400, float:1.435E-42)
                if (r0 == 0) goto L85
                r0 = 11
                boolean r2 = r4.isCompilation_
                r5.x(r0, r2)
            L85:
                int r0 = r4.bitField0_
                r0 = r0 & 2048(0x800, float:2.87E-42)
                if (r0 == 0) goto L92
                r0 = 12
                double r2 = r4.duration_
                r5.B(r0, r2)
            L92:
                int r0 = r4.bitField0_
                r0 = r0 & 4096(0x1000, float:5.74E-42)
                if (r0 == 0) goto L9f
                r0 = 13
                java.lang.Object r2 = r4.title_
                com.google.protobuf.I.writeString(r5, r0, r2)
            L9f:
                int r0 = r4.bitField0_
                r0 = r0 & 8192(0x2000, float:1.148E-41)
                if (r0 == 0) goto Lac
                long r2 = r4.storeAdamID_
                r0 = 14
                r5.T(r0, r2)
            Lac:
                int r0 = r4.bitField0_
                r0 = r0 & 16384(0x4000, float:2.2959E-41)
                if (r0 == 0) goto Lb7
                long r2 = r4.cloudID_
                r5.T(r1, r2)
            Lb7:
                int r0 = r4.bitField0_
                r1 = 32768(0x8000, float:4.5918E-41)
                r0 = r0 & r1
                if (r0 == 0) goto Lc6
                r0 = 17
                int r1 = r4.albumTrackCount_
                r5.H(r0, r1)
            Lc6:
                int r0 = r4.bitField0_
                r1 = 65536(0x10000, float:9.1835E-41)
                r0 = r0 & r1
                if (r0 == 0) goto Ld4
                r0 = 18
                int r1 = r4.trackNumber_
                r5.H(r0, r1)
            Ld4:
                int r0 = r4.bitField0_
                r1 = 131072(0x20000, float:1.83671E-40)
                r0 = r0 & r1
                if (r0 == 0) goto Le2
                r0 = 19
                int r1 = r4.year_
                r5.H(r0, r1)
            Le2:
                int r0 = r4.bitField0_
                r1 = 262144(0x40000, float:3.67342E-40)
                r0 = r0 & r1
                if (r0 == 0) goto Lf0
                r0 = 20
                java.lang.Object r1 = r4.playbackAuthorizationToken_
                com.google.protobuf.I.writeString(r5, r0, r1)
            Lf0:
                com.google.protobuf.M0 r4 = r4.getUnknownFields()
                r4.writeTo(r5)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface LibraryItemContentReferenceOrBuilder extends com.google.protobuf.InterfaceC4895j0 {
        /* synthetic */ java.util.List findInitializationErrors();

        java.lang.String getAlbumArtistName();

        com.google.protobuf.AbstractC4890h getAlbumArtistNameBytes();

        int getAlbumDiscCount();

        java.lang.String getAlbumName();

        com.google.protobuf.AbstractC4890h getAlbumNameBytes();

        int getAlbumTrackCount();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ java.util.Map getAllFields();

        java.lang.String getArtistName();

        com.google.protobuf.AbstractC4890h getArtistNameBytes();

        long getCloudID();

        java.lang.String getComposerName();

        com.google.protobuf.AbstractC4890h getComposerNameBytes();

        com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType getContentType();

        java.lang.String getCopyrightText();

        com.google.protobuf.AbstractC4890h getCopyrightTextBytes();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.C4908q.b getDescriptorForType();

        int getDiscNumber();

        double getDuration();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ java.lang.Object getField(com.google.protobuf.C4908q.g r1);

        double getFileSize();

        java.lang.String getGenreName();

        com.google.protobuf.AbstractC4890h getGenreNameBytes();

        /* synthetic */ java.lang.String getInitializationErrorString();

        boolean getIsCompilation();

        /* synthetic */ com.google.protobuf.C4908q.g getOneofFieldDescriptor(com.google.protobuf.C4908q.k r1);

        java.lang.String getPlaybackAuthorizationToken();

        com.google.protobuf.AbstractC4890h getPlaybackAuthorizationTokenBytes();

        /* synthetic */ java.lang.Object getRepeatedField(com.google.protobuf.C4908q.g r1, int r2);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.C4908q.g r1);

        long getStoreAdamID();

        java.lang.String getTitle();

        com.google.protobuf.AbstractC4890h getTitleBytes();

        int getTrackNumber();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.M0 getUnknownFields();

        int getYear();

        boolean hasAlbumArtistName();

        boolean hasAlbumDiscCount();

        boolean hasAlbumName();

        boolean hasAlbumTrackCount();

        boolean hasArtistName();

        boolean hasCloudID();

        boolean hasComposerName();

        boolean hasContentType();

        boolean hasCopyrightText();

        boolean hasDiscNumber();

        boolean hasDuration();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ boolean hasField(com.google.protobuf.C4908q.g r1);

        boolean hasFileSize();

        boolean hasGenreName();

        boolean hasIsCompilation();

        /* synthetic */ boolean hasOneof(com.google.protobuf.C4908q.k r1);

        boolean hasPlaybackAuthorizationToken();

        boolean hasStoreAdamID();

        boolean hasTitle();

        boolean hasTrackNumber();

        boolean hasYear();

        @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class StoreContentReference extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReferenceOrBuilder {
        private static final com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference DEFAULT_INSTANCE = null;

        @java.lang.Deprecated
        public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference> PARSER = null;
        public static final int STOREADAMID_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private byte memoizedIsInitialized;
        private long storeAdamID_;


        /* JADX INFO: compiled from: MusicApp */
        public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder> implements com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReferenceOrBuilder {
            private int bitField0_;
            private long storeAdamID_;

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

            private void buildPartial0(com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference r5) {
                    r4 = this;
                    int r0 = r4.bitField0_
                    r1 = 1
                    r0 = r0 & r1
                    if (r0 == 0) goto Lc
                    long r2 = r4.storeAdamID_
                    com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.c(r5, r2)
                    goto Ld
                Lc:
                    r1 = 0
                Ld:
                    int r4 = com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.a(r5)
                    r4 = r4 | r1
                    com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.b(r5, r4)
                    return
            }

            public static final com.google.protobuf.C4908q.b getDescriptor() {
                    com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_StoreContentReference_descriptor
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.addRepeatedField(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.addRepeatedField(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference build() {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r1 = r1.buildPartial()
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
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r0 = r0.build()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r0 = r0.build()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference buildPartial() {
                    r2 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference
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
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r0 = r0.buildPartial()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r0 = r0.buildPartial()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder clear() {
                    r2 = this;
                    super.clear()
                    r0 = 0
                    r2.bitField0_ = r0
                    r0 = 0
                    r2.storeAdamID_ = r0
                    return r2
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.clear()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.clear()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.clear()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.clear()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder clearField(com.google.protobuf.C4908q.g r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.clearField(r1)
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.clearField(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.clearField(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.clearOneof(r1)
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.clearOneof(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.clearOneof(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.clearOneof(r1)
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder clearStoreAdamID() {
                    r2 = this;
                    int r0 = r2.bitField0_
                    r0 = r0 & (-2)
                    r2.bitField0_ = r0
                    r0 = 0
                    r2.storeAdamID_ = r0
                    r2.onChanged()
                    return r2
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder clone() {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.clone()
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference getDefaultInstanceForType() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.getDefaultInstance()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r0 = r0.getDefaultInstanceForType()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r0 = r0.getDefaultInstanceForType()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public com.google.protobuf.C4908q.b getDescriptorForType() {
                    r0 = this;
                    com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_StoreContentReference_descriptor
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReferenceOrBuilder
            public long getStoreAdamID() {
                    r2 = this;
                    long r0 = r2.storeAdamID_
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReferenceOrBuilder
            public boolean hasStoreAdamID() {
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
                    com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_StoreContentReference_fieldAccessorTable
                    java.lang.Class<com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.class
                    java.lang.Class<com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder> r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder.class
                    r2.c(r0, r1)
                    return r2
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                    r0 = this;
                    r0 = 1
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder mergeFrom(com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference r3) {
                    r2 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.getDefaultInstance()
                    if (r3 != r0) goto L7
                    return r2
                L7:
                    boolean r0 = r3.hasStoreAdamID()
                    if (r0 == 0) goto L14
                    long r0 = r3.getStoreAdamID()
                    r2.setStoreAdamID(r0)
                L14:
                    com.google.protobuf.M0 r3 = r3.getUnknownFields()
                    r2.mergeUnknownFields(r3)
                    r2.onChanged()
                    return r2
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                    r1 = this;
                    boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference
                    if (r0 == 0) goto Lb
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r2 = (com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference) r2
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r1 = r1.mergeFrom(r2)
                    return r1
                Lb:
                    super.mergeFrom(r2)
                    return r1
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder mergeFrom(com.google.protobuf.AbstractC4892i r6, com.google.protobuf.C4919x r7) throws java.io.IOException {
                    r5 = this;
                    r7.getClass()
                    r0 = 0
                L4:
                    if (r0 != 0) goto L32
                    int r1 = r6.F()     // Catch: java.lang.Throwable -> L19 com.google.protobuf.L -> L1b
                    r2 = 1
                    if (r1 == 0) goto L17
                    r3 = 8
                    if (r1 == r3) goto L1d
                    boolean r1 = super.parseUnknownField(r6, r7, r1)     // Catch: java.lang.Throwable -> L19 com.google.protobuf.L -> L1b
                    if (r1 != 0) goto L4
                L17:
                    r0 = r2
                    goto L4
                L19:
                    r6 = move-exception
                    goto L2e
                L1b:
                    r6 = move-exception
                    goto L29
                L1d:
                    long r3 = r6.u()     // Catch: java.lang.Throwable -> L19 com.google.protobuf.L -> L1b
                    r5.storeAdamID_ = r3     // Catch: java.lang.Throwable -> L19 com.google.protobuf.L -> L1b
                    int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L19 com.google.protobuf.L -> L1b
                    r1 = r1 | r2
                    r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L19 com.google.protobuf.L -> L1b
                    goto L4
                L29:
                    java.io.IOException r6 = r6.i()     // Catch: java.lang.Throwable -> L19
                    throw r6     // Catch: java.lang.Throwable -> L19
                L2e:
                    r5.onChanged()
                    throw r6
                L32:
                    r5.onChanged()
                    return r5
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.mergeFrom(r1)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.mergeFrom(r1)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public final com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.mergeUnknownFields(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.mergeUnknownFields(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.mergeUnknownFields(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.setField(r1, r2)
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.setField(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.setField(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.I.b
            public com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                    return r0
            }

            @Override // com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder setStoreAdamID(long r1) {
                    r0 = this;
                    r0.storeAdamID_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 1
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = (com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.setUnknownFields(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.setUnknownFields(r1)
                    return r0
            }
        }

        static {
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference
                r0.<init>()
                com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.DEFAULT_INSTANCE = r0
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$1 r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$1
                r0.<init>()
                com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.PARSER = r0
                return
        }

        private StoreContentReference() {
                r2 = this;
                r2.<init>()
                r0 = 0
                r2.storeAdamID_ = r0
                r0 = -1
                r2.memoizedIsInitialized = r0
                return
        }

        public /* synthetic */ StoreContentReference(com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private StoreContentReference(com.google.protobuf.I.b<?> r3) {
                r2 = this;
                r2.<init>(r3)
                r0 = 0
                r2.storeAdamID_ = r0
                r3 = -1
                r2.memoizedIsInitialized = r3
                return
        }

        public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference r0) {
                int r0 = r0.bitField0_
                return r0
        }

        public static /* bridge */ /* synthetic */ void b(com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference r0, int r1) {
                r0.bitField0_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void c(com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference r0, long r1) {
                r0.storeAdamID_ = r1
                return
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference getDefaultInstance() {
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.DEFAULT_INSTANCE
                return r0
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_StoreContentReference_descriptor
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder newBuilder() {
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.DEFAULT_INSTANCE
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.toBuilder()
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder newBuilder(com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference r1) {
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.DEFAULT_INSTANCE
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.toBuilder()
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r1 = r0.mergeFrom(r1)
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.PARSER
                java.lang.Object r1 = r0.parseFrom(r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.PARSER
                java.lang.Object r1 = r0.parseFrom(r1, r2)
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference parseFrom(java.io.InputStream r1) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.PARSER
                java.lang.Object r1 = r0.parseFrom(r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.PARSER
                java.lang.Object r1 = r0.parseFrom(r1, r2)
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference parseFrom(byte[] r1) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.PARSER
                java.lang.Object r1 = r0.parseFrom(r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.PARSER
                java.lang.Object r1 = r0.parseFrom(r1, r2)
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference) r1
                return r1
        }

        public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference> parser() {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.PARSER
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a
        public boolean equals(java.lang.Object r7) {
                r6 = this;
                r0 = 1
                if (r7 != r6) goto L4
                return r0
            L4:
                boolean r1 = r7 instanceof com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference
                if (r1 != 0) goto Ld
                boolean r6 = super.equals(r7)
                return r6
            Ld:
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r7 = (com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference) r7
                boolean r1 = r6.hasStoreAdamID()
                boolean r2 = r7.hasStoreAdamID()
                r3 = 0
                if (r1 == r2) goto L1b
                return r3
            L1b:
                boolean r1 = r6.hasStoreAdamID()
                if (r1 == 0) goto L2e
                long r1 = r6.getStoreAdamID()
                long r4 = r7.getStoreAdamID()
                int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                if (r1 == 0) goto L2e
                return r3
            L2e:
                com.google.protobuf.M0 r6 = r6.getUnknownFields()
                com.google.protobuf.M0 r7 = r7.getUnknownFields()
                boolean r6 = r6.equals(r7)
                if (r6 != 0) goto L3d
                return r3
            L3d:
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.DEFAULT_INSTANCE
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference> getParserForType() {
                r0 = this;
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.PARSER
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
                if (r0 == 0) goto L13
                long r2 = r4.storeAdamID_
                int r0 = com.google.protobuf.AbstractC4896k.m(r1, r2)
                goto L14
            L13:
                r0 = 0
            L14:
                com.google.protobuf.M0 r1 = r4.getUnknownFields()
                int r1 = r1.getSerializedSize()
                int r1 = r1 + r0
                r4.memoizedSize = r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReferenceOrBuilder
        public long getStoreAdamID() {
                r2 = this;
                long r0 = r2.storeAdamID_
                return r0
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final com.google.protobuf.M0 getUnknownFields() {
                r0 = this;
                com.google.protobuf.M0 r0 = r0.unknownFields
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReferenceOrBuilder
        public boolean hasStoreAdamID() {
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
                boolean r1 = r4.hasStoreAdamID()
                if (r1 == 0) goto L27
                r1 = 37
                r2 = 1
                r3 = 53
                int r0 = H4.b.a(r0, r1, r2, r3)
                long r1 = r4.getStoreAdamID()
                int r1 = com.google.protobuf.K.c(r1)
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
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_StoreContentReference_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder> r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder.class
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
        public com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder newBuilderForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = newBuilder()
                return r0
        }

        @Override // com.google.protobuf.I
        public com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder newBuilderForType(com.google.protobuf.I.c r2) {
                r1 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r1 = new com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder
                r0 = 0
                r1.<init>(r2, r0)
                return r1
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.newBuilderForType()
                return r0
        }

        @Override // com.google.protobuf.I
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.newBuilderForType(r1)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.newBuilderForType()
                return r0
        }

        @Override // com.google.protobuf.I
        public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference
                r0.<init>()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.Builder toBuilder() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.DEFAULT_INSTANCE
                r1 = 0
                if (r2 != r0) goto Lb
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r2 = new com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder
                r2.<init>(r1)
                return r2
            Lb:
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder
                r0.<init>(r1)
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r2 = r0.mergeFrom(r2)
                return r2
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.toBuilder()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference$Builder r0 = r0.toBuilder()
                return r0
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public void writeTo(com.google.protobuf.AbstractC4896k r5) throws java.io.IOException {
                r4 = this;
                int r0 = r4.bitField0_
                r1 = 1
                r0 = r0 & r1
                if (r0 == 0) goto Lb
                long r2 = r4.storeAdamID_
                r5.T(r1, r2)
            Lb:
                com.google.protobuf.M0 r4 = r4.getUnknownFields()
                r4.writeTo(r5)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface StoreContentReferenceOrBuilder extends com.google.protobuf.InterfaceC4895j0 {
        /* synthetic */ java.util.List findInitializationErrors();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ java.util.Map getAllFields();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.C4908q.b getDescriptorForType();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ java.lang.Object getField(com.google.protobuf.C4908q.g r1);

        /* synthetic */ java.lang.String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.C4908q.g getOneofFieldDescriptor(com.google.protobuf.C4908q.k r1);

        /* synthetic */ java.lang.Object getRepeatedField(com.google.protobuf.C4908q.g r1, int r2);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.C4908q.g r1);

        long getStoreAdamID();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.M0 getUnknownFields();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ boolean hasField(com.google.protobuf.C4908q.g r1);

        /* synthetic */ boolean hasOneof(com.google.protobuf.C4908q.k r1);

        boolean hasStoreAdamID();

        @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    static {
            com.apple.android.music.remoteclient.generated.RadioContentReference r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference
            r0.<init>()
            com.apple.android.music.remoteclient.generated.RadioContentReference.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.RadioContentReference$1 r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.RadioContentReference.PARSER = r0
            return
    }

    private RadioContentReference() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.memoizedIsInitialized = r0
            return
    }

    public /* synthetic */ RadioContentReference(com.apple.android.music.remoteclient.generated.RadioContentReference.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private RadioContentReference(com.google.protobuf.I.b<?> r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = -1
            r0.memoizedIsInitialized = r1
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.RadioContentReference r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* synthetic */ boolean access$000() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* bridge */ /* synthetic */ void b(com.apple.android.music.remoteclient.generated.RadioContentReference r0, int r1) {
            r0.bitField0_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void c(com.apple.android.music.remoteclient.generated.RadioContentReference r0, com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference r1) {
            r0.libraryAlbumContentReference_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void d(com.apple.android.music.remoteclient.generated.RadioContentReference r0, com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference r1) {
            r0.libraryArtistContentReference_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void e(com.apple.android.music.remoteclient.generated.RadioContentReference r0, com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference r1) {
            r0.libraryItemContentReference_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void f(com.apple.android.music.remoteclient.generated.RadioContentReference r0, com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference r1) {
            r0.storeContentReference_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.RadioContentReference getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.RadioContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_descriptor
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.RadioContentReference.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.RadioContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.RadioContentReference.Builder newBuilder(com.apple.android.music.remoteclient.generated.RadioContentReference r1) {
            com.apple.android.music.remoteclient.generated.RadioContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RadioContentReference parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.RadioContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RadioContentReference parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.RadioContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RadioContentReference parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.RadioContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RadioContentReference parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.RadioContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RadioContentReference parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.RadioContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RadioContentReference parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.RadioContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RadioContentReference parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.RadioContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RadioContentReference parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.RadioContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RadioContentReference parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.RadioContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RadioContentReference parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.RadioContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RadioContentReference parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.RadioContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.RadioContentReference parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.RadioContentReference r1 = (com.apple.android.music.remoteclient.generated.RadioContentReference) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.RadioContentReference> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.RadioContentReference
            if (r1 != 0) goto Ld
            boolean r4 = super.equals(r5)
            return r4
        Ld:
            com.apple.android.music.remoteclient.generated.RadioContentReference r5 = (com.apple.android.music.remoteclient.generated.RadioContentReference) r5
            boolean r1 = r4.hasLibraryAlbumContentReference()
            boolean r2 = r5.hasLibraryAlbumContentReference()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r4.hasLibraryAlbumContentReference()
            if (r1 == 0) goto L30
            com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r1 = r4.getLibraryAlbumContentReference()
            com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r2 = r5.getLibraryAlbumContentReference()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L30
            return r3
        L30:
            boolean r1 = r4.hasLibraryArtistContentReference()
            boolean r2 = r5.hasLibraryArtistContentReference()
            if (r1 == r2) goto L3b
            return r3
        L3b:
            boolean r1 = r4.hasLibraryArtistContentReference()
            if (r1 == 0) goto L50
            com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r1 = r4.getLibraryArtistContentReference()
            com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r2 = r5.getLibraryArtistContentReference()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L50
            return r3
        L50:
            boolean r1 = r4.hasLibraryItemContentReference()
            boolean r2 = r5.hasLibraryItemContentReference()
            if (r1 == r2) goto L5b
            return r3
        L5b:
            boolean r1 = r4.hasLibraryItemContentReference()
            if (r1 == 0) goto L70
            com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r1 = r4.getLibraryItemContentReference()
            com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r2 = r5.getLibraryItemContentReference()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L70
            return r3
        L70:
            boolean r1 = r4.hasStoreContentReference()
            boolean r2 = r5.hasStoreContentReference()
            if (r1 == r2) goto L7b
            return r3
        L7b:
            boolean r1 = r4.hasStoreContentReference()
            if (r1 == 0) goto L90
            com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r1 = r4.getStoreContentReference()
            com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r2 = r5.getStoreContentReference()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L90
            return r3
        L90:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L9f
            return r3
        L9f:
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.RadioContentReference getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioContentReference r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioContentReference r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
    public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference getLibraryAlbumContentReference() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r0 = r0.libraryAlbumContentReference_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
    public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder getLibraryAlbumContentReferenceOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r0 = r0.libraryAlbumContentReference_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
    public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference getLibraryArtistContentReference() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r0 = r0.libraryArtistContentReference_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
    public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder getLibraryArtistContentReferenceOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r0 = r0.libraryArtistContentReference_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
    public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference getLibraryItemContentReference() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = r0.libraryItemContentReference_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
    public com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder getLibraryItemContentReferenceOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = r0.libraryItemContentReference_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.RadioContentReference> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RadioContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.PARSER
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
            if (r0 == 0) goto L15
            com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r0 = r4.getLibraryAlbumContentReference()
            int r0 = com.google.protobuf.AbstractC4896k.o(r1, r0)
            goto L16
        L15:
            r0 = 0
        L16:
            int r1 = r4.bitField0_
            r2 = 2
            r1 = r1 & r2
            if (r1 == 0) goto L25
            com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r1 = r4.getLibraryArtistContentReference()
            int r1 = com.google.protobuf.AbstractC4896k.o(r2, r1)
            int r0 = r0 + r1
        L25:
            int r1 = r4.bitField0_
            r2 = 4
            r1 = r1 & r2
            if (r1 == 0) goto L35
            r1 = 3
            com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r3 = r4.getLibraryItemContentReference()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r3)
            int r0 = r0 + r1
        L35:
            int r1 = r4.bitField0_
            r1 = r1 & 8
            if (r1 == 0) goto L44
            com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r1 = r4.getStoreContentReference()
            int r1 = com.google.protobuf.AbstractC4896k.o(r2, r1)
            int r0 = r0 + r1
        L44:
            com.google.protobuf.M0 r1 = r4.getUnknownFields()
            int r1 = r1.getSerializedSize()
            int r1 = r1 + r0
            r4.memoizedSize = r1
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
    public com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference getStoreContentReference() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r0 = r0.storeContentReference_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
    public com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReferenceOrBuilder getStoreContentReferenceOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r0 = r0.storeContentReference_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
    public boolean hasLibraryAlbumContentReference() {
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

    @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
    public boolean hasLibraryArtistContentReference() {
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

    @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
    public boolean hasLibraryItemContentReference() {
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

    @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
    public boolean hasStoreContentReference() {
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
            boolean r1 = r4.hasLibraryAlbumContentReference()
            r2 = 53
            if (r1 == 0) goto L27
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r1 = r4.getLibraryAlbumContentReference()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L27:
            boolean r1 = r4.hasLibraryArtistContentReference()
            if (r1 == 0) goto L3d
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r1 = r4.getLibraryArtistContentReference()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L3d:
            boolean r1 = r4.hasLibraryItemContentReference()
            if (r1 == 0) goto L53
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r1 = r4.getLibraryItemContentReference()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L53:
            boolean r1 = r4.hasStoreContentReference()
            if (r1 == 0) goto L69
            r1 = 37
            r3 = 4
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r1 = r4.getStoreContentReference()
            int r1 = r1.hashCode()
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.RadioContentReference> r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.RadioContentReference$Builder> r1 = com.apple.android.music.remoteclient.generated.RadioContentReference.Builder.class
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
    public com.apple.android.music.remoteclient.generated.RadioContentReference.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.RadioContentReference.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r1 = new com.apple.android.music.remoteclient.generated.RadioContentReference$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioContentReference r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.RadioContentReference.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.RadioContentReference r0 = com.apple.android.music.remoteclient.generated.RadioContentReference.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r2 = new com.apple.android.music.remoteclient.generated.RadioContentReference$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = new com.apple.android.music.remoteclient.generated.RadioContentReference$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.RadioContentReference$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r4) throws java.io.IOException {
            r3 = this;
            int r0 = r3.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Ld
            com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryAlbumContentReference r0 = r3.getLibraryAlbumContentReference()
            r4.J(r1, r0)
        Ld:
            int r0 = r3.bitField0_
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L1a
            com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryArtistContentReference r0 = r3.getLibraryArtistContentReference()
            r4.J(r1, r0)
        L1a:
            int r0 = r3.bitField0_
            r1 = 4
            r0 = r0 & r1
            if (r0 == 0) goto L28
            r0 = 3
            com.apple.android.music.remoteclient.generated.RadioContentReference$LibraryItemContentReference r2 = r3.getLibraryItemContentReference()
            r4.J(r0, r2)
        L28:
            int r0 = r3.bitField0_
            r0 = r0 & 8
            if (r0 == 0) goto L35
            com.apple.android.music.remoteclient.generated.RadioContentReference$StoreContentReference r0 = r3.getStoreContentReference()
            r4.J(r1, r0)
        L35:
            com.google.protobuf.M0 r3 = r3.getUnknownFields()
            r3.writeTo(r4)
            return
    }
}
