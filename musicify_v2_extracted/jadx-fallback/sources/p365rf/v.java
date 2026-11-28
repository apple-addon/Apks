package p365rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v extends p433v5.p {

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.animation.ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.widget.TextView f75127a;

        public a(android.widget.TextView r1) {
                r0 = this;
                r0.<init>()
                r0.f75127a = r1
                return
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(android.animation.ValueAnimator r1) {
                r0 = this;
                java.lang.Object r1 = r1.getAnimatedValue()
                java.lang.Float r1 = (java.lang.Float) r1
                float r1 = r1.floatValue()
                android.widget.TextView r0 = r0.f75127a
                r0.setScaleX(r1)
                r0.setScaleY(r1)
                return
        }
    }

    @Override // p433v5.p
    public final void e(p433v5.v r2) {
            r1 = this;
            android.view.View r1 = r2.f77386b
            boolean r0 = r1 instanceof android.widget.TextView
            if (r0 == 0) goto L17
            android.widget.TextView r1 = (android.widget.TextView) r1
            java.util.HashMap r2 = r2.f77385a
            float r1 = r1.getScaleX()
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.String r0 = "android:textscale:scale"
            r2.put(r0, r1)
        L17:
            return
    }

    @Override // p433v5.p
    public final void h(p433v5.v r2) {
            r1 = this;
            android.view.View r1 = r2.f77386b
            boolean r0 = r1 instanceof android.widget.TextView
            if (r0 == 0) goto L17
            android.widget.TextView r1 = (android.widget.TextView) r1
            java.util.HashMap r2 = r2.f77385a
            float r1 = r1.getScaleX()
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.String r0 = "android:textscale:scale"
            r2.put(r0, r1)
        L17:
            return
    }

    @Override // p433v5.p
    public final android.animation.Animator l(android.view.ViewGroup r3, p433v5.v r4, p433v5.v r5) {
            r2 = this;
            if (r4 == 0) goto L58
            if (r5 == 0) goto L58
            android.view.View r2 = r4.f77386b
            boolean r2 = r2 instanceof android.widget.TextView
            if (r2 == 0) goto L58
            android.view.View r2 = r5.f77386b
            boolean r3 = r2 instanceof android.widget.TextView
            if (r3 != 0) goto L11
            goto L58
        L11:
            android.widget.TextView r2 = (android.widget.TextView) r2
            java.util.HashMap r3 = r4.f77385a
            java.util.HashMap r4 = r5.f77385a
            java.lang.String r5 = "android:textscale:scale"
            java.lang.Object r0 = r3.get(r5)
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r0 == 0) goto L2c
            java.lang.Object r3 = r3.get(r5)
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            goto L2d
        L2c:
            r3 = r1
        L2d:
            java.lang.Object r0 = r4.get(r5)
            if (r0 == 0) goto L3d
            java.lang.Object r4 = r4.get(r5)
            java.lang.Float r4 = (java.lang.Float) r4
            float r1 = r4.floatValue()
        L3d:
            int r4 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r4 != 0) goto L42
            goto L58
        L42:
            r4 = 2
            float[] r4 = new float[r4]
            r5 = 0
            r4[r5] = r3
            r3 = 1
            r4[r3] = r1
            android.animation.ValueAnimator r3 = android.animation.ValueAnimator.ofFloat(r4)
            rf.v$a r4 = new rf.v$a
            r4.<init>(r2)
            r3.addUpdateListener(r4)
            return r3
        L58:
            r2 = 0
            return r2
    }
}
