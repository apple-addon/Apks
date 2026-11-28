package com.google.android.exoplayer2.audio;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class AuxEffectInfo {
    public static final int NO_AUX_EFFECT_ID = 0;
    public final int effectId;
    public final float sendLevel;

    public AuxEffectInfo(int r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.effectId = r1
            r0.sendLevel = r2
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L23
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<com.google.android.exoplayer2.audio.AuxEffectInfo> r3 = com.google.android.exoplayer2.audio.AuxEffectInfo.class
            if (r3 == r2) goto L10
            goto L23
        L10:
            com.google.android.exoplayer2.audio.AuxEffectInfo r5 = (com.google.android.exoplayer2.audio.AuxEffectInfo) r5
            int r2 = r4.effectId
            int r3 = r5.effectId
            if (r2 != r3) goto L23
            float r5 = r5.sendLevel
            float r4 = r4.sendLevel
            int r4 = java.lang.Float.compare(r5, r4)
            if (r4 != 0) goto L23
            return r0
        L23:
            return r1
    }

    public int hashCode() {
            r2 = this;
            r0 = 527(0x20f, float:7.38E-43)
            int r1 = r2.effectId
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r2 = r2.sendLevel
            int r2 = java.lang.Float.floatToIntBits(r2)
            int r2 = r2 + r0
            return r2
    }
}
