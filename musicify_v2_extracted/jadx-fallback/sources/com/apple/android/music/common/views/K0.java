package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K0 implements Q2.b.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.animation.ArgbEvaluator f42352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f42353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.views.VocalAttenuationControl f42354c;

    public K0(com.apple.android.music.common.views.VocalAttenuationControl r2) {
            r1 = this;
            r1.<init>()
            r1.f42354c = r2
            android.animation.ArgbEvaluator r0 = new android.animation.ArgbEvaluator
            r0.<init>()
            r1.f42352a = r0
            int r0 = com.apple.android.music.common.views.VocalAttenuationControl.f42483T
            r0 = 0
            int[] r2 = r2.n(r0)
            r1.f42353b = r2
            return
    }

    @Override // Q2.b.j
    public final void a(Q2.b<?> r6, float r7, float r8) {
            r5 = this;
            int r6 = com.apple.android.music.common.views.VocalAttenuationControl.f42483T
            android.animation.ArgbEvaluator r8 = r5.f42352a
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r0 = -1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r6 = r8.evaluate(r7, r6, r0)
            boolean r7 = r6 instanceof java.lang.Integer
            if (r7 == 0) goto L38
            int[] r7 = r5.f42353b
            int r8 = r7.length
            r0 = 0
            r1 = r0
        L1a:
            if (r0 >= r8) goto L31
            r2 = r7[r0]
            int r3 = r1 + 1
            int r4 = com.apple.android.music.common.views.VocalAttenuationControl.f42484U
            if (r2 == r4) goto L2d
            r2 = r6
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r7[r1] = r2
        L2d:
            int r0 = r0 + 1
            r1 = r3
            goto L1a
        L31:
            com.apple.android.music.common.views.VocalAttenuationControl r5 = r5.f42354c
            android.graphics.drawable.GradientDrawable r5 = r5.f42507f
            r5.setColors(r7)
        L38:
            return
    }
}
