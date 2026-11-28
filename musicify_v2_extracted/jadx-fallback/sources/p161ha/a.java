package p161ha;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends p433v5.p {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final java.lang.String[] f59110e0 = null;

    static {
            java.lang.String r0 = "ChangeAlpha:alpha"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            p161ha.a.f59110e0 = r0
            return
    }

    @Override // p433v5.p
    public final void e(p433v5.v r2) {
            r1 = this;
            java.util.HashMap r1 = r2.f77385a
            java.lang.String r0 = "values"
            kotlin.jvm.internal.l.f(r1, r0)
            android.view.View r2 = r2.f77386b
            float r2 = r2.getAlpha()
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            java.lang.String r0 = "ChangeAlpha:alpha"
            r1.put(r0, r2)
            return
    }

    @Override // p433v5.p
    public final void h(p433v5.v r2) {
            r1 = this;
            java.util.HashMap r1 = r2.f77385a
            java.lang.String r0 = "values"
            kotlin.jvm.internal.l.f(r1, r0)
            android.view.View r2 = r2.f77386b
            float r2 = r2.getAlpha()
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            java.lang.String r0 = "ChangeAlpha:alpha"
            r1.put(r0, r2)
            return
    }

    @Override // p433v5.p
    public final android.animation.Animator l(android.view.ViewGroup r3, p433v5.v r4, p433v5.v r5) {
            r2 = this;
            java.lang.String r2 = "sceneRoot"
            kotlin.jvm.internal.l.g(r3, r2)
            if (r4 == 0) goto L3e
            if (r5 != 0) goto La
            goto L3e
        La:
            java.util.HashMap r2 = r4.f77385a
            java.lang.String r3 = "ChangeAlpha:alpha"
            java.lang.Object r2 = r2.get(r3)
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Float"
            kotlin.jvm.internal.l.e(r2, r4)
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            java.util.HashMap r0 = r5.f77385a
            java.lang.Object r3 = r0.get(r3)
            kotlin.jvm.internal.l.e(r3, r4)
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            android.util.Property r4 = android.view.View.ALPHA
            r0 = 2
            float[] r0 = new float[r0]
            r1 = 0
            r0[r1] = r2
            r2 = 1
            r0[r2] = r3
            android.view.View r2 = r5.f77386b
            android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofFloat(r2, r4, r0)
            return r2
        L3e:
            r2 = 0
            return r2
    }

    @Override // p433v5.p
    public final java.lang.String[] r() {
            r0 = this;
            java.lang.String[] r0 = p161ha.a.f59110e0
            return r0
    }
}
