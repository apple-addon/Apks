package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class J implements rf.j.a, p468x2.InterfaceC6773q {
    public static java.lang.String b(long r1, java.lang.String r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r3)
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            return r1
    }

    @Override // rf.j.a
    public void a(android.animation.ValueAnimator r1, android.view.View r2) {
            r0 = this;
            java.lang.Object r0 = r1.getAnimatedValue()
            java.lang.Float r0 = (java.lang.Float) r0
            float r1 = r0.floatValue()
            r2.setScaleX(r1)
            float r0 = r0.floatValue()
            r2.setScaleY(r0)
            return
    }

    @Override // p468x2.InterfaceC6773q
    public p468x2.V f(android.view.View r3, p468x2.V r4) {
            r2 = this;
            java.lang.String r2 = "v"
            kotlin.jvm.internal.l.g(r3, r2)
            x2.V$k r2 = r4.f82818a
            r0 = 1
            n2.b r2 = r2.g(r0)
            java.lang.String r0 = "getInsets(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            android.view.ViewGroup$LayoutParams r0 = r3.getLayoutParams()
            if (r0 == 0) goto L2c
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            int r1 = r2.f65671b
            r0.topMargin = r1
            int r1 = r2.f65670a
            r0.leftMargin = r1
            r1 = 0
            r0.bottomMargin = r1
            int r2 = r2.f65672c
            r0.rightMargin = r2
            r3.setLayoutParams(r0)
            return r4
        L2c:
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r3 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"
            r2.<init>(r3)
            throw r2
    }
}
