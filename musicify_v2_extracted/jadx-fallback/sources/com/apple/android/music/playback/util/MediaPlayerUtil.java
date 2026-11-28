package com.apple.android.music.playback.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0017\u001a\u00020\u0014H\u0002J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0019\u001a\u00020\u001aH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/playback/util/MediaPlayerUtil;", "", "<init>", "()V", "TAG", "", "dumpTrackSelections", "", "trackSelector", "Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector;", "trackSelections", "Lcom/google/android/exoplayer2/trackselection/TrackSelectionArray;", "getTrackStatusString", "enabled", "", "printMetadata", "metadata", "Lcom/google/android/exoplayer2/metadata/Metadata;", "getAdaptiveSupportString", "trackCount", "", "adaptiveSupport", "getFormatSupportString", "formatSupport", "getAudioGroupIdFromFormat", "format", "Lcom/google/android/exoplayer2/Format;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaPlayerUtil {
    public static final com.apple.android.music.playback.util.MediaPlayerUtil INSTANCE = null;
    private static final java.lang.String TAG = "PlayerUtil";

    static {
            com.apple.android.music.playback.util.MediaPlayerUtil r0 = new com.apple.android.music.playback.util.MediaPlayerUtil
            r0.<init>()
            com.apple.android.music.playback.util.MediaPlayerUtil.INSTANCE = r0
            return
    }

    private MediaPlayerUtil() {
            r0 = this;
            r0.<init>()
            return
    }

    private final java.lang.String getAdaptiveSupportString(int r1, int r2) {
            r0 = this;
            r0 = 2
            if (r1 >= r0) goto L6
            java.lang.String r0 = "N/A"
            return r0
        L6:
            if (r2 == 0) goto L1c
            r0 = 8
            if (r2 == r0) goto L19
            r0 = 16
            if (r2 != r0) goto L13
            java.lang.String r0 = "YES"
            return r0
        L13:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L19:
            java.lang.String r0 = "YES_NOT_SEAMLESS"
            return r0
        L1c:
            java.lang.String r0 = "NO"
            return r0
    }

    public static final java.lang.String getAudioGroupIdFromFormat(com.google.android.exoplayer2.Format r2) {
            java.lang.String r0 = "format"
            kotlin.jvm.internal.l.g(r2, r0)
            com.google.android.exoplayer2.metadata.Metadata r0 = r2.metadata
            r1 = 0
            if (r0 == 0) goto L11
            int r0 = r0.length()
            if (r0 != 0) goto L11
            return r1
        L11:
            com.google.android.exoplayer2.metadata.Metadata r2 = r2.metadata
            if (r2 == 0) goto L1b
            r0 = 0
            com.google.android.exoplayer2.metadata.Metadata$Entry r2 = r2.get(r0)
            goto L1c
        L1b:
            r2 = r1
        L1c:
            boolean r0 = r2 instanceof com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry
            if (r0 == 0) goto L23
            com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry r2 = (com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry) r2
            goto L24
        L23:
            r2 = r1
        L24:
            if (r2 != 0) goto L27
            return r1
        L27:
            java.util.List<com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry$VariantInfo> r2 = r2.variantInfos
            kotlin.jvm.internal.l.d(r2)
            java.lang.Object r2 = p042bi.v.d0(r2)
            com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry$VariantInfo r2 = (com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry.VariantInfo) r2
            if (r2 == 0) goto L37
            java.lang.String r2 = r2.audioGroupId
            return r2
        L37:
            return r1
    }

    private final java.lang.String getFormatSupportString(int r1) {
            r0 = this;
            if (r1 == 0) goto L20
            r0 = 1
            if (r1 == r0) goto L1d
            r0 = 2
            if (r1 == r0) goto L1a
            r0 = 3
            if (r1 == r0) goto L17
            r0 = 4
            if (r1 != r0) goto L11
            java.lang.String r0 = "YES"
            return r0
        L11:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L17:
            java.lang.String r0 = "NO_EXCEEDS_CAPABILITIES"
            return r0
        L1a:
            java.lang.String r0 = "NO_UNSUPPORTED_DRM"
            return r0
        L1d:
            java.lang.String r0 = "NO_UNSUPPORTED_TYPE"
            return r0
        L20:
            java.lang.String r0 = "NO"
            return r0
    }

    private final java.lang.String getTrackStatusString(boolean r1) {
            r0 = this;
            if (r1 == 0) goto L5
            java.lang.String r0 = "[X]"
            return r0
        L5:
            java.lang.String r0 = "[ ]"
            return r0
    }

    private final void printMetadata(com.google.android.exoplayer2.metadata.Metadata r3) {
            r2 = this;
            int r2 = r3.length()
            r0 = 0
        L5:
            if (r0 >= r2) goto L11
            com.google.android.exoplayer2.metadata.Metadata$Entry r1 = r3.get(r0)
            java.util.Objects.toString(r1)
            int r0 = r0 + 1
            goto L5
        L11:
            return
    }

    public final void dumpTrackSelections(com.google.android.exoplayer2.trackselection.DefaultTrackSelector r13, com.google.android.exoplayer2.trackselection.TrackSelectionArray r14) {
            r12 = this;
            java.lang.String r0 = "trackSelector"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.String r0 = "trackSelections"
            kotlin.jvm.internal.l.g(r14, r0)
            com.google.android.exoplayer2.trackselection.MappingTrackSelector$MappedTrackInfo r13 = r13.getCurrentMappedTrackInfo()
            if (r13 != 0) goto L11
            return
        L11:
            int r0 = r13.getRendererCount()
            r1 = 0
            r2 = r1
        L17:
            if (r2 >= r0) goto L84
            com.google.android.exoplayer2.source.TrackGroupArray r3 = r13.getTrackGroups(r2)
            com.google.android.exoplayer2.trackselection.TrackSelection r4 = r14.get(r2)
            int r5 = r3.length
            if (r5 <= 0) goto L81
            r6 = r1
        L26:
            if (r6 >= r5) goto L69
            com.google.android.exoplayer2.source.TrackGroup r7 = r3.get(r6)
            int r8 = r7.length
            int r9 = r13.getAdaptiveSupport(r2, r6, r1)
            r12.getAdaptiveSupportString(r8, r9)
            int r8 = r7.length
            r9 = r1
        L38:
            if (r9 >= r8) goto L66
            if (r4 == 0) goto L4b
            com.google.android.exoplayer2.source.TrackGroup r10 = r4.getTrackGroup()
            if (r10 != r7) goto L4b
            int r10 = r4.indexOf(r9)
            r11 = -1
            if (r10 == r11) goto L4b
            r10 = 1
            goto L4c
        L4b:
            r10 = r1
        L4c:
            r12.getTrackStatusString(r10)
            int r10 = r13.getTrackSupport(r2, r6, r9)
            r12.getFormatSupportString(r10)
            com.google.android.exoplayer2.Format r10 = r7.getFormat(r9)
            kotlin.jvm.internal.l.d(r10)
            getAudioGroupIdFromFormat(r10)
            com.google.android.exoplayer2.Format.toLogString(r10)
            int r9 = r9 + 1
            goto L38
        L66:
            int r6 = r6 + 1
            goto L26
        L69:
            if (r4 == 0) goto L81
            int r3 = r4.length()
            r5 = r1
        L70:
            if (r5 >= r3) goto L81
            com.google.android.exoplayer2.Format r6 = r4.getFormat(r5)
            com.google.android.exoplayer2.metadata.Metadata r6 = r6.metadata
            if (r6 == 0) goto L7e
            r12.printMetadata(r6)
            goto L81
        L7e:
            int r5 = r5 + 1
            goto L70
        L81:
            int r2 = r2 + 1
            goto L17
        L84:
            return
    }
}
