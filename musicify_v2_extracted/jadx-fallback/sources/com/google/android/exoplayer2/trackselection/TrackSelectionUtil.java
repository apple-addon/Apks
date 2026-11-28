package com.google.android.exoplayer2.trackselection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class TrackSelectionUtil {

    /* JADX INFO: compiled from: MusicApp */
    public interface AdaptiveTrackSelectionFactory {
        com.google.android.exoplayer2.trackselection.TrackSelection createAdaptiveTrackSelection(com.google.android.exoplayer2.trackselection.TrackSelection.Definition r1);
    }

    private TrackSelectionUtil() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.google.android.exoplayer2.trackselection.TrackSelection[] createTrackSelectionsForDefinitions(com.google.android.exoplayer2.trackselection.TrackSelection.Definition[] r9, com.google.android.exoplayer2.trackselection.TrackSelectionUtil.AdaptiveTrackSelectionFactory r10) {
            int r0 = r9.length
            com.google.android.exoplayer2.trackselection.TrackSelection[] r0 = new com.google.android.exoplayer2.trackselection.TrackSelection[r0]
            r1 = 0
            r2 = r1
            r3 = r2
        L6:
            int r4 = r9.length
            if (r2 >= r4) goto L30
            r4 = r9[r2]
            if (r4 != 0) goto Le
            goto L2d
        Le:
            int[] r5 = r4.tracks
            int r6 = r5.length
            r7 = 1
            if (r6 <= r7) goto L1e
            if (r3 != 0) goto L1e
            com.google.android.exoplayer2.trackselection.TrackSelection r3 = r10.createAdaptiveTrackSelection(r4)
            r0[r2] = r3
            r3 = r7
            goto L2d
        L1e:
            com.google.android.exoplayer2.trackselection.FixedTrackSelection r6 = new com.google.android.exoplayer2.trackselection.FixedTrackSelection
            com.google.android.exoplayer2.source.TrackGroup r7 = r4.group
            r5 = r5[r1]
            int r8 = r4.reason
            java.lang.Object r4 = r4.data
            r6.<init>(r7, r5, r8, r4)
            r0[r2] = r6
        L2d:
            int r2 = r2 + 1
            goto L6
        L30:
            return r0
    }

    public static com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters updateParametersWithOverride(com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r0, int r1, com.google.android.exoplayer2.source.TrackGroupArray r2, boolean r3, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride r4) {
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r0 = r0.buildUpon()
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r0 = r0.clearSelectionOverrides(r1)
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$ParametersBuilder r0 = r0.setRendererDisabled(r1, r3)
            if (r4 == 0) goto L11
            r0.setSelectionOverride(r1, r2, r4)
        L11:
            com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters r0 = r0.build()
            return r0
    }
}
