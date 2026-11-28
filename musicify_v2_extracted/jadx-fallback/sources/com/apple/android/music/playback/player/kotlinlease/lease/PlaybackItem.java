package com.apple.android.music.playback.player.kotlinlease.lease;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@gk.q
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001f\b\u0087\b\u0018\u0000 W2\u00020\u0001:\u0002XWB\u009f\u0001\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014B\u009d\u0001\b\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0013\u0010\u0019J\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0012\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b#\u0010!J\u0012\u0010$\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b&\u0010!J\u0012\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b'\u0010!J\u0012\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b(\u0010!J\u0012\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b)\u0010!J\u0012\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b*\u0010!J\u0010\u0010+\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b+\u0010,Jª\u0001\u0010-\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u0011HÆ\u0001¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b/\u0010!J\u0010\u00100\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b0\u00101J\u001a\u00103\u001a\u00020\n2\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b3\u00104J'\u0010=\u001a\u00020:2\u0006\u00105\u001a\u00020\u00002\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u000208H\u0001¢\u0006\u0004\b;\u0010<R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010>\u001a\u0004\b?\u0010\u001eR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010>\u001a\u0004\b@\u0010\u001eR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010A\u0012\u0004\bC\u0010D\u001a\u0004\bB\u0010!R\"\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010A\u0012\u0004\bF\u0010D\u001a\u0004\bE\u0010!R\"\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010A\u0012\u0004\bH\u0010D\u001a\u0004\bG\u0010!R\"\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010I\u0012\u0004\bJ\u0010D\u001a\u0004\b\u000b\u0010%R\"\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010A\u0012\u0004\bL\u0010D\u001a\u0004\bK\u0010!R\"\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010A\u0012\u0004\bN\u0010D\u001a\u0004\bM\u0010!R\"\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010A\u0012\u0004\bP\u0010D\u001a\u0004\bO\u0010!R\"\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010A\u0012\u0004\bR\u0010D\u001a\u0004\bQ\u0010!R\"\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010A\u0012\u0004\bT\u0010D\u001a\u0004\bS\u0010!R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010U\u001a\u0004\bV\u0010,¨\u0006Y"}, d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;", "", "", "", "audioTraits", "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;", "assets", "hlsKeyCertUrl", "hlsKeyServerUrl", "hlsPlaylistUrl", "", "isItunesStream", "keyServerProtocolType", "keySeverProtocolType", "mpHlsKeyCertUrl", "mpHlsKeyServerUrl", "mpHlsPlaylistUrl", "", "songId", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLfk/k0;)V", "flavor", "assetForFlavor", "(Ljava/lang/String;)Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;", "component1", "()Ljava/util/List;", "component2", "component3", "()Ljava/lang/String;", "component4", "component5", "component6", "()Ljava/lang/Boolean;", "component7", "component8", "component9", "component10", "component11", "component12", "()J", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaPlayback_fuseRelease", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;Lek/b;Ldk/e;)V", "write$Self", "Ljava/util/List;", "getAudioTraits", "getAssets", "Ljava/lang/String;", "getHlsKeyCertUrl", "getHlsKeyCertUrl$annotations", "()V", "getHlsKeyServerUrl", "getHlsKeyServerUrl$annotations", "getHlsPlaylistUrl", "getHlsPlaylistUrl$annotations", "Ljava/lang/Boolean;", "isItunesStream$annotations", "getKeyServerProtocolType", "getKeyServerProtocolType$annotations", "getKeySeverProtocolType", "getKeySeverProtocolType$annotations", "getMpHlsKeyCertUrl", "getMpHlsKeyCertUrl$annotations", "getMpHlsKeyServerUrl", "getMpHlsKeyServerUrl$annotations", "getMpHlsPlaylistUrl", "getMpHlsPlaylistUrl$annotations", "J", "getSongId", "Companion", "$serializer", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class PlaybackItem {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem.Companion Companion = null;
    private final java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset> assets;
    private final java.util.List<java.lang.String> audioTraits;
    private final java.lang.String hlsKeyCertUrl;
    private final java.lang.String hlsKeyServerUrl;
    private final java.lang.String hlsPlaylistUrl;
    private final java.lang.Boolean isItunesStream;
    private final java.lang.String keyServerProtocolType;
    private final java.lang.String keySeverProtocolType;
    private final java.lang.String mpHlsKeyCertUrl;
    private final java.lang.String mpHlsKeyServerUrl;
    private final java.lang.String mpHlsPlaylistUrl;
    private final long songId;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;", "serializer", "()Lbk/c;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem> serializer() {
                r0 = this;
                com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem$$serializer r0 = com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem$Companion r0 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem.Companion = r0
            fk.e r0 = new fk.e
            fk.o0 r2 = fk.o0.f58340a
            r0.<init>(r2)
            fk.e r2 = new fk.e
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset$$serializer r3 = com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset$$serializer.INSTANCE
            r2.<init>(r3)
            r3 = 12
            bk.c[] r3 = new p044bk.c[r3]
            r4 = 0
            r3[r4] = r0
            r0 = 1
            r3[r0] = r2
            r0 = 2
            r3[r0] = r1
            r0 = 3
            r3[r0] = r1
            r0 = 4
            r3[r0] = r1
            r0 = 5
            r3[r0] = r1
            r0 = 6
            r3[r0] = r1
            r0 = 7
            r3[r0] = r1
            r0 = 8
            r3[r0] = r1
            r0 = 9
            r3[r0] = r1
            r0 = 10
            r3[r0] = r1
            r0 = 11
            r3[r0] = r1
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem.$childSerializers = r3
            return
    }

    public /* synthetic */ PlaybackItem(int r4, java.util.List r5, java.util.List r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.Boolean r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, long r16, fk.k0 r18) {
            r3 = this;
            r0 = r4 & 2048(0x800, float:2.87E-42)
            r1 = 0
            r2 = 2048(0x800, float:2.87E-42)
            if (r2 != r0) goto L75
            r3.<init>()
            r0 = r4 & 1
            bi.x r2 = p042bi.x.f36258a
            if (r0 != 0) goto L13
            r3.audioTraits = r2
            goto L15
        L13:
            r3.audioTraits = r5
        L15:
            r5 = r4 & 2
            if (r5 != 0) goto L1c
            r3.assets = r2
            goto L1e
        L1c:
            r3.assets = r6
        L1e:
            r5 = r4 & 4
            if (r5 != 0) goto L25
            r3.hlsKeyCertUrl = r1
            goto L27
        L25:
            r3.hlsKeyCertUrl = r7
        L27:
            r5 = r4 & 8
            if (r5 != 0) goto L2e
            r3.hlsKeyServerUrl = r1
            goto L30
        L2e:
            r3.hlsKeyServerUrl = r8
        L30:
            r5 = r4 & 16
            if (r5 != 0) goto L37
            r3.hlsPlaylistUrl = r1
            goto L39
        L37:
            r3.hlsPlaylistUrl = r9
        L39:
            r5 = r4 & 32
            if (r5 != 0) goto L40
            r3.isItunesStream = r1
            goto L42
        L40:
            r3.isItunesStream = r10
        L42:
            r5 = r4 & 64
            if (r5 != 0) goto L49
            r3.keyServerProtocolType = r1
            goto L4b
        L49:
            r3.keyServerProtocolType = r11
        L4b:
            r5 = r4 & 128(0x80, float:1.8E-43)
            if (r5 != 0) goto L52
            r3.keySeverProtocolType = r1
            goto L54
        L52:
            r3.keySeverProtocolType = r12
        L54:
            r5 = r4 & 256(0x100, float:3.59E-43)
            if (r5 != 0) goto L5b
            r3.mpHlsKeyCertUrl = r1
            goto L5d
        L5b:
            r3.mpHlsKeyCertUrl = r13
        L5d:
            r5 = r4 & 512(0x200, float:7.17E-43)
            if (r5 != 0) goto L64
            r3.mpHlsKeyServerUrl = r1
            goto L66
        L64:
            r3.mpHlsKeyServerUrl = r14
        L66:
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 != 0) goto L6f
            r3.mpHlsPlaylistUrl = r1
        L6c:
            r4 = r16
            goto L72
        L6f:
            r3.mpHlsPlaylistUrl = r15
            goto L6c
        L72:
            r3.songId = r4
            return
        L75:
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem$$serializer r3 = com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem$$serializer.INSTANCE
            dk.e r3 = r3.getDescriptor()
            Ji.e.h(r4, r2, r3)
            throw r1
    }

    public PlaybackItem(java.util.List<java.lang.String> r1, java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset> r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.Boolean r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, long r12) {
            r0 = this;
            r0.<init>()
            r0.audioTraits = r1
            r0.assets = r2
            r0.hlsKeyCertUrl = r3
            r0.hlsKeyServerUrl = r4
            r0.hlsPlaylistUrl = r5
            r0.isItunesStream = r6
            r0.keyServerProtocolType = r7
            r0.keySeverProtocolType = r8
            r0.mpHlsKeyCertUrl = r9
            r0.mpHlsKeyServerUrl = r10
            r0.mpHlsPlaylistUrl = r11
            r0.songId = r12
            return
    }

    public /* synthetic */ PlaybackItem(java.util.List r18, java.util.List r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.Boolean r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, long r29, int r31, kotlin.jvm.internal.C5263g r32) {
            r17 = this;
            r0 = r31
            r1 = r0 & 1
            bi.x r2 = p042bi.x.f36258a
            if (r1 == 0) goto La
            r4 = r2
            goto Lc
        La:
            r4 = r18
        Lc:
            r1 = r0 & 2
            if (r1 == 0) goto L12
            r5 = r2
            goto L14
        L12:
            r5 = r19
        L14:
            r1 = r0 & 4
            r2 = 0
            if (r1 == 0) goto L1b
            r6 = r2
            goto L1d
        L1b:
            r6 = r20
        L1d:
            r1 = r0 & 8
            if (r1 == 0) goto L23
            r7 = r2
            goto L25
        L23:
            r7 = r21
        L25:
            r1 = r0 & 16
            if (r1 == 0) goto L2b
            r8 = r2
            goto L2d
        L2b:
            r8 = r22
        L2d:
            r1 = r0 & 32
            if (r1 == 0) goto L33
            r9 = r2
            goto L35
        L33:
            r9 = r23
        L35:
            r1 = r0 & 64
            if (r1 == 0) goto L3b
            r10 = r2
            goto L3d
        L3b:
            r10 = r24
        L3d:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L43
            r11 = r2
            goto L45
        L43:
            r11 = r25
        L45:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L4b
            r12 = r2
            goto L4d
        L4b:
            r12 = r26
        L4d:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L53
            r13 = r2
            goto L55
        L53:
            r13 = r27
        L55:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L5f
            r14 = r2
        L5a:
            r3 = r17
            r15 = r29
            goto L62
        L5f:
            r14 = r28
            goto L5a
        L62:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem.$childSerializers
            return r0
    }

    public static /* synthetic */ com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem copy$default(com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem r14, java.util.List r15, java.util.List r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.Boolean r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, long r26, int r28, java.lang.Object r29) {
            r0 = r28
            r1 = r0 & 1
            if (r1 == 0) goto L9
            java.util.List<java.lang.String> r1 = r14.audioTraits
            goto La
        L9:
            r1 = r15
        La:
            r2 = r0 & 2
            if (r2 == 0) goto L11
            java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset> r2 = r14.assets
            goto L13
        L11:
            r2 = r16
        L13:
            r3 = r0 & 4
            if (r3 == 0) goto L1a
            java.lang.String r3 = r14.hlsKeyCertUrl
            goto L1c
        L1a:
            r3 = r17
        L1c:
            r4 = r0 & 8
            if (r4 == 0) goto L23
            java.lang.String r4 = r14.hlsKeyServerUrl
            goto L25
        L23:
            r4 = r18
        L25:
            r5 = r0 & 16
            if (r5 == 0) goto L2c
            java.lang.String r5 = r14.hlsPlaylistUrl
            goto L2e
        L2c:
            r5 = r19
        L2e:
            r6 = r0 & 32
            if (r6 == 0) goto L35
            java.lang.Boolean r6 = r14.isItunesStream
            goto L37
        L35:
            r6 = r20
        L37:
            r7 = r0 & 64
            if (r7 == 0) goto L3e
            java.lang.String r7 = r14.keyServerProtocolType
            goto L40
        L3e:
            r7 = r21
        L40:
            r8 = r0 & 128(0x80, float:1.8E-43)
            if (r8 == 0) goto L47
            java.lang.String r8 = r14.keySeverProtocolType
            goto L49
        L47:
            r8 = r22
        L49:
            r9 = r0 & 256(0x100, float:3.59E-43)
            if (r9 == 0) goto L50
            java.lang.String r9 = r14.mpHlsKeyCertUrl
            goto L52
        L50:
            r9 = r23
        L52:
            r10 = r0 & 512(0x200, float:7.17E-43)
            if (r10 == 0) goto L59
            java.lang.String r10 = r14.mpHlsKeyServerUrl
            goto L5b
        L59:
            r10 = r24
        L5b:
            r11 = r0 & 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto L62
            java.lang.String r11 = r14.mpHlsPlaylistUrl
            goto L64
        L62:
            r11 = r25
        L64:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L84
            long r12 = r14.songId
            r27 = r12
        L6c:
            r15 = r14
            r16 = r1
            r17 = r2
            r18 = r3
            r19 = r4
            r20 = r5
            r21 = r6
            r22 = r7
            r23 = r8
            r24 = r9
            r25 = r10
            r26 = r11
            goto L87
        L84:
            r27 = r26
            goto L6c
        L87:
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem r14 = r15.copy(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            return r14
    }

    public static /* synthetic */ void getHlsKeyCertUrl$annotations() {
            return
    }

    public static /* synthetic */ void getHlsKeyServerUrl$annotations() {
            return
    }

    public static /* synthetic */ void getHlsPlaylistUrl$annotations() {
            return
    }

    public static /* synthetic */ void getKeyServerProtocolType$annotations() {
            return
    }

    public static /* synthetic */ void getKeySeverProtocolType$annotations() {
            return
    }

    public static /* synthetic */ void getMpHlsKeyCertUrl$annotations() {
            return
    }

    public static /* synthetic */ void getMpHlsKeyServerUrl$annotations() {
            return
    }

    public static /* synthetic */ void getMpHlsPlaylistUrl$annotations() {
            return
    }

    public static /* synthetic */ void isItunesStream$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaPlayback_fuseRelease(com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem r5, ek.b r6, p088dk.e r7) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem.$childSerializers
            boolean r1 = r6.u0(r7)
            bi.x r2 = p042bi.x.f36258a
            if (r1 == 0) goto Lb
            goto L13
        Lb:
            java.util.List<java.lang.String> r1 = r5.audioTraits
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L1b
        L13:
            r1 = 0
            r3 = r0[r1]
            java.util.List<java.lang.String> r4 = r5.audioTraits
            r6.Z(r7, r1, r3, r4)
        L1b:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto L22
            goto L2a
        L22:
            java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset> r1 = r5.assets
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L32
        L2a:
            r1 = 1
            r0 = r0[r1]
            java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset> r2 = r5.assets
            r6.Z(r7, r1, r0, r2)
        L32:
            boolean r0 = r6.u0(r7)
            if (r0 == 0) goto L39
            goto L3d
        L39:
            java.lang.String r0 = r5.hlsKeyCertUrl
            if (r0 == 0) goto L45
        L3d:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r5.hlsKeyCertUrl
            r2 = 2
            r6.Z(r7, r2, r0, r1)
        L45:
            boolean r0 = r6.u0(r7)
            if (r0 == 0) goto L4c
            goto L50
        L4c:
            java.lang.String r0 = r5.hlsKeyServerUrl
            if (r0 == 0) goto L58
        L50:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r5.hlsKeyServerUrl
            r2 = 3
            r6.Z(r7, r2, r0, r1)
        L58:
            boolean r0 = r6.u0(r7)
            if (r0 == 0) goto L5f
            goto L63
        L5f:
            java.lang.String r0 = r5.hlsPlaylistUrl
            if (r0 == 0) goto L6b
        L63:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r5.hlsPlaylistUrl
            r2 = 4
            r6.Z(r7, r2, r0, r1)
        L6b:
            boolean r0 = r6.u0(r7)
            if (r0 == 0) goto L72
            goto L76
        L72:
            java.lang.Boolean r0 = r5.isItunesStream
            if (r0 == 0) goto L7e
        L76:
            fk.h r0 = fk.C4965h.f58317a
            java.lang.Boolean r1 = r5.isItunesStream
            r2 = 5
            r6.Z(r7, r2, r0, r1)
        L7e:
            boolean r0 = r6.u0(r7)
            if (r0 == 0) goto L85
            goto L89
        L85:
            java.lang.String r0 = r5.keyServerProtocolType
            if (r0 == 0) goto L91
        L89:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r5.keyServerProtocolType
            r2 = 6
            r6.Z(r7, r2, r0, r1)
        L91:
            boolean r0 = r6.u0(r7)
            if (r0 == 0) goto L98
            goto L9c
        L98:
            java.lang.String r0 = r5.keySeverProtocolType
            if (r0 == 0) goto La4
        L9c:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r5.keySeverProtocolType
            r2 = 7
            r6.Z(r7, r2, r0, r1)
        La4:
            boolean r0 = r6.u0(r7)
            if (r0 == 0) goto Lab
            goto Laf
        Lab:
            java.lang.String r0 = r5.mpHlsKeyCertUrl
            if (r0 == 0) goto Lb8
        Laf:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r5.mpHlsKeyCertUrl
            r2 = 8
            r6.Z(r7, r2, r0, r1)
        Lb8:
            boolean r0 = r6.u0(r7)
            if (r0 == 0) goto Lbf
            goto Lc3
        Lbf:
            java.lang.String r0 = r5.mpHlsKeyServerUrl
            if (r0 == 0) goto Lcc
        Lc3:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r5.mpHlsKeyServerUrl
            r2 = 9
            r6.Z(r7, r2, r0, r1)
        Lcc:
            boolean r0 = r6.u0(r7)
            if (r0 == 0) goto Ld3
            goto Ld7
        Ld3:
            java.lang.String r0 = r5.mpHlsPlaylistUrl
            if (r0 == 0) goto Le0
        Ld7:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r5.mpHlsPlaylistUrl
            r2 = 10
            r6.Z(r7, r2, r0, r1)
        Le0:
            r0 = 11
            long r1 = r5.songId
            r6.S(r7, r0, r1)
            return
    }

    public final com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset assetForFlavor(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = "flavor"
            kotlin.jvm.internal.l.g(r4, r0)
            java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset> r3 = r3.assets
            r0 = 0
            if (r3 == 0) goto L2a
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L10:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L28
            java.lang.Object r1 = r3.next()
            r2 = r1
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset r2 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset) r2
            java.lang.String r2 = r2.getFlavor()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r4)
            if (r2 == 0) goto L10
            r0 = r1
        L28:
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset r0 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset) r0
        L2a:
            return r0
    }

    public final java.util.List<java.lang.String> component1() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.audioTraits
            return r0
    }

    public final java.lang.String component10() {
            r0 = this;
            java.lang.String r0 = r0.mpHlsKeyServerUrl
            return r0
    }

    public final java.lang.String component11() {
            r0 = this;
            java.lang.String r0 = r0.mpHlsPlaylistUrl
            return r0
    }

    public final long component12() {
            r2 = this;
            long r0 = r2.songId
            return r0
    }

    public final java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset> component2() {
            r0 = this;
            java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset> r0 = r0.assets
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.hlsKeyCertUrl
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.hlsKeyServerUrl
            return r0
    }

    public final java.lang.String component5() {
            r0 = this;
            java.lang.String r0 = r0.hlsPlaylistUrl
            return r0
    }

    public final java.lang.Boolean component6() {
            r0 = this;
            java.lang.Boolean r0 = r0.isItunesStream
            return r0
    }

    public final java.lang.String component7() {
            r0 = this;
            java.lang.String r0 = r0.keyServerProtocolType
            return r0
    }

    public final java.lang.String component8() {
            r0 = this;
            java.lang.String r0 = r0.keySeverProtocolType
            return r0
    }

    public final java.lang.String component9() {
            r0 = this;
            java.lang.String r0 = r0.mpHlsKeyCertUrl
            return r0
    }

    public final com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem copy(java.util.List<java.lang.String> r1, java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset> r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.Boolean r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, long r12) {
            r0 = this;
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem r0 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r0
    }

    public boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem r6 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem) r6
            java.util.List<java.lang.String> r1 = r5.audioTraits
            java.util.List<java.lang.String> r3 = r6.audioTraits
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset> r1 = r5.assets
            java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset> r3 = r6.assets
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r5.hlsKeyCertUrl
            java.lang.String r3 = r6.hlsKeyCertUrl
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r5.hlsKeyServerUrl
            java.lang.String r3 = r6.hlsKeyServerUrl
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.String r1 = r5.hlsPlaylistUrl
            java.lang.String r3 = r6.hlsPlaylistUrl
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            java.lang.Boolean r1 = r5.isItunesStream
            java.lang.Boolean r3 = r6.isItunesStream
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            java.lang.String r1 = r5.keyServerProtocolType
            java.lang.String r3 = r6.keyServerProtocolType
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L59
            return r2
        L59:
            java.lang.String r1 = r5.keySeverProtocolType
            java.lang.String r3 = r6.keySeverProtocolType
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L64
            return r2
        L64:
            java.lang.String r1 = r5.mpHlsKeyCertUrl
            java.lang.String r3 = r6.mpHlsKeyCertUrl
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L6f
            return r2
        L6f:
            java.lang.String r1 = r5.mpHlsKeyServerUrl
            java.lang.String r3 = r6.mpHlsKeyServerUrl
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L7a
            return r2
        L7a:
            java.lang.String r1 = r5.mpHlsPlaylistUrl
            java.lang.String r3 = r6.mpHlsPlaylistUrl
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L85
            return r2
        L85:
            long r3 = r5.songId
            long r5 = r6.songId
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 == 0) goto L8e
            return r2
        L8e:
            return r0
    }

    public final java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset> getAssets() {
            r0 = this;
            java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset> r0 = r0.assets
            return r0
    }

    public final java.util.List<java.lang.String> getAudioTraits() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.audioTraits
            return r0
    }

    public final java.lang.String getHlsKeyCertUrl() {
            r0 = this;
            java.lang.String r0 = r0.hlsKeyCertUrl
            return r0
    }

    public final java.lang.String getHlsKeyServerUrl() {
            r0 = this;
            java.lang.String r0 = r0.hlsKeyServerUrl
            return r0
    }

    public final java.lang.String getHlsPlaylistUrl() {
            r0 = this;
            java.lang.String r0 = r0.hlsPlaylistUrl
            return r0
    }

    public final java.lang.String getKeyServerProtocolType() {
            r0 = this;
            java.lang.String r0 = r0.keyServerProtocolType
            return r0
    }

    public final java.lang.String getKeySeverProtocolType() {
            r0 = this;
            java.lang.String r0 = r0.keySeverProtocolType
            return r0
    }

    public final java.lang.String getMpHlsKeyCertUrl() {
            r0 = this;
            java.lang.String r0 = r0.mpHlsKeyCertUrl
            return r0
    }

    public final java.lang.String getMpHlsKeyServerUrl() {
            r0 = this;
            java.lang.String r0 = r0.mpHlsKeyServerUrl
            return r0
    }

    public final java.lang.String getMpHlsPlaylistUrl() {
            r0 = this;
            java.lang.String r0 = r0.mpHlsPlaylistUrl
            return r0
    }

    public final long getSongId() {
            r2 = this;
            long r0 = r2.songId
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.util.List<java.lang.String> r0 = r3.audioTraits
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset> r2 = r3.assets
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.hlsKeyCertUrl
            if (r2 != 0) goto L20
            r2 = r1
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.hlsKeyServerUrl
            if (r2 != 0) goto L2d
            r2 = r1
            goto L31
        L2d:
            int r2 = r2.hashCode()
        L31:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.hlsPlaylistUrl
            if (r2 != 0) goto L3a
            r2 = r1
            goto L3e
        L3a:
            int r2 = r2.hashCode()
        L3e:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Boolean r2 = r3.isItunesStream
            if (r2 != 0) goto L47
            r2 = r1
            goto L4b
        L47:
            int r2 = r2.hashCode()
        L4b:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.keyServerProtocolType
            if (r2 != 0) goto L54
            r2 = r1
            goto L58
        L54:
            int r2 = r2.hashCode()
        L58:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.keySeverProtocolType
            if (r2 != 0) goto L61
            r2 = r1
            goto L65
        L61:
            int r2 = r2.hashCode()
        L65:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.mpHlsKeyCertUrl
            if (r2 != 0) goto L6e
            r2 = r1
            goto L72
        L6e:
            int r2 = r2.hashCode()
        L72:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.mpHlsKeyServerUrl
            if (r2 != 0) goto L7b
            r2 = r1
            goto L7f
        L7b:
            int r2 = r2.hashCode()
        L7f:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.mpHlsPlaylistUrl
            if (r2 != 0) goto L87
            goto L8b
        L87:
            int r1 = r2.hashCode()
        L8b:
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.songId
            int r3 = java.lang.Long.hashCode(r1)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.Boolean isItunesStream() {
            r0 = this;
            java.lang.Boolean r0 = r0.isItunesStream
            return r0
    }

    public java.lang.String toString() {
            r14 = this;
            java.util.List<java.lang.String> r0 = r14.audioTraits
            java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset> r1 = r14.assets
            java.lang.String r2 = r14.hlsKeyCertUrl
            java.lang.String r3 = r14.hlsKeyServerUrl
            java.lang.String r4 = r14.hlsPlaylistUrl
            java.lang.Boolean r5 = r14.isItunesStream
            java.lang.String r6 = r14.keyServerProtocolType
            java.lang.String r7 = r14.keySeverProtocolType
            java.lang.String r8 = r14.mpHlsKeyCertUrl
            java.lang.String r9 = r14.mpHlsKeyServerUrl
            java.lang.String r10 = r14.mpHlsPlaylistUrl
            long r11 = r14.songId
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r13 = "PlaybackItem(audioTraits="
            r14.<init>(r13)
            r14.append(r0)
            java.lang.String r0 = ", assets="
            r14.append(r0)
            r14.append(r1)
            java.lang.String r0 = ", hlsKeyCertUrl="
            r14.append(r0)
            java.lang.String r0 = ", hlsKeyServerUrl="
            java.lang.String r1 = ", hlsPlaylistUrl="
            G4.A.c(r14, r2, r0, r3, r1)
            r14.append(r4)
            java.lang.String r0 = ", isItunesStream="
            r14.append(r0)
            r14.append(r5)
            java.lang.String r0 = ", keyServerProtocolType="
            r14.append(r0)
            java.lang.String r0 = ", keySeverProtocolType="
            java.lang.String r1 = ", mpHlsKeyCertUrl="
            G4.A.c(r14, r6, r0, r7, r1)
            java.lang.String r0 = ", mpHlsKeyServerUrl="
            java.lang.String r1 = ", mpHlsPlaylistUrl="
            G4.A.c(r14, r8, r0, r9, r1)
            r14.append(r10)
            java.lang.String r0 = ", songId="
            r14.append(r0)
            r14.append(r11)
            java.lang.String r0 = ")"
            r14.append(r0)
            java.lang.String r14 = r14.toString()
            return r14
    }
}
