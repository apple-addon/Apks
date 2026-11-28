package p161ha;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends p433v5.p {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final java.lang.String[] f59112f0 = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final ha.c.a f59113e0;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.util.Property<android.view.View, java.lang.Float> {
        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ java.lang.Float get(android.view.View r1) {
                r0 = this;
                android.view.View r1 = (android.view.View) r1
                r0 = 0
                java.lang.Float r0 = java.lang.Float.valueOf(r0)
                return r0
        }

        @Override // android.util.Property
        public final void set(android.view.View r1, java.lang.Float r2) {
                r0 = this;
                android.view.View r1 = (android.view.View) r1
                java.lang.Float r2 = (java.lang.Float) r2
                boolean r0 = r1 instanceof androidx.cardview.widget.CardView
                if (r0 == 0) goto L12
                androidx.cardview.widget.CardView r1 = (androidx.cardview.widget.CardView) r1
                float r0 = r2.floatValue()
                r1.setRadius(r0)
                return
            L12:
                ha.b r0 = new ha.b
                r0.<init>(r2)
                r1.setOutlineProvider(r0)
                return
        }
    }

    static {
            java.lang.String r0 = "ChangeCornerRadius:radius"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            p161ha.c.f59112f0 = r0
            return
    }

    public c() {
            r3 = this;
            r3.<init>()
            ha.c$a r0 = new ha.c$a
            java.lang.Class<java.lang.Float> r1 = java.lang.Float.class
            java.lang.String r2 = "cornerRadius"
            r0.<init>(r1, r2)
            r3.f59113e0 = r0
            return
    }

    public static void K(p433v5.v r3) {
            android.view.View r0 = r3.f77386b
            boolean r1 = r0 instanceof androidx.cardview.widget.CardView
            if (r1 == 0) goto Ld
            androidx.cardview.widget.CardView r0 = (androidx.cardview.widget.CardView) r0
            float r0 = r0.getRadius()
            goto L1d
        Ld:
            android.graphics.Outline r1 = new android.graphics.Outline
            r1.<init>()
            android.view.ViewOutlineProvider r2 = r0.getOutlineProvider()
            r2.getOutline(r0, r1)
            float r0 = r1.getRadius()
        L1d:
            java.util.HashMap r3 = r3.f77385a
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.String r1 = "ChangeCornerRadius:radius"
            r3.put(r1, r0)
            return
    }

    @Override // p433v5.p
    public final void e(p433v5.v r1) {
            r0 = this;
            K(r1)
            return
    }

    @Override // p433v5.p
    public final void h(p433v5.v r1) {
            r0 = this;
            K(r1)
            return
    }

    @Override // p433v5.p
    public final android.animation.Animator l(android.view.ViewGroup r4, p433v5.v r5, p433v5.v r6) {
            r3 = this;
            r4 = 1
            if (r5 == 0) goto L34
            if (r6 != 0) goto L6
            goto L34
        L6:
            android.view.View r0 = r6.f77386b
            r0.setClipToOutline(r4)
            java.util.HashMap r5 = r5.f77385a
            java.lang.String r1 = "ChangeCornerRadius:radius"
            java.lang.Object r5 = r5.get(r1)
            java.lang.Float r5 = (java.lang.Float) r5
            float r5 = r5.floatValue()
            java.util.HashMap r6 = r6.f77385a
            java.lang.Object r6 = r6.get(r1)
            java.lang.Float r6 = (java.lang.Float) r6
            float r6 = r6.floatValue()
            ha.c$a r3 = r3.f59113e0
            r1 = 2
            float[] r1 = new float[r1]
            r2 = 0
            r1[r2] = r5
            r1[r4] = r6
            android.animation.ObjectAnimator r3 = android.animation.ObjectAnimator.ofFloat(r0, r3, r1)
            return r3
        L34:
            r3 = 0
            return r3
    }

    @Override // p433v5.p
    public final java.lang.String[] r() {
            r0 = this;
            java.lang.String[] r0 = p161ha.c.f59112f0
            return r0
    }
}
