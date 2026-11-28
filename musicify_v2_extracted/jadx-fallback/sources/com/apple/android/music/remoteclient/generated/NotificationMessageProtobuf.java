package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class NotificationMessageProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder {
    private static final com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf DEFAULT_INSTANCE = null;
    public static final int NOTIFICATION_FIELD_NUMBER = 1;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf> PARSER = null;
    public static final int PLAYERPATH_FIELD_NUMBER = 3;
    public static final int USERINFO_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private byte memoizedIsInitialized;
    private com.google.protobuf.Q notification_;
    private java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> playerPath_;
    private java.util.List<com.google.protobuf.AbstractC4890h> userInfo_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder {
        private int bitField0_;
        private com.google.protobuf.Q notification_;
        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> playerPathBuilder_;
        private java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> playerPath_;
        private java.util.List<com.google.protobuf.AbstractC4890h> userInfo_;

        private Builder() {
                r1 = this;
                r1.<init>()
                com.google.protobuf.P r0 = com.google.protobuf.P.f55801c
                r1.notification_ = r0
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.userInfo_ = r0
                r1.playerPath_ = r0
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
                com.google.protobuf.P r1 = com.google.protobuf.P.f55801c
                r0.notification_ = r1
                java.util.List r1 = java.util.Collections.EMPTY_LIST
                r0.userInfo_ = r1
                r0.playerPath_ = r1
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r1) {
                r0 = this;
                return
        }

        private void buildPartialRepeatedFields(com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r2) {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & 1
                if (r0 == 0) goto L14
                com.google.protobuf.Q r0 = r1.notification_
                com.google.protobuf.Q r0 = r0.o()
                r1.notification_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
            L14:
                com.google.protobuf.Q r0 = r1.notification_
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.d(r2, r0)
                int r0 = r1.bitField0_
                r0 = r0 & 2
                if (r0 == 0) goto L2d
                java.util.List<com.google.protobuf.h> r0 = r1.userInfo_
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                r1.userInfo_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
            L2d:
                java.util.List<com.google.protobuf.h> r0 = r1.userInfo_
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.f(r2, r0)
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.playerPathBuilder_
                if (r0 != 0) goto L50
                int r0 = r1.bitField0_
                r0 = r0 & 4
                if (r0 == 0) goto L4a
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r1.playerPath_
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                r1.playerPath_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
            L4a:
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r1 = r1.playerPath_
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.e(r2, r1)
                return
            L50:
                java.util.List r1 = r0.g()
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.e(r2, r1)
                return
        }

        private void ensureNotificationIsMutable() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & 1
                if (r0 != 0) goto L15
                com.google.protobuf.P r0 = new com.google.protobuf.P
                com.google.protobuf.Q r1 = r2.notification_
                r0.<init>(r1)
                r2.notification_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 1
                r2.bitField0_ = r0
            L15:
                return
        }

        private void ensurePlayerPathIsMutable() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & 4
                if (r0 != 0) goto L15
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r1 = r2.playerPath_
                r0.<init>(r1)
                r2.playerPath_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 4
                r2.bitField0_ = r0
            L15:
                return
        }

        private void ensureUserInfoIsMutable() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & 2
                if (r0 != 0) goto L15
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<com.google.protobuf.h> r1 = r2.userInfo_
                r0.<init>(r1)
                r2.userInfo_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 2
                r2.bitField0_ = r0
            L15:
                return
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRNotificationMessageProto.internal_static_NotificationMessageProtobuf_descriptor
                return r0
        }

        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> getPlayerPathFieldBuilder() {
                r5 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r5.playerPathBuilder_
                if (r0 != 0) goto L21
                com.google.protobuf.z0 r0 = new com.google.protobuf.z0
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r1 = r5.playerPath_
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
                r5.playerPathBuilder_ = r0
                r0 = 0
                r5.playerPath_ = r0
            L21:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r5 = r5.playerPathBuilder_
                return r5
        }

        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder addAllNotification(java.lang.Iterable<java.lang.String> r2) {
                r1 = this;
                r1.ensureNotificationIsMutable()
                com.google.protobuf.Q r0 = r1.notification_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder addAllPlayerPath(java.lang.Iterable<? extends com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.playerPathBuilder_
                if (r0 != 0) goto L10
                r1.ensurePlayerPathIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r1.playerPath_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
            L10:
                r0.b(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder addAllUserInfo(java.lang.Iterable<? extends com.google.protobuf.AbstractC4890h> r2) {
                r1 = this;
                r1.ensureUserInfoIsMutable()
                java.util.List<com.google.protobuf.h> r0 = r1.userInfo_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder addNotification(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.ensureNotificationIsMutable()
                com.google.protobuf.Q r0 = r1.notification_
                r0.add(r2)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder addNotificationBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.ensureNotificationIsMutable()
                com.google.protobuf.Q r0 = r1.notification_
                r0.G(r2)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder addPlayerPath(int r2, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.playerPathBuilder_
                if (r0 != 0) goto L14
                r1.ensurePlayerPathIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r1.playerPath_
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r3 = r3.build()
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r3 = r3.build()
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder addPlayerPath(int r2, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.playerPathBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensurePlayerPathIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r1.playerPath_
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder addPlayerPath(com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.playerPathBuilder_
                if (r0 != 0) goto L14
                r1.ensurePlayerPathIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r1.playerPath_
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2 = r2.build()
                r0.add(r2)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2 = r2.build()
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder addPlayerPath(com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.playerPathBuilder_
                if (r0 != 0) goto L13
                r2.getClass()
                r1.ensurePlayerPathIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r1.playerPath_
                r0.add(r2)
                r1.onChanged()
                return r1
            L13:
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder addPlayerPathBuilder() {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getPlayerPathFieldBuilder()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.d(r0)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder addPlayerPathBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getPlayerPathFieldBuilder()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.c(r2, r0)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder) r1
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder addUserInfo(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.ensureUserInfoIsMutable()
                java.util.List<com.google.protobuf.h> r0 = r1.userInfo_
                r0.add(r2)
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf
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
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder clear() {
                r2 = this;
                super.clear()
                r0 = 0
                r2.bitField0_ = r0
                com.google.protobuf.P r1 = com.google.protobuf.P.f55801c
                r2.notification_ = r1
                r2.bitField0_ = r0
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r2.userInfo_ = r0
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r1 = r2.playerPathBuilder_
                if (r1 != 0) goto L17
                r2.playerPath_ = r0
                goto L1d
            L17:
                r0 = 0
                r2.playerPath_ = r0
                r1.h()
            L1d:
                int r0 = r2.bitField0_
                r0 = r0 & (-5)
                r2.bitField0_ = r0
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder clearNotification() {
                r1 = this;
                com.google.protobuf.P r0 = com.google.protobuf.P.f55801c
                r1.notification_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder clearPlayerPath() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.playerPathBuilder_
                if (r0 != 0) goto L12
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.playerPath_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
            L12:
                r0.h()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder clearUserInfo() {
                r1 = this;
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.userInfo_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRNotificationMessageProto.internal_static_NotificationMessageProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public java.lang.String getNotification(int r1) {
                r0 = this;
                com.google.protobuf.Q r0 = r0.notification_
                java.lang.Object r0 = r0.get(r1)
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getNotificationBytes(int r1) {
                r0 = this;
                com.google.protobuf.Q r0 = r0.notification_
                com.google.protobuf.h r0 = r0.t(r1)
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public int getNotificationCount() {
                r0 = this;
                com.google.protobuf.Q r0 = r0.notification_
                int r0 = r0.size()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public com.google.protobuf.w0 getNotificationList() {
                r0 = this;
                com.google.protobuf.Q r0 = r0.notification_
                com.google.protobuf.Q r0 = r0.o()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ java.util.List getNotificationList() {
                r0 = this;
                com.google.protobuf.w0 r0 = r0.getNotificationList()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf getPlayerPath(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.playerPathBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r1 = r1.playerPath_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf) r1
                return r1
            Ld:
                r1 = 0
                com.google.protobuf.a r1 = r0.m(r2, r1)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder getPlayerPathBuilder(int r1) {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getPlayerPathFieldBuilder()
                com.google.protobuf.a$a r0 = r0.k(r1)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder) r0
                return r0
        }

        public java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder> getPlayerPathBuilderList() {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getPlayerPathFieldBuilder()
                com.google.protobuf.z0$a r0 = r0.l()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public int getPlayerPathCount() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.playerPathBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r1 = r1.playerPath_
                int r1 = r1.size()
                return r1
            Lb:
                java.util.List<MType extends com.google.protobuf.a> r1 = r0.f56488b
                int r1 = r1.size()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> getPlayerPathList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.playerPathBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r1 = r1.playerPath_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
            Lb:
                com.google.protobuf.z0$b r1 = r0.n()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.playerPathBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r1 = r1.playerPath_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder) r1
                return r1
            Ld:
                com.google.protobuf.j0 r1 = r0.o(r2)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public java.util.List<? extends com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> getPlayerPathOrBuilderList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.playerPathBuilder_
                if (r0 == 0) goto L9
                com.google.protobuf.z0$c r1 = r0.p()
                return r1
            L9:
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r1 = r1.playerPath_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getUserInfo(int r1) {
                r0 = this;
                java.util.List<com.google.protobuf.h> r0 = r0.userInfo_
                java.lang.Object r0 = r0.get(r1)
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public int getUserInfoCount() {
                r0 = this;
                java.util.List<com.google.protobuf.h> r0 = r0.userInfo_
                int r0 = r0.size()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public java.util.List<com.google.protobuf.AbstractC4890h> getUserInfoList() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & 2
                if (r0 == 0) goto Ld
                java.util.List<com.google.protobuf.h> r1 = r1.userInfo_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
            Ld:
                java.util.List<com.google.protobuf.h> r1 = r1.userInfo_
                return r1
        }

        @Override // com.google.protobuf.I.b
        public com.google.protobuf.I.f internalGetFieldAccessorTable() {
                r2 = this;
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRNotificationMessageProto.internal_static_NotificationMessageProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r3) {
                r2 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.getDefaultInstance()
                if (r3 != r0) goto L7
                return r2
            L7:
                com.google.protobuf.Q r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.a(r3)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L35
                com.google.protobuf.Q r0 = r2.notification_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L26
                com.google.protobuf.Q r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.a(r3)
                r2.notification_ = r0
                int r0 = r2.bitField0_
                r0 = r0 & (-2)
                r2.bitField0_ = r0
                goto L32
            L26:
                r2.ensureNotificationIsMutable()
                com.google.protobuf.Q r0 = r2.notification_
                com.google.protobuf.Q r1 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.a(r3)
                r0.addAll(r1)
            L32:
                r2.onChanged()
            L35:
                java.util.List r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.c(r3)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L63
                java.util.List<com.google.protobuf.h> r0 = r2.userInfo_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L54
                java.util.List r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.c(r3)
                r2.userInfo_ = r0
                int r0 = r2.bitField0_
                r0 = r0 & (-3)
                r2.bitField0_ = r0
                goto L60
            L54:
                r2.ensureUserInfoIsMutable()
                java.util.List<com.google.protobuf.h> r0 = r2.userInfo_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.c(r3)
                r0.addAll(r1)
            L60:
                r2.onChanged()
            L63:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r2.playerPathBuilder_
                if (r0 != 0) goto L96
                java.util.List r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.b(r3)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto Ld3
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r2.playerPath_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L86
                java.util.List r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.b(r3)
                r2.playerPath_ = r0
                int r0 = r2.bitField0_
                r0 = r0 & (-5)
                r2.bitField0_ = r0
                goto L92
            L86:
                r2.ensurePlayerPathIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r2.playerPath_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.b(r3)
                r0.addAll(r1)
            L92:
                r2.onChanged()
                goto Ld3
            L96:
                java.util.List r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.b(r3)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto Ld3
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r2.playerPathBuilder_
                java.util.List<MType extends com.google.protobuf.a> r0 = r0.f56488b
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto Lca
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r2.playerPathBuilder_
                r1 = 0
                r0.f56487a = r1
                r2.playerPathBuilder_ = r1
                java.util.List r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.b(r3)
                r2.playerPath_ = r0
                int r0 = r2.bitField0_
                r0 = r0 & (-5)
                r2.bitField0_ = r0
                boolean r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.access$000()
                if (r0 == 0) goto Lc7
                com.google.protobuf.z0 r1 = r2.getPlayerPathFieldBuilder()
            Lc7:
                r2.playerPathBuilder_ = r1
                goto Ld3
            Lca:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r2.playerPathBuilder_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.b(r3)
                r0.b(r1)
            Ld3:
                com.google.protobuf.M0 r3 = r3.getUnknownFields()
                r2.mergeUnknownFields(r3)
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r2 = (com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf) r2
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r5, com.google.protobuf.C4919x r6) throws java.io.IOException {
                r4 = this;
                r6.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto L61
                int r1 = r5.F()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r2 = 1
                if (r1 == 0) goto L1f
                r3 = 10
                if (r1 == r3) goto L4b
                r3 = 18
                if (r1 == r3) goto L3e
                r3 = 26
                if (r1 == r3) goto L25
                boolean r1 = super.parseUnknownField(r5, r6, r1)     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                if (r1 != 0) goto L4
            L1f:
                r0 = r2
                goto L4
            L21:
                r5 = move-exception
                goto L5d
            L23:
                r5 = move-exception
                goto L58
            L25:
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r1 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.PARSER     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                com.google.protobuf.g0 r1 = r5.v(r1, r6)     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf) r1     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r2 = r4.playerPathBuilder_     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                if (r2 != 0) goto L3a
                r4.ensurePlayerPathIsMutable()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r2 = r4.playerPath_     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r2.add(r1)     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                goto L4
            L3a:
                r2.f(r1)     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                goto L4
            L3e:
                com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r4.ensureUserInfoIsMutable()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                java.util.List<com.google.protobuf.h> r2 = r4.userInfo_     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r2.add(r1)     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                goto L4
            L4b:
                com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r4.ensureNotificationIsMutable()     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                com.google.protobuf.Q r2 = r4.notification_     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                r2.G(r1)     // Catch: java.lang.Throwable -> L21 com.google.protobuf.L -> L23
                goto L4
            L58:
                java.io.IOException r5 = r5.i()     // Catch: java.lang.Throwable -> L21
                throw r5     // Catch: java.lang.Throwable -> L21
            L5d:
                r4.onChanged()
                throw r5
            L61:
                r4.onChanged()
                return r4
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder removePlayerPath(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.playerPathBuilder_
                if (r0 != 0) goto L10
                r1.ensurePlayerPathIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r1.playerPath_
                r0.remove(r2)
                r1.onChanged()
                return r1
            L10:
                r0.s(r2)
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder setNotification(int r2, java.lang.String r3) {
                r1 = this;
                r3.getClass()
                r1.ensureNotificationIsMutable()
                com.google.protobuf.Q r0 = r1.notification_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder setPlayerPath(int r2, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.playerPathBuilder_
                if (r0 != 0) goto L14
                r1.ensurePlayerPathIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r1.playerPath_
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r3 = r3.build()
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r3 = r3.build()
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder setPlayerPath(int r2, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.playerPathBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensurePlayerPathIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r1.playerPath_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.t(r2, r3)
                return r1
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder setUserInfo(int r2, com.google.protobuf.AbstractC4890h r3) {
                r1 = this;
                r3.getClass()
                r1.ensureUserInfoIsMutable()
                java.util.List<com.google.protobuf.h> r0 = r1.userInfo_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.PARSER = r0
            return
    }

    private NotificationMessageProtobuf() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.memoizedIsInitialized = r0
            com.google.protobuf.P r0 = com.google.protobuf.P.f55801c
            r1.notification_ = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.userInfo_ = r0
            r1.playerPath_ = r0
            return
    }

    public /* synthetic */ NotificationMessageProtobuf(com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private NotificationMessageProtobuf(com.google.protobuf.I.b<?> r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = -1
            r0.memoizedIsInitialized = r1
            return
    }

    public static /* bridge */ /* synthetic */ com.google.protobuf.Q a(com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r0) {
            com.google.protobuf.Q r0 = r0.notification_
            return r0
    }

    public static /* synthetic */ boolean access$000() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* bridge */ /* synthetic */ java.util.List b(com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r0) {
            java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r0.playerPath_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.util.List c(com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r0) {
            java.util.List<com.google.protobuf.h> r0 = r0.userInfo_
            return r0
    }

    public static /* bridge */ /* synthetic */ void d(com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r0, com.google.protobuf.Q r1) {
            r0.notification_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void e(com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r0, java.util.List r1) {
            r0.playerPath_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void f(com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r0, java.util.List r1) {
            r0.userInfo_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRNotificationMessageProto.internal_static_NotificationMessageProtobuf_descriptor
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r1) {
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf
            if (r1 != 0) goto Ld
            boolean r4 = super.equals(r5)
            return r4
        Ld:
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r5 = (com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf) r5
            com.google.protobuf.w0 r1 = r4.getNotificationList()
            com.google.protobuf.w0 r2 = r5.getNotificationList()
            boolean r1 = r1.equals(r2)
            r2 = 0
            if (r1 != 0) goto L1f
            return r2
        L1f:
            java.util.List r1 = r4.getUserInfoList()
            java.util.List r3 = r5.getUserInfoList()
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L2e
            return r2
        L2e:
            java.util.List r1 = r4.getPlayerPathList()
            java.util.List r3 = r5.getPlayerPathList()
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L3d
            return r2
        L3d:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L4c
            return r2
        L4c:
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
    public java.lang.String getNotification(int r1) {
            r0 = this;
            com.google.protobuf.Q r0 = r0.notification_
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getNotificationBytes(int r1) {
            r0 = this;
            com.google.protobuf.Q r0 = r0.notification_
            com.google.protobuf.h r0 = r0.t(r1)
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
    public int getNotificationCount() {
            r0 = this;
            com.google.protobuf.Q r0 = r0.notification_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
    public com.google.protobuf.w0 getNotificationList() {
            r0 = this;
            com.google.protobuf.Q r0 = r0.notification_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ java.util.List getNotificationList() {
            r0 = this;
            com.google.protobuf.w0 r0 = r0.getNotificationList()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.PARSER
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf getPlayerPath(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r0.playerPath_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
    public int getPlayerPathCount() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r0.playerPath_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
    public java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> getPlayerPathList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r0.playerPath_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r0.playerPath_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
    public java.util.List<? extends com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> getPlayerPathOrBuilderList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r0 = r0.playerPath_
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
            com.google.protobuf.Q r3 = r5.notification_
            int r3 = r3.size()
            if (r1 >= r3) goto L1f
            com.google.protobuf.Q r3 = r5.notification_
            java.lang.Object r3 = r3.C(r1)
            int r3 = com.google.protobuf.I.computeStringSizeNoTag(r3)
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L9
        L1f:
            com.google.protobuf.w0 r1 = r5.getNotificationList()
            int r1 = r1.size()
            int r1 = r1 + r2
            r2 = r0
            r3 = r2
        L2a:
            java.util.List<com.google.protobuf.h> r4 = r5.userInfo_
            int r4 = r4.size()
            if (r2 >= r4) goto L42
            java.util.List<com.google.protobuf.h> r4 = r5.userInfo_
            java.lang.Object r4 = r4.get(r2)
            com.google.protobuf.h r4 = (com.google.protobuf.AbstractC4890h) r4
            int r4 = com.google.protobuf.AbstractC4896k.d(r4)
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto L2a
        L42:
            int r1 = r1 + r3
            java.util.List r2 = r5.getUserInfoList()
            int r2 = r2.size()
            int r2 = r2 + r1
        L4c:
            java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r1 = r5.playerPath_
            int r1 = r1.size()
            if (r0 >= r1) goto L65
            java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r1 = r5.playerPath_
            java.lang.Object r1 = r1.get(r0)
            com.google.protobuf.g0 r1 = (com.google.protobuf.InterfaceC4889g0) r1
            r3 = 3
            int r1 = com.google.protobuf.AbstractC4896k.o(r3, r1)
            int r2 = r2 + r1
            int r0 = r0 + 1
            goto L4c
        L65:
            com.google.protobuf.M0 r0 = r5.getUnknownFields()
            int r0 = r0.getSerializedSize()
            int r0 = r0 + r2
            r5.memoizedSize = r0
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getUserInfo(int r1) {
            r0 = this;
            java.util.List<com.google.protobuf.h> r0 = r0.userInfo_
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
    public int getUserInfoCount() {
            r0 = this;
            java.util.List<com.google.protobuf.h> r0 = r0.userInfo_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
    public java.util.List<com.google.protobuf.AbstractC4890h> getUserInfoList() {
            r0 = this;
            java.util.List<com.google.protobuf.h> r0 = r0.userInfo_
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
            int r1 = r4.getNotificationCount()
            r2 = 53
            if (r1 <= 0) goto L27
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.google.protobuf.w0 r1 = r4.getNotificationList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L27:
            int r1 = r4.getUserInfoCount()
            if (r1 <= 0) goto L3d
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.util.List r1 = r4.getUserInfoList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L3d:
            int r1 = r4.getPlayerPathCount()
            if (r1 <= 0) goto L53
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.util.List r1 = r4.getPlayerPathList()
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRNotificationMessageProto.internal_static_NotificationMessageProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder.class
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
    public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r5) throws java.io.IOException {
            r4 = this;
            r0 = 0
            r1 = r0
        L2:
            com.google.protobuf.Q r2 = r4.notification_
            int r2 = r2.size()
            if (r1 >= r2) goto L17
            com.google.protobuf.Q r2 = r4.notification_
            java.lang.Object r2 = r2.C(r1)
            r3 = 1
            com.google.protobuf.I.writeString(r5, r3, r2)
            int r1 = r1 + 1
            goto L2
        L17:
            r1 = r0
        L18:
            java.util.List<com.google.protobuf.h> r2 = r4.userInfo_
            int r2 = r2.size()
            if (r1 >= r2) goto L2f
            java.util.List<com.google.protobuf.h> r2 = r4.userInfo_
            java.lang.Object r2 = r2.get(r1)
            com.google.protobuf.h r2 = (com.google.protobuf.AbstractC4890h) r2
            r3 = 2
            r5.z(r3, r2)
            int r1 = r1 + 1
            goto L18
        L2f:
            java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r1 = r4.playerPath_
            int r1 = r1.size()
            if (r0 >= r1) goto L46
            java.util.List<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf> r1 = r4.playerPath_
            java.lang.Object r1 = r1.get(r0)
            com.google.protobuf.g0 r1 = (com.google.protobuf.InterfaceC4889g0) r1
            r2 = 3
            r5.J(r2, r1)
            int r0 = r0 + 1
            goto L2f
        L46:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            r4.writeTo(r5)
            return
    }
}
