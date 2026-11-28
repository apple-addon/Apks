package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class PlayerClientParticipantsUpdateMessageProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder {
    private static final com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf DEFAULT_INSTANCE = null;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf> PARSER = null;
    public static final int PARTICIPANTS_FIELD_NUMBER = 2;
    public static final int PLAYERPATH_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> participants_;
    private com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf playerPath_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder {
        private int bitField0_;
        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf.Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder> participantsBuilder_;
        private java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> participants_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> playerPathBuilder_;
        private com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf playerPath_;

        private Builder() {
                r1 = this;
                r1.<init>()
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.participants_ = r0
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
                r0.participants_ = r1
                r0.maybeForceBuilderInitialization()
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r3) {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = 1
                r0 = r0 & r1
                if (r0 == 0) goto L17
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r2.playerPathBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2 = r2.playerPath_
                goto L13
            Ld:
                com.google.protobuf.a r2 = r0.b()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf) r2
            L13:
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.e(r3, r2)
                goto L18
            L17:
                r1 = 0
            L18:
                int r2 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.a(r3)
                r2 = r2 | r1
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.c(r3, r2)
                return
        }

        private void buildPartialRepeatedFields(com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder> r0 = r1.participantsBuilder_
                if (r0 != 0) goto L1e
                int r0 = r1.bitField0_
                r0 = r0 & 2
                if (r0 == 0) goto L18
                java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r0 = r1.participants_
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                r1.participants_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
            L18:
                java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r1 = r1.participants_
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.d(r2, r1)
                return
            L1e:
                java.util.List r1 = r0.g()
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.d(r2, r1)
                return
        }

        private void ensureParticipantsIsMutable() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & 2
                if (r0 != 0) goto L15
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r1 = r2.participants_
                r0.<init>(r1)
                r2.participants_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 2
                r2.bitField0_ = r0
            L15:
                return
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueParticipantProto.internal_static_PlayerClientParticipantsUpdateMessageProtobuf_descriptor
                return r0
        }

        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf.Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder> getParticipantsFieldBuilder() {
                r5 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder> r0 = r5.participantsBuilder_
                if (r0 != 0) goto L21
                com.google.protobuf.z0 r0 = new com.google.protobuf.z0
                java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r1 = r5.participants_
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
                r5.participantsBuilder_ = r0
                r0 = 0
                r5.participants_ = r0
            L21:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder> r5 = r5.participantsBuilder_
                return r5
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> getPlayerPathFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r4.playerPathBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = r4.getPlayerPath()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.playerPathBuilder_ = r0
                r0 = 0
                r4.playerPath_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r4 = r4.playerPathBuilder_
                return r4
        }

        private void maybeForceBuilderInitialization() {
                r1 = this;
                boolean r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.access$000()
                if (r0 == 0) goto Lc
                r1.getPlayerPathFieldBuilder()
                r1.getParticipantsFieldBuilder()
            Lc:
                return
        }

        public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder addAllParticipants(java.lang.Iterable<? extends com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder> r0 = r1.participantsBuilder_
                if (r0 != 0) goto L10
                r1.ensureParticipantsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r0 = r1.participants_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
            L10:
                r0.b(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder addParticipants(int r2, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder> r0 = r1.participantsBuilder_
                if (r0 != 0) goto L14
                r1.ensureParticipantsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r0 = r1.participants_
                com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf r3 = r3.build()
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf r3 = r3.build()
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder addParticipants(int r2, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder> r0 = r1.participantsBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureParticipantsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r0 = r1.participants_
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder addParticipants(com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder> r0 = r1.participantsBuilder_
                if (r0 != 0) goto L14
                r1.ensureParticipantsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r0 = r1.participants_
                com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf r2 = r2.build()
                r0.add(r2)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf r2 = r2.build()
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder addParticipants(com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder> r0 = r1.participantsBuilder_
                if (r0 != 0) goto L13
                r2.getClass()
                r1.ensureParticipantsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r0 = r1.participants_
                r0.add(r2)
                r1.onChanged()
                return r1
            L13:
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf.Builder addParticipantsBuilder() {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getParticipantsFieldBuilder()
                com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.d(r0)
                com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf.Builder) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf.Builder addParticipantsBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getParticipantsFieldBuilder()
                com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.c(r2, r0)
                com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf.Builder) r1
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf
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
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder clear() {
                r2 = this;
                super.clear()
                r0 = 0
                r2.bitField0_ = r0
                r0 = 0
                r2.playerPath_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r1 = r2.playerPathBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.playerPathBuilder_ = r0
            L11:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder> r1 = r2.participantsBuilder_
                if (r1 != 0) goto L1a
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r2.participants_ = r0
                goto L1f
            L1a:
                r2.participants_ = r0
                r1.h()
            L1f:
                int r0 = r2.bitField0_
                r0 = r0 & (-3)
                r2.bitField0_ = r0
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder clearParticipants() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder> r0 = r1.participantsBuilder_
                if (r0 != 0) goto L12
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.participants_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
            L12:
                r0.h()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder clearPlayerPath() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-2)
                r2.bitField0_ = r0
                r0 = 0
                r2.playerPath_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r1 = r2.playerPathBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.playerPathBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueParticipantProto.internal_static_PlayerClientParticipantsUpdateMessageProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf getParticipants(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder> r0 = r1.participantsBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r1 = r1.participants_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf) r1
                return r1
            Ld:
                r1 = 0
                com.google.protobuf.a r1 = r0.m(r2, r1)
                com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf.Builder getParticipantsBuilder(int r1) {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getParticipantsFieldBuilder()
                com.google.protobuf.a$a r0 = r0.k(r1)
                com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf.Builder) r0
                return r0
        }

        public java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf.Builder> getParticipantsBuilderList() {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getParticipantsFieldBuilder()
                com.google.protobuf.z0$a r0 = r0.l()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
        public int getParticipantsCount() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder> r0 = r1.participantsBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r1 = r1.participants_
                int r1 = r1.size()
                return r1
            Lb:
                java.util.List<MType extends com.google.protobuf.a> r1 = r0.f56488b
                int r1 = r1.size()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
        public java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> getParticipantsList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder> r0 = r1.participantsBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r1 = r1.participants_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
            Lb:
                com.google.protobuf.z0$b r1 = r0.n()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder getParticipantsOrBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder> r0 = r1.participantsBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r1 = r1.participants_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder) r1
                return r1
            Ld:
                com.google.protobuf.j0 r1 = r0.o(r2)
                com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
        public java.util.List<? extends com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder> getParticipantsOrBuilderList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder> r0 = r1.participantsBuilder_
                if (r0 == 0) goto L9
                com.google.protobuf.z0$c r1 = r0.p()
                return r1
            L9:
                java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r1 = r1.participants_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf getPlayerPath() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.playerPathBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = r1.playerPath_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder getPlayerPathBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 1
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getPlayerPathFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.playerPathBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = r1.playerPath_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
        public boolean hasPlayerPath() {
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
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueParticipantProto.internal_static_PlayerClientParticipantsUpdateMessageProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r3) {
                r2 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.getDefaultInstance()
                if (r3 != r0) goto L7
                return r2
            L7:
                boolean r0 = r3.hasPlayerPath()
                if (r0 == 0) goto L14
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r3.getPlayerPath()
                r2.mergePlayerPath(r0)
            L14:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder> r0 = r2.participantsBuilder_
                if (r0 != 0) goto L47
                java.util.List r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.b(r3)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L84
                java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r0 = r2.participants_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L37
                java.util.List r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.b(r3)
                r2.participants_ = r0
                int r0 = r2.bitField0_
                r0 = r0 & (-3)
                r2.bitField0_ = r0
                goto L43
            L37:
                r2.ensureParticipantsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r0 = r2.participants_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.b(r3)
                r0.addAll(r1)
            L43:
                r2.onChanged()
                goto L84
            L47:
                java.util.List r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.b(r3)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L84
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder> r0 = r2.participantsBuilder_
                java.util.List<MType extends com.google.protobuf.a> r0 = r0.f56488b
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L7b
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder> r0 = r2.participantsBuilder_
                r1 = 0
                r0.f56487a = r1
                r2.participantsBuilder_ = r1
                java.util.List r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.b(r3)
                r2.participants_ = r0
                int r0 = r2.bitField0_
                r0 = r0 & (-3)
                r2.bitField0_ = r0
                boolean r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.access$100()
                if (r0 == 0) goto L78
                com.google.protobuf.z0 r1 = r2.getParticipantsFieldBuilder()
            L78:
                r2.participantsBuilder_ = r1
                goto L84
            L7b:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder> r0 = r2.participantsBuilder_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.b(r3)
                r0.b(r1)
            L84:
                com.google.protobuf.M0 r3 = r3.getUnknownFields()
                r2.mergeUnknownFields(r3)
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r2 = (com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf) r2
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r5, com.google.protobuf.C4919x r6) throws java.io.IOException {
                r4 = this;
                r6.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto L54
                int r1 = r5.F()     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                r2 = 1
                if (r1 == 0) goto L1b
                r3 = 10
                if (r1 == r3) goto L3a
                r3 = 18
                if (r1 == r3) goto L21
                boolean r1 = super.parseUnknownField(r5, r6, r1)     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                if (r1 != 0) goto L4
            L1b:
                r0 = r2
                goto L4
            L1d:
                r5 = move-exception
                goto L50
            L1f:
                r5 = move-exception
                goto L4b
            L21:
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf.PARSER     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                com.google.protobuf.g0 r1 = r5.v(r1, r6)     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf) r1     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder> r2 = r4.participantsBuilder_     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                if (r2 != 0) goto L36
                r4.ensureParticipantsIsMutable()     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r2 = r4.participants_     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                r2.add(r1)     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                goto L4
            L36:
                r2.f(r1)     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                goto L4
            L3a:
                com.google.protobuf.C0 r1 = r4.getPlayerPathFieldBuilder()     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                r1 = r1 | r2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L1d com.google.protobuf.L -> L1f
                goto L4
            L4b:
                java.io.IOException r5 = r5.i()     // Catch: java.lang.Throwable -> L1d
                throw r5     // Catch: java.lang.Throwable -> L1d
            L50:
                r4.onChanged()
                throw r5
            L54:
                r4.onChanged()
                return r4
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder mergePlayerPath(com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r2.playerPathBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 1
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r2.playerPath_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r2.getPlayerPathBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.playerPath_ = r3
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

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder removeParticipants(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder> r0 = r1.participantsBuilder_
                if (r0 != 0) goto L10
                r1.ensureParticipantsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r0 = r1.participants_
                r0.remove(r2)
                r1.onChanged()
                return r1
            L10:
                r0.s(r2)
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder setParticipants(int r2, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder> r0 = r1.participantsBuilder_
                if (r0 != 0) goto L14
                r1.ensureParticipantsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r0 = r1.participants_
                com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf r3 = r3.build()
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf r3 = r3.build()
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder setParticipants(int r2, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder> r0 = r1.participantsBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureParticipantsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r0 = r1.participants_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder setPlayerPath(com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.playerPathBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2 = r2.build()
                r1.playerPath_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 1
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder setPlayerPath(com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.playerPathBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.playerPath_ = r2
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

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.PARSER = r0
            return
    }

    private PlayerClientParticipantsUpdateMessageProtobuf() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.memoizedIsInitialized = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.participants_ = r0
            return
    }

    public /* synthetic */ PlayerClientParticipantsUpdateMessageProtobuf(com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private PlayerClientParticipantsUpdateMessageProtobuf(com.google.protobuf.I.b<?> r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = -1
            r0.memoizedIsInitialized = r1
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r0) {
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

    public static /* bridge */ /* synthetic */ java.util.List b(com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r0) {
            java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r0 = r0.participants_
            return r0
    }

    public static /* bridge */ /* synthetic */ void c(com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r0, int r1) {
            r0.bitField0_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void d(com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r0, java.util.List r1) {
            r0.participants_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void e(com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r0, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1) {
            r0.playerPath_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueParticipantProto.internal_static_PlayerClientParticipantsUpdateMessageProtobuf_descriptor
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r1) {
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf
            if (r1 != 0) goto Ld
            boolean r4 = super.equals(r5)
            return r4
        Ld:
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r5 = (com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf) r5
            boolean r1 = r4.hasPlayerPath()
            boolean r2 = r5.hasPlayerPath()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r4.hasPlayerPath()
            if (r1 == 0) goto L30
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = r4.getPlayerPath()
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2 = r5.getPlayerPath()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L30
            return r3
        L30:
            java.util.List r1 = r4.getParticipantsList()
            java.util.List r2 = r5.getParticipantsList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L3f
            return r3
        L3f:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L4e
            return r3
        L4e:
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.PARSER
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf getParticipants(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r0 = r0.participants_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf r0 = (com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
    public int getParticipantsCount() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r0 = r0.participants_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
    public java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> getParticipantsList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r0 = r0.participants_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder getParticipantsOrBuilder(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r0 = r0.participants_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder r0 = (com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
    public java.util.List<? extends com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobufOrBuilder> getParticipantsOrBuilderList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r0 = r0.participants_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf getPlayerPath() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r0.playerPath_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r0.playerPath_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.getDefaultInstance()
        L8:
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
            if (r0 == 0) goto L16
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r4.getPlayerPath()
            int r0 = com.google.protobuf.AbstractC4896k.o(r1, r0)
            goto L17
        L16:
            r0 = r2
        L17:
            java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r1 = r4.participants_
            int r1 = r1.size()
            if (r2 >= r1) goto L30
            java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r1 = r4.participants_
            java.lang.Object r1 = r1.get(r2)
            com.google.protobuf.g0 r1 = (com.google.protobuf.InterfaceC4889g0) r1
            r3 = 2
            int r1 = com.google.protobuf.AbstractC4896k.o(r3, r1)
            int r0 = r0 + r1
            int r2 = r2 + 1
            goto L17
        L30:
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

    @Override // com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder
    public boolean hasPlayerPath() {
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
            boolean r1 = r4.hasPlayerPath()
            r2 = 53
            if (r1 == 0) goto L27
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = r4.getPlayerPath()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L27:
            int r1 = r4.getParticipantsCount()
            if (r1 <= 0) goto L3d
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.util.List r1 = r4.getParticipantsList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L3d:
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueParticipantProto.internal_static_PlayerClientParticipantsUpdateMessageProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder.class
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
    public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r4) throws java.io.IOException {
            r3 = this;
            int r0 = r3.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Ld
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r3.getPlayerPath()
            r4.J(r1, r0)
        Ld:
            r0 = 0
        Le:
            java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r1 = r3.participants_
            int r1 = r1.size()
            if (r0 >= r1) goto L25
            java.util.List<com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf> r1 = r3.participants_
            java.lang.Object r1 = r1.get(r0)
            com.google.protobuf.g0 r1 = (com.google.protobuf.InterfaceC4889g0) r1
            r2 = 2
            r4.J(r2, r1)
            int r0 = r0 + 1
            goto Le
        L25:
            com.google.protobuf.M0 r3 = r3.getUnknownFields()
            r3.writeTo(r4)
            return
    }
}
