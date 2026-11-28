package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Tracklist extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.TracklistOrBuilder {
    public static final int ACCOUNTINFO_FIELD_NUMBER = 1;
    public static final int CONTAINER_FIELD_NUMBER = 2;
    private static final com.apple.android.music.remoteclient.generated.Tracklist DEFAULT_INSTANCE = null;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.Tracklist> PARSER = null;
    public static final int SHUFFLEMODE_FIELD_NUMBER = 4;
    public static final int STARTINGITEMINDEXPATH_FIELD_NUMBER = 3;
    private static final long serialVersionUID = 0;
    private java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> accountInfo_;
    private int bitField0_;
    private java.util.List<com.apple.android.music.remoteclient.generated.Container> container_;
    private byte memoizedIsInitialized;
    private int shuffleMode_;
    private com.apple.android.music.remoteclient.generated.Tracklist.IndexPath startingItemIndexPath_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.Tracklist.Builder> implements com.apple.android.music.remoteclient.generated.TracklistOrBuilder {
        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo.Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> accountInfoBuilder_;
        private java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> accountInfo_;
        private int bitField0_;
        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Container, com.apple.android.music.remoteclient.generated.Container.Builder, com.apple.android.music.remoteclient.generated.ContainerOrBuilder> containerBuilder_;
        private java.util.List<com.apple.android.music.remoteclient.generated.Container> container_;
        private int shuffleMode_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.Tracklist.IndexPath, com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder, com.apple.android.music.remoteclient.generated.Tracklist.IndexPathOrBuilder> startingItemIndexPathBuilder_;
        private com.apple.android.music.remoteclient.generated.Tracklist.IndexPath startingItemIndexPath_;

        private Builder() {
                r1 = this;
                r1.<init>()
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.accountInfo_ = r0
                r1.container_ = r0
                r0 = 0
                r1.shuffleMode_ = r0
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
                java.util.List r1 = java.util.Collections.EMPTY_LIST
                r0.accountInfo_ = r1
                r0.container_ = r1
                r1 = 0
                r0.shuffleMode_ = r1
                r0.maybeForceBuilderInitialization()
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.Tracklist r3) {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = r0 & 4
                if (r1 == 0) goto L18
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.Tracklist$IndexPath, com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder, com.apple.android.music.remoteclient.generated.Tracklist$IndexPathOrBuilder> r1 = r2.startingItemIndexPathBuilder_
                if (r1 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r1 = r2.startingItemIndexPath_
                goto L13
            Ld:
                com.google.protobuf.a r1 = r1.b()
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r1 = (com.apple.android.music.remoteclient.generated.Tracklist.IndexPath) r1
            L13:
                com.apple.android.music.remoteclient.generated.Tracklist.h(r3, r1)
                r1 = 1
                goto L19
            L18:
                r1 = 0
            L19:
                r0 = r0 & 8
                if (r0 == 0) goto L24
                int r2 = r2.shuffleMode_
                com.apple.android.music.remoteclient.generated.Tracklist.g(r3, r2)
                r1 = r1 | 2
            L24:
                int r2 = com.apple.android.music.remoteclient.generated.Tracklist.b(r3)
                r2 = r2 | r1
                com.apple.android.music.remoteclient.generated.Tracklist.e(r3, r2)
                return
        }

        private void buildPartialRepeatedFields(com.apple.android.music.remoteclient.generated.Tracklist r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r0 = r1.accountInfoBuilder_
                if (r0 != 0) goto L1e
                int r0 = r1.bitField0_
                r0 = r0 & 1
                if (r0 == 0) goto L18
                java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = r1.accountInfo_
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                r1.accountInfo_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
            L18:
                java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = r1.accountInfo_
                com.apple.android.music.remoteclient.generated.Tracklist.d(r2, r0)
                goto L25
            L1e:
                java.util.List r0 = r0.g()
                com.apple.android.music.remoteclient.generated.Tracklist.d(r2, r0)
            L25:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Container, com.apple.android.music.remoteclient.generated.Container$Builder, com.apple.android.music.remoteclient.generated.ContainerOrBuilder> r0 = r1.containerBuilder_
                if (r0 != 0) goto L43
                int r0 = r1.bitField0_
                r0 = r0 & 2
                if (r0 == 0) goto L3d
                java.util.List<com.apple.android.music.remoteclient.generated.Container> r0 = r1.container_
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                r1.container_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
            L3d:
                java.util.List<com.apple.android.music.remoteclient.generated.Container> r1 = r1.container_
                com.apple.android.music.remoteclient.generated.Tracklist.f(r2, r1)
                return
            L43:
                java.util.List r1 = r0.g()
                com.apple.android.music.remoteclient.generated.Tracklist.f(r2, r1)
                return
        }

        private void ensureAccountInfoIsMutable() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & 1
                if (r0 != 0) goto L15
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> r1 = r2.accountInfo_
                r0.<init>(r1)
                r2.accountInfo_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 1
                r2.bitField0_ = r0
            L15:
                return
        }

        private void ensureContainerIsMutable() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & 2
                if (r0 != 0) goto L15
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<com.apple.android.music.remoteclient.generated.Container> r1 = r2.container_
                r0.<init>(r1)
                r2.container_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 2
                r2.bitField0_ = r0
            L15:
                return
        }

        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo.Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> getAccountInfoFieldBuilder() {
                r5 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r0 = r5.accountInfoBuilder_
                if (r0 != 0) goto L20
                com.google.protobuf.z0 r0 = new com.google.protobuf.z0
                java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> r1 = r5.accountInfo_
                int r2 = r5.bitField0_
                r3 = 1
                r2 = r2 & r3
                if (r2 == 0) goto Lf
                goto L10
            Lf:
                r3 = 0
            L10:
                com.google.protobuf.I$c r2 = r5.getParentForChildren()
                boolean r4 = r5.isClean()
                r0.<init>(r1, r3, r2, r4)
                r5.accountInfoBuilder_ = r0
                r0 = 0
                r5.accountInfo_ = r0
            L20:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r5 = r5.accountInfoBuilder_
                return r5
        }

        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Container, com.apple.android.music.remoteclient.generated.Container.Builder, com.apple.android.music.remoteclient.generated.ContainerOrBuilder> getContainerFieldBuilder() {
                r5 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Container, com.apple.android.music.remoteclient.generated.Container$Builder, com.apple.android.music.remoteclient.generated.ContainerOrBuilder> r0 = r5.containerBuilder_
                if (r0 != 0) goto L21
                com.google.protobuf.z0 r0 = new com.google.protobuf.z0
                java.util.List<com.apple.android.music.remoteclient.generated.Container> r1 = r5.container_
                int r2 = r5.bitField0_
                r2 = r2 & 2
                if (r2 == 0) goto L10
                r2 = 1
                goto L11
            L10:
                r2 = 0
            L11:
                com.google.protobuf.I$c r3 = r5.getParentForChildren()
                boolean r4 = r5.isClean()
                r0.<init>(r1, r2, r3, r4)
                r5.containerBuilder_ = r0
                r0 = 0
                r5.container_ = r0
            L21:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Container, com.apple.android.music.remoteclient.generated.Container$Builder, com.apple.android.music.remoteclient.generated.ContainerOrBuilder> r5 = r5.containerBuilder_
                return r5
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_Tracklist_descriptor
                return r0
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.Tracklist.IndexPath, com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder, com.apple.android.music.remoteclient.generated.Tracklist.IndexPathOrBuilder> getStartingItemIndexPathFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.Tracklist$IndexPath, com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder, com.apple.android.music.remoteclient.generated.Tracklist$IndexPathOrBuilder> r0 = r4.startingItemIndexPathBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r1 = r4.getStartingItemIndexPath()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.startingItemIndexPathBuilder_ = r0
                r0 = 0
                r4.startingItemIndexPath_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.Tracklist$IndexPath, com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder, com.apple.android.music.remoteclient.generated.Tracklist$IndexPathOrBuilder> r4 = r4.startingItemIndexPathBuilder_
                return r4
        }

        private void maybeForceBuilderInitialization() {
                r1 = this;
                boolean r0 = com.apple.android.music.remoteclient.generated.Tracklist.access$000()
                if (r0 == 0) goto Lf
                r1.getAccountInfoFieldBuilder()
                r1.getContainerFieldBuilder()
                r1.getStartingItemIndexPathFieldBuilder()
            Lf:
                return
        }

        public com.apple.android.music.remoteclient.generated.Tracklist.Builder addAccountInfo(int r2, com.apple.android.music.remoteclient.generated.DelegateInfo.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r0 = r1.accountInfoBuilder_
                if (r0 != 0) goto L14
                r1.ensureAccountInfoIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = r1.accountInfo_
                com.apple.android.music.remoteclient.generated.DelegateInfo r3 = r3.build()
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.DelegateInfo r3 = r3.build()
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Tracklist.Builder addAccountInfo(int r2, com.apple.android.music.remoteclient.generated.DelegateInfo r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r0 = r1.accountInfoBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureAccountInfoIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = r1.accountInfo_
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Tracklist.Builder addAccountInfo(com.apple.android.music.remoteclient.generated.DelegateInfo.Builder r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r0 = r1.accountInfoBuilder_
                if (r0 != 0) goto L14
                r1.ensureAccountInfoIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = r1.accountInfo_
                com.apple.android.music.remoteclient.generated.DelegateInfo r2 = r2.build()
                r0.add(r2)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.DelegateInfo r2 = r2.build()
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Tracklist.Builder addAccountInfo(com.apple.android.music.remoteclient.generated.DelegateInfo r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r0 = r1.accountInfoBuilder_
                if (r0 != 0) goto L13
                r2.getClass()
                r1.ensureAccountInfoIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = r1.accountInfo_
                r0.add(r2)
                r1.onChanged()
                return r1
            L13:
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder addAccountInfoBuilder() {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getAccountInfoFieldBuilder()
                com.apple.android.music.remoteclient.generated.DelegateInfo r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.d(r0)
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r1 = (com.apple.android.music.remoteclient.generated.DelegateInfo.Builder) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder addAccountInfoBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getAccountInfoFieldBuilder()
                com.apple.android.music.remoteclient.generated.DelegateInfo r0 = com.apple.android.music.remoteclient.generated.DelegateInfo.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.c(r2, r0)
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r1 = (com.apple.android.music.remoteclient.generated.DelegateInfo.Builder) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Tracklist.Builder addAllAccountInfo(java.lang.Iterable<? extends com.apple.android.music.remoteclient.generated.DelegateInfo> r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r0 = r1.accountInfoBuilder_
                if (r0 != 0) goto L10
                r1.ensureAccountInfoIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = r1.accountInfo_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
            L10:
                r0.b(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Tracklist.Builder addAllContainer(java.lang.Iterable<? extends com.apple.android.music.remoteclient.generated.Container> r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Container, com.apple.android.music.remoteclient.generated.Container$Builder, com.apple.android.music.remoteclient.generated.ContainerOrBuilder> r0 = r1.containerBuilder_
                if (r0 != 0) goto L10
                r1.ensureContainerIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.Container> r0 = r1.container_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
            L10:
                r0.b(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Tracklist.Builder addContainer(int r2, com.apple.android.music.remoteclient.generated.Container.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Container, com.apple.android.music.remoteclient.generated.Container$Builder, com.apple.android.music.remoteclient.generated.ContainerOrBuilder> r0 = r1.containerBuilder_
                if (r0 != 0) goto L14
                r1.ensureContainerIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.Container> r0 = r1.container_
                com.apple.android.music.remoteclient.generated.Container r3 = r3.build()
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.Container r3 = r3.build()
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Tracklist.Builder addContainer(int r2, com.apple.android.music.remoteclient.generated.Container r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Container, com.apple.android.music.remoteclient.generated.Container$Builder, com.apple.android.music.remoteclient.generated.ContainerOrBuilder> r0 = r1.containerBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureContainerIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.Container> r0 = r1.container_
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Tracklist.Builder addContainer(com.apple.android.music.remoteclient.generated.Container.Builder r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Container, com.apple.android.music.remoteclient.generated.Container$Builder, com.apple.android.music.remoteclient.generated.ContainerOrBuilder> r0 = r1.containerBuilder_
                if (r0 != 0) goto L14
                r1.ensureContainerIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.Container> r0 = r1.container_
                com.apple.android.music.remoteclient.generated.Container r2 = r2.build()
                r0.add(r2)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.Container r2 = r2.build()
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Tracklist.Builder addContainer(com.apple.android.music.remoteclient.generated.Container r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Container, com.apple.android.music.remoteclient.generated.Container$Builder, com.apple.android.music.remoteclient.generated.ContainerOrBuilder> r0 = r1.containerBuilder_
                if (r0 != 0) goto L13
                r2.getClass()
                r1.ensureContainerIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.Container> r0 = r1.container_
                r0.add(r2)
                r1.onChanged()
                return r1
            L13:
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Container.Builder addContainerBuilder() {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getContainerFieldBuilder()
                com.apple.android.music.remoteclient.generated.Container r0 = com.apple.android.music.remoteclient.generated.Container.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.d(r0)
                com.apple.android.music.remoteclient.generated.Container$Builder r1 = (com.apple.android.music.remoteclient.generated.Container.Builder) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Container.Builder addContainerBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getContainerFieldBuilder()
                com.apple.android.music.remoteclient.generated.Container r0 = com.apple.android.music.remoteclient.generated.Container.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.c(r2, r0)
                com.apple.android.music.remoteclient.generated.Container$Builder r1 = (com.apple.android.music.remoteclient.generated.Container.Builder) r1
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.Tracklist.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = (com.apple.android.music.remoteclient.generated.Tracklist.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.Tracklist build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.Tracklist r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.Tracklist r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.Tracklist buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.Tracklist r0 = new com.apple.android.music.remoteclient.generated.Tracklist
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
                com.apple.android.music.remoteclient.generated.Tracklist r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.Tracklist.Builder clear() {
                r3 = this;
                super.clear()
                r0 = 0
                r3.bitField0_ = r0
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r1 = r3.accountInfoBuilder_
                r2 = 0
                if (r1 != 0) goto L10
                java.util.List r1 = java.util.Collections.EMPTY_LIST
                r3.accountInfo_ = r1
                goto L15
            L10:
                r3.accountInfo_ = r2
                r1.h()
            L15:
                int r1 = r3.bitField0_
                r1 = r1 & (-2)
                r3.bitField0_ = r1
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Container, com.apple.android.music.remoteclient.generated.Container$Builder, com.apple.android.music.remoteclient.generated.ContainerOrBuilder> r1 = r3.containerBuilder_
                if (r1 != 0) goto L24
                java.util.List r1 = java.util.Collections.EMPTY_LIST
                r3.container_ = r1
                goto L29
            L24:
                r3.container_ = r2
                r1.h()
            L29:
                int r1 = r3.bitField0_
                r1 = r1 & (-3)
                r3.bitField0_ = r1
                r3.startingItemIndexPath_ = r2
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.Tracklist$IndexPath, com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder, com.apple.android.music.remoteclient.generated.Tracklist$IndexPathOrBuilder> r1 = r3.startingItemIndexPathBuilder_
                if (r1 == 0) goto L39
                r1.f55632a = r2
                r3.startingItemIndexPathBuilder_ = r2
            L39:
                r3.shuffleMode_ = r0
                return r3
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.Tracklist.Builder clearAccountInfo() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r0 = r1.accountInfoBuilder_
                if (r0 != 0) goto L12
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.accountInfo_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
            L12:
                r0.h()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Tracklist.Builder clearContainer() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Container, com.apple.android.music.remoteclient.generated.Container$Builder, com.apple.android.music.remoteclient.generated.ContainerOrBuilder> r0 = r1.containerBuilder_
                if (r0 != 0) goto L12
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.container_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
            L12:
                r0.h()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.Tracklist.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = (com.apple.android.music.remoteclient.generated.Tracklist.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.Tracklist.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = (com.apple.android.music.remoteclient.generated.Tracklist.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.Tracklist.Builder clearShuffleMode() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-9)
                r1.bitField0_ = r0
                r0 = 0
                r1.shuffleMode_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Tracklist.Builder clearStartingItemIndexPath() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-5)
                r2.bitField0_ = r0
                r0 = 0
                r2.startingItemIndexPath_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.Tracklist$IndexPath, com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder, com.apple.android.music.remoteclient.generated.Tracklist$IndexPathOrBuilder> r1 = r2.startingItemIndexPathBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.startingItemIndexPathBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.Tracklist.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = (com.apple.android.music.remoteclient.generated.Tracklist.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public com.apple.android.music.remoteclient.generated.DelegateInfo getAccountInfo(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r0 = r1.accountInfoBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> r1 = r1.accountInfo_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.DelegateInfo r1 = (com.apple.android.music.remoteclient.generated.DelegateInfo) r1
                return r1
            Ld:
                r1 = 0
                com.google.protobuf.a r1 = r0.m(r2, r1)
                com.apple.android.music.remoteclient.generated.DelegateInfo r1 = (com.apple.android.music.remoteclient.generated.DelegateInfo) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DelegateInfo.Builder getAccountInfoBuilder(int r1) {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getAccountInfoFieldBuilder()
                com.google.protobuf.a$a r0 = r0.k(r1)
                com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r0 = (com.apple.android.music.remoteclient.generated.DelegateInfo.Builder) r0
                return r0
        }

        public java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo.Builder> getAccountInfoBuilderList() {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getAccountInfoFieldBuilder()
                com.google.protobuf.z0$a r0 = r0.l()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public int getAccountInfoCount() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r0 = r1.accountInfoBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> r1 = r1.accountInfo_
                int r1 = r1.size()
                return r1
            Lb:
                java.util.List<MType extends com.google.protobuf.a> r1 = r0.f56488b
                int r1 = r1.size()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> getAccountInfoList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r0 = r1.accountInfoBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> r1 = r1.accountInfo_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
            Lb:
                com.google.protobuf.z0$b r1 = r0.n()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder getAccountInfoOrBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r0 = r1.accountInfoBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> r1 = r1.accountInfo_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder r1 = (com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder) r1
                return r1
            Ld:
                com.google.protobuf.j0 r1 = r0.o(r2)
                com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder r1 = (com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public java.util.List<? extends com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> getAccountInfoOrBuilderList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r0 = r1.accountInfoBuilder_
                if (r0 == 0) goto L9
                com.google.protobuf.z0$c r1 = r0.p()
                return r1
            L9:
                java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> r1 = r1.accountInfo_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public com.apple.android.music.remoteclient.generated.Container getContainer(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Container, com.apple.android.music.remoteclient.generated.Container$Builder, com.apple.android.music.remoteclient.generated.ContainerOrBuilder> r0 = r1.containerBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.Container> r1 = r1.container_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.Container r1 = (com.apple.android.music.remoteclient.generated.Container) r1
                return r1
            Ld:
                r1 = 0
                com.google.protobuf.a r1 = r0.m(r2, r1)
                com.apple.android.music.remoteclient.generated.Container r1 = (com.apple.android.music.remoteclient.generated.Container) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Container.Builder getContainerBuilder(int r1) {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getContainerFieldBuilder()
                com.google.protobuf.a$a r0 = r0.k(r1)
                com.apple.android.music.remoteclient.generated.Container$Builder r0 = (com.apple.android.music.remoteclient.generated.Container.Builder) r0
                return r0
        }

        public java.util.List<com.apple.android.music.remoteclient.generated.Container.Builder> getContainerBuilderList() {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getContainerFieldBuilder()
                com.google.protobuf.z0$a r0 = r0.l()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public int getContainerCount() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Container, com.apple.android.music.remoteclient.generated.Container$Builder, com.apple.android.music.remoteclient.generated.ContainerOrBuilder> r0 = r1.containerBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.Container> r1 = r1.container_
                int r1 = r1.size()
                return r1
            Lb:
                java.util.List<MType extends com.google.protobuf.a> r1 = r0.f56488b
                int r1 = r1.size()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public java.util.List<com.apple.android.music.remoteclient.generated.Container> getContainerList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Container, com.apple.android.music.remoteclient.generated.Container$Builder, com.apple.android.music.remoteclient.generated.ContainerOrBuilder> r0 = r1.containerBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.Container> r1 = r1.container_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
            Lb:
                com.google.protobuf.z0$b r1 = r0.n()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public com.apple.android.music.remoteclient.generated.ContainerOrBuilder getContainerOrBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Container, com.apple.android.music.remoteclient.generated.Container$Builder, com.apple.android.music.remoteclient.generated.ContainerOrBuilder> r0 = r1.containerBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.Container> r1 = r1.container_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.ContainerOrBuilder r1 = (com.apple.android.music.remoteclient.generated.ContainerOrBuilder) r1
                return r1
            Ld:
                com.google.protobuf.j0 r1 = r0.o(r2)
                com.apple.android.music.remoteclient.generated.ContainerOrBuilder r1 = (com.apple.android.music.remoteclient.generated.ContainerOrBuilder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public java.util.List<? extends com.apple.android.music.remoteclient.generated.ContainerOrBuilder> getContainerOrBuilderList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Container, com.apple.android.music.remoteclient.generated.Container$Builder, com.apple.android.music.remoteclient.generated.ContainerOrBuilder> r0 = r1.containerBuilder_
                if (r0 == 0) goto L9
                com.google.protobuf.z0$c r1 = r0.p()
                return r1
            L9:
                java.util.List<com.apple.android.music.remoteclient.generated.Container> r1 = r1.container_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.Tracklist getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist r0 = com.apple.android.music.remoteclient.generated.Tracklist.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_Tracklist_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode getShuffleMode() {
                r0 = this;
                int r0 = r0.shuffleMode_
                com.apple.android.music.remoteclient.generated.Tracklist$ShuffleMode r0 = com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.Tracklist$ShuffleMode r0 = com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode.NONE
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public com.apple.android.music.remoteclient.generated.Tracklist.IndexPath getStartingItemIndexPath() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.Tracklist$IndexPath, com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder, com.apple.android.music.remoteclient.generated.Tracklist$IndexPathOrBuilder> r0 = r1.startingItemIndexPathBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r1 = r1.startingItemIndexPath_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r1 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r1 = (com.apple.android.music.remoteclient.generated.Tracklist.IndexPath) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder getStartingItemIndexPathBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 4
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getStartingItemIndexPathFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r1 = (com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public com.apple.android.music.remoteclient.generated.Tracklist.IndexPathOrBuilder getStartingItemIndexPathOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.Tracklist$IndexPath, com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder, com.apple.android.music.remoteclient.generated.Tracklist$IndexPathOrBuilder> r0 = r1.startingItemIndexPathBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPathOrBuilder r1 = (com.apple.android.music.remoteclient.generated.Tracklist.IndexPathOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r1 = r1.startingItemIndexPath_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r1 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public boolean hasShuffleMode() {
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

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public boolean hasStartingItemIndexPath() {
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
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_Tracklist_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.Tracklist> r0 = com.apple.android.music.remoteclient.generated.Tracklist.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.Tracklist$Builder> r1 = com.apple.android.music.remoteclient.generated.Tracklist.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.Tracklist.Builder mergeFrom(com.apple.android.music.remoteclient.generated.Tracklist r4) {
                r3 = this;
                com.apple.android.music.remoteclient.generated.Tracklist r0 = com.apple.android.music.remoteclient.generated.Tracklist.getDefaultInstance()
                if (r4 != r0) goto L7
                return r3
            L7:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r0 = r3.accountInfoBuilder_
                r1 = 0
                if (r0 != 0) goto L3b
                java.util.List r0 = com.apple.android.music.remoteclient.generated.Tracklist.a(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L79
                java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = r3.accountInfo_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L2b
                java.util.List r0 = com.apple.android.music.remoteclient.generated.Tracklist.a(r4)
                r3.accountInfo_ = r0
                int r0 = r3.bitField0_
                r0 = r0 & (-2)
                r3.bitField0_ = r0
                goto L37
            L2b:
                r3.ensureAccountInfoIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = r3.accountInfo_
                java.util.List r2 = com.apple.android.music.remoteclient.generated.Tracklist.a(r4)
                r0.addAll(r2)
            L37:
                r3.onChanged()
                goto L79
            L3b:
                java.util.List r0 = com.apple.android.music.remoteclient.generated.Tracklist.a(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L79
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r0 = r3.accountInfoBuilder_
                java.util.List<MType extends com.google.protobuf.a> r0 = r0.f56488b
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L70
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r0 = r3.accountInfoBuilder_
                r0.f56487a = r1
                r3.accountInfoBuilder_ = r1
                java.util.List r0 = com.apple.android.music.remoteclient.generated.Tracklist.a(r4)
                r3.accountInfo_ = r0
                int r0 = r3.bitField0_
                r0 = r0 & (-2)
                r3.bitField0_ = r0
                boolean r0 = com.apple.android.music.remoteclient.generated.Tracklist.access$100()
                if (r0 == 0) goto L6c
                com.google.protobuf.z0 r0 = r3.getAccountInfoFieldBuilder()
                goto L6d
            L6c:
                r0 = r1
            L6d:
                r3.accountInfoBuilder_ = r0
                goto L79
            L70:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r0 = r3.accountInfoBuilder_
                java.util.List r2 = com.apple.android.music.remoteclient.generated.Tracklist.a(r4)
                r0.b(r2)
            L79:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Container, com.apple.android.music.remoteclient.generated.Container$Builder, com.apple.android.music.remoteclient.generated.ContainerOrBuilder> r0 = r3.containerBuilder_
                if (r0 != 0) goto Lac
                java.util.List r0 = com.apple.android.music.remoteclient.generated.Tracklist.c(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto Le8
                java.util.List<com.apple.android.music.remoteclient.generated.Container> r0 = r3.container_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L9c
                java.util.List r0 = com.apple.android.music.remoteclient.generated.Tracklist.c(r4)
                r3.container_ = r0
                int r0 = r3.bitField0_
                r0 = r0 & (-3)
                r3.bitField0_ = r0
                goto La8
            L9c:
                r3.ensureContainerIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.Container> r0 = r3.container_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.Tracklist.c(r4)
                r0.addAll(r1)
            La8:
                r3.onChanged()
                goto Le8
            Lac:
                java.util.List r0 = com.apple.android.music.remoteclient.generated.Tracklist.c(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto Le8
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Container, com.apple.android.music.remoteclient.generated.Container$Builder, com.apple.android.music.remoteclient.generated.ContainerOrBuilder> r0 = r3.containerBuilder_
                java.util.List<MType extends com.google.protobuf.a> r0 = r0.f56488b
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto Ldf
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Container, com.apple.android.music.remoteclient.generated.Container$Builder, com.apple.android.music.remoteclient.generated.ContainerOrBuilder> r0 = r3.containerBuilder_
                r0.f56487a = r1
                r3.containerBuilder_ = r1
                java.util.List r0 = com.apple.android.music.remoteclient.generated.Tracklist.c(r4)
                r3.container_ = r0
                int r0 = r3.bitField0_
                r0 = r0 & (-3)
                r3.bitField0_ = r0
                boolean r0 = com.apple.android.music.remoteclient.generated.Tracklist.access$200()
                if (r0 == 0) goto Ldc
                com.google.protobuf.z0 r1 = r3.getContainerFieldBuilder()
            Ldc:
                r3.containerBuilder_ = r1
                goto Le8
            Ldf:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Container, com.apple.android.music.remoteclient.generated.Container$Builder, com.apple.android.music.remoteclient.generated.ContainerOrBuilder> r0 = r3.containerBuilder_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.Tracklist.c(r4)
                r0.b(r1)
            Le8:
                boolean r0 = r4.hasStartingItemIndexPath()
                if (r0 == 0) goto Lf5
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r0 = r4.getStartingItemIndexPath()
                r3.mergeStartingItemIndexPath(r0)
            Lf5:
                boolean r0 = r4.hasShuffleMode()
                if (r0 == 0) goto L102
                com.apple.android.music.remoteclient.generated.Tracklist$ShuffleMode r0 = r4.getShuffleMode()
                r3.setShuffleMode(r0)
            L102:
                com.google.protobuf.M0 r4 = r4.getUnknownFields()
                r3.mergeUnknownFields(r4)
                r3.onChanged()
                return r3
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.Tracklist.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.Tracklist
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.Tracklist r2 = (com.apple.android.music.remoteclient.generated.Tracklist) r2
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.Tracklist.Builder mergeFrom(com.google.protobuf.AbstractC4892i r6, com.google.protobuf.C4919x r7) throws java.io.IOException {
                r5 = this;
                r7.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto L8d
                int r1 = r6.F()     // Catch: java.lang.Throwable -> L26 com.google.protobuf.L -> L28
                r2 = 1
                if (r1 == 0) goto L24
                r3 = 10
                if (r1 == r3) goto L6b
                r3 = 18
                if (r1 == r3) goto L52
                r3 = 26
                r4 = 4
                if (r1 == r3) goto L41
                r3 = 32
                if (r1 == r3) goto L2a
                boolean r1 = super.parseUnknownField(r6, r7, r1)     // Catch: java.lang.Throwable -> L26 com.google.protobuf.L -> L28
                if (r1 != 0) goto L4
            L24:
                r0 = r2
                goto L4
            L26:
                r6 = move-exception
                goto L89
            L28:
                r6 = move-exception
                goto L84
            L2a:
                int r1 = r6.o()     // Catch: java.lang.Throwable -> L26 com.google.protobuf.L -> L28
                com.apple.android.music.remoteclient.generated.Tracklist$ShuffleMode r2 = com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode.forNumber(r1)     // Catch: java.lang.Throwable -> L26 com.google.protobuf.L -> L28
                if (r2 != 0) goto L38
                r5.mergeUnknownVarintField(r4, r1)     // Catch: java.lang.Throwable -> L26 com.google.protobuf.L -> L28
                goto L4
            L38:
                r5.shuffleMode_ = r1     // Catch: java.lang.Throwable -> L26 com.google.protobuf.L -> L28
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L26 com.google.protobuf.L -> L28
                r1 = r1 | 8
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L26 com.google.protobuf.L -> L28
                goto L4
            L41:
                com.google.protobuf.C0 r1 = r5.getStartingItemIndexPathFieldBuilder()     // Catch: java.lang.Throwable -> L26 com.google.protobuf.L -> L28
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L26 com.google.protobuf.L -> L28
                r6.w(r1, r7)     // Catch: java.lang.Throwable -> L26 com.google.protobuf.L -> L28
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L26 com.google.protobuf.L -> L28
                r1 = r1 | r4
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L26 com.google.protobuf.L -> L28
                goto L4
            L52:
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Container> r1 = com.apple.android.music.remoteclient.generated.Container.PARSER     // Catch: java.lang.Throwable -> L26 com.google.protobuf.L -> L28
                com.google.protobuf.g0 r1 = r6.v(r1, r7)     // Catch: java.lang.Throwable -> L26 com.google.protobuf.L -> L28
                com.apple.android.music.remoteclient.generated.Container r1 = (com.apple.android.music.remoteclient.generated.Container) r1     // Catch: java.lang.Throwable -> L26 com.google.protobuf.L -> L28
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Container, com.apple.android.music.remoteclient.generated.Container$Builder, com.apple.android.music.remoteclient.generated.ContainerOrBuilder> r2 = r5.containerBuilder_     // Catch: java.lang.Throwable -> L26 com.google.protobuf.L -> L28
                if (r2 != 0) goto L67
                r5.ensureContainerIsMutable()     // Catch: java.lang.Throwable -> L26 com.google.protobuf.L -> L28
                java.util.List<com.apple.android.music.remoteclient.generated.Container> r2 = r5.container_     // Catch: java.lang.Throwable -> L26 com.google.protobuf.L -> L28
                r2.add(r1)     // Catch: java.lang.Throwable -> L26 com.google.protobuf.L -> L28
                goto L4
            L67:
                r2.f(r1)     // Catch: java.lang.Throwable -> L26 com.google.protobuf.L -> L28
                goto L4
            L6b:
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DelegateInfo> r1 = com.apple.android.music.remoteclient.generated.DelegateInfo.PARSER     // Catch: java.lang.Throwable -> L26 com.google.protobuf.L -> L28
                com.google.protobuf.g0 r1 = r6.v(r1, r7)     // Catch: java.lang.Throwable -> L26 com.google.protobuf.L -> L28
                com.apple.android.music.remoteclient.generated.DelegateInfo r1 = (com.apple.android.music.remoteclient.generated.DelegateInfo) r1     // Catch: java.lang.Throwable -> L26 com.google.protobuf.L -> L28
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r2 = r5.accountInfoBuilder_     // Catch: java.lang.Throwable -> L26 com.google.protobuf.L -> L28
                if (r2 != 0) goto L80
                r5.ensureAccountInfoIsMutable()     // Catch: java.lang.Throwable -> L26 com.google.protobuf.L -> L28
                java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> r2 = r5.accountInfo_     // Catch: java.lang.Throwable -> L26 com.google.protobuf.L -> L28
                r2.add(r1)     // Catch: java.lang.Throwable -> L26 com.google.protobuf.L -> L28
                goto L4
            L80:
                r2.f(r1)     // Catch: java.lang.Throwable -> L26 com.google.protobuf.L -> L28
                goto L4
            L84:
                java.io.IOException r6 = r6.i()     // Catch: java.lang.Throwable -> L26
                throw r6     // Catch: java.lang.Throwable -> L26
            L89:
                r5.onChanged()
                throw r6
            L8d:
                r5.onChanged()
                return r5
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.Tracklist.Builder mergeStartingItemIndexPath(com.apple.android.music.remoteclient.generated.Tracklist.IndexPath r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.Tracklist$IndexPath, com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder, com.apple.android.music.remoteclient.generated.Tracklist$IndexPathOrBuilder> r0 = r2.startingItemIndexPathBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 4
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r0 = r2.startingItemIndexPath_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r1 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r2.getStartingItemIndexPathBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.startingItemIndexPath_ = r3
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
        public final com.apple.android.music.remoteclient.generated.Tracklist.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = (com.apple.android.music.remoteclient.generated.Tracklist.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.Tracklist.Builder removeAccountInfo(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r0 = r1.accountInfoBuilder_
                if (r0 != 0) goto L10
                r1.ensureAccountInfoIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = r1.accountInfo_
                r0.remove(r2)
                r1.onChanged()
                return r1
            L10:
                r0.s(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Tracklist.Builder removeContainer(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Container, com.apple.android.music.remoteclient.generated.Container$Builder, com.apple.android.music.remoteclient.generated.ContainerOrBuilder> r0 = r1.containerBuilder_
                if (r0 != 0) goto L10
                r1.ensureContainerIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.Container> r0 = r1.container_
                r0.remove(r2)
                r1.onChanged()
                return r1
            L10:
                r0.s(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Tracklist.Builder setAccountInfo(int r2, com.apple.android.music.remoteclient.generated.DelegateInfo.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r0 = r1.accountInfoBuilder_
                if (r0 != 0) goto L14
                r1.ensureAccountInfoIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = r1.accountInfo_
                com.apple.android.music.remoteclient.generated.DelegateInfo r3 = r3.build()
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.DelegateInfo r3 = r3.build()
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Tracklist.Builder setAccountInfo(int r2, com.apple.android.music.remoteclient.generated.DelegateInfo r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.DelegateInfo$Builder, com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> r0 = r1.accountInfoBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureAccountInfoIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = r1.accountInfo_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Tracklist.Builder setContainer(int r2, com.apple.android.music.remoteclient.generated.Container.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Container, com.apple.android.music.remoteclient.generated.Container$Builder, com.apple.android.music.remoteclient.generated.ContainerOrBuilder> r0 = r1.containerBuilder_
                if (r0 != 0) goto L14
                r1.ensureContainerIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.Container> r0 = r1.container_
                com.apple.android.music.remoteclient.generated.Container r3 = r3.build()
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.Container r3 = r3.build()
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Tracklist.Builder setContainer(int r2, com.apple.android.music.remoteclient.generated.Container r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.Container, com.apple.android.music.remoteclient.generated.Container$Builder, com.apple.android.music.remoteclient.generated.ContainerOrBuilder> r0 = r1.containerBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureContainerIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.Container> r0 = r1.container_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.t(r2, r3)
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.Tracklist.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = (com.apple.android.music.remoteclient.generated.Tracklist.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.Tracklist.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = (com.apple.android.music.remoteclient.generated.Tracklist.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.Tracklist.Builder setShuffleMode(com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode r2) {
                r1 = this;
                r2.getClass()
                int r0 = r1.bitField0_
                r0 = r0 | 8
                r1.bitField0_ = r0
                int r2 = r2.getNumber()
                r1.shuffleMode_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Tracklist.Builder setStartingItemIndexPath(com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.Tracklist$IndexPath, com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder, com.apple.android.music.remoteclient.generated.Tracklist$IndexPathOrBuilder> r0 = r1.startingItemIndexPathBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r2 = r2.build()
                r1.startingItemIndexPath_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 4
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.Tracklist.Builder setStartingItemIndexPath(com.apple.android.music.remoteclient.generated.Tracklist.IndexPath r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.Tracklist$IndexPath, com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder, com.apple.android.music.remoteclient.generated.Tracklist$IndexPathOrBuilder> r0 = r1.startingItemIndexPathBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.startingItemIndexPath_ = r2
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
        public final com.apple.android.music.remoteclient.generated.Tracklist.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = (com.apple.android.music.remoteclient.generated.Tracklist.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class IndexPath extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.Tracklist.IndexPathOrBuilder {
        public static final int CONTAINERINDEX_FIELD_NUMBER = 1;
        private static final com.apple.android.music.remoteclient.generated.Tracklist.IndexPath DEFAULT_INSTANCE = null;
        public static final int ITEMINDEX_FIELD_NUMBER = 2;

        @java.lang.Deprecated
        public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.Tracklist.IndexPath> PARSER = null;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private long containerIndex_;
        private long itemIndex_;
        private byte memoizedIsInitialized;


        /* JADX INFO: compiled from: MusicApp */
        public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder> implements com.apple.android.music.remoteclient.generated.Tracklist.IndexPathOrBuilder {
            private int bitField0_;
            private long containerIndex_;
            private long itemIndex_;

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

            private void buildPartial0(com.apple.android.music.remoteclient.generated.Tracklist.IndexPath r5) {
                    r4 = this;
                    int r0 = r4.bitField0_
                    r1 = r0 & 1
                    if (r1 == 0) goto Ld
                    long r1 = r4.containerIndex_
                    com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.c(r5, r1)
                    r1 = 1
                    goto Le
                Ld:
                    r1 = 0
                Le:
                    r0 = r0 & 2
                    if (r0 == 0) goto L19
                    long r2 = r4.itemIndex_
                    com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.d(r5, r2)
                    r1 = r1 | 2
                L19:
                    int r4 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.a(r5)
                    r4 = r4 | r1
                    com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.b(r5, r4)
                    return
            }

            public static final com.google.protobuf.C4908q.b getDescriptor() {
                    com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_Tracklist_IndexPath_descriptor
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = (com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.addRepeatedField(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.addRepeatedField(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.Tracklist.IndexPath build() {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r1 = r1.buildPartial()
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
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r0 = r0.build()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r0 = r0.build()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.Tracklist.IndexPath buildPartial() {
                    r2 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r0 = new com.apple.android.music.remoteclient.generated.Tracklist$IndexPath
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
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r0 = r0.buildPartial()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r0 = r0.buildPartial()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder clear() {
                    r2 = this;
                    super.clear()
                    r0 = 0
                    r2.bitField0_ = r0
                    r0 = 0
                    r2.containerIndex_ = r0
                    r2.itemIndex_ = r0
                    return r2
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.clear()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.clear()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.clear()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clear */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.clear()
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder clearContainerIndex() {
                    r2 = this;
                    int r0 = r2.bitField0_
                    r0 = r0 & (-2)
                    r2.bitField0_ = r0
                    r0 = 0
                    r2.containerIndex_ = r0
                    r2.onChanged()
                    return r2
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder clearField(com.google.protobuf.C4908q.g r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.clearField(r1)
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = (com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.clearField(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.clearField(r1)
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder clearItemIndex() {
                    r2 = this;
                    int r0 = r2.bitField0_
                    r0 = r0 & (-3)
                    r2.bitField0_ = r0
                    r0 = 0
                    r2.itemIndex_ = r0
                    r2.onChanged()
                    return r2
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.clearOneof(r1)
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = (com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.clearOneof(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.clearOneof(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: clearOneof */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.clearOneof(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            public com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder clone() {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.clone()
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = (com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.clone()
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.Tracklist.IndexPathOrBuilder
            public long getContainerIndex() {
                    r2 = this;
                    long r0 = r2.containerIndex_
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public com.apple.android.music.remoteclient.generated.Tracklist.IndexPath getDefaultInstanceForType() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r0 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.getDefaultInstance()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r0 = r0.getDefaultInstanceForType()
                    return r0
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r0 = r0.getDefaultInstanceForType()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public com.google.protobuf.C4908q.b getDescriptorForType() {
                    r0 = this;
                    com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_Tracklist_IndexPath_descriptor
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.Tracklist.IndexPathOrBuilder
            public long getItemIndex() {
                    r2 = this;
                    long r0 = r2.itemIndex_
                    return r0
            }

            @Override // com.apple.android.music.remoteclient.generated.Tracklist.IndexPathOrBuilder
            public boolean hasContainerIndex() {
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

            @Override // com.apple.android.music.remoteclient.generated.Tracklist.IndexPathOrBuilder
            public boolean hasItemIndex() {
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
                    com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_Tracklist_IndexPath_fieldAccessorTable
                    java.lang.Class<com.apple.android.music.remoteclient.generated.Tracklist$IndexPath> r0 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.class
                    java.lang.Class<com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder> r1 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder.class
                    r2.c(r0, r1)
                    return r2
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                    r0 = this;
                    r0 = 1
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder mergeFrom(com.apple.android.music.remoteclient.generated.Tracklist.IndexPath r3) {
                    r2 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r0 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.getDefaultInstance()
                    if (r3 != r0) goto L7
                    return r2
                L7:
                    boolean r0 = r3.hasContainerIndex()
                    if (r0 == 0) goto L14
                    long r0 = r3.getContainerIndex()
                    r2.setContainerIndex(r0)
                L14:
                    boolean r0 = r3.hasItemIndex()
                    if (r0 == 0) goto L21
                    long r0 = r3.getItemIndex()
                    r2.setItemIndex(r0)
                L21:
                    com.google.protobuf.M0 r3 = r3.getUnknownFields()
                    r2.mergeUnknownFields(r3)
                    r2.onChanged()
                    return r2
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                    r1 = this;
                    boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.Tracklist.IndexPath
                    if (r0 == 0) goto Lb
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r2 = (com.apple.android.music.remoteclient.generated.Tracklist.IndexPath) r2
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r1 = r1.mergeFrom(r2)
                    return r1
                Lb:
                    super.mergeFrom(r2)
                    return r1
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder mergeFrom(com.google.protobuf.AbstractC4892i r6, com.google.protobuf.C4919x r7) throws java.io.IOException {
                    r5 = this;
                    r7.getClass()
                    r0 = 0
                L4:
                    if (r0 != 0) goto L43
                    int r1 = r6.F()     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                    r2 = 1
                    if (r1 == 0) goto L1b
                    r3 = 8
                    if (r1 == r3) goto L2e
                    r3 = 16
                    if (r1 == r3) goto L21
                    boolean r1 = super.parseUnknownField(r6, r7, r1)     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                    if (r1 != 0) goto L4
                L1b:
                    r0 = r2
                    goto L4
                L1d:
                    r6 = move-exception
                    goto L3f
                L1f:
                    r6 = move-exception
                    goto L3a
                L21:
                    long r1 = r6.u()     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                    r5.itemIndex_ = r1     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                    int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                    r1 = r1 | 2
                    r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                    goto L4
                L2e:
                    long r3 = r6.u()     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                    r5.containerIndex_ = r3     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                    int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                    r1 = r1 | r2
                    r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                    goto L4
                L3a:
                    java.io.IOException r6 = r6.i()     // Catch: java.lang.Throwable -> L1d
                    throw r6     // Catch: java.lang.Throwable -> L1d
                L3f:
                    r5.onChanged()
                    throw r6
                L43:
                    r5.onChanged()
                    return r5
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.mergeFrom(r1)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.mergeFrom(r1)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.mergeFrom(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public final com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = (com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.mergeUnknownFields(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.mergeUnknownFields(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.mergeUnknownFields(r1)
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder setContainerIndex(long r1) {
                    r0 = this;
                    r0.containerIndex_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 1
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.setField(r1, r2)
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = (com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.setField(r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.setField(r1, r2)
                    return r0
            }

            public com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder setItemIndex(long r1) {
                    r0 = this;
                    r0.itemIndex_ = r1
                    int r1 = r0.bitField0_
                    r1 = r1 | 2
                    r0.bitField0_ = r1
                    r0.onChanged()
                    return r0
            }

            @Override // com.google.protobuf.I.b
            public com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = (com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                    return r0
            }

            @Override // com.google.protobuf.I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public final com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = (com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder) r0
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.setUnknownFields(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.setUnknownFields(r1)
                    return r0
            }
        }

        static {
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r0 = new com.apple.android.music.remoteclient.generated.Tracklist$IndexPath
                r0.<init>()
                com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.DEFAULT_INSTANCE = r0
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$1 r0 = new com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$1
                r0.<init>()
                com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.PARSER = r0
                return
        }

        private IndexPath() {
                r2 = this;
                r2.<init>()
                r0 = 0
                r2.containerIndex_ = r0
                r2.itemIndex_ = r0
                r0 = -1
                r2.memoizedIsInitialized = r0
                return
        }

        public /* synthetic */ IndexPath(com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private IndexPath(com.google.protobuf.I.b<?> r3) {
                r2 = this;
                r2.<init>(r3)
                r0 = 0
                r2.containerIndex_ = r0
                r2.itemIndex_ = r0
                r3 = -1
                r2.memoizedIsInitialized = r3
                return
        }

        public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.Tracklist.IndexPath r0) {
                int r0 = r0.bitField0_
                return r0
        }

        public static /* bridge */ /* synthetic */ void b(com.apple.android.music.remoteclient.generated.Tracklist.IndexPath r0, int r1) {
                r0.bitField0_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void c(com.apple.android.music.remoteclient.generated.Tracklist.IndexPath r0, long r1) {
                r0.containerIndex_ = r1
                return
        }

        public static /* bridge */ /* synthetic */ void d(com.apple.android.music.remoteclient.generated.Tracklist.IndexPath r0, long r1) {
                r0.itemIndex_ = r1
                return
        }

        public static com.apple.android.music.remoteclient.generated.Tracklist.IndexPath getDefaultInstance() {
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r0 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.DEFAULT_INSTANCE
                return r0
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_Tracklist_IndexPath_descriptor
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder newBuilder() {
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r0 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.DEFAULT_INSTANCE
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.toBuilder()
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder newBuilder(com.apple.android.music.remoteclient.generated.Tracklist.IndexPath r1) {
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r0 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.DEFAULT_INSTANCE
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.toBuilder()
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r1 = r0.mergeFrom(r1)
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.Tracklist.IndexPath parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Tracklist$IndexPath> r0 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r1 = (com.apple.android.music.remoteclient.generated.Tracklist.IndexPath) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.Tracklist.IndexPath parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Tracklist$IndexPath> r0 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r1 = (com.apple.android.music.remoteclient.generated.Tracklist.IndexPath) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.Tracklist.IndexPath parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Tracklist$IndexPath> r0 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.PARSER
                java.lang.Object r1 = r0.parseFrom(r1)
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r1 = (com.apple.android.music.remoteclient.generated.Tracklist.IndexPath) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.Tracklist.IndexPath parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Tracklist$IndexPath> r0 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.PARSER
                java.lang.Object r1 = r0.parseFrom(r1, r2)
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r1 = (com.apple.android.music.remoteclient.generated.Tracklist.IndexPath) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.Tracklist.IndexPath parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Tracklist$IndexPath> r0 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r1 = (com.apple.android.music.remoteclient.generated.Tracklist.IndexPath) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.Tracklist.IndexPath parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Tracklist$IndexPath> r0 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r1 = (com.apple.android.music.remoteclient.generated.Tracklist.IndexPath) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.Tracklist.IndexPath parseFrom(java.io.InputStream r1) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Tracklist$IndexPath> r0 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r1 = (com.apple.android.music.remoteclient.generated.Tracklist.IndexPath) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.Tracklist.IndexPath parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Tracklist$IndexPath> r0 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.PARSER
                com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r1 = (com.apple.android.music.remoteclient.generated.Tracklist.IndexPath) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.Tracklist.IndexPath parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Tracklist$IndexPath> r0 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.PARSER
                java.lang.Object r1 = r0.parseFrom(r1)
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r1 = (com.apple.android.music.remoteclient.generated.Tracklist.IndexPath) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.Tracklist.IndexPath parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Tracklist$IndexPath> r0 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.PARSER
                java.lang.Object r1 = r0.parseFrom(r1, r2)
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r1 = (com.apple.android.music.remoteclient.generated.Tracklist.IndexPath) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.Tracklist.IndexPath parseFrom(byte[] r1) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Tracklist$IndexPath> r0 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.PARSER
                java.lang.Object r1 = r0.parseFrom(r1)
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r1 = (com.apple.android.music.remoteclient.generated.Tracklist.IndexPath) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.Tracklist.IndexPath parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Tracklist$IndexPath> r0 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.PARSER
                java.lang.Object r1 = r0.parseFrom(r1, r2)
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r1 = (com.apple.android.music.remoteclient.generated.Tracklist.IndexPath) r1
                return r1
        }

        public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.Tracklist.IndexPath> parser() {
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Tracklist$IndexPath> r0 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.PARSER
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a
        public boolean equals(java.lang.Object r7) {
                r6 = this;
                r0 = 1
                if (r7 != r6) goto L4
                return r0
            L4:
                boolean r1 = r7 instanceof com.apple.android.music.remoteclient.generated.Tracklist.IndexPath
                if (r1 != 0) goto Ld
                boolean r6 = super.equals(r7)
                return r6
            Ld:
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r7 = (com.apple.android.music.remoteclient.generated.Tracklist.IndexPath) r7
                boolean r1 = r6.hasContainerIndex()
                boolean r2 = r7.hasContainerIndex()
                r3 = 0
                if (r1 == r2) goto L1b
                return r3
            L1b:
                boolean r1 = r6.hasContainerIndex()
                if (r1 == 0) goto L2e
                long r1 = r6.getContainerIndex()
                long r4 = r7.getContainerIndex()
                int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                if (r1 == 0) goto L2e
                return r3
            L2e:
                boolean r1 = r6.hasItemIndex()
                boolean r2 = r7.hasItemIndex()
                if (r1 == r2) goto L39
                return r3
            L39:
                boolean r1 = r6.hasItemIndex()
                if (r1 == 0) goto L4c
                long r1 = r6.getItemIndex()
                long r4 = r7.getItemIndex()
                int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                if (r1 == 0) goto L4c
                return r3
            L4c:
                com.google.protobuf.M0 r6 = r6.getUnknownFields()
                com.google.protobuf.M0 r7 = r7.getUnknownFields()
                boolean r6 = r6.equals(r7)
                if (r6 != 0) goto L5b
                return r3
            L5b:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.Tracklist.IndexPathOrBuilder
        public long getContainerIndex() {
                r2 = this;
                long r0 = r2.containerIndex_
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.Tracklist.IndexPath getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r0 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.DEFAULT_INSTANCE
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.Tracklist.IndexPathOrBuilder
        public long getItemIndex() {
                r2 = this;
                long r0 = r2.itemIndex_
                return r0
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.Tracklist.IndexPath> getParserForType() {
                r0 = this;
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Tracklist$IndexPath> r0 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.PARSER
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
                long r2 = r5.containerIndex_
                int r0 = com.google.protobuf.AbstractC4896k.m(r1, r2)
                goto L14
            L13:
                r0 = 0
            L14:
                int r1 = r5.bitField0_
                r2 = 2
                r1 = r1 & r2
                if (r1 == 0) goto L21
                long r3 = r5.itemIndex_
                int r1 = com.google.protobuf.AbstractC4896k.m(r2, r3)
                int r0 = r0 + r1
            L21:
                com.google.protobuf.M0 r1 = r5.getUnknownFields()
                int r1 = r1.getSerializedSize()
                int r1 = r1 + r0
                r5.memoizedSize = r1
                return r1
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final com.google.protobuf.M0 getUnknownFields() {
                r0 = this;
                com.google.protobuf.M0 r0 = r0.unknownFields
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.Tracklist.IndexPathOrBuilder
        public boolean hasContainerIndex() {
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

        @Override // com.apple.android.music.remoteclient.generated.Tracklist.IndexPathOrBuilder
        public boolean hasItemIndex() {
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
                r5 = this;
                int r0 = r5.memoizedHashCode
                if (r0 == 0) goto L5
                return r0
            L5:
                com.google.protobuf.q$b r0 = getDescriptor()
                int r0 = r0.hashCode()
                int r0 = r0 + 779
                boolean r1 = r5.hasContainerIndex()
                r2 = 53
                if (r1 == 0) goto L27
                r1 = 37
                r3 = 1
                int r0 = H4.b.a(r0, r1, r3, r2)
                long r3 = r5.getContainerIndex()
                int r1 = com.google.protobuf.K.c(r3)
                int r0 = r0 + r1
            L27:
                boolean r1 = r5.hasItemIndex()
                if (r1 == 0) goto L3d
                r1 = 37
                r3 = 2
                int r0 = H4.b.a(r0, r1, r3, r2)
                long r1 = r5.getItemIndex()
                int r1 = com.google.protobuf.K.c(r1)
                int r0 = r0 + r1
            L3d:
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
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_Tracklist_IndexPath_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.Tracklist$IndexPath> r0 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder> r1 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder.class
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
        public com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder newBuilderForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = newBuilder()
                return r0
        }

        @Override // com.google.protobuf.I
        public com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder newBuilderForType(com.google.protobuf.I.c r2) {
                r1 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r1 = new com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder
                r0 = 0
                r1.<init>(r2, r0)
                return r1
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.newBuilderForType()
                return r0
        }

        @Override // com.google.protobuf.I
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.newBuilderForType(r1)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.newBuilderForType()
                return r0
        }

        @Override // com.google.protobuf.I
        public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r0 = new com.apple.android.music.remoteclient.generated.Tracklist$IndexPath
                r0.<init>()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder toBuilder() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r0 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.DEFAULT_INSTANCE
                r1 = 0
                if (r2 != r0) goto Lb
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r2 = new com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder
                r2.<init>(r1)
                return r2
            Lb:
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = new com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder
                r0.<init>(r1)
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r2 = r0.mergeFrom(r2)
                return r2
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.toBuilder()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0.toBuilder()
                return r0
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public void writeTo(com.google.protobuf.AbstractC4896k r5) throws java.io.IOException {
                r4 = this;
                int r0 = r4.bitField0_
                r1 = 1
                r0 = r0 & r1
                if (r0 == 0) goto Lb
                long r2 = r4.containerIndex_
                r5.T(r1, r2)
            Lb:
                int r0 = r4.bitField0_
                r1 = 2
                r0 = r0 & r1
                if (r0 == 0) goto L16
                long r2 = r4.itemIndex_
                r5.T(r1, r2)
            L16:
                com.google.protobuf.M0 r4 = r4.getUnknownFields()
                r4.writeTo(r5)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface IndexPathOrBuilder extends com.google.protobuf.InterfaceC4895j0 {
        /* synthetic */ java.util.List findInitializationErrors();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ java.util.Map getAllFields();

        long getContainerIndex();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.C4908q.b getDescriptorForType();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ java.lang.Object getField(com.google.protobuf.C4908q.g r1);

        /* synthetic */ java.lang.String getInitializationErrorString();

        long getItemIndex();

        /* synthetic */ com.google.protobuf.C4908q.g getOneofFieldDescriptor(com.google.protobuf.C4908q.k r1);

        /* synthetic */ java.lang.Object getRepeatedField(com.google.protobuf.C4908q.g r1, int r2);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.C4908q.g r1);

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ com.google.protobuf.M0 getUnknownFields();

        boolean hasContainerIndex();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ boolean hasField(com.google.protobuf.C4908q.g r1);

        boolean hasItemIndex();

        /* synthetic */ boolean hasOneof(com.google.protobuf.C4908q.k r1);

        @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum ShuffleMode extends java.lang.Enum<com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode> implements com.google.protobuf.K.c {
        private static final /* synthetic */ com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode[] $VALUES = null;
        public static final com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode NONE = null;
        public static final int NONE_VALUE = 0;
        public static final com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode SONGS = null;
        public static final int SONGS_VALUE = 1;
        private static final com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode[] VALUES = null;
        private static final com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode> internalValueMap = null;
        private final int value;


        private static /* synthetic */ com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode[] $values() {
                com.apple.android.music.remoteclient.generated.Tracklist$ShuffleMode r0 = com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode.NONE
                com.apple.android.music.remoteclient.generated.Tracklist$ShuffleMode r1 = com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode.SONGS
                com.apple.android.music.remoteclient.generated.Tracklist$ShuffleMode[] r0 = new com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode[]{r0, r1}
                return r0
        }

        static {
                com.apple.android.music.remoteclient.generated.Tracklist$ShuffleMode r0 = new com.apple.android.music.remoteclient.generated.Tracklist$ShuffleMode
                java.lang.String r1 = "NONE"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode.NONE = r0
                com.apple.android.music.remoteclient.generated.Tracklist$ShuffleMode r0 = new com.apple.android.music.remoteclient.generated.Tracklist$ShuffleMode
                java.lang.String r1 = "SONGS"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode.SONGS = r0
                com.apple.android.music.remoteclient.generated.Tracklist$ShuffleMode[] r0 = $values()
                com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode.$VALUES = r0
                com.apple.android.music.remoteclient.generated.Tracklist$ShuffleMode$1 r0 = new com.apple.android.music.remoteclient.generated.Tracklist$ShuffleMode$1
                r0.<init>()
                com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode.internalValueMap = r0
                com.apple.android.music.remoteclient.generated.Tracklist$ShuffleMode[] r0 = values()
                com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode.VALUES = r0
                return
        }

        private ShuffleMode(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode forNumber(int r1) {
                if (r1 == 0) goto La
                r0 = 1
                if (r1 == r0) goto L7
                r1 = 0
                return r1
            L7:
                com.apple.android.music.remoteclient.generated.Tracklist$ShuffleMode r1 = com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode.SONGS
                return r1
            La:
                com.apple.android.music.remoteclient.generated.Tracklist$ShuffleMode r1 = com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode.NONE
                return r1
        }

        public static final com.google.protobuf.C4908q.e getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.Tracklist.getDescriptor()
                java.util.List r0 = r0.r()
                r1 = 0
                java.lang.Object r0 = r0.get(r1)
                com.google.protobuf.q$e r0 = (com.google.protobuf.C4908q.e) r0
                return r0
        }

        public static com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode> internalGetValueMap() {
                com.google.protobuf.K$d<com.apple.android.music.remoteclient.generated.Tracklist$ShuffleMode> r0 = com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode.internalValueMap
                return r0
        }

        @java.lang.Deprecated
        public static com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode valueOf(int r0) {
                com.apple.android.music.remoteclient.generated.Tracklist$ShuffleMode r0 = forNumber(r0)
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode valueOf(com.google.protobuf.C4908q.f r2) {
                com.google.protobuf.q$e r0 = r2.f56416d
                com.google.protobuf.q$e r1 = getDescriptor()
                if (r0 != r1) goto Lf
                com.apple.android.music.remoteclient.generated.Tracklist$ShuffleMode[] r0 = com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode.VALUES
                int r2 = r2.f56413a
                r2 = r0[r2]
                return r2
            Lf:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "EnumValueDescriptor is not for this type."
                r2.<init>(r0)
                throw r2
        }

        public static com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.remoteclient.generated.Tracklist$ShuffleMode> r0 = com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.remoteclient.generated.Tracklist$ShuffleMode r1 = (com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode[] values() {
                com.apple.android.music.remoteclient.generated.Tracklist$ShuffleMode[] r0 = com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.remoteclient.generated.Tracklist$ShuffleMode[] r0 = (com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode[]) r0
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
            com.apple.android.music.remoteclient.generated.Tracklist r0 = new com.apple.android.music.remoteclient.generated.Tracklist
            r0.<init>()
            com.apple.android.music.remoteclient.generated.Tracklist.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.Tracklist$1 r0 = new com.apple.android.music.remoteclient.generated.Tracklist$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.Tracklist.PARSER = r0
            return
    }

    private Tracklist() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.shuffleMode_ = r0
            r1 = -1
            r2.memoizedIsInitialized = r1
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r2.accountInfo_ = r1
            r2.container_ = r1
            r2.shuffleMode_ = r0
            return
    }

    public /* synthetic */ Tracklist(com.apple.android.music.remoteclient.generated.Tracklist.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private Tracklist(com.google.protobuf.I.b<?> r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 0
            r0.shuffleMode_ = r1
            r1 = -1
            r0.memoizedIsInitialized = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.util.List a(com.apple.android.music.remoteclient.generated.Tracklist r0) {
            java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = r0.accountInfo_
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

    public static /* synthetic */ boolean access$200() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* bridge */ /* synthetic */ int b(com.apple.android.music.remoteclient.generated.Tracklist r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.util.List c(com.apple.android.music.remoteclient.generated.Tracklist r0) {
            java.util.List<com.apple.android.music.remoteclient.generated.Container> r0 = r0.container_
            return r0
    }

    public static /* bridge */ /* synthetic */ void d(com.apple.android.music.remoteclient.generated.Tracklist r0, java.util.List r1) {
            r0.accountInfo_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void e(com.apple.android.music.remoteclient.generated.Tracklist r0, int r1) {
            r0.bitField0_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void f(com.apple.android.music.remoteclient.generated.Tracklist r0, java.util.List r1) {
            r0.container_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void g(com.apple.android.music.remoteclient.generated.Tracklist r0, int r1) {
            r0.shuffleMode_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.Tracklist getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.Tracklist r0 = com.apple.android.music.remoteclient.generated.Tracklist.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_Tracklist_descriptor
            return r0
    }

    public static /* bridge */ /* synthetic */ void h(com.apple.android.music.remoteclient.generated.Tracklist r0, com.apple.android.music.remoteclient.generated.Tracklist.IndexPath r1) {
            r0.startingItemIndexPath_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.Tracklist.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.Tracklist r0 = com.apple.android.music.remoteclient.generated.Tracklist.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.Tracklist.Builder newBuilder(com.apple.android.music.remoteclient.generated.Tracklist r1) {
            com.apple.android.music.remoteclient.generated.Tracklist r0 = com.apple.android.music.remoteclient.generated.Tracklist.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.Tracklist$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Tracklist parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Tracklist> r0 = com.apple.android.music.remoteclient.generated.Tracklist.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.Tracklist r1 = (com.apple.android.music.remoteclient.generated.Tracklist) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Tracklist parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Tracklist> r0 = com.apple.android.music.remoteclient.generated.Tracklist.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.Tracklist r1 = (com.apple.android.music.remoteclient.generated.Tracklist) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Tracklist parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Tracklist> r0 = com.apple.android.music.remoteclient.generated.Tracklist.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.Tracklist r1 = (com.apple.android.music.remoteclient.generated.Tracklist) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Tracklist parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Tracklist> r0 = com.apple.android.music.remoteclient.generated.Tracklist.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.Tracklist r1 = (com.apple.android.music.remoteclient.generated.Tracklist) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Tracklist parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Tracklist> r0 = com.apple.android.music.remoteclient.generated.Tracklist.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.Tracklist r1 = (com.apple.android.music.remoteclient.generated.Tracklist) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Tracklist parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Tracklist> r0 = com.apple.android.music.remoteclient.generated.Tracklist.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.Tracklist r1 = (com.apple.android.music.remoteclient.generated.Tracklist) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Tracklist parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Tracklist> r0 = com.apple.android.music.remoteclient.generated.Tracklist.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.Tracklist r1 = (com.apple.android.music.remoteclient.generated.Tracklist) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Tracklist parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Tracklist> r0 = com.apple.android.music.remoteclient.generated.Tracklist.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.Tracklist r1 = (com.apple.android.music.remoteclient.generated.Tracklist) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Tracklist parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Tracklist> r0 = com.apple.android.music.remoteclient.generated.Tracklist.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.Tracklist r1 = (com.apple.android.music.remoteclient.generated.Tracklist) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Tracklist parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Tracklist> r0 = com.apple.android.music.remoteclient.generated.Tracklist.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.Tracklist r1 = (com.apple.android.music.remoteclient.generated.Tracklist) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Tracklist parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Tracklist> r0 = com.apple.android.music.remoteclient.generated.Tracklist.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.Tracklist r1 = (com.apple.android.music.remoteclient.generated.Tracklist) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.Tracklist parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Tracklist> r0 = com.apple.android.music.remoteclient.generated.Tracklist.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.Tracklist r1 = (com.apple.android.music.remoteclient.generated.Tracklist) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.Tracklist> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Tracklist> r0 = com.apple.android.music.remoteclient.generated.Tracklist.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.Tracklist
            if (r1 != 0) goto Ld
            boolean r4 = super.equals(r5)
            return r4
        Ld:
            com.apple.android.music.remoteclient.generated.Tracklist r5 = (com.apple.android.music.remoteclient.generated.Tracklist) r5
            java.util.List r1 = r4.getAccountInfoList()
            java.util.List r2 = r5.getAccountInfoList()
            boolean r1 = r1.equals(r2)
            r2 = 0
            if (r1 != 0) goto L1f
            return r2
        L1f:
            java.util.List r1 = r4.getContainerList()
            java.util.List r3 = r5.getContainerList()
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L2e
            return r2
        L2e:
            boolean r1 = r4.hasStartingItemIndexPath()
            boolean r3 = r5.hasStartingItemIndexPath()
            if (r1 == r3) goto L39
            return r2
        L39:
            boolean r1 = r4.hasStartingItemIndexPath()
            if (r1 == 0) goto L4e
            com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r1 = r4.getStartingItemIndexPath()
            com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r3 = r5.getStartingItemIndexPath()
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            boolean r1 = r4.hasShuffleMode()
            boolean r3 = r5.hasShuffleMode()
            if (r1 == r3) goto L59
            return r2
        L59:
            boolean r1 = r4.hasShuffleMode()
            if (r1 == 0) goto L66
            int r1 = r4.shuffleMode_
            int r3 = r5.shuffleMode_
            if (r1 == r3) goto L66
            return r2
        L66:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L75
            return r2
        L75:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
    public com.apple.android.music.remoteclient.generated.DelegateInfo getAccountInfo(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = r0.accountInfo_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.DelegateInfo r0 = (com.apple.android.music.remoteclient.generated.DelegateInfo) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
    public int getAccountInfoCount() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = r0.accountInfo_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
    public java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> getAccountInfoList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = r0.accountInfo_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
    public com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder getAccountInfoOrBuilder(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = r0.accountInfo_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder r0 = (com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
    public java.util.List<? extends com.apple.android.music.remoteclient.generated.DelegateInfoOrBuilder> getAccountInfoOrBuilderList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> r0 = r0.accountInfo_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
    public com.apple.android.music.remoteclient.generated.Container getContainer(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.Container> r0 = r0.container_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.Container r0 = (com.apple.android.music.remoteclient.generated.Container) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
    public int getContainerCount() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.Container> r0 = r0.container_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
    public java.util.List<com.apple.android.music.remoteclient.generated.Container> getContainerList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.Container> r0 = r0.container_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
    public com.apple.android.music.remoteclient.generated.ContainerOrBuilder getContainerOrBuilder(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.Container> r0 = r0.container_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.ContainerOrBuilder r0 = (com.apple.android.music.remoteclient.generated.ContainerOrBuilder) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
    public java.util.List<? extends com.apple.android.music.remoteclient.generated.ContainerOrBuilder> getContainerOrBuilderList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.Container> r0 = r0.container_
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.Tracklist getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Tracklist r0 = com.apple.android.music.remoteclient.generated.Tracklist.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Tracklist r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Tracklist r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.Tracklist> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.Tracklist> r0 = com.apple.android.music.remoteclient.generated.Tracklist.PARSER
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
            r0 = 0
            r1 = r0
            r2 = r1
        L9:
            java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> r3 = r5.accountInfo_
            int r3 = r3.size()
            r4 = 1
            if (r1 >= r3) goto L22
            java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> r3 = r5.accountInfo_
            java.lang.Object r3 = r3.get(r1)
            com.google.protobuf.g0 r3 = (com.google.protobuf.InterfaceC4889g0) r3
            int r3 = com.google.protobuf.AbstractC4896k.o(r4, r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L9
        L22:
            java.util.List<com.apple.android.music.remoteclient.generated.Container> r1 = r5.container_
            int r1 = r1.size()
            r3 = 2
            if (r0 >= r1) goto L3b
            java.util.List<com.apple.android.music.remoteclient.generated.Container> r1 = r5.container_
            java.lang.Object r1 = r1.get(r0)
            com.google.protobuf.g0 r1 = (com.google.protobuf.InterfaceC4889g0) r1
            int r1 = com.google.protobuf.AbstractC4896k.o(r3, r1)
            int r2 = r2 + r1
            int r0 = r0 + 1
            goto L22
        L3b:
            int r0 = r5.bitField0_
            r0 = r0 & r4
            if (r0 == 0) goto L4a
            r0 = 3
            com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r1 = r5.getStartingItemIndexPath()
            int r0 = com.google.protobuf.AbstractC4896k.o(r0, r1)
            int r2 = r2 + r0
        L4a:
            int r0 = r5.bitField0_
            r0 = r0 & r3
            if (r0 == 0) goto L57
            r0 = 4
            int r1 = r5.shuffleMode_
            int r0 = com.google.protobuf.AbstractC4896k.f(r0, r1)
            int r2 = r2 + r0
        L57:
            com.google.protobuf.M0 r0 = r5.getUnknownFields()
            int r0 = r0.getSerializedSize()
            int r0 = r0 + r2
            r5.memoizedSize = r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
    public com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode getShuffleMode() {
            r0 = this;
            int r0 = r0.shuffleMode_
            com.apple.android.music.remoteclient.generated.Tracklist$ShuffleMode r0 = com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.Tracklist$ShuffleMode r0 = com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode.NONE
        La:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
    public com.apple.android.music.remoteclient.generated.Tracklist.IndexPath getStartingItemIndexPath() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r0 = r0.startingItemIndexPath_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r0 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
    public com.apple.android.music.remoteclient.generated.Tracklist.IndexPathOrBuilder getStartingItemIndexPathOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r0 = r0.startingItemIndexPath_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r0 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
    public boolean hasShuffleMode() {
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

    @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
    public boolean hasStartingItemIndexPath() {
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
            int r1 = r4.getAccountInfoCount()
            r2 = 53
            if (r1 <= 0) goto L27
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.util.List r1 = r4.getAccountInfoList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L27:
            int r1 = r4.getContainerCount()
            if (r1 <= 0) goto L3d
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.util.List r1 = r4.getContainerList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L3d:
            boolean r1 = r4.hasStartingItemIndexPath()
            if (r1 == 0) goto L53
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r1 = r4.getStartingItemIndexPath()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L53:
            boolean r1 = r4.hasShuffleMode()
            if (r1 == 0) goto L63
            r1 = 37
            r3 = 4
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r4.shuffleMode_
            int r0 = r0 + r1
        L63:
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_Tracklist_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.Tracklist> r0 = com.apple.android.music.remoteclient.generated.Tracklist.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.Tracklist$Builder> r1 = com.apple.android.music.remoteclient.generated.Tracklist.Builder.class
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
    public com.apple.android.music.remoteclient.generated.Tracklist.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.Tracklist.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.Tracklist$Builder r1 = new com.apple.android.music.remoteclient.generated.Tracklist$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Tracklist r0 = new com.apple.android.music.remoteclient.generated.Tracklist
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.Tracklist.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.Tracklist r0 = com.apple.android.music.remoteclient.generated.Tracklist.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.Tracklist$Builder r2 = new com.apple.android.music.remoteclient.generated.Tracklist$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = new com.apple.android.music.remoteclient.generated.Tracklist$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.Tracklist$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r5) throws java.io.IOException {
            r4 = this;
            r0 = 0
            r1 = r0
        L2:
            java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> r2 = r4.accountInfo_
            int r2 = r2.size()
            r3 = 1
            if (r1 >= r2) goto L19
            java.util.List<com.apple.android.music.remoteclient.generated.DelegateInfo> r2 = r4.accountInfo_
            java.lang.Object r2 = r2.get(r1)
            com.google.protobuf.g0 r2 = (com.google.protobuf.InterfaceC4889g0) r2
            r5.J(r3, r2)
            int r1 = r1 + 1
            goto L2
        L19:
            java.util.List<com.apple.android.music.remoteclient.generated.Container> r1 = r4.container_
            int r1 = r1.size()
            r2 = 2
            if (r0 >= r1) goto L30
            java.util.List<com.apple.android.music.remoteclient.generated.Container> r1 = r4.container_
            java.lang.Object r1 = r1.get(r0)
            com.google.protobuf.g0 r1 = (com.google.protobuf.InterfaceC4889g0) r1
            r5.J(r2, r1)
            int r0 = r0 + 1
            goto L19
        L30:
            int r0 = r4.bitField0_
            r0 = r0 & r3
            if (r0 == 0) goto L3d
            r0 = 3
            com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r1 = r4.getStartingItemIndexPath()
            r5.J(r0, r1)
        L3d:
            int r0 = r4.bitField0_
            r0 = r0 & r2
            if (r0 == 0) goto L48
            int r0 = r4.shuffleMode_
            r1 = 4
            r5.H(r1, r0)
        L48:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            r4.writeTo(r5)
            return
    }
}
