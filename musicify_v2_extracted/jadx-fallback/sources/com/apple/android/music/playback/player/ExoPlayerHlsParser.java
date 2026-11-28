package com.apple.android.music.playback.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/playback/player/ExoPlayerHlsParser;", "", "<init>", "()V", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExoPlayerHlsParser {
    public static final com.apple.android.music.playback.player.ExoPlayerHlsParser.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u0002`\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b¨\u0006\u000e"}, d2 = {"Lcom/apple/android/music/playback/player/ExoPlayerHlsParser$Companion;", "", "<init>", "()V", "getVariantsFromHlsMasterPlaylist", "", "Landroid/net/Uri;", "Lcom/apple/android/music/playback/player/HlsFormat;", "Lcom/apple/android/music/playback/player/HlsMasterPlaylistVariant;", "uri", "masterPlaylist", "", "getPlaylistFromHlsPlaylist", "Lcom/apple/android/music/playback/player/HlsPlaylistData;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.playback.player.HlsPlaylistData getPlaylistFromHlsPlaylist(android.net.Uri r12, java.lang.String r13) {
                r11 = this;
                java.lang.String r11 = "uri"
                kotlin.jvm.internal.l.g(r12, r11)
                java.lang.String r11 = "masterPlaylist"
                kotlin.jvm.internal.l.g(r13, r11)
                com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser r11 = new com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser
                r0 = 1
                r11.<init>(r0)
                java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream
                java.nio.charset.Charset r2 = Gj.C1150b.f5517b
                byte[] r13 = r13.getBytes(r2)
                java.lang.String r2 = "getBytes(...)"
                kotlin.jvm.internal.l.f(r13, r2)
                r1.<init>(r13)
                com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist r11 = r11.parse(r12, r1)
                boolean r13 = r11 instanceof com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist
                if (r13 == 0) goto L8e
                com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r11 = (com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist) r11
                java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment> r11 = r11.segments
                int r13 = r11.size()
                if (r13 <= 0) goto L8e
                java.lang.Object r13 = J3.C1366x.b(r0, r11)
                com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment r13 = (com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist.Segment) r13
                java.lang.String r1 = r13.url
                java.lang.String r12 = r12.toString()
                java.lang.String r0 = r13.url
                android.net.Uri r12 = com.google.android.exoplayer2.util.UriUtil.resolveToUri(r12, r0)
                java.lang.String r2 = r12.toString()
                java.lang.String r12 = "toString(...)"
                kotlin.jvm.internal.l.f(r2, r12)
                long r3 = r13.byterangeLength
                long r5 = r13.byterangeOffset
                long r3 = r3 + r5
                java.lang.String r12 = r13.fullSegmentEncryptionKeyUri
                java.lang.String r0 = ""
                if (r12 != 0) goto L5a
                r5 = r0
                goto L5b
            L5a:
                r5 = r12
            L5b:
                java.lang.String r12 = r13.encryptionKeyFormat
                if (r12 != 0) goto L61
                r6 = r0
                goto L62
            L61:
                r6 = r12
            L62:
                java.lang.String r12 = r13.encryptionKeyFormatVersion
                if (r12 != 0) goto L68
                r7 = r0
                goto L69
            L68:
                r7 = r12
            L69:
                r12 = 0
                java.lang.Object r11 = r11.get(r12)
                com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment r11 = (com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist.Segment) r11
                java.lang.String r12 = r11.fullSegmentEncryptionKeyUri
                if (r12 != 0) goto L76
                r8 = r0
                goto L77
            L76:
                r8 = r12
            L77:
                java.lang.String r12 = r11.encryptionKeyFormat
                if (r12 != 0) goto L7d
                r9 = r0
                goto L7e
            L7d:
                r9 = r12
            L7e:
                java.lang.String r11 = r11.encryptionKeyFormatVersion
                if (r11 != 0) goto L84
                r10 = r0
                goto L85
            L84:
                r10 = r11
            L85:
                com.apple.android.music.playback.player.HlsPlaylistData r0 = new com.apple.android.music.playback.player.HlsPlaylistData
                kotlin.jvm.internal.l.d(r1)
                r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9, r10)
                return r0
            L8e:
                r11 = 0
                return r11
        }

        public final java.util.Map<android.net.Uri, com.apple.android.music.playback.player.HlsFormat> getVariantsFromHlsMasterPlaylist(android.net.Uri r6, java.lang.String r7) {
                r5 = this;
                java.lang.String r5 = "uri"
                kotlin.jvm.internal.l.g(r6, r5)
                java.lang.String r5 = "masterPlaylist"
                kotlin.jvm.internal.l.g(r7, r5)
                java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
                r5.<init>()
                com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser r0 = new com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser
                r1 = 1
                r0.<init>(r1)
                java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream
                java.nio.charset.Charset r2 = Gj.C1150b.f5517b
                byte[] r7 = r7.getBytes(r2)
                java.lang.String r2 = "getBytes(...)"
                kotlin.jvm.internal.l.f(r7, r2)
                r1.<init>(r7)
                com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist r6 = r0.parse(r6, r1)
                boolean r7 = r6 instanceof com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist
                if (r7 == 0) goto L66
                com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist r6 = (com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist) r6
                java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant> r6 = r6.variants
                java.lang.String r7 = "variants"
                kotlin.jvm.internal.l.f(r6, r7)
                java.lang.Iterable r6 = (java.lang.Iterable) r6
                java.util.Iterator r6 = r6.iterator()
            L3c:
                boolean r7 = r6.hasNext()
                if (r7 == 0) goto L66
                java.lang.Object r7 = r6.next()
                com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant r7 = (com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist.Variant) r7
                android.net.Uri r0 = r7.url
                com.apple.android.music.playback.player.HlsFormat r1 = new com.apple.android.music.playback.player.HlsFormat
                java.lang.String r2 = r7.audioGroupId
                java.lang.String r3 = ""
                if (r2 != 0) goto L53
                r2 = r3
            L53:
                com.google.android.exoplayer2.Format r7 = r7.format
                java.lang.String r4 = r7.codecs
                if (r4 != 0) goto L5a
                goto L5b
            L5a:
                r3 = r4
            L5b:
                int r4 = r7.bitrate
                int r7 = r7.sampleRate
                r1.<init>(r2, r3, r4, r7)
                r5.put(r0, r1)
                goto L3c
            L66:
                return r5
        }
    }

    static {
            com.apple.android.music.playback.player.ExoPlayerHlsParser$Companion r0 = new com.apple.android.music.playback.player.ExoPlayerHlsParser$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.player.ExoPlayerHlsParser.Companion = r0
            return
    }

    public ExoPlayerHlsParser() {
            r0 = this;
            r0.<init>()
            return
    }
}
