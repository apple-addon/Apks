package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class SetStateMessageProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder {
    private static final com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf DEFAULT_INSTANCE = null;
    public static final int DISPLAYID_FIELD_NUMBER = 4;
    public static final int DISPLAYNAME_FIELD_NUMBER = 5;
    public static final int NOWPLAYINGINFO_FIELD_NUMBER = 1;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf> PARSER = null;
    public static final int PLAYBACKQUEUECAPABILITIES_FIELD_NUMBER = 8;
    public static final int PLAYBACKQUEUE_FIELD_NUMBER = 3;
    public static final int PLAYBACKSTATETIMESTAMP_FIELD_NUMBER = 11;
    public static final int PLAYBACKSTATE_FIELD_NUMBER = 6;
    public static final int PLAYERPATH_FIELD_NUMBER = 9;
    public static final int REQUEST_FIELD_NUMBER = 10;
    public static final int SUPPORTEDCOMMANDS_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private volatile java.lang.Object displayID_;
    private volatile java.lang.Object displayName_;
    private byte memoizedIsInitialized;
    private com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf nowPlayingInfo_;
    private com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf playbackQueueCapabilities_;
    private com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf playbackQueue_;
    private double playbackStateTimestamp_;
    private int playbackState_;
    private com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf playerPath_;
    private com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf request_;
    private com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf supportedCommands_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder {
        private int bitField0_;
        private java.lang.Object displayID_;
        private java.lang.Object displayName_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder, com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder> nowPlayingInfoBuilder_;
        private com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf nowPlayingInfo_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder> playbackQueueBuilder_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf.Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobufOrBuilder> playbackQueueCapabilitiesBuilder_;
        private com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf playbackQueueCapabilities_;
        private com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf playbackQueue_;
        private double playbackStateTimestamp_;
        private int playbackState_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> playerPathBuilder_;
        private com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf playerPath_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder> requestBuilder_;
        private com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf request_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf, com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder, com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder> supportedCommandsBuilder_;
        private com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf supportedCommands_;

        private Builder() {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = ""
                r1.displayID_ = r0
                r1.displayName_ = r0
                r0 = 0
                r1.playbackState_ = r0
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
                r0.displayID_ = r1
                r0.displayName_ = r1
                r1 = 0
                r0.playbackState_ = r1
                r0.maybeForceBuilderInitialization()
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r5) {
                r4 = this;
                int r0 = r4.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto L18
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder> r1 = r4.nowPlayingInfoBuilder_
                if (r1 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r1 = r4.nowPlayingInfo_
                goto L13
            Ld:
                com.google.protobuf.a r1 = r1.b()
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf) r1
            L13:
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.g(r5, r1)
                r1 = 1
                goto L19
            L18:
                r1 = 0
            L19:
                r2 = r0 & 2
                if (r2 == 0) goto L2f
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf, com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder, com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder> r2 = r4.supportedCommandsBuilder_
                if (r2 != 0) goto L24
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r2 = r4.supportedCommands_
                goto L2a
            L24:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r2 = (com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf) r2
            L2a:
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.n(r5, r2)
                r1 = r1 | 2
            L2f:
                r2 = r0 & 4
                if (r2 == 0) goto L45
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder> r2 = r4.playbackQueueBuilder_
                if (r2 != 0) goto L3a
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r2 = r4.playbackQueue_
                goto L40
            L3a:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r2 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf) r2
            L40:
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.i(r5, r2)
                r1 = r1 | 4
            L45:
                r2 = r0 & 8
                if (r2 == 0) goto L50
                java.lang.Object r2 = r4.displayID_
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.e(r5, r2)
                r1 = r1 | 8
            L50:
                r2 = r0 & 16
                if (r2 == 0) goto L5b
                java.lang.Object r2 = r4.displayName_
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.f(r5, r2)
                r1 = r1 | 16
            L5b:
                r2 = r0 & 32
                if (r2 == 0) goto L66
                int r2 = r4.playbackState_
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.k(r5, r2)
                r1 = r1 | 32
            L66:
                r2 = r0 & 64
                if (r2 == 0) goto L7c
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobufOrBuilder> r2 = r4.playbackQueueCapabilitiesBuilder_
                if (r2 != 0) goto L71
                com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf r2 = r4.playbackQueueCapabilities_
                goto L77
            L71:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf r2 = (com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf) r2
            L77:
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.h(r5, r2)
                r1 = r1 | 64
            L7c:
                r2 = r0 & 128(0x80, float:1.8E-43)
                if (r2 == 0) goto L92
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r2 = r4.playerPathBuilder_
                if (r2 != 0) goto L87
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2 = r4.playerPath_
                goto L8d
            L87:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf) r2
            L8d:
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.l(r5, r2)
                r1 = r1 | 128(0x80, float:1.8E-43)
            L92:
                r2 = r0 & 256(0x100, float:3.59E-43)
                if (r2 == 0) goto La8
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder> r2 = r4.requestBuilder_
                if (r2 != 0) goto L9d
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r2 = r4.request_
                goto La3
            L9d:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r2 = (com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf) r2
            La3:
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.m(r5, r2)
                r1 = r1 | 256(0x100, float:3.59E-43)
            La8:
                r0 = r0 & 512(0x200, float:7.17E-43)
                if (r0 == 0) goto Lb3
                double r2 = r4.playbackStateTimestamp_
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.j(r5, r2)
                r1 = r1 | 512(0x200, float:7.17E-43)
            Lb3:
                int r4 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.a(r5)
                r4 = r4 | r1
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.d(r5, r4)
                return
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_SetStateMessageProtobuf_descriptor
                return r0
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder, com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder> getNowPlayingInfoFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder> r0 = r4.nowPlayingInfoBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r1 = r4.getNowPlayingInfo()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.nowPlayingInfoBuilder_ = r0
                r0 = 0
                r4.nowPlayingInfo_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder> r4 = r4.nowPlayingInfoBuilder_
                return r4
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf.Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobufOrBuilder> getPlaybackQueueCapabilitiesFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobufOrBuilder> r0 = r4.playbackQueueCapabilitiesBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf r1 = r4.getPlaybackQueueCapabilities()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.playbackQueueCapabilitiesBuilder_ = r0
                r0 = 0
                r4.playbackQueueCapabilities_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobufOrBuilder> r4 = r4.playbackQueueCapabilitiesBuilder_
                return r4
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder> getPlaybackQueueFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder> r0 = r4.playbackQueueBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = r4.getPlaybackQueue()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.playbackQueueBuilder_ = r0
                r0 = 0
                r4.playbackQueue_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder> r4 = r4.playbackQueueBuilder_
                return r4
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

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder> getRequestFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder> r0 = r4.requestBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = r4.getRequest()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.requestBuilder_ = r0
                r0 = 0
                r4.request_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder> r4 = r4.requestBuilder_
                return r4
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf, com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder, com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder> getSupportedCommandsFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf, com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder, com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder> r0 = r4.supportedCommandsBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r1 = r4.getSupportedCommands()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.supportedCommandsBuilder_ = r0
                r0 = 0
                r4.supportedCommands_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf, com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder, com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder> r4 = r4.supportedCommandsBuilder_
                return r4
        }

        private void maybeForceBuilderInitialization() {
                r1 = this;
                boolean r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.access$000()
                if (r0 == 0) goto L18
                r1.getNowPlayingInfoFieldBuilder()
                r1.getSupportedCommandsFieldBuilder()
                r1.getPlaybackQueueFieldBuilder()
                r1.getPlaybackQueueCapabilitiesFieldBuilder()
                r1.getPlayerPathFieldBuilder()
                r1.getRequestFieldBuilder()
            L18:
                return
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf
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
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder clear() {
                r3 = this;
                super.clear()
                r0 = 0
                r3.bitField0_ = r0
                r1 = 0
                r3.nowPlayingInfo_ = r1
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder> r2 = r3.nowPlayingInfoBuilder_
                if (r2 == 0) goto L11
                r2.f55632a = r1
                r3.nowPlayingInfoBuilder_ = r1
            L11:
                r3.supportedCommands_ = r1
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf, com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder, com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder> r2 = r3.supportedCommandsBuilder_
                if (r2 == 0) goto L1b
                r2.f55632a = r1
                r3.supportedCommandsBuilder_ = r1
            L1b:
                r3.playbackQueue_ = r1
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder> r2 = r3.playbackQueueBuilder_
                if (r2 == 0) goto L25
                r2.f55632a = r1
                r3.playbackQueueBuilder_ = r1
            L25:
                java.lang.String r2 = ""
                r3.displayID_ = r2
                r3.displayName_ = r2
                r3.playbackState_ = r0
                r3.playbackQueueCapabilities_ = r1
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobufOrBuilder> r0 = r3.playbackQueueCapabilitiesBuilder_
                if (r0 == 0) goto L37
                r0.f55632a = r1
                r3.playbackQueueCapabilitiesBuilder_ = r1
            L37:
                r3.playerPath_ = r1
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r3.playerPathBuilder_
                if (r0 == 0) goto L41
                r0.f55632a = r1
                r3.playerPathBuilder_ = r1
            L41:
                r3.request_ = r1
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder> r0 = r3.requestBuilder_
                if (r0 == 0) goto L4b
                r0.f55632a = r1
                r3.requestBuilder_ = r1
            L4b:
                r0 = 0
                r3.playbackStateTimestamp_ = r0
                return r3
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder clearDisplayID() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getDisplayID()
                r1.displayID_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-9)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder clearDisplayName() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getDisplayName()
                r1.displayName_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-17)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder clearNowPlayingInfo() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-2)
                r2.bitField0_ = r0
                r0 = 0
                r2.nowPlayingInfo_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder> r1 = r2.nowPlayingInfoBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.nowPlayingInfoBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder clearPlaybackQueue() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-5)
                r2.bitField0_ = r0
                r0 = 0
                r2.playbackQueue_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder> r1 = r2.playbackQueueBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.playbackQueueBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder clearPlaybackQueueCapabilities() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-65)
                r2.bitField0_ = r0
                r0 = 0
                r2.playbackQueueCapabilities_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobufOrBuilder> r1 = r2.playbackQueueCapabilitiesBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.playbackQueueCapabilitiesBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder clearPlaybackState() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-33)
                r1.bitField0_ = r0
                r0 = 0
                r1.playbackState_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder clearPlaybackStateTimestamp() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-513(0xfffffffffffffdff, float:NaN))
                r2.bitField0_ = r0
                r0 = 0
                r2.playbackStateTimestamp_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder clearPlayerPath() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-129(0xffffffffffffff7f, float:NaN))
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

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder clearRequest() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-257(0xfffffffffffffeff, float:NaN))
                r2.bitField0_ = r0
                r0 = 0
                r2.request_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder> r1 = r2.requestBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.requestBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder clearSupportedCommands() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-3)
                r2.bitField0_ = r0
                r0 = 0
                r2.supportedCommands_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf, com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder, com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder> r1 = r2.supportedCommandsBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.supportedCommandsBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_SetStateMessageProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public java.lang.String getDisplayID() {
                r2 = this;
                java.lang.Object r0 = r2.displayID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.displayID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getDisplayIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.displayID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.displayID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf getNowPlayingInfo() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder> r0 = r1.nowPlayingInfoBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r1 = r1.nowPlayingInfo_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r1 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder getNowPlayingInfoBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 1
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getNowPlayingInfoFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder getNowPlayingInfoOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder> r0 = r1.nowPlayingInfoBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r1 = r1.nowPlayingInfo_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r1 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf getPlaybackQueue() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder> r0 = r1.playbackQueueBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = r1.playbackQueue_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder getPlaybackQueueBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 4
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getPlaybackQueueFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf getPlaybackQueueCapabilities() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobufOrBuilder> r0 = r1.playbackQueueCapabilitiesBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf r1 = r1.playbackQueueCapabilities_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf.Builder getPlaybackQueueCapabilitiesBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 64
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getPlaybackQueueCapabilitiesFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobufOrBuilder getPlaybackQueueCapabilitiesOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobufOrBuilder> r0 = r1.playbackQueueCapabilitiesBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf r1 = r1.playbackQueueCapabilities_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder getPlaybackQueueOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder> r0 = r1.playbackQueueBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = r1.playbackQueue_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf getPlaybackState() {
                r0 = this;
                int r0 = r0.playbackState_
                com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.PlaybackStateProtobuf_Unknown
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public double getPlaybackStateTimestamp() {
                r2 = this;
                double r0 = r2.playbackStateTimestamp_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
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
                r0 = r0 | 128(0x80, float:1.8E-43)
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getPlayerPathFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf getRequest() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder> r0 = r1.requestBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = r1.request_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder getRequestBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 256(0x100, float:3.59E-43)
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getRequestFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder getRequestOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder> r0 = r1.requestBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = r1.request_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf getSupportedCommands() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf, com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder, com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder> r0 = r1.supportedCommandsBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r1 = r1.supportedCommands_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r1 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r1 = (com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder getSupportedCommandsBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 2
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getSupportedCommandsFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder getSupportedCommandsOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf, com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder, com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder> r0 = r1.supportedCommandsBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r1 = r1.supportedCommands_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r1 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public boolean hasDisplayID() {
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

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public boolean hasDisplayName() {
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

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public boolean hasNowPlayingInfo() {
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

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public boolean hasPlaybackQueue() {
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

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public boolean hasPlaybackQueueCapabilities() {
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

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public boolean hasPlaybackState() {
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

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public boolean hasPlaybackStateTimestamp() {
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

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public boolean hasPlayerPath() {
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

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public boolean hasRequest() {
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

        @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
        public boolean hasSupportedCommands() {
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
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_SetStateMessageProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r1 = this;
                boolean r0 = r1.hasSupportedCommands()
                if (r0 == 0) goto L12
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r1 = r1.getSupportedCommands()
                boolean r1 = r1.isInitialized()
                if (r1 != 0) goto L12
                r1 = 0
                return r1
            L12:
                r1 = 1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r3) {
                r2 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.getDefaultInstance()
                if (r3 != r0) goto L7
                return r2
            L7:
                boolean r0 = r3.hasNowPlayingInfo()
                if (r0 == 0) goto L14
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = r3.getNowPlayingInfo()
                r2.mergeNowPlayingInfo(r0)
            L14:
                boolean r0 = r3.hasSupportedCommands()
                if (r0 == 0) goto L21
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r0 = r3.getSupportedCommands()
                r2.mergeSupportedCommands(r0)
            L21:
                boolean r0 = r3.hasPlaybackQueue()
                if (r0 == 0) goto L2e
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = r3.getPlaybackQueue()
                r2.mergePlaybackQueue(r0)
            L2e:
                boolean r0 = r3.hasDisplayID()
                if (r0 == 0) goto L43
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.b(r3)
                r2.displayID_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 8
                r2.bitField0_ = r0
                r2.onChanged()
            L43:
                boolean r0 = r3.hasDisplayName()
                if (r0 == 0) goto L58
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.c(r3)
                r2.displayName_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 16
                r2.bitField0_ = r0
                r2.onChanged()
            L58:
                boolean r0 = r3.hasPlaybackState()
                if (r0 == 0) goto L65
                com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r0 = r3.getPlaybackState()
                r2.setPlaybackState(r0)
            L65:
                boolean r0 = r3.hasPlaybackQueueCapabilities()
                if (r0 == 0) goto L72
                com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf r0 = r3.getPlaybackQueueCapabilities()
                r2.mergePlaybackQueueCapabilities(r0)
            L72:
                boolean r0 = r3.hasPlayerPath()
                if (r0 == 0) goto L7f
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r3.getPlayerPath()
                r2.mergePlayerPath(r0)
            L7f:
                boolean r0 = r3.hasRequest()
                if (r0 == 0) goto L8c
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = r3.getRequest()
                r2.mergeRequest(r0)
            L8c:
                boolean r0 = r3.hasPlaybackStateTimestamp()
                if (r0 == 0) goto L99
                double r0 = r3.getPlaybackStateTimestamp()
                r2.setPlaybackStateTimestamp(r0)
            L99:
                com.google.protobuf.M0 r3 = r3.getUnknownFields()
                r2.mergeUnknownFields(r3)
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r2 = (com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf) r2
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r4, com.google.protobuf.C4919x r5) throws java.io.IOException {
                r3 = this;
                r5.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto Ld3
                int r1 = r4.F()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2 = 1
                switch(r1) {
                    case 0: goto L14;
                    case 10: goto Lb8;
                    case 18: goto La5;
                    case 26: goto L92;
                    case 34: goto L84;
                    case 42: goto L77;
                    case 48: goto L5f;
                    case 66: goto L4d;
                    case 74: goto L3b;
                    case 82: goto L29;
                    case 89: goto L1c;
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
                goto Lcf
            L19:
                r4 = move-exception
                goto Lca
            L1c:
                double r1 = r4.n()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.playbackStateTimestamp_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 512(0x200, float:7.17E-43)
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L29:
                com.google.protobuf.C0 r1 = r3.getRequestFieldBuilder()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r4.w(r1, r5)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 256(0x100, float:3.59E-43)
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L3b:
                com.google.protobuf.C0 r1 = r3.getPlayerPathFieldBuilder()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r4.w(r1, r5)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 128(0x80, float:1.8E-43)
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L4d:
                com.google.protobuf.C0 r1 = r3.getPlaybackQueueCapabilitiesFieldBuilder()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r4.w(r1, r5)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 64
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L5f:
                int r1 = r4.o()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r2 = com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.forNumber(r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                if (r2 != 0) goto L6e
                r2 = 6
                r3.mergeUnknownVarintField(r2, r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L6e:
                r3.playbackState_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 32
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L77:
                com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.displayName_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 16
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L84:
                com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.displayID_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 8
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L92:
                com.google.protobuf.C0 r1 = r3.getPlaybackQueueFieldBuilder()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r4.w(r1, r5)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 4
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            La5:
                com.google.protobuf.C0 r1 = r3.getSupportedCommandsFieldBuilder()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r4.w(r1, r5)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 2
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            Lb8:
                com.google.protobuf.C0 r1 = r3.getNowPlayingInfoFieldBuilder()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r4.w(r1, r5)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | r2
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            Lca:
                java.io.IOException r4 = r4.i()     // Catch: java.lang.Throwable -> L16
                throw r4     // Catch: java.lang.Throwable -> L16
            Lcf:
                r3.onChanged()
                throw r4
            Ld3:
                r3.onChanged()
                return r3
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder mergeNowPlayingInfo(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder> r0 = r2.nowPlayingInfoBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 1
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = r2.nowPlayingInfo_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r1 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder r0 = r2.getNowPlayingInfoBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.nowPlayingInfo_ = r3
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

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder mergePlaybackQueue(com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder> r0 = r2.playbackQueueBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 4
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = r2.playbackQueue_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r2.getPlaybackQueueBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.playbackQueue_ = r3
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

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder mergePlaybackQueueCapabilities(com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobufOrBuilder> r0 = r2.playbackQueueCapabilitiesBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 64
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf r0 = r2.playbackQueueCapabilities_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf$Builder r0 = r2.getPlaybackQueueCapabilitiesBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.playbackQueueCapabilities_ = r3
                goto L22
            L1f:
                r0.g(r3)
            L22:
                int r3 = r2.bitField0_
                r3 = r3 | 64
                r2.bitField0_ = r3
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder mergePlayerPath(com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r2.playerPathBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 128(0x80, float:1.8E-43)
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
                r3 = r3 | 128(0x80, float:1.8E-43)
                r2.bitField0_ = r3
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder mergeRequest(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder> r0 = r2.requestBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 256(0x100, float:3.59E-43)
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = r2.request_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r2.getRequestBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.request_ = r3
                goto L22
            L1f:
                r0.g(r3)
            L22:
                int r3 = r2.bitField0_
                r3 = r3 | 256(0x100, float:3.59E-43)
                r2.bitField0_ = r3
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder mergeSupportedCommands(com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf, com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder, com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder> r0 = r2.supportedCommandsBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 2
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r0 = r2.supportedCommands_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r1 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder r0 = r2.getSupportedCommandsBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.supportedCommands_ = r3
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
        public final com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder setDisplayID(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.displayID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder setDisplayIDBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.displayID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder setDisplayName(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.displayName_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder setDisplayNameBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.displayName_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder setNowPlayingInfo(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder> r0 = r1.nowPlayingInfoBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r2 = r2.build()
                r1.nowPlayingInfo_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 1
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder setNowPlayingInfo(com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder> r0 = r1.nowPlayingInfoBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.nowPlayingInfo_ = r2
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

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder setPlaybackQueue(com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder> r0 = r1.playbackQueueBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r2 = r2.build()
                r1.playbackQueue_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 4
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder setPlaybackQueue(com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder> r0 = r1.playbackQueueBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.playbackQueue_ = r2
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

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder setPlaybackQueueCapabilities(com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobufOrBuilder> r0 = r1.playbackQueueCapabilitiesBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf r2 = r2.build()
                r1.playbackQueueCapabilities_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 64
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder setPlaybackQueueCapabilities(com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobufOrBuilder> r0 = r1.playbackQueueCapabilitiesBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.playbackQueueCapabilities_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r2 = r2 | 64
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder setPlaybackState(com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r2) {
                r1 = this;
                r2.getClass()
                int r0 = r1.bitField0_
                r0 = r0 | 32
                r1.bitField0_ = r0
                int r2 = r2.getNumber()
                r1.playbackState_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder setPlaybackStateTimestamp(double r1) {
                r0 = this;
                r0.playbackStateTimestamp_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 512(0x200, float:7.17E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder setPlayerPath(com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder r2) {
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
                r2 = r2 | 128(0x80, float:1.8E-43)
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder setPlayerPath(com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2) {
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
                r2 = r2 | 128(0x80, float:1.8E-43)
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder setRequest(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder> r0 = r1.requestBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r2 = r2.build()
                r1.request_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 256(0x100, float:3.59E-43)
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder setRequest(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder> r0 = r1.requestBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.request_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r2 = r2 | 256(0x100, float:3.59E-43)
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder setSupportedCommands(com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf, com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder, com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder> r0 = r1.supportedCommandsBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r2 = r2.build()
                r1.supportedCommands_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 2
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder setSupportedCommands(com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf, com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf$Builder, com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder> r0 = r1.supportedCommandsBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.supportedCommands_ = r2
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

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.PARSER = r0
            return
    }

    private SetStateMessageProtobuf() {
            r4 = this;
            r4.<init>()
            java.lang.String r0 = ""
            r4.displayID_ = r0
            r4.displayName_ = r0
            r1 = 0
            r4.playbackState_ = r1
            r2 = 0
            r4.playbackStateTimestamp_ = r2
            r2 = -1
            r4.memoizedIsInitialized = r2
            r4.displayID_ = r0
            r4.displayName_ = r0
            r4.playbackState_ = r1
            return
    }

    public /* synthetic */ SetStateMessageProtobuf(com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private SetStateMessageProtobuf(com.google.protobuf.I.b<?> r3) {
            r2 = this;
            r2.<init>(r3)
            java.lang.String r3 = ""
            r2.displayID_ = r3
            r2.displayName_ = r3
            r3 = 0
            r2.playbackState_ = r3
            r0 = 0
            r2.playbackStateTimestamp_ = r0
            r3 = -1
            r2.memoizedIsInitialized = r3
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* synthetic */ boolean access$000() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object b(com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0) {
            java.lang.Object r0 = r0.displayID_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object c(com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0) {
            java.lang.Object r0 = r0.displayName_
            return r0
    }

    public static /* bridge */ /* synthetic */ void d(com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0, int r1) {
            r0.bitField0_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void e(com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0, java.lang.Object r1) {
            r0.displayID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void f(com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0, java.lang.Object r1) {
            r0.displayName_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void g(com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0, com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r1) {
            r0.nowPlayingInfo_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_SetStateMessageProtobuf_descriptor
            return r0
    }

    public static /* bridge */ /* synthetic */ void h(com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0, com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf r1) {
            r0.playbackQueueCapabilities_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void i(com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1) {
            r0.playbackQueue_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void j(com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0, double r1) {
            r0.playbackStateTimestamp_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void k(com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0, int r1) {
            r0.playbackState_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void l(com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1) {
            r0.playerPath_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void m(com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1) {
            r0.request_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void n(com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0, com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r1) {
            r0.supportedCommands_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1) {
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf
            if (r1 != 0) goto Ld
            boolean r6 = super.equals(r7)
            return r6
        Ld:
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r7 = (com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf) r7
            boolean r1 = r6.hasNowPlayingInfo()
            boolean r2 = r7.hasNowPlayingInfo()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r6.hasNowPlayingInfo()
            if (r1 == 0) goto L30
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r1 = r6.getNowPlayingInfo()
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r2 = r7.getNowPlayingInfo()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L30
            return r3
        L30:
            boolean r1 = r6.hasSupportedCommands()
            boolean r2 = r7.hasSupportedCommands()
            if (r1 == r2) goto L3b
            return r3
        L3b:
            boolean r1 = r6.hasSupportedCommands()
            if (r1 == 0) goto L50
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r1 = r6.getSupportedCommands()
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r2 = r7.getSupportedCommands()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L50
            return r3
        L50:
            boolean r1 = r6.hasPlaybackQueue()
            boolean r2 = r7.hasPlaybackQueue()
            if (r1 == r2) goto L5b
            return r3
        L5b:
            boolean r1 = r6.hasPlaybackQueue()
            if (r1 == 0) goto L70
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = r6.getPlaybackQueue()
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r2 = r7.getPlaybackQueue()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L70
            return r3
        L70:
            boolean r1 = r6.hasDisplayID()
            boolean r2 = r7.hasDisplayID()
            if (r1 == r2) goto L7b
            return r3
        L7b:
            boolean r1 = r6.hasDisplayID()
            if (r1 == 0) goto L90
            java.lang.String r1 = r6.getDisplayID()
            java.lang.String r2 = r7.getDisplayID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L90
            return r3
        L90:
            boolean r1 = r6.hasDisplayName()
            boolean r2 = r7.hasDisplayName()
            if (r1 == r2) goto L9b
            return r3
        L9b:
            boolean r1 = r6.hasDisplayName()
            if (r1 == 0) goto Lb0
            java.lang.String r1 = r6.getDisplayName()
            java.lang.String r2 = r7.getDisplayName()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Lb0
            return r3
        Lb0:
            boolean r1 = r6.hasPlaybackState()
            boolean r2 = r7.hasPlaybackState()
            if (r1 == r2) goto Lbb
            return r3
        Lbb:
            boolean r1 = r6.hasPlaybackState()
            if (r1 == 0) goto Lc8
            int r1 = r6.playbackState_
            int r2 = r7.playbackState_
            if (r1 == r2) goto Lc8
            return r3
        Lc8:
            boolean r1 = r6.hasPlaybackQueueCapabilities()
            boolean r2 = r7.hasPlaybackQueueCapabilities()
            if (r1 == r2) goto Ld3
            return r3
        Ld3:
            boolean r1 = r6.hasPlaybackQueueCapabilities()
            if (r1 == 0) goto Le8
            com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf r1 = r6.getPlaybackQueueCapabilities()
            com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf r2 = r7.getPlaybackQueueCapabilities()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Le8
            return r3
        Le8:
            boolean r1 = r6.hasPlayerPath()
            boolean r2 = r7.hasPlayerPath()
            if (r1 == r2) goto Lf3
            return r3
        Lf3:
            boolean r1 = r6.hasPlayerPath()
            if (r1 == 0) goto L108
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = r6.getPlayerPath()
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2 = r7.getPlayerPath()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L108
            return r3
        L108:
            boolean r1 = r6.hasRequest()
            boolean r2 = r7.hasRequest()
            if (r1 == r2) goto L113
            return r3
        L113:
            boolean r1 = r6.hasRequest()
            if (r1 == 0) goto L128
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = r6.getRequest()
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r2 = r7.getRequest()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L128
            return r3
        L128:
            boolean r1 = r6.hasPlaybackStateTimestamp()
            boolean r2 = r7.hasPlaybackStateTimestamp()
            if (r1 == r2) goto L133
            return r3
        L133:
            boolean r1 = r6.hasPlaybackStateTimestamp()
            if (r1 == 0) goto L14e
            double r1 = r6.getPlaybackStateTimestamp()
            long r1 = java.lang.Double.doubleToLongBits(r1)
            double r4 = r7.getPlaybackStateTimestamp()
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L14e
            return r3
        L14e:
            com.google.protobuf.M0 r6 = r6.getUnknownFields()
            com.google.protobuf.M0 r7 = r7.getUnknownFields()
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L15d
            return r3
        L15d:
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public java.lang.String getDisplayID() {
            r2 = this;
            java.lang.Object r0 = r2.displayID_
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
            r2.displayID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getDisplayIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.displayID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.displayID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf getNowPlayingInfo() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = r0.nowPlayingInfo_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobufOrBuilder getNowPlayingInfoOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = r0.nowPlayingInfo_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.PARSER
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf getPlaybackQueue() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = r0.playbackQueue_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf getPlaybackQueueCapabilities() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf r0 = r0.playbackQueueCapabilities_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobufOrBuilder getPlaybackQueueCapabilitiesOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf r0 = r0.playbackQueueCapabilities_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder getPlaybackQueueOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = r0.playbackQueue_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf getPlaybackState() {
            r0 = this;
            int r0 = r0.playbackState_
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.PlaybackStateProtobuf_Unknown
        La:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public double getPlaybackStateTimestamp() {
            r2 = this;
            double r0 = r2.playbackStateTimestamp_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf getPlayerPath() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r0.playerPath_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r0.playerPath_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf getRequest() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = r0.request_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder getRequestOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = r0.request_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.getDefaultInstance()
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
            if (r0 == 0) goto L15
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = r4.getNowPlayingInfo()
            int r0 = com.google.protobuf.AbstractC4896k.o(r1, r0)
            goto L16
        L15:
            r0 = 0
        L16:
            int r1 = r4.bitField0_
            r2 = 2
            r1 = r1 & r2
            if (r1 == 0) goto L25
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r1 = r4.getSupportedCommands()
            int r1 = com.google.protobuf.AbstractC4896k.o(r2, r1)
            int r0 = r0 + r1
        L25:
            int r1 = r4.bitField0_
            r2 = 4
            r1 = r1 & r2
            if (r1 == 0) goto L35
            r1 = 3
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r3 = r4.getPlaybackQueue()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r3)
            int r0 = r0 + r1
        L35:
            int r1 = r4.bitField0_
            r3 = 8
            r1 = r1 & r3
            if (r1 == 0) goto L43
            java.lang.Object r1 = r4.displayID_
            int r1 = com.google.protobuf.I.computeStringSize(r2, r1)
            int r0 = r0 + r1
        L43:
            int r1 = r4.bitField0_
            r1 = r1 & 16
            if (r1 == 0) goto L51
            r1 = 5
            java.lang.Object r2 = r4.displayName_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r2)
            int r0 = r0 + r1
        L51:
            int r1 = r4.bitField0_
            r1 = r1 & 32
            if (r1 == 0) goto L5f
            r1 = 6
            int r2 = r4.playbackState_
            int r1 = com.google.protobuf.AbstractC4896k.f(r1, r2)
            int r0 = r0 + r1
        L5f:
            int r1 = r4.bitField0_
            r1 = r1 & 64
            if (r1 == 0) goto L6e
            com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf r1 = r4.getPlaybackQueueCapabilities()
            int r1 = com.google.protobuf.AbstractC4896k.o(r3, r1)
            int r0 = r0 + r1
        L6e:
            int r1 = r4.bitField0_
            r1 = r1 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L7f
            r1 = 9
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2 = r4.getPlayerPath()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r2)
            int r0 = r0 + r1
        L7f:
            int r1 = r4.bitField0_
            r1 = r1 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L90
            r1 = 10
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r2 = r4.getRequest()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r2)
            int r0 = r0 + r1
        L90:
            int r1 = r4.bitField0_
            r1 = r1 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L9d
            r1 = 11
            int r1 = com.google.protobuf.AbstractC4896k.e(r1)
            int r0 = r0 + r1
        L9d:
            com.google.protobuf.M0 r1 = r4.getUnknownFields()
            int r1 = r1.getSerializedSize()
            int r1 = r1 + r0
            r4.memoizedSize = r1
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf getSupportedCommands() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r0 = r0.supportedCommands_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r0 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SupportedCommandsProtobufOrBuilder getSupportedCommandsOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r0 = r0.supportedCommands_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r0 = com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public boolean hasDisplayID() {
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

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public boolean hasDisplayName() {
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

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public boolean hasNowPlayingInfo() {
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

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public boolean hasPlaybackQueue() {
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

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public boolean hasPlaybackQueueCapabilities() {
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

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public boolean hasPlaybackState() {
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

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public boolean hasPlaybackStateTimestamp() {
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

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public boolean hasPlayerPath() {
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

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public boolean hasRequest() {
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

    @Override // com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder
    public boolean hasSupportedCommands() {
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
            boolean r1 = r4.hasNowPlayingInfo()
            r2 = 53
            if (r1 == 0) goto L27
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r1 = r4.getNowPlayingInfo()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L27:
            boolean r1 = r4.hasSupportedCommands()
            if (r1 == 0) goto L3d
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r1 = r4.getSupportedCommands()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L3d:
            boolean r1 = r4.hasPlaybackQueue()
            if (r1 == 0) goto L53
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = r4.getPlaybackQueue()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L53:
            boolean r1 = r4.hasDisplayID()
            if (r1 == 0) goto L69
            r1 = 37
            r3 = 4
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getDisplayID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L69:
            boolean r1 = r4.hasDisplayName()
            if (r1 == 0) goto L7f
            r1 = 37
            r3 = 5
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getDisplayName()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L7f:
            boolean r1 = r4.hasPlaybackState()
            if (r1 == 0) goto L8f
            r1 = 37
            r3 = 6
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r4.playbackState_
            int r0 = r0 + r1
        L8f:
            boolean r1 = r4.hasPlaybackQueueCapabilities()
            if (r1 == 0) goto La6
            r1 = 37
            r3 = 8
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf r1 = r4.getPlaybackQueueCapabilities()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        La6:
            boolean r1 = r4.hasPlayerPath()
            if (r1 == 0) goto Lbd
            r1 = 37
            r3 = 9
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = r4.getPlayerPath()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        Lbd:
            boolean r1 = r4.hasRequest()
            if (r1 == 0) goto Ld4
            r1 = 37
            r3 = 10
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = r4.getRequest()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        Ld4:
            boolean r1 = r4.hasPlaybackStateTimestamp()
            if (r1 == 0) goto Lef
            r1 = 37
            r3 = 11
            int r0 = H4.b.a(r0, r1, r3, r2)
            double r1 = r4.getPlaybackStateTimestamp()
            long r1 = java.lang.Double.doubleToLongBits(r1)
            int r1 = com.google.protobuf.K.c(r1)
            int r0 = r0 + r1
        Lef:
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_SetStateMessageProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder.class
            r2.c(r0, r1)
            return r2
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final boolean isInitialized() {
            r3 = this;
            byte r0 = r3.memoizedIsInitialized
            r1 = 1
            if (r0 != r1) goto L6
            return r1
        L6:
            r2 = 0
            if (r0 != 0) goto La
            return r2
        La:
            boolean r0 = r3.hasSupportedCommands()
            if (r0 == 0) goto L1d
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r0 = r3.getSupportedCommands()
            boolean r0 = r0.isInitialized()
            if (r0 != 0) goto L1d
            r3.memoizedIsInitialized = r2
            return r2
        L1d:
            r3.memoizedIsInitialized = r1
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r4) throws java.io.IOException {
            r3 = this;
            int r0 = r3.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Ld
            com.apple.android.music.remoteclient.generated.NowPlayingInfoProtobuf r0 = r3.getNowPlayingInfo()
            r4.J(r1, r0)
        Ld:
            int r0 = r3.bitField0_
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L1a
            com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf r0 = r3.getSupportedCommands()
            r4.J(r1, r0)
        L1a:
            int r0 = r3.bitField0_
            r1 = 4
            r0 = r0 & r1
            if (r0 == 0) goto L28
            r0 = 3
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r2 = r3.getPlaybackQueue()
            r4.J(r0, r2)
        L28:
            int r0 = r3.bitField0_
            r2 = 8
            r0 = r0 & r2
            if (r0 == 0) goto L34
            java.lang.Object r0 = r3.displayID_
            com.google.protobuf.I.writeString(r4, r1, r0)
        L34:
            int r0 = r3.bitField0_
            r0 = r0 & 16
            if (r0 == 0) goto L40
            r0 = 5
            java.lang.Object r1 = r3.displayName_
            com.google.protobuf.I.writeString(r4, r0, r1)
        L40:
            int r0 = r3.bitField0_
            r0 = r0 & 32
            if (r0 == 0) goto L4c
            int r0 = r3.playbackState_
            r1 = 6
            r4.H(r1, r0)
        L4c:
            int r0 = r3.bitField0_
            r0 = r0 & 64
            if (r0 == 0) goto L59
            com.apple.android.music.remoteclient.generated.PlaybackQueueCapabilitiesProtobuf r0 = r3.getPlaybackQueueCapabilities()
            r4.J(r2, r0)
        L59:
            int r0 = r3.bitField0_
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L68
            r0 = 9
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = r3.getPlayerPath()
            r4.J(r0, r1)
        L68:
            int r0 = r3.bitField0_
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L77
            r0 = 10
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = r3.getRequest()
            r4.J(r0, r1)
        L77:
            int r0 = r3.bitField0_
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L84
            r0 = 11
            double r1 = r3.playbackStateTimestamp_
            r4.B(r0, r1)
        L84:
            com.google.protobuf.M0 r3 = r3.getUnknownFields()
            r3.writeTo(r4)
            return
    }
}
