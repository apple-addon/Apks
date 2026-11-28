package com.apple.android.music.playback.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0010\u0010\t\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\n0\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016¢\u0006\u0002\u0010\rJ\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/playback/player/BandwidthFixedTrackSelectionFactory;", "Lcom/google/android/exoplayer2/trackselection/TrackSelection$Factory;", "bandwidthFraction", "", "<init>", "(F)V", "createTrackSelections", "", "Lcom/google/android/exoplayer2/trackselection/TrackSelection;", "definitions", "Lcom/google/android/exoplayer2/trackselection/TrackSelection$Definition;", "bandwidthMeter", "Lcom/google/android/exoplayer2/upstream/BandwidthMeter;", "([Lcom/google/android/exoplayer2/trackselection/TrackSelection$Definition;Lcom/google/android/exoplayer2/upstream/BandwidthMeter;)[Lcom/google/android/exoplayer2/trackselection/TrackSelection;", "getTrackSelectionForDefinition", "Lcom/google/android/exoplayer2/trackselection/FixedTrackSelection;", "definition", "usableBandwidth", "", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BandwidthFixedTrackSelectionFactory implements com.google.android.exoplayer2.trackselection.TrackSelection.Factory {
    public static final com.apple.android.music.playback.player.BandwidthFixedTrackSelectionFactory.Companion Companion = null;
    private static final java.lang.String TAG = null;
    private final float bandwidthFraction;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/player/BandwidthFixedTrackSelectionFactory$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
    }

    static {
            com.apple.android.music.playback.player.BandwidthFixedTrackSelectionFactory$Companion r0 = new com.apple.android.music.playback.player.BandwidthFixedTrackSelectionFactory$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.player.BandwidthFixedTrackSelectionFactory.Companion = r0
            java.lang.String r0 = "BandwidthFixedTrackSelectionFactory"
            com.apple.android.music.playback.player.BandwidthFixedTrackSelectionFactory.TAG = r0
            return
    }

    public BandwidthFixedTrackSelectionFactory() {
            r3 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            r3.<init>(r2, r0, r1)
            return
    }

    public BandwidthFixedTrackSelectionFactory(float r1) {
            r0 = this;
            r0.<init>()
            r0.bandwidthFraction = r1
            return
    }

    public /* synthetic */ BandwidthFixedTrackSelectionFactory(float r1, int r2, kotlin.jvm.internal.C5263g r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L7
            r1 = 1060320051(0x3f333333, float:0.7)
        L7:
            r0.<init>(r1)
            return
    }

    private final com.google.android.exoplayer2.trackselection.FixedTrackSelection getTrackSelectionForDefinition(com.google.android.exoplayer2.trackselection.TrackSelection.Definition r7, int r8) {
            r6 = this;
            int[] r6 = r7.tracks
            int r0 = r6.length
            r1 = 1
            r2 = 0
            if (r0 != r1) goto L15
            com.google.android.exoplayer2.trackselection.FixedTrackSelection r8 = new com.google.android.exoplayer2.trackselection.FixedTrackSelection
            com.google.android.exoplayer2.source.TrackGroup r0 = r7.group
            r6 = r6[r2]
            int r1 = r7.reason
            java.lang.Object r7 = r7.data
            r8.<init>(r0, r6, r1, r7)
            return r8
        L15:
            java.lang.String r0 = java.util.Arrays.toString(r6)
            java.lang.String r1 = "toString(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r0 = 0
            if (r6 == 0) goto Lb2
            int r1 = r6.length
            if (r1 != 0) goto L26
            goto Lb2
        L26:
            java.util.ArrayList r1 = new java.util.ArrayList
            int r3 = r6.length
            r1.<init>(r3)
            int r3 = r6.length
        L2d:
            if (r2 >= r3) goto L3d
            r4 = r6[r2]
            com.google.android.exoplayer2.source.TrackGroup r5 = r7.group
            com.google.android.exoplayer2.Format r4 = r5.getFormat(r4)
            r1.add(r4)
            int r2 = r2 + 1
            goto L2d
        L3d:
            java.util.ArrayList r6 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r1, r2)
            r6.<init>(r2)
            java.util.Iterator r2 = r1.iterator()
        L4c:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L63
            java.lang.Object r3 = r2.next()
            com.google.android.exoplayer2.Format r3 = (com.google.android.exoplayer2.Format) r3
            kotlin.jvm.internal.l.d(r3)
            java.lang.String r3 = com.apple.android.music.playback.util.MediaPlayerUtil.getAudioGroupIdFromFormat(r3)
            r6.add(r3)
            goto L4c
        L63:
            r6.toString()
            bi.B r6 = p042bi.v.T0(r1)
            com.apple.android.music.playback.player.BandwidthFixedTrackSelectionFactory$getTrackSelectionForDefinition$$inlined$sortedByDescending$1 r1 = new com.apple.android.music.playback.player.BandwidthFixedTrackSelectionFactory$getTrackSelectionForDefinition$$inlined$sortedByDescending$1
            r1.<init>()
            java.util.List r6 = p042bi.v.E0(r6, r1)
            r1 = r6
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L7a:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L90
            java.lang.Object r2 = r1.next()
            r3 = r2
            bi.A r3 = (p042bi.A) r3
            T r3 = r3.f36209b
            com.google.android.exoplayer2.Format r3 = (com.google.android.exoplayer2.Format) r3
            int r3 = r3.bitrate
            if (r3 > r8) goto L7a
            r0 = r2
        L90:
            bi.A r0 = (p042bi.A) r0
            java.util.Objects.toString(r0)
            if (r0 == 0) goto L9a
            int r6 = r0.f36208a
            goto La2
        L9a:
            java.lang.Object r6 = p042bi.v.l0(r6)
            bi.A r6 = (p042bi.A) r6
            int r6 = r6.f36208a
        La2:
            com.google.android.exoplayer2.trackselection.FixedTrackSelection r8 = new com.google.android.exoplayer2.trackselection.FixedTrackSelection
            com.google.android.exoplayer2.source.TrackGroup r0 = r7.group
            int[] r1 = r7.tracks
            r6 = r1[r6]
            int r1 = r7.reason
            java.lang.Object r7 = r7.data
            r8.<init>(r0, r6, r1, r7)
            return r8
        Lb2:
            return r0
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection.Factory
    public com.google.android.exoplayer2.trackselection.TrackSelection[] createTrackSelections(com.google.android.exoplayer2.trackselection.TrackSelection.Definition[] r7, com.google.android.exoplayer2.upstream.BandwidthMeter r8) {
            r6 = this;
            java.lang.String r0 = "definitions"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "bandwidthMeter"
            kotlin.jvm.internal.l.g(r8, r0)
            long r0 = r8.getBitrateEstimate()
            float r0 = (float) r0
            float r1 = r6.bandwidthFraction
            float r0 = r0 * r1
            int r0 = p347qi.a.b(r0)
            long r1 = r8.getBitrateEstimate()
            r8 = 1000(0x3e8, float:1.401E-42)
            long r3 = (long) r8
            long r1 = r1 / r3
            int r8 = r7.length
            com.google.android.exoplayer2.trackselection.TrackSelection[] r8 = new com.google.android.exoplayer2.trackselection.TrackSelection[r8]
            int r1 = r7.length
            r2 = 0
        L23:
            if (r2 >= r1) goto L3d
            r3 = r7[r2]
            if (r3 == 0) goto L3a
            int[] r4 = r3.tracks
            java.lang.String r5 = "tracks"
            kotlin.jvm.internal.l.f(r4, r5)
            int r4 = r4.length
            if (r4 != 0) goto L34
            goto L3a
        L34:
            com.google.android.exoplayer2.trackselection.FixedTrackSelection r3 = r6.getTrackSelectionForDefinition(r3, r0)
            r8[r2] = r3
        L3a:
            int r2 = r2 + 1
            goto L23
        L3d:
            return r8
    }
}
