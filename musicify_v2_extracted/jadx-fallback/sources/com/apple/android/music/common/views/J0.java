package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J0 implements Q2.b.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.animation.ArgbEvaluator f42349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f42350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.views.VocalAttenuationControl f42351c;

    public J0(com.apple.android.music.common.views.VocalAttenuationControl r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f42350b = r2
            r0.f42351c = r1
            android.animation.ArgbEvaluator r1 = new android.animation.ArgbEvaluator
            r1.<init>()
            r0.f42349a = r1
            return
    }

    @Override // Q2.b.j
    public final void a(Q2.b<?> r2, float r3, float r4) {
            r1 = this;
            r2 = 0
            boolean r4 = r1.f42350b
            if (r4 == 0) goto L8
            int r0 = com.apple.android.music.common.views.VocalAttenuationControl.f42484U
            goto L9
        L8:
            r0 = r2
        L9:
            if (r4 == 0) goto Lc
            goto Le
        Lc:
            int r2 = com.apple.android.music.common.views.VocalAttenuationControl.f42484U
        Le:
            android.animation.ArgbEvaluator r4 = r1.f42349a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r2 = r4.evaluate(r3, r0, r2)
            boolean r3 = r2 instanceof java.lang.Integer
            if (r3 == 0) goto L23
            java.lang.Integer r2 = (java.lang.Integer) r2
            goto L24
        L23:
            r2 = 0
        L24:
            if (r2 == 0) goto L33
            int r2 = r2.intValue()
            com.apple.android.music.common.views.VocalAttenuationControl r1 = r1.f42351c
            q8.eg r1 = r1.f42506e
            androidx.constraintlayout.widget.ConstraintLayout r1 = r1.f72271Y
            r1.setBackgroundColor(r2)
        L33:
            return
    }
}
