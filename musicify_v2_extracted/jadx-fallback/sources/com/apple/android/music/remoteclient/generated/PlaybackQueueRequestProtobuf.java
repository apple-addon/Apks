package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class PlaybackQueueRequestProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder {
    public static final int ARTWORKHEIGHT_FIELD_NUMBER = 5;
    public static final int ARTWORKWIDTH_FIELD_NUMBER = 4;
    public static final int CACHINGPOLICY_FIELD_NUMBER = 15;
    public static final int CONTENTITEMIDENTIFIERS_FIELD_NUMBER = 12;
    public static final int CONTEXT_FIELD_NUMBER = 10;
    private static final com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf DEFAULT_INSTANCE = null;
    public static final int INCLUDEAVAILABLEARTWORKFORMATS_FIELD_NUMBER = 19;
    public static final int INCLUDEINFO_FIELD_NUMBER = 8;
    public static final int INCLUDELANGUAGEOPTIONS_FIELD_NUMBER = 9;
    public static final int INCLUDELYRICS_FIELD_NUMBER = 6;
    public static final int INCLUDEMETADATA_FIELD_NUMBER = 3;
    public static final int INCLUDEPARTICIPANTS_FIELD_NUMBER = 18;
    public static final int INCLUDESECTIONS_FIELD_NUMBER = 7;
    public static final int ISLEGACYNOWPLAYINGINFOREQUEST_FIELD_NUMBER = 17;
    public static final int LABEL_FIELD_NUMBER = 16;
    public static final int LENGTH_FIELD_NUMBER = 2;
    public static final int LOCATION_FIELD_NUMBER = 1;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf> PARSER = null;
    public static final int PLAYERPATH_FIELD_NUMBER = 14;
    public static final int REQUESTEDARTWORKFORMATS_FIELD_NUMBER = 20;
    public static final int REQUESTEDREMOTEARTWORKFORMATS_FIELD_NUMBER = 21;
    public static final int REQUESTID_FIELD_NUMBER = 11;
    public static final int RETURNCONTENTITEMASSETSINUSERCOMPLETION_FIELD_NUMBER = 13;
    private static final long serialVersionUID = 0;
    private double artworkHeight_;
    private double artworkWidth_;
    private int bitField0_;
    private int cachingPolicy_;
    private com.google.protobuf.Q contentItemIdentifiers_;
    private com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf context_;
    private boolean includeAvailableArtworkFormats_;
    private boolean includeInfo_;
    private boolean includeLanguageOptions_;
    private boolean includeLyrics_;
    private boolean includeMetadata_;
    private boolean includeParticipants_;
    private boolean includeSections_;
    private boolean isLegacyNowPlayingInfoRequest_;
    private volatile java.lang.Object label_;
    private int length_;
    private int location_;
    private byte memoizedIsInitialized;
    private com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf playerPath_;
    private volatile java.lang.Object requestID_;
    private com.google.protobuf.Q requestedArtworkFormats_;
    private com.google.protobuf.Q requestedRemoteArtworkFormats_;
    private boolean returnContentItemAssetsInUserCompletion_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder {
        private double artworkHeight_;
        private double artworkWidth_;
        private int bitField0_;
        private int cachingPolicy_;
        private com.google.protobuf.Q contentItemIdentifiers_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf.Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder> contextBuilder_;
        private com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf context_;
        private boolean includeAvailableArtworkFormats_;
        private boolean includeInfo_;
        private boolean includeLanguageOptions_;
        private boolean includeLyrics_;
        private boolean includeMetadata_;
        private boolean includeParticipants_;
        private boolean includeSections_;
        private boolean isLegacyNowPlayingInfoRequest_;
        private java.lang.Object label_;
        private int length_;
        private int location_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> playerPathBuilder_;
        private com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf playerPath_;
        private java.lang.Object requestID_;
        private com.google.protobuf.Q requestedArtworkFormats_;
        private com.google.protobuf.Q requestedRemoteArtworkFormats_;
        private boolean returnContentItemAssetsInUserCompletion_;

        private Builder() {
                r2 = this;
                r2.<init>()
                java.lang.String r0 = ""
                r2.requestID_ = r0
                com.google.protobuf.P r1 = com.google.protobuf.P.f55801c
                r2.contentItemIdentifiers_ = r1
                r2.label_ = r0
                r2.requestedArtworkFormats_ = r1
                r2.requestedRemoteArtworkFormats_ = r1
                r2.maybeForceBuilderInitialization()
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
                r1.requestID_ = r2
                com.google.protobuf.P r0 = com.google.protobuf.P.f55801c
                r1.contentItemIdentifiers_ = r0
                r1.label_ = r2
                r1.requestedArtworkFormats_ = r0
                r1.requestedRemoteArtworkFormats_ = r0
                r1.maybeForceBuilderInitialization()
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r6) {
                r5 = this;
                int r0 = r5.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                int r1 = r5.location_
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.w(r6, r1)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 2
                if (r2 == 0) goto L19
                int r2 = r5.length_
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.v(r6, r2)
                r1 = r1 | 2
            L19:
                r2 = r0 & 4
                if (r2 == 0) goto L24
                boolean r2 = r5.includeMetadata_
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.q(r6, r2)
                r1 = r1 | 4
            L24:
                r2 = r0 & 8
                if (r2 == 0) goto L2f
                double r2 = r5.artworkWidth_
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.h(r6, r2)
                r1 = r1 | 8
            L2f:
                r2 = r0 & 16
                if (r2 == 0) goto L3a
                double r2 = r5.artworkHeight_
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.g(r6, r2)
                r1 = r1 | 16
            L3a:
                r2 = r0 & 32
                if (r2 == 0) goto L45
                boolean r2 = r5.includeLyrics_
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.p(r6, r2)
                r1 = r1 | 32
            L45:
                r2 = r0 & 64
                if (r2 == 0) goto L50
                boolean r2 = r5.includeSections_
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.s(r6, r2)
                r1 = r1 | 64
            L50:
                r2 = r0 & 128(0x80, float:1.8E-43)
                if (r2 == 0) goto L5b
                boolean r2 = r5.includeInfo_
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.n(r6, r2)
                r1 = r1 | 128(0x80, float:1.8E-43)
            L5b:
                r2 = r0 & 256(0x100, float:3.59E-43)
                if (r2 == 0) goto L66
                boolean r2 = r5.includeLanguageOptions_
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.o(r6, r2)
                r1 = r1 | 256(0x100, float:3.59E-43)
            L66:
                r2 = r0 & 512(0x200, float:7.17E-43)
                if (r2 == 0) goto L7c
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder> r2 = r5.contextBuilder_
                if (r2 != 0) goto L71
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r2 = r5.context_
                goto L77
            L71:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r2 = (com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf) r2
            L77:
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.l(r6, r2)
                r1 = r1 | 512(0x200, float:7.17E-43)
            L7c:
                r2 = r0 & 1024(0x400, float:1.435E-42)
                if (r2 == 0) goto L87
                java.lang.Object r2 = r5.requestID_
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.y(r6, r2)
                r1 = r1 | 1024(0x400, float:1.435E-42)
            L87:
                r2 = r0 & 4096(0x1000, float:5.74E-42)
                if (r2 == 0) goto L92
                boolean r2 = r5.returnContentItemAssetsInUserCompletion_
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.B(r6, r2)
                r1 = r1 | 2048(0x800, float:2.87E-42)
            L92:
                r2 = r0 & 8192(0x2000, float:1.148E-41)
                if (r2 == 0) goto La8
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r2 = r5.playerPathBuilder_
                if (r2 != 0) goto L9d
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2 = r5.playerPath_
                goto La3
            L9d:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf) r2
            La3:
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.x(r6, r2)
                r1 = r1 | 4096(0x1000, float:5.74E-42)
            La8:
                r2 = r0 & 16384(0x4000, float:2.2959E-41)
                if (r2 == 0) goto Lb3
                int r2 = r5.cachingPolicy_
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.j(r6, r2)
                r1 = r1 | 8192(0x2000, float:1.148E-41)
            Lb3:
                r2 = 32768(0x8000, float:4.5918E-41)
                r3 = r0 & r2
                if (r3 == 0) goto Lc1
                java.lang.Object r3 = r5.label_
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.u(r6, r3)
                r1 = r1 | 16384(0x4000, float:2.2959E-41)
            Lc1:
                r3 = 65536(0x10000, float:9.1835E-41)
                r4 = r0 & r3
                if (r4 == 0) goto Lcd
                boolean r4 = r5.isLegacyNowPlayingInfoRequest_
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.t(r6, r4)
                r1 = r1 | r2
            Lcd:
                r2 = 131072(0x20000, float:1.83671E-40)
                r4 = r0 & r2
                if (r4 == 0) goto Ld9
                boolean r4 = r5.includeParticipants_
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.r(r6, r4)
                r1 = r1 | r3
            Ld9:
                r3 = 262144(0x40000, float:3.67342E-40)
                r0 = r0 & r3
                if (r0 == 0) goto Le4
                boolean r5 = r5.includeAvailableArtworkFormats_
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.m(r6, r5)
                r1 = r1 | r2
            Le4:
                int r5 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.a(r6)
                r5 = r5 | r1
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.i(r6, r5)
                return
        }

        private void buildPartialRepeatedFields(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r3) {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & 2048(0x800, float:2.87E-42)
                if (r0 == 0) goto L14
                com.google.protobuf.Q r0 = r2.contentItemIdentifiers_
                com.google.protobuf.Q r0 = r0.o()
                r2.contentItemIdentifiers_ = r0
                int r0 = r2.bitField0_
                r0 = r0 & (-2049(0xfffffffffffff7ff, float:NaN))
                r2.bitField0_ = r0
            L14:
                com.google.protobuf.Q r0 = r2.contentItemIdentifiers_
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.k(r3, r0)
                int r0 = r2.bitField0_
                r1 = 524288(0x80000, float:7.34684E-40)
                r0 = r0 & r1
                if (r0 == 0) goto L30
                com.google.protobuf.Q r0 = r2.requestedArtworkFormats_
                com.google.protobuf.Q r0 = r0.o()
                r2.requestedArtworkFormats_ = r0
                int r0 = r2.bitField0_
                r1 = -524289(0xfffffffffff7ffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
            L30:
                com.google.protobuf.Q r0 = r2.requestedArtworkFormats_
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.z(r3, r0)
                int r0 = r2.bitField0_
                r1 = 1048576(0x100000, float:1.469368E-39)
                r0 = r0 & r1
                if (r0 == 0) goto L4c
                com.google.protobuf.Q r0 = r2.requestedRemoteArtworkFormats_
                com.google.protobuf.Q r0 = r0.o()
                r2.requestedRemoteArtworkFormats_ = r0
                int r0 = r2.bitField0_
                r1 = -1048577(0xffffffffffefffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
            L4c:
                com.google.protobuf.Q r2 = r2.requestedRemoteArtworkFormats_
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.A(r3, r2)
                return
        }

        private void ensureContentItemIdentifiersIsMutable() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & 2048(0x800, float:2.87E-42)
                if (r0 != 0) goto L15
                com.google.protobuf.P r0 = new com.google.protobuf.P
                com.google.protobuf.Q r1 = r2.contentItemIdentifiers_
                r0.<init>(r1)
                r2.contentItemIdentifiers_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 2048(0x800, float:2.87E-42)
                r2.bitField0_ = r0
            L15:
                return
        }

        private void ensureRequestedArtworkFormatsIsMutable() {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = 524288(0x80000, float:7.34684E-40)
                r0 = r0 & r1
                if (r0 != 0) goto L15
                com.google.protobuf.P r0 = new com.google.protobuf.P
                com.google.protobuf.Q r2 = r3.requestedArtworkFormats_
                r0.<init>(r2)
                r3.requestedArtworkFormats_ = r0
                int r0 = r3.bitField0_
                r0 = r0 | r1
                r3.bitField0_ = r0
            L15:
                return
        }

        private void ensureRequestedRemoteArtworkFormatsIsMutable() {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = 1048576(0x100000, float:1.469368E-39)
                r0 = r0 & r1
                if (r0 != 0) goto L15
                com.google.protobuf.P r0 = new com.google.protobuf.P
                com.google.protobuf.Q r2 = r3.requestedRemoteArtworkFormats_
                r0.<init>(r2)
                r3.requestedRemoteArtworkFormats_ = r0
                int r0 = r3.bitField0_
                r0 = r0 | r1
                r3.bitField0_ = r0
            L15:
                return
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf.Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder> getContextFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder> r0 = r4.contextBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r1 = r4.getContext()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.contextBuilder_ = r0
                r0 = 0
                r4.context_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder> r4 = r4.contextBuilder_
                return r4
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_PlaybackQueueRequestProtobuf_descriptor
                return r0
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
                boolean r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.access$000()
                if (r0 == 0) goto Lc
                r1.getContextFieldBuilder()
                r1.getPlayerPathFieldBuilder()
            Lc:
                return
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder addAllContentItemIdentifiers(java.lang.Iterable<java.lang.String> r2) {
                r1 = this;
                r1.ensureContentItemIdentifiersIsMutable()
                com.google.protobuf.Q r0 = r1.contentItemIdentifiers_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder addAllRequestedArtworkFormats(java.lang.Iterable<java.lang.String> r2) {
                r1 = this;
                r1.ensureRequestedArtworkFormatsIsMutable()
                com.google.protobuf.Q r0 = r1.requestedArtworkFormats_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder addAllRequestedRemoteArtworkFormats(java.lang.Iterable<java.lang.String> r2) {
                r1 = this;
                r1.ensureRequestedRemoteArtworkFormatsIsMutable()
                com.google.protobuf.Q r0 = r1.requestedRemoteArtworkFormats_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder addContentItemIdentifiers(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.ensureContentItemIdentifiersIsMutable()
                com.google.protobuf.Q r0 = r1.contentItemIdentifiers_
                r0.add(r2)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder addContentItemIdentifiersBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.ensureContentItemIdentifiersIsMutable()
                com.google.protobuf.Q r0 = r1.contentItemIdentifiers_
                r0.G(r2)
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder addRequestedArtworkFormats(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.ensureRequestedArtworkFormatsIsMutable()
                com.google.protobuf.Q r0 = r1.requestedArtworkFormats_
                r0.add(r2)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder addRequestedArtworkFormatsBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.ensureRequestedArtworkFormatsIsMutable()
                com.google.protobuf.Q r0 = r1.requestedArtworkFormats_
                r0.G(r2)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder addRequestedRemoteArtworkFormats(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.ensureRequestedRemoteArtworkFormatsIsMutable()
                com.google.protobuf.Q r0 = r1.requestedRemoteArtworkFormats_
                r0.add(r2)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder addRequestedRemoteArtworkFormatsBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.ensureRequestedRemoteArtworkFormatsIsMutable()
                com.google.protobuf.Q r0 = r1.requestedRemoteArtworkFormats_
                r0.G(r2)
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = new com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf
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
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder clear() {
                r5 = this;
                super.clear()
                r0 = 0
                r5.bitField0_ = r0
                r5.location_ = r0
                r5.length_ = r0
                r5.includeMetadata_ = r0
                r1 = 0
                r5.artworkWidth_ = r1
                r5.artworkHeight_ = r1
                r5.includeLyrics_ = r0
                r5.includeSections_ = r0
                r5.includeInfo_ = r0
                r5.includeLanguageOptions_ = r0
                r1 = 0
                r5.context_ = r1
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder> r2 = r5.contextBuilder_
                if (r2 == 0) goto L25
                r2.f55632a = r1
                r5.contextBuilder_ = r1
            L25:
                java.lang.String r2 = ""
                r5.requestID_ = r2
                com.google.protobuf.P r3 = com.google.protobuf.P.f55801c
                r5.contentItemIdentifiers_ = r3
                r5.bitField0_ = r0
                r5.returnContentItemAssetsInUserCompletion_ = r0
                r5.playerPath_ = r1
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r4 = r5.playerPathBuilder_
                if (r4 == 0) goto L3b
                r4.f55632a = r1
                r5.playerPathBuilder_ = r1
            L3b:
                r5.cachingPolicy_ = r0
                r5.label_ = r2
                r5.isLegacyNowPlayingInfoRequest_ = r0
                r5.includeParticipants_ = r0
                r5.includeAvailableArtworkFormats_ = r0
                r5.requestedArtworkFormats_ = r3
                r5.requestedRemoteArtworkFormats_ = r3
                r5.bitField0_ = r0
                return r5
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder clearArtworkHeight() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-17)
                r2.bitField0_ = r0
                r0 = 0
                r2.artworkHeight_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder clearArtworkWidth() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-9)
                r2.bitField0_ = r0
                r0 = 0
                r2.artworkWidth_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder clearCachingPolicy() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-16385(0xffffffffffffbfff, float:NaN))
                r1.bitField0_ = r0
                r0 = 0
                r1.cachingPolicy_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder clearContentItemIdentifiers() {
                r1 = this;
                com.google.protobuf.P r0 = com.google.protobuf.P.f55801c
                r1.contentItemIdentifiers_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-2049(0xfffffffffffff7ff, float:NaN))
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder clearContext() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-513(0xfffffffffffffdff, float:NaN))
                r2.bitField0_ = r0
                r0 = 0
                r2.context_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder> r1 = r2.contextBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.contextBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder clearIncludeAvailableArtworkFormats() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -262145(0xfffffffffffbffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.includeAvailableArtworkFormats_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder clearIncludeInfo() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-129(0xffffffffffffff7f, float:NaN))
                r1.bitField0_ = r0
                r0 = 0
                r1.includeInfo_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder clearIncludeLanguageOptions() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-257(0xfffffffffffffeff, float:NaN))
                r1.bitField0_ = r0
                r0 = 0
                r1.includeLanguageOptions_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder clearIncludeLyrics() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-33)
                r1.bitField0_ = r0
                r0 = 0
                r1.includeLyrics_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder clearIncludeMetadata() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
                r0 = 0
                r1.includeMetadata_ = r0
                r1.onChanged()
                return r1
        }

        @java.lang.Deprecated
        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder clearIncludeParticipants() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -131073(0xfffffffffffdffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.includeParticipants_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder clearIncludeSections() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-65)
                r1.bitField0_ = r0
                r0 = 0
                r1.includeSections_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder clearIsLegacyNowPlayingInfoRequest() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -65537(0xfffffffffffeffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.isLegacyNowPlayingInfoRequest_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder clearLabel() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getLabel()
                r2.label_ = r0
                int r0 = r2.bitField0_
                r1 = -32769(0xffffffffffff7fff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder clearLength() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
                r0 = 0
                r1.length_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder clearLocation() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r0 = 0
                r1.location_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder clearPlayerPath() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-8193(0xffffffffffffdfff, float:NaN))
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

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder clearRequestID() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getRequestID()
                r1.requestID_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-1025(0xfffffffffffffbff, float:NaN))
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder clearRequestedArtworkFormats() {
                r2 = this;
                com.google.protobuf.P r0 = com.google.protobuf.P.f55801c
                r2.requestedArtworkFormats_ = r0
                int r0 = r2.bitField0_
                r1 = -524289(0xfffffffffff7ffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder clearRequestedRemoteArtworkFormats() {
                r2 = this;
                com.google.protobuf.P r0 = com.google.protobuf.P.f55801c
                r2.requestedRemoteArtworkFormats_ = r0
                int r0 = r2.bitField0_
                r1 = -1048577(0xffffffffffefffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder clearReturnContentItemAssetsInUserCompletion() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-4097(0xffffffffffffefff, float:NaN))
                r1.bitField0_ = r0
                r0 = 0
                r1.returnContentItemAssetsInUserCompletion_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public double getArtworkHeight() {
                r2 = this;
                double r0 = r2.artworkHeight_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public double getArtworkWidth() {
                r2 = this;
                double r0 = r2.artworkWidth_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public int getCachingPolicy() {
                r0 = this;
                int r0 = r0.cachingPolicy_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public java.lang.String getContentItemIdentifiers(int r1) {
                r0 = this;
                com.google.protobuf.Q r0 = r0.contentItemIdentifiers_
                java.lang.Object r0 = r0.get(r1)
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getContentItemIdentifiersBytes(int r1) {
                r0 = this;
                com.google.protobuf.Q r0 = r0.contentItemIdentifiers_
                com.google.protobuf.h r0 = r0.t(r1)
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public int getContentItemIdentifiersCount() {
                r0 = this;
                com.google.protobuf.Q r0 = r0.contentItemIdentifiers_
                int r0 = r0.size()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public com.google.protobuf.w0 getContentItemIdentifiersList() {
                r0 = this;
                com.google.protobuf.Q r0 = r0.contentItemIdentifiers_
                com.google.protobuf.Q r0 = r0.o()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public /* bridge */ /* synthetic */ java.util.List getContentItemIdentifiersList() {
                r0 = this;
                com.google.protobuf.w0 r0 = r0.getContentItemIdentifiersList()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf getContext() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder> r0 = r1.contextBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r1 = r1.context_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf.Builder getContextBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 512(0x200, float:7.17E-43)
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getContextFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder getContextOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder> r0 = r1.contextBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r1 = r1.context_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_PlaybackQueueRequestProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean getIncludeAvailableArtworkFormats() {
                r0 = this;
                boolean r0 = r0.includeAvailableArtworkFormats_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean getIncludeInfo() {
                r0 = this;
                boolean r0 = r0.includeInfo_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean getIncludeLanguageOptions() {
                r0 = this;
                boolean r0 = r0.includeLanguageOptions_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean getIncludeLyrics() {
                r0 = this;
                boolean r0 = r0.includeLyrics_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean getIncludeMetadata() {
                r0 = this;
                boolean r0 = r0.includeMetadata_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        @java.lang.Deprecated
        public boolean getIncludeParticipants() {
                r0 = this;
                boolean r0 = r0.includeParticipants_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean getIncludeSections() {
                r0 = this;
                boolean r0 = r0.includeSections_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean getIsLegacyNowPlayingInfoRequest() {
                r0 = this;
                boolean r0 = r0.isLegacyNowPlayingInfoRequest_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public java.lang.String getLabel() {
                r2 = this;
                java.lang.Object r0 = r2.label_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.label_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getLabelBytes() {
                r2 = this;
                java.lang.Object r0 = r2.label_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.label_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public int getLength() {
                r0 = this;
                int r0 = r0.length_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public int getLocation() {
                r0 = this;
                int r0 = r0.location_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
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
                r0 = r0 | 8192(0x2000, float:1.148E-41)
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getPlayerPathFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public java.lang.String getRequestID() {
                r2 = this;
                java.lang.Object r0 = r2.requestID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.requestID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getRequestIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.requestID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.requestID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public java.lang.String getRequestedArtworkFormats(int r1) {
                r0 = this;
                com.google.protobuf.Q r0 = r0.requestedArtworkFormats_
                java.lang.Object r0 = r0.get(r1)
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getRequestedArtworkFormatsBytes(int r1) {
                r0 = this;
                com.google.protobuf.Q r0 = r0.requestedArtworkFormats_
                com.google.protobuf.h r0 = r0.t(r1)
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public int getRequestedArtworkFormatsCount() {
                r0 = this;
                com.google.protobuf.Q r0 = r0.requestedArtworkFormats_
                int r0 = r0.size()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public com.google.protobuf.w0 getRequestedArtworkFormatsList() {
                r0 = this;
                com.google.protobuf.Q r0 = r0.requestedArtworkFormats_
                com.google.protobuf.Q r0 = r0.o()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public /* bridge */ /* synthetic */ java.util.List getRequestedArtworkFormatsList() {
                r0 = this;
                com.google.protobuf.w0 r0 = r0.getRequestedArtworkFormatsList()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public java.lang.String getRequestedRemoteArtworkFormats(int r1) {
                r0 = this;
                com.google.protobuf.Q r0 = r0.requestedRemoteArtworkFormats_
                java.lang.Object r0 = r0.get(r1)
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getRequestedRemoteArtworkFormatsBytes(int r1) {
                r0 = this;
                com.google.protobuf.Q r0 = r0.requestedRemoteArtworkFormats_
                com.google.protobuf.h r0 = r0.t(r1)
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public int getRequestedRemoteArtworkFormatsCount() {
                r0 = this;
                com.google.protobuf.Q r0 = r0.requestedRemoteArtworkFormats_
                int r0 = r0.size()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public com.google.protobuf.w0 getRequestedRemoteArtworkFormatsList() {
                r0 = this;
                com.google.protobuf.Q r0 = r0.requestedRemoteArtworkFormats_
                com.google.protobuf.Q r0 = r0.o()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public /* bridge */ /* synthetic */ java.util.List getRequestedRemoteArtworkFormatsList() {
                r0 = this;
                com.google.protobuf.w0 r0 = r0.getRequestedRemoteArtworkFormatsList()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean getReturnContentItemAssetsInUserCompletion() {
                r0 = this;
                boolean r0 = r0.returnContentItemAssetsInUserCompletion_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasArtworkHeight() {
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

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasArtworkWidth() {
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

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasCachingPolicy() {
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

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasContext() {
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

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasIncludeAvailableArtworkFormats() {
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

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasIncludeInfo() {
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

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasIncludeLanguageOptions() {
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

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasIncludeLyrics() {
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

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasIncludeMetadata() {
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

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        @java.lang.Deprecated
        public boolean hasIncludeParticipants() {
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

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasIncludeSections() {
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

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasIsLegacyNowPlayingInfoRequest() {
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

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasLabel() {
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

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasLength() {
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

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasLocation() {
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

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasPlayerPath() {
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

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasRequestID() {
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

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
        public boolean hasReturnContentItemAssetsInUserCompletion() {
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

        @Override // com.google.protobuf.I.b
        public com.google.protobuf.I.f internalGetFieldAccessorTable() {
                r2 = this;
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_PlaybackQueueRequestProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder mergeContext(com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder> r0 = r2.contextBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 512(0x200, float:7.17E-43)
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r0 = r2.context_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf$Builder r0 = r2.getContextBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.context_ = r3
                goto L22
            L1f:
                r0.g(r3)
            L22:
                int r3 = r2.bitField0_
                r3 = r3 | 512(0x200, float:7.17E-43)
                r2.bitField0_ = r3
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r3) {
                r2 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.getDefaultInstance()
                if (r3 != r0) goto L7
                return r2
            L7:
                boolean r0 = r3.hasLocation()
                if (r0 == 0) goto L14
                int r0 = r3.getLocation()
                r2.setLocation(r0)
            L14:
                boolean r0 = r3.hasLength()
                if (r0 == 0) goto L21
                int r0 = r3.getLength()
                r2.setLength(r0)
            L21:
                boolean r0 = r3.hasIncludeMetadata()
                if (r0 == 0) goto L2e
                boolean r0 = r3.getIncludeMetadata()
                r2.setIncludeMetadata(r0)
            L2e:
                boolean r0 = r3.hasArtworkWidth()
                if (r0 == 0) goto L3b
                double r0 = r3.getArtworkWidth()
                r2.setArtworkWidth(r0)
            L3b:
                boolean r0 = r3.hasArtworkHeight()
                if (r0 == 0) goto L48
                double r0 = r3.getArtworkHeight()
                r2.setArtworkHeight(r0)
            L48:
                boolean r0 = r3.hasIncludeLyrics()
                if (r0 == 0) goto L55
                boolean r0 = r3.getIncludeLyrics()
                r2.setIncludeLyrics(r0)
            L55:
                boolean r0 = r3.hasIncludeSections()
                if (r0 == 0) goto L62
                boolean r0 = r3.getIncludeSections()
                r2.setIncludeSections(r0)
            L62:
                boolean r0 = r3.hasIncludeInfo()
                if (r0 == 0) goto L6f
                boolean r0 = r3.getIncludeInfo()
                r2.setIncludeInfo(r0)
            L6f:
                boolean r0 = r3.hasIncludeLanguageOptions()
                if (r0 == 0) goto L7c
                boolean r0 = r3.getIncludeLanguageOptions()
                r2.setIncludeLanguageOptions(r0)
            L7c:
                boolean r0 = r3.hasContext()
                if (r0 == 0) goto L89
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r0 = r3.getContext()
                r2.mergeContext(r0)
            L89:
                boolean r0 = r3.hasRequestID()
                if (r0 == 0) goto L9e
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.d(r3)
                r2.requestID_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 1024(0x400, float:1.435E-42)
                r2.bitField0_ = r0
                r2.onChanged()
            L9e:
                com.google.protobuf.Q r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.b(r3)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto Lcc
                com.google.protobuf.Q r0 = r2.contentItemIdentifiers_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto Lbd
                com.google.protobuf.Q r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.b(r3)
                r2.contentItemIdentifiers_ = r0
                int r0 = r2.bitField0_
                r0 = r0 & (-2049(0xfffffffffffff7ff, float:NaN))
                r2.bitField0_ = r0
                goto Lc9
            Lbd:
                r2.ensureContentItemIdentifiersIsMutable()
                com.google.protobuf.Q r0 = r2.contentItemIdentifiers_
                com.google.protobuf.Q r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.b(r3)
                r0.addAll(r1)
            Lc9:
                r2.onChanged()
            Lcc:
                boolean r0 = r3.hasReturnContentItemAssetsInUserCompletion()
                if (r0 == 0) goto Ld9
                boolean r0 = r3.getReturnContentItemAssetsInUserCompletion()
                r2.setReturnContentItemAssetsInUserCompletion(r0)
            Ld9:
                boolean r0 = r3.hasPlayerPath()
                if (r0 == 0) goto Le6
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r3.getPlayerPath()
                r2.mergePlayerPath(r0)
            Le6:
                boolean r0 = r3.hasCachingPolicy()
                if (r0 == 0) goto Lf3
                int r0 = r3.getCachingPolicy()
                r2.setCachingPolicy(r0)
            Lf3:
                boolean r0 = r3.hasLabel()
                if (r0 == 0) goto L10a
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.c(r3)
                r2.label_ = r0
                int r0 = r2.bitField0_
                r1 = 32768(0x8000, float:4.5918E-41)
                r0 = r0 | r1
                r2.bitField0_ = r0
                r2.onChanged()
            L10a:
                boolean r0 = r3.hasIsLegacyNowPlayingInfoRequest()
                if (r0 == 0) goto L117
                boolean r0 = r3.getIsLegacyNowPlayingInfoRequest()
                r2.setIsLegacyNowPlayingInfoRequest(r0)
            L117:
                boolean r0 = r3.hasIncludeParticipants()
                if (r0 == 0) goto L124
                boolean r0 = r3.getIncludeParticipants()
                r2.setIncludeParticipants(r0)
            L124:
                boolean r0 = r3.hasIncludeAvailableArtworkFormats()
                if (r0 == 0) goto L131
                boolean r0 = r3.getIncludeAvailableArtworkFormats()
                r2.setIncludeAvailableArtworkFormats(r0)
            L131:
                com.google.protobuf.Q r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.e(r3)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L161
                com.google.protobuf.Q r0 = r2.requestedArtworkFormats_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L152
                com.google.protobuf.Q r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.e(r3)
                r2.requestedArtworkFormats_ = r0
                int r0 = r2.bitField0_
                r1 = -524289(0xfffffffffff7ffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                goto L15e
            L152:
                r2.ensureRequestedArtworkFormatsIsMutable()
                com.google.protobuf.Q r0 = r2.requestedArtworkFormats_
                com.google.protobuf.Q r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.e(r3)
                r0.addAll(r1)
            L15e:
                r2.onChanged()
            L161:
                com.google.protobuf.Q r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.f(r3)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L191
                com.google.protobuf.Q r0 = r2.requestedRemoteArtworkFormats_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L182
                com.google.protobuf.Q r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.f(r3)
                r2.requestedRemoteArtworkFormats_ = r0
                int r0 = r2.bitField0_
                r1 = -1048577(0xffffffffffefffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                goto L18e
            L182:
                r2.ensureRequestedRemoteArtworkFormatsIsMutable()
                com.google.protobuf.Q r0 = r2.requestedRemoteArtworkFormats_
                com.google.protobuf.Q r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.f(r3)
                r0.addAll(r1)
            L18e:
                r2.onChanged()
            L191:
                com.google.protobuf.M0 r3 = r3.getUnknownFields()
                r2.mergeUnknownFields(r3)
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r2 = (com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf) r2
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r4, com.google.protobuf.C4919x r5) throws java.io.IOException {
                r3 = this;
                r5.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto L152
                int r1 = r4.F()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2 = 1
                switch(r1) {
                    case 0: goto L14;
                    case 8: goto L13c;
                    case 16: goto L12e;
                    case 24: goto L120;
                    case 33: goto L112;
                    case 41: goto L104;
                    case 48: goto Lf6;
                    case 56: goto Le8;
                    case 64: goto Lda;
                    case 72: goto Lcc;
                    case 82: goto Lb9;
                    case 90: goto Lab;
                    case 98: goto L9d;
                    case 104: goto L8f;
                    case 114: goto L7c;
                    case 120: goto L6f;
                    case 130: goto L60;
                    case 136: goto L52;
                    case 144: goto L44;
                    case 152: goto L36;
                    case 162: goto L29;
                    case 170: goto L1c;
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
                goto L14e
            L19:
                r4 = move-exception
                goto L149
            L1c:
                com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.ensureRequestedRemoteArtworkFormatsIsMutable()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.Q r2 = r3.requestedRemoteArtworkFormats_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2.G(r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L29:
                com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.ensureRequestedArtworkFormatsIsMutable()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.Q r2 = r3.requestedArtworkFormats_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2.G(r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L36:
                boolean r1 = r4.l()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.includeAvailableArtworkFormats_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2 = 262144(0x40000, float:3.67342E-40)
                r1 = r1 | r2
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L44:
                boolean r1 = r4.l()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.includeParticipants_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2 = 131072(0x20000, float:1.83671E-40)
                r1 = r1 | r2
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L52:
                boolean r1 = r4.l()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.isLegacyNowPlayingInfoRequest_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2 = 65536(0x10000, float:9.1835E-41)
                r1 = r1 | r2
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L60:
                com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.label_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2 = 32768(0x8000, float:4.5918E-41)
                r1 = r1 | r2
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L6f:
                int r1 = r4.t()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.cachingPolicy_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 16384(0x4000, float:2.2959E-41)
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L7c:
                com.google.protobuf.C0 r1 = r3.getPlayerPathFieldBuilder()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r4.w(r1, r5)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 8192(0x2000, float:1.148E-41)
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L8f:
                boolean r1 = r4.l()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.returnContentItemAssetsInUserCompletion_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 4096(0x1000, float:5.74E-42)
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L9d:
                com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.ensureContentItemIdentifiersIsMutable()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.Q r2 = r3.contentItemIdentifiers_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2.G(r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            Lab:
                com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.requestID_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 1024(0x400, float:1.435E-42)
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            Lb9:
                com.google.protobuf.C0 r1 = r3.getContextFieldBuilder()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r4.w(r1, r5)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 512(0x200, float:7.17E-43)
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            Lcc:
                boolean r1 = r4.l()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.includeLanguageOptions_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 256(0x100, float:3.59E-43)
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            Lda:
                boolean r1 = r4.l()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.includeInfo_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 128(0x80, float:1.8E-43)
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            Le8:
                boolean r1 = r4.l()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.includeSections_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 64
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            Lf6:
                boolean r1 = r4.l()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.includeLyrics_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 32
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L104:
                double r1 = r4.n()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.artworkHeight_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 16
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L112:
                double r1 = r4.n()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.artworkWidth_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 8
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L120:
                boolean r1 = r4.l()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.includeMetadata_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 4
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L12e:
                int r1 = r4.t()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.length_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 2
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L13c:
                int r1 = r4.t()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.location_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | r2
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L149:
                java.io.IOException r4 = r4.i()     // Catch: java.lang.Throwable -> L16
                throw r4     // Catch: java.lang.Throwable -> L16
            L14e:
                r3.onChanged()
                throw r4
            L152:
                r3.onChanged()
                return r3
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder mergePlayerPath(com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r2.playerPathBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 8192(0x2000, float:1.148E-41)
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
                r3 = r3 | 8192(0x2000, float:1.148E-41)
                r2.bitField0_ = r3
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder setArtworkHeight(double r1) {
                r0 = this;
                r0.artworkHeight_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder setArtworkWidth(double r1) {
                r0 = this;
                r0.artworkWidth_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder setCachingPolicy(int r1) {
                r0 = this;
                r0.cachingPolicy_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16384(0x4000, float:2.2959E-41)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder setContentItemIdentifiers(int r2, java.lang.String r3) {
                r1 = this;
                r3.getClass()
                r1.ensureContentItemIdentifiersIsMutable()
                com.google.protobuf.Q r0 = r1.contentItemIdentifiers_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder setContext(com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder> r0 = r1.contextBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r2 = r2.build()
                r1.context_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 512(0x200, float:7.17E-43)
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder setContext(com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder> r0 = r1.contextBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.context_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r2 = r2 | 512(0x200, float:7.17E-43)
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder setIncludeAvailableArtworkFormats(boolean r2) {
                r1 = this;
                r1.includeAvailableArtworkFormats_ = r2
                int r2 = r1.bitField0_
                r0 = 262144(0x40000, float:3.67342E-40)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder setIncludeInfo(boolean r1) {
                r0 = this;
                r0.includeInfo_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 128(0x80, float:1.8E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder setIncludeLanguageOptions(boolean r1) {
                r0 = this;
                r0.includeLanguageOptions_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 256(0x100, float:3.59E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder setIncludeLyrics(boolean r1) {
                r0 = this;
                r0.includeLyrics_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 32
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder setIncludeMetadata(boolean r1) {
                r0 = this;
                r0.includeMetadata_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @java.lang.Deprecated
        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder setIncludeParticipants(boolean r2) {
                r1 = this;
                r1.includeParticipants_ = r2
                int r2 = r1.bitField0_
                r0 = 131072(0x20000, float:1.83671E-40)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder setIncludeSections(boolean r1) {
                r0 = this;
                r0.includeSections_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 64
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder setIsLegacyNowPlayingInfoRequest(boolean r2) {
                r1 = this;
                r1.isLegacyNowPlayingInfoRequest_ = r2
                int r2 = r1.bitField0_
                r0 = 65536(0x10000, float:9.1835E-41)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder setLabel(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.label_ = r2
                int r2 = r1.bitField0_
                r0 = 32768(0x8000, float:4.5918E-41)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder setLabelBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.label_ = r2
                int r2 = r1.bitField0_
                r0 = 32768(0x8000, float:4.5918E-41)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder setLength(int r1) {
                r0 = this;
                r0.length_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder setLocation(int r1) {
                r0 = this;
                r0.location_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder setPlayerPath(com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder r2) {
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
                r2 = r2 | 8192(0x2000, float:1.148E-41)
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder setPlayerPath(com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2) {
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
                r2 = r2 | 8192(0x2000, float:1.148E-41)
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder setRequestID(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.requestID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1024(0x400, float:1.435E-42)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder setRequestIDBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.requestID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1024(0x400, float:1.435E-42)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder setRequestedArtworkFormats(int r2, java.lang.String r3) {
                r1 = this;
                r3.getClass()
                r1.ensureRequestedArtworkFormatsIsMutable()
                com.google.protobuf.Q r0 = r1.requestedArtworkFormats_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder setRequestedRemoteArtworkFormats(int r2, java.lang.String r3) {
                r1 = this;
                r3.getClass()
                r1.ensureRequestedRemoteArtworkFormatsIsMutable()
                com.google.protobuf.Q r0 = r1.requestedRemoteArtworkFormats_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder setReturnContentItemAssetsInUserCompletion(boolean r1) {
                r0 = this;
                r0.returnContentItemAssetsInUserCompletion_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4096(0x1000, float:5.74E-42)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = new com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.PARSER = r0
            return
    }

    private PlaybackQueueRequestProtobuf() {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.location_ = r0
            r3.length_ = r0
            r3.includeMetadata_ = r0
            r1 = 0
            r3.artworkWidth_ = r1
            r3.artworkHeight_ = r1
            r3.includeLyrics_ = r0
            r3.includeSections_ = r0
            r3.includeInfo_ = r0
            r3.includeLanguageOptions_ = r0
            java.lang.String r1 = ""
            r3.requestID_ = r1
            r3.returnContentItemAssetsInUserCompletion_ = r0
            r3.cachingPolicy_ = r0
            r3.label_ = r1
            r3.isLegacyNowPlayingInfoRequest_ = r0
            r3.includeParticipants_ = r0
            r3.includeAvailableArtworkFormats_ = r0
            r0 = -1
            r3.memoizedIsInitialized = r0
            r3.requestID_ = r1
            com.google.protobuf.P r0 = com.google.protobuf.P.f55801c
            r3.contentItemIdentifiers_ = r0
            r3.label_ = r1
            r3.requestedArtworkFormats_ = r0
            r3.requestedRemoteArtworkFormats_ = r0
            return
    }

    public /* synthetic */ PlaybackQueueRequestProtobuf(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private PlaybackQueueRequestProtobuf(com.google.protobuf.I.b<?> r3) {
            r2 = this;
            r2.<init>(r3)
            r3 = 0
            r2.location_ = r3
            r2.length_ = r3
            r2.includeMetadata_ = r3
            r0 = 0
            r2.artworkWidth_ = r0
            r2.artworkHeight_ = r0
            r2.includeLyrics_ = r3
            r2.includeSections_ = r3
            r2.includeInfo_ = r3
            r2.includeLanguageOptions_ = r3
            java.lang.String r0 = ""
            r2.requestID_ = r0
            r2.returnContentItemAssetsInUserCompletion_ = r3
            r2.cachingPolicy_ = r3
            r2.label_ = r0
            r2.isLegacyNowPlayingInfoRequest_ = r3
            r2.includeParticipants_ = r3
            r2.includeAvailableArtworkFormats_ = r3
            r3 = -1
            r2.memoizedIsInitialized = r3
            return
    }

    public static /* bridge */ /* synthetic */ void A(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0, com.google.protobuf.Q r1) {
            r0.requestedRemoteArtworkFormats_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void B(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0, boolean r1) {
            r0.returnContentItemAssetsInUserCompletion_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* synthetic */ boolean access$000() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* bridge */ /* synthetic */ com.google.protobuf.Q b(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0) {
            com.google.protobuf.Q r0 = r0.contentItemIdentifiers_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object c(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0) {
            java.lang.Object r0 = r0.label_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object d(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0) {
            java.lang.Object r0 = r0.requestID_
            return r0
    }

    public static /* bridge */ /* synthetic */ com.google.protobuf.Q e(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0) {
            com.google.protobuf.Q r0 = r0.requestedArtworkFormats_
            return r0
    }

    public static /* bridge */ /* synthetic */ com.google.protobuf.Q f(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0) {
            com.google.protobuf.Q r0 = r0.requestedRemoteArtworkFormats_
            return r0
    }

    public static /* bridge */ /* synthetic */ void g(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0, double r1) {
            r0.artworkHeight_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_PlaybackQueueRequestProtobuf_descriptor
            return r0
    }

    public static /* bridge */ /* synthetic */ void h(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0, double r1) {
            r0.artworkWidth_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void i(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0, int r1) {
            r0.bitField0_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void j(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0, int r1) {
            r0.cachingPolicy_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void k(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0, com.google.protobuf.Q r1) {
            r0.contentItemIdentifiers_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void l(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r1) {
            r0.context_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void m(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0, boolean r1) {
            r0.includeAvailableArtworkFormats_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void n(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0, boolean r1) {
            r0.includeInfo_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1) {
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static /* bridge */ /* synthetic */ void o(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0, boolean r1) {
            r0.includeLanguageOptions_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void p(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0, boolean r1) {
            r0.includeLyrics_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.PARSER
            return r0
    }

    public static /* bridge */ /* synthetic */ void q(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0, boolean r1) {
            r0.includeMetadata_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void r(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0, boolean r1) {
            r0.includeParticipants_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void s(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0, boolean r1) {
            r0.includeSections_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void t(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0, boolean r1) {
            r0.isLegacyNowPlayingInfoRequest_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void u(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0, java.lang.Object r1) {
            r0.label_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void v(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0, int r1) {
            r0.length_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void w(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0, int r1) {
            r0.location_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void x(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1) {
            r0.playerPath_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void y(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0, java.lang.Object r1) {
            r0.requestID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void z(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0, com.google.protobuf.Q r1) {
            r0.requestedArtworkFormats_ = r1
            return
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf
            if (r1 != 0) goto Ld
            boolean r6 = super.equals(r7)
            return r6
        Ld:
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r7 = (com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf) r7
            boolean r1 = r6.hasLocation()
            boolean r2 = r7.hasLocation()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r6.hasLocation()
            if (r1 == 0) goto L2c
            int r1 = r6.getLocation()
            int r2 = r7.getLocation()
            if (r1 == r2) goto L2c
            return r3
        L2c:
            boolean r1 = r6.hasLength()
            boolean r2 = r7.hasLength()
            if (r1 == r2) goto L37
            return r3
        L37:
            boolean r1 = r6.hasLength()
            if (r1 == 0) goto L48
            int r1 = r6.getLength()
            int r2 = r7.getLength()
            if (r1 == r2) goto L48
            return r3
        L48:
            boolean r1 = r6.hasIncludeMetadata()
            boolean r2 = r7.hasIncludeMetadata()
            if (r1 == r2) goto L53
            return r3
        L53:
            boolean r1 = r6.hasIncludeMetadata()
            if (r1 == 0) goto L64
            boolean r1 = r6.getIncludeMetadata()
            boolean r2 = r7.getIncludeMetadata()
            if (r1 == r2) goto L64
            return r3
        L64:
            boolean r1 = r6.hasArtworkWidth()
            boolean r2 = r7.hasArtworkWidth()
            if (r1 == r2) goto L6f
            return r3
        L6f:
            boolean r1 = r6.hasArtworkWidth()
            if (r1 == 0) goto L8a
            double r1 = r6.getArtworkWidth()
            long r1 = java.lang.Double.doubleToLongBits(r1)
            double r4 = r7.getArtworkWidth()
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L8a
            return r3
        L8a:
            boolean r1 = r6.hasArtworkHeight()
            boolean r2 = r7.hasArtworkHeight()
            if (r1 == r2) goto L95
            return r3
        L95:
            boolean r1 = r6.hasArtworkHeight()
            if (r1 == 0) goto Lb0
            double r1 = r6.getArtworkHeight()
            long r1 = java.lang.Double.doubleToLongBits(r1)
            double r4 = r7.getArtworkHeight()
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto Lb0
            return r3
        Lb0:
            boolean r1 = r6.hasIncludeLyrics()
            boolean r2 = r7.hasIncludeLyrics()
            if (r1 == r2) goto Lbb
            return r3
        Lbb:
            boolean r1 = r6.hasIncludeLyrics()
            if (r1 == 0) goto Lcc
            boolean r1 = r6.getIncludeLyrics()
            boolean r2 = r7.getIncludeLyrics()
            if (r1 == r2) goto Lcc
            return r3
        Lcc:
            boolean r1 = r6.hasIncludeSections()
            boolean r2 = r7.hasIncludeSections()
            if (r1 == r2) goto Ld7
            return r3
        Ld7:
            boolean r1 = r6.hasIncludeSections()
            if (r1 == 0) goto Le8
            boolean r1 = r6.getIncludeSections()
            boolean r2 = r7.getIncludeSections()
            if (r1 == r2) goto Le8
            return r3
        Le8:
            boolean r1 = r6.hasIncludeInfo()
            boolean r2 = r7.hasIncludeInfo()
            if (r1 == r2) goto Lf3
            return r3
        Lf3:
            boolean r1 = r6.hasIncludeInfo()
            if (r1 == 0) goto L104
            boolean r1 = r6.getIncludeInfo()
            boolean r2 = r7.getIncludeInfo()
            if (r1 == r2) goto L104
            return r3
        L104:
            boolean r1 = r6.hasIncludeLanguageOptions()
            boolean r2 = r7.hasIncludeLanguageOptions()
            if (r1 == r2) goto L10f
            return r3
        L10f:
            boolean r1 = r6.hasIncludeLanguageOptions()
            if (r1 == 0) goto L120
            boolean r1 = r6.getIncludeLanguageOptions()
            boolean r2 = r7.getIncludeLanguageOptions()
            if (r1 == r2) goto L120
            return r3
        L120:
            boolean r1 = r6.hasContext()
            boolean r2 = r7.hasContext()
            if (r1 == r2) goto L12b
            return r3
        L12b:
            boolean r1 = r6.hasContext()
            if (r1 == 0) goto L140
            com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r1 = r6.getContext()
            com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r2 = r7.getContext()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L140
            return r3
        L140:
            boolean r1 = r6.hasRequestID()
            boolean r2 = r7.hasRequestID()
            if (r1 == r2) goto L14b
            return r3
        L14b:
            boolean r1 = r6.hasRequestID()
            if (r1 == 0) goto L160
            java.lang.String r1 = r6.getRequestID()
            java.lang.String r2 = r7.getRequestID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L160
            return r3
        L160:
            com.google.protobuf.w0 r1 = r6.getContentItemIdentifiersList()
            com.google.protobuf.w0 r2 = r7.getContentItemIdentifiersList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L16f
            return r3
        L16f:
            boolean r1 = r6.hasReturnContentItemAssetsInUserCompletion()
            boolean r2 = r7.hasReturnContentItemAssetsInUserCompletion()
            if (r1 == r2) goto L17a
            return r3
        L17a:
            boolean r1 = r6.hasReturnContentItemAssetsInUserCompletion()
            if (r1 == 0) goto L18b
            boolean r1 = r6.getReturnContentItemAssetsInUserCompletion()
            boolean r2 = r7.getReturnContentItemAssetsInUserCompletion()
            if (r1 == r2) goto L18b
            return r3
        L18b:
            boolean r1 = r6.hasPlayerPath()
            boolean r2 = r7.hasPlayerPath()
            if (r1 == r2) goto L196
            return r3
        L196:
            boolean r1 = r6.hasPlayerPath()
            if (r1 == 0) goto L1ab
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = r6.getPlayerPath()
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2 = r7.getPlayerPath()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L1ab
            return r3
        L1ab:
            boolean r1 = r6.hasCachingPolicy()
            boolean r2 = r7.hasCachingPolicy()
            if (r1 == r2) goto L1b6
            return r3
        L1b6:
            boolean r1 = r6.hasCachingPolicy()
            if (r1 == 0) goto L1c7
            int r1 = r6.getCachingPolicy()
            int r2 = r7.getCachingPolicy()
            if (r1 == r2) goto L1c7
            return r3
        L1c7:
            boolean r1 = r6.hasLabel()
            boolean r2 = r7.hasLabel()
            if (r1 == r2) goto L1d2
            return r3
        L1d2:
            boolean r1 = r6.hasLabel()
            if (r1 == 0) goto L1e7
            java.lang.String r1 = r6.getLabel()
            java.lang.String r2 = r7.getLabel()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L1e7
            return r3
        L1e7:
            boolean r1 = r6.hasIsLegacyNowPlayingInfoRequest()
            boolean r2 = r7.hasIsLegacyNowPlayingInfoRequest()
            if (r1 == r2) goto L1f2
            return r3
        L1f2:
            boolean r1 = r6.hasIsLegacyNowPlayingInfoRequest()
            if (r1 == 0) goto L203
            boolean r1 = r6.getIsLegacyNowPlayingInfoRequest()
            boolean r2 = r7.getIsLegacyNowPlayingInfoRequest()
            if (r1 == r2) goto L203
            return r3
        L203:
            boolean r1 = r6.hasIncludeParticipants()
            boolean r2 = r7.hasIncludeParticipants()
            if (r1 == r2) goto L20e
            return r3
        L20e:
            boolean r1 = r6.hasIncludeParticipants()
            if (r1 == 0) goto L21f
            boolean r1 = r6.getIncludeParticipants()
            boolean r2 = r7.getIncludeParticipants()
            if (r1 == r2) goto L21f
            return r3
        L21f:
            boolean r1 = r6.hasIncludeAvailableArtworkFormats()
            boolean r2 = r7.hasIncludeAvailableArtworkFormats()
            if (r1 == r2) goto L22a
            return r3
        L22a:
            boolean r1 = r6.hasIncludeAvailableArtworkFormats()
            if (r1 == 0) goto L23b
            boolean r1 = r6.getIncludeAvailableArtworkFormats()
            boolean r2 = r7.getIncludeAvailableArtworkFormats()
            if (r1 == r2) goto L23b
            return r3
        L23b:
            com.google.protobuf.w0 r1 = r6.getRequestedArtworkFormatsList()
            com.google.protobuf.w0 r2 = r7.getRequestedArtworkFormatsList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L24a
            return r3
        L24a:
            com.google.protobuf.w0 r1 = r6.getRequestedRemoteArtworkFormatsList()
            com.google.protobuf.w0 r2 = r7.getRequestedRemoteArtworkFormatsList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L259
            return r3
        L259:
            com.google.protobuf.M0 r6 = r6.getUnknownFields()
            com.google.protobuf.M0 r7 = r7.getUnknownFields()
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L268
            return r3
        L268:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public double getArtworkHeight() {
            r2 = this;
            double r0 = r2.artworkHeight_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public double getArtworkWidth() {
            r2 = this;
            double r0 = r2.artworkWidth_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public int getCachingPolicy() {
            r0 = this;
            int r0 = r0.cachingPolicy_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public java.lang.String getContentItemIdentifiers(int r1) {
            r0 = this;
            com.google.protobuf.Q r0 = r0.contentItemIdentifiers_
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getContentItemIdentifiersBytes(int r1) {
            r0 = this;
            com.google.protobuf.Q r0 = r0.contentItemIdentifiers_
            com.google.protobuf.h r0 = r0.t(r1)
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public int getContentItemIdentifiersCount() {
            r0 = this;
            com.google.protobuf.Q r0 = r0.contentItemIdentifiers_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public com.google.protobuf.w0 getContentItemIdentifiersList() {
            r0 = this;
            com.google.protobuf.Q r0 = r0.contentItemIdentifiers_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public /* bridge */ /* synthetic */ java.util.List getContentItemIdentifiersList() {
            r0 = this;
            com.google.protobuf.w0 r0 = r0.getContentItemIdentifiersList()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf getContext() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r0 = r0.context_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder getContextOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r0 = r0.context_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean getIncludeAvailableArtworkFormats() {
            r0 = this;
            boolean r0 = r0.includeAvailableArtworkFormats_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean getIncludeInfo() {
            r0 = this;
            boolean r0 = r0.includeInfo_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean getIncludeLanguageOptions() {
            r0 = this;
            boolean r0 = r0.includeLanguageOptions_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean getIncludeLyrics() {
            r0 = this;
            boolean r0 = r0.includeLyrics_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean getIncludeMetadata() {
            r0 = this;
            boolean r0 = r0.includeMetadata_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    @java.lang.Deprecated
    public boolean getIncludeParticipants() {
            r0 = this;
            boolean r0 = r0.includeParticipants_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean getIncludeSections() {
            r0 = this;
            boolean r0 = r0.includeSections_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean getIsLegacyNowPlayingInfoRequest() {
            r0 = this;
            boolean r0 = r0.isLegacyNowPlayingInfoRequest_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public java.lang.String getLabel() {
            r2 = this;
            java.lang.Object r0 = r2.label_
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
            r2.label_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getLabelBytes() {
            r2 = this;
            java.lang.Object r0 = r2.label_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.label_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public int getLength() {
            r0 = this;
            int r0 = r0.length_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public int getLocation() {
            r0 = this;
            int r0 = r0.location_
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.PARSER
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf getPlayerPath() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r0.playerPath_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r0.playerPath_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public java.lang.String getRequestID() {
            r2 = this;
            java.lang.Object r0 = r2.requestID_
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
            r2.requestID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getRequestIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.requestID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.requestID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public java.lang.String getRequestedArtworkFormats(int r1) {
            r0 = this;
            com.google.protobuf.Q r0 = r0.requestedArtworkFormats_
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getRequestedArtworkFormatsBytes(int r1) {
            r0 = this;
            com.google.protobuf.Q r0 = r0.requestedArtworkFormats_
            com.google.protobuf.h r0 = r0.t(r1)
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public int getRequestedArtworkFormatsCount() {
            r0 = this;
            com.google.protobuf.Q r0 = r0.requestedArtworkFormats_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public com.google.protobuf.w0 getRequestedArtworkFormatsList() {
            r0 = this;
            com.google.protobuf.Q r0 = r0.requestedArtworkFormats_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public /* bridge */ /* synthetic */ java.util.List getRequestedArtworkFormatsList() {
            r0 = this;
            com.google.protobuf.w0 r0 = r0.getRequestedArtworkFormatsList()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public java.lang.String getRequestedRemoteArtworkFormats(int r1) {
            r0 = this;
            com.google.protobuf.Q r0 = r0.requestedRemoteArtworkFormats_
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getRequestedRemoteArtworkFormatsBytes(int r1) {
            r0 = this;
            com.google.protobuf.Q r0 = r0.requestedRemoteArtworkFormats_
            com.google.protobuf.h r0 = r0.t(r1)
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public int getRequestedRemoteArtworkFormatsCount() {
            r0 = this;
            com.google.protobuf.Q r0 = r0.requestedRemoteArtworkFormats_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public com.google.protobuf.w0 getRequestedRemoteArtworkFormatsList() {
            r0 = this;
            com.google.protobuf.Q r0 = r0.requestedRemoteArtworkFormats_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public /* bridge */ /* synthetic */ java.util.List getRequestedRemoteArtworkFormatsList() {
            r0 = this;
            com.google.protobuf.w0 r0 = r0.getRequestedRemoteArtworkFormatsList()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean getReturnContentItemAssetsInUserCompletion() {
            r0 = this;
            boolean r0 = r0.returnContentItemAssetsInUserCompletion_
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
            r7 = this;
            int r0 = r7.memoizedSize
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            int r0 = r7.bitField0_
            r1 = 1
            r0 = r0 & r1
            r2 = 0
            if (r0 == 0) goto L14
            int r0 = r7.location_
            int r0 = com.google.protobuf.AbstractC4896k.k(r1, r0)
            goto L15
        L14:
            r0 = r2
        L15:
            int r1 = r7.bitField0_
            r3 = 2
            r1 = r1 & r3
            if (r1 == 0) goto L22
            int r1 = r7.length_
            int r1 = com.google.protobuf.AbstractC4896k.k(r3, r1)
            int r0 = r0 + r1
        L22:
            int r1 = r7.bitField0_
            r4 = 4
            r1 = r1 & r4
            if (r1 == 0) goto L2e
            r1 = 3
            int r1 = com.google.protobuf.AbstractC4896k.b(r1)
            int r0 = r0 + r1
        L2e:
            int r1 = r7.bitField0_
            r5 = 8
            r1 = r1 & r5
            if (r1 == 0) goto L3a
            int r1 = com.google.protobuf.AbstractC4896k.e(r4)
            int r0 = r0 + r1
        L3a:
            int r1 = r7.bitField0_
            r4 = 16
            r1 = r1 & r4
            if (r1 == 0) goto L47
            r1 = 5
            int r1 = com.google.protobuf.AbstractC4896k.e(r1)
            int r0 = r0 + r1
        L47:
            int r1 = r7.bitField0_
            r1 = r1 & 32
            if (r1 == 0) goto L53
            r1 = 6
            int r1 = com.google.protobuf.AbstractC4896k.b(r1)
            int r0 = r0 + r1
        L53:
            int r1 = r7.bitField0_
            r1 = r1 & 64
            if (r1 == 0) goto L5f
            r1 = 7
            int r1 = com.google.protobuf.AbstractC4896k.b(r1)
            int r0 = r0 + r1
        L5f:
            int r1 = r7.bitField0_
            r1 = r1 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L6a
            int r1 = com.google.protobuf.AbstractC4896k.b(r5)
            int r0 = r0 + r1
        L6a:
            int r1 = r7.bitField0_
            r1 = r1 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L77
            r1 = 9
            int r1 = com.google.protobuf.AbstractC4896k.b(r1)
            int r0 = r0 + r1
        L77:
            int r1 = r7.bitField0_
            r1 = r1 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L88
            r1 = 10
            com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r5 = r7.getContext()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r5)
            int r0 = r0 + r1
        L88:
            int r1 = r7.bitField0_
            r1 = r1 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L97
            r1 = 11
            java.lang.Object r5 = r7.requestID_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r5)
            int r0 = r0 + r1
        L97:
            r1 = r2
            r5 = r1
        L99:
            com.google.protobuf.Q r6 = r7.contentItemIdentifiers_
            int r6 = r6.size()
            if (r1 >= r6) goto Laf
            com.google.protobuf.Q r6 = r7.contentItemIdentifiers_
            java.lang.Object r6 = r6.C(r1)
            int r6 = com.google.protobuf.I.computeStringSizeNoTag(r6)
            int r5 = r5 + r6
            int r1 = r1 + 1
            goto L99
        Laf:
            int r0 = r0 + r5
            com.google.protobuf.w0 r1 = r7.getContentItemIdentifiersList()
            int r1 = r1.size()
            int r1 = r1 + r0
            int r0 = r7.bitField0_
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto Lc6
            r0 = 13
            int r0 = com.google.protobuf.AbstractC4896k.b(r0)
            int r1 = r1 + r0
        Lc6:
            int r0 = r7.bitField0_
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto Ld7
            r0 = 14
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r5 = r7.getPlayerPath()
            int r0 = com.google.protobuf.AbstractC4896k.o(r0, r5)
            int r1 = r1 + r0
        Ld7:
            int r0 = r7.bitField0_
            r0 = r0 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto Le6
            r0 = 15
            int r5 = r7.cachingPolicy_
            int r0 = com.google.protobuf.AbstractC4896k.k(r0, r5)
            int r1 = r1 + r0
        Le6:
            int r0 = r7.bitField0_
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto Lf3
            java.lang.Object r0 = r7.label_
            int r0 = com.google.protobuf.I.computeStringSize(r4, r0)
            int r1 = r1 + r0
        Lf3:
            int r0 = r7.bitField0_
            r4 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 & r4
            if (r0 == 0) goto L102
            r0 = 17
            int r0 = com.google.protobuf.AbstractC4896k.b(r0)
            int r1 = r1 + r0
        L102:
            int r0 = r7.bitField0_
            r4 = 65536(0x10000, float:9.1835E-41)
            r0 = r0 & r4
            if (r0 == 0) goto L110
            r0 = 18
            int r0 = com.google.protobuf.AbstractC4896k.b(r0)
            int r1 = r1 + r0
        L110:
            int r0 = r7.bitField0_
            r4 = 131072(0x20000, float:1.83671E-40)
            r0 = r0 & r4
            if (r0 == 0) goto L11e
            r0 = 19
            int r0 = com.google.protobuf.AbstractC4896k.b(r0)
            int r1 = r1 + r0
        L11e:
            r0 = r2
            r4 = r0
        L120:
            com.google.protobuf.Q r5 = r7.requestedArtworkFormats_
            int r5 = r5.size()
            if (r0 >= r5) goto L136
            com.google.protobuf.Q r5 = r7.requestedArtworkFormats_
            java.lang.Object r5 = r5.C(r0)
            int r5 = com.google.protobuf.I.computeStringSizeNoTag(r5)
            int r4 = r4 + r5
            int r0 = r0 + 1
            goto L120
        L136:
            int r1 = r1 + r4
            com.google.protobuf.w0 r0 = r7.getRequestedArtworkFormatsList()
            int r0 = r0.size()
            int r0 = r0 * r3
            int r0 = r0 + r1
            r1 = r2
        L142:
            com.google.protobuf.Q r4 = r7.requestedRemoteArtworkFormats_
            int r4 = r4.size()
            if (r2 >= r4) goto L158
            com.google.protobuf.Q r4 = r7.requestedRemoteArtworkFormats_
            java.lang.Object r4 = r4.C(r2)
            int r4 = com.google.protobuf.I.computeStringSizeNoTag(r4)
            int r1 = r1 + r4
            int r2 = r2 + 1
            goto L142
        L158:
            int r0 = r0 + r1
            com.google.protobuf.w0 r1 = r7.getRequestedRemoteArtworkFormatsList()
            int r1 = r1.size()
            int r1 = r1 * r3
            int r1 = r1 + r0
            com.google.protobuf.M0 r0 = r7.getUnknownFields()
            int r0 = r0.getSerializedSize()
            int r0 = r0 + r1
            r7.memoizedSize = r0
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasArtworkHeight() {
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

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasArtworkWidth() {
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

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasCachingPolicy() {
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

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasContext() {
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

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasIncludeAvailableArtworkFormats() {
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

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasIncludeInfo() {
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

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasIncludeLanguageOptions() {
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

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasIncludeLyrics() {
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

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasIncludeMetadata() {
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

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    @java.lang.Deprecated
    public boolean hasIncludeParticipants() {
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

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasIncludeSections() {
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

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasIsLegacyNowPlayingInfoRequest() {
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

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasLabel() {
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

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasLength() {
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

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasLocation() {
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

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasPlayerPath() {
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

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasRequestID() {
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

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder
    public boolean hasReturnContentItemAssetsInUserCompletion() {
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
            boolean r1 = r5.hasLocation()
            r2 = 53
            if (r1 == 0) goto L23
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r5.getLocation()
            int r0 = r0 + r1
        L23:
            boolean r1 = r5.hasLength()
            if (r1 == 0) goto L35
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r5.getLength()
            int r0 = r0 + r1
        L35:
            boolean r1 = r5.hasIncludeMetadata()
            if (r1 == 0) goto L4b
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r5.getIncludeMetadata()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L4b:
            boolean r1 = r5.hasArtworkWidth()
            if (r1 == 0) goto L65
            r1 = 37
            r3 = 4
            int r0 = H4.b.a(r0, r1, r3, r2)
            double r3 = r5.getArtworkWidth()
            long r3 = java.lang.Double.doubleToLongBits(r3)
            int r1 = com.google.protobuf.K.c(r3)
            int r0 = r0 + r1
        L65:
            boolean r1 = r5.hasArtworkHeight()
            if (r1 == 0) goto L7f
            r1 = 37
            r3 = 5
            int r0 = H4.b.a(r0, r1, r3, r2)
            double r3 = r5.getArtworkHeight()
            long r3 = java.lang.Double.doubleToLongBits(r3)
            int r1 = com.google.protobuf.K.c(r3)
            int r0 = r0 + r1
        L7f:
            boolean r1 = r5.hasIncludeLyrics()
            if (r1 == 0) goto L95
            r1 = 37
            r3 = 6
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r5.getIncludeLyrics()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L95:
            boolean r1 = r5.hasIncludeSections()
            if (r1 == 0) goto Lab
            r1 = 37
            r3 = 7
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r5.getIncludeSections()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        Lab:
            boolean r1 = r5.hasIncludeInfo()
            if (r1 == 0) goto Lc2
            r1 = 37
            r3 = 8
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r5.getIncludeInfo()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        Lc2:
            boolean r1 = r5.hasIncludeLanguageOptions()
            if (r1 == 0) goto Ld9
            r1 = 37
            r3 = 9
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r5.getIncludeLanguageOptions()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        Ld9:
            boolean r1 = r5.hasContext()
            if (r1 == 0) goto Lf0
            r1 = 37
            r3 = 10
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r1 = r5.getContext()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        Lf0:
            boolean r1 = r5.hasRequestID()
            if (r1 == 0) goto L107
            r1 = 37
            r3 = 11
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getRequestID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L107:
            int r1 = r5.getContentItemIdentifiersCount()
            if (r1 <= 0) goto L11e
            r1 = 37
            r3 = 12
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.google.protobuf.w0 r1 = r5.getContentItemIdentifiersList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L11e:
            boolean r1 = r5.hasReturnContentItemAssetsInUserCompletion()
            if (r1 == 0) goto L135
            r1 = 37
            r3 = 13
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r5.getReturnContentItemAssetsInUserCompletion()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L135:
            boolean r1 = r5.hasPlayerPath()
            if (r1 == 0) goto L14c
            r1 = 37
            r3 = 14
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = r5.getPlayerPath()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L14c:
            boolean r1 = r5.hasCachingPolicy()
            if (r1 == 0) goto L15f
            r1 = 37
            r3 = 15
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r5.getCachingPolicy()
            int r0 = r0 + r1
        L15f:
            boolean r1 = r5.hasLabel()
            if (r1 == 0) goto L176
            r1 = 37
            r3 = 16
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getLabel()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L176:
            boolean r1 = r5.hasIsLegacyNowPlayingInfoRequest()
            if (r1 == 0) goto L18d
            r1 = 37
            r3 = 17
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r5.getIsLegacyNowPlayingInfoRequest()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L18d:
            boolean r1 = r5.hasIncludeParticipants()
            if (r1 == 0) goto L1a4
            r1 = 37
            r3 = 18
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r5.getIncludeParticipants()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L1a4:
            boolean r1 = r5.hasIncludeAvailableArtworkFormats()
            if (r1 == 0) goto L1bb
            r1 = 37
            r3 = 19
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r5.getIncludeAvailableArtworkFormats()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L1bb:
            int r1 = r5.getRequestedArtworkFormatsCount()
            if (r1 <= 0) goto L1d2
            r1 = 37
            r3 = 20
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.google.protobuf.w0 r1 = r5.getRequestedArtworkFormatsList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L1d2:
            int r1 = r5.getRequestedRemoteArtworkFormatsCount()
            if (r1 <= 0) goto L1e9
            r1 = 37
            r3 = 21
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.google.protobuf.w0 r1 = r5.getRequestedRemoteArtworkFormatsList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L1e9:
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_PlaybackQueueRequestProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder.class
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
    public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = new com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r6) throws java.io.IOException {
            r5 = this;
            int r0 = r5.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            int r0 = r5.location_
            r6.H(r1, r0)
        Lb:
            int r0 = r5.bitField0_
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L16
            int r0 = r5.length_
            r6.H(r1, r0)
        L16:
            int r0 = r5.bitField0_
            r1 = 4
            r0 = r0 & r1
            if (r0 == 0) goto L22
            r0 = 3
            boolean r2 = r5.includeMetadata_
            r6.x(r0, r2)
        L22:
            int r0 = r5.bitField0_
            r2 = 8
            r0 = r0 & r2
            if (r0 == 0) goto L2e
            double r3 = r5.artworkWidth_
            r6.B(r1, r3)
        L2e:
            int r0 = r5.bitField0_
            r1 = 16
            r0 = r0 & r1
            if (r0 == 0) goto L3b
            r0 = 5
            double r3 = r5.artworkHeight_
            r6.B(r0, r3)
        L3b:
            int r0 = r5.bitField0_
            r0 = r0 & 32
            if (r0 == 0) goto L47
            r0 = 6
            boolean r3 = r5.includeLyrics_
            r6.x(r0, r3)
        L47:
            int r0 = r5.bitField0_
            r0 = r0 & 64
            if (r0 == 0) goto L53
            r0 = 7
            boolean r3 = r5.includeSections_
            r6.x(r0, r3)
        L53:
            int r0 = r5.bitField0_
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L5e
            boolean r0 = r5.includeInfo_
            r6.x(r2, r0)
        L5e:
            int r0 = r5.bitField0_
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L6b
            r0 = 9
            boolean r2 = r5.includeLanguageOptions_
            r6.x(r0, r2)
        L6b:
            int r0 = r5.bitField0_
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L7a
            r0 = 10
            com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r2 = r5.getContext()
            r6.J(r0, r2)
        L7a:
            int r0 = r5.bitField0_
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L87
            r0 = 11
            java.lang.Object r2 = r5.requestID_
            com.google.protobuf.I.writeString(r6, r0, r2)
        L87:
            r0 = 0
            r2 = r0
        L89:
            com.google.protobuf.Q r3 = r5.contentItemIdentifiers_
            int r3 = r3.size()
            if (r2 >= r3) goto L9f
            com.google.protobuf.Q r3 = r5.contentItemIdentifiers_
            java.lang.Object r3 = r3.C(r2)
            r4 = 12
            com.google.protobuf.I.writeString(r6, r4, r3)
            int r2 = r2 + 1
            goto L89
        L9f:
            int r2 = r5.bitField0_
            r2 = r2 & 2048(0x800, float:2.87E-42)
            if (r2 == 0) goto Lac
            r2 = 13
            boolean r3 = r5.returnContentItemAssetsInUserCompletion_
            r6.x(r2, r3)
        Lac:
            int r2 = r5.bitField0_
            r2 = r2 & 4096(0x1000, float:5.74E-42)
            if (r2 == 0) goto Lbb
            r2 = 14
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r3 = r5.getPlayerPath()
            r6.J(r2, r3)
        Lbb:
            int r2 = r5.bitField0_
            r2 = r2 & 8192(0x2000, float:1.148E-41)
            if (r2 == 0) goto Lc8
            r2 = 15
            int r3 = r5.cachingPolicy_
            r6.H(r2, r3)
        Lc8:
            int r2 = r5.bitField0_
            r2 = r2 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto Ld3
            java.lang.Object r2 = r5.label_
            com.google.protobuf.I.writeString(r6, r1, r2)
        Ld3:
            int r1 = r5.bitField0_
            r2 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r2
            if (r1 == 0) goto Le2
            r1 = 17
            boolean r2 = r5.isLegacyNowPlayingInfoRequest_
            r6.x(r1, r2)
        Le2:
            int r1 = r5.bitField0_
            r2 = 65536(0x10000, float:9.1835E-41)
            r1 = r1 & r2
            if (r1 == 0) goto Lf0
            r1 = 18
            boolean r2 = r5.includeParticipants_
            r6.x(r1, r2)
        Lf0:
            int r1 = r5.bitField0_
            r2 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r2
            if (r1 == 0) goto Lfe
            r1 = 19
            boolean r2 = r5.includeAvailableArtworkFormats_
            r6.x(r1, r2)
        Lfe:
            r1 = r0
        Lff:
            com.google.protobuf.Q r2 = r5.requestedArtworkFormats_
            int r2 = r2.size()
            if (r1 >= r2) goto L115
            com.google.protobuf.Q r2 = r5.requestedArtworkFormats_
            java.lang.Object r2 = r2.C(r1)
            r3 = 20
            com.google.protobuf.I.writeString(r6, r3, r2)
            int r1 = r1 + 1
            goto Lff
        L115:
            com.google.protobuf.Q r1 = r5.requestedRemoteArtworkFormats_
            int r1 = r1.size()
            if (r0 >= r1) goto L12b
            com.google.protobuf.Q r1 = r5.requestedRemoteArtworkFormats_
            java.lang.Object r1 = r1.C(r0)
            r2 = 21
            com.google.protobuf.I.writeString(r6, r2, r1)
            int r0 = r0 + 1
            goto L115
        L12b:
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            r5.writeTo(r6)
            return
    }
}
