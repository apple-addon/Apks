package p344qf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements p344qf.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f74295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton f74296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList<android.animation.Animator.AnimatorListener> f74297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p212k.i f74298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Xe.h f74299e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Xe.h f74300f;

    /* JADX INFO: renamed from: qf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0815a extends android.util.Property<com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton, java.lang.Float> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p344qf.a f74301a;

        public C0815a(p344qf.a r2) {
                r1 = this;
                r1.f74301a = r2
                java.lang.Class<java.lang.Float> r2 = java.lang.Float.class
                java.lang.String r0 = "LABEL_OPACITY_PROPERTY"
                r1.<init>(r2, r0)
                return
        }

        @Override // android.util.Property
        public final java.lang.Float get(com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r3) {
                r2 = this;
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r3 = (com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) r3
                android.content.res.ColorStateList r0 = r3.f54772k0
                int[] r1 = r3.getDrawableState()
                qf.a r2 = r2.f74301a
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r2 = r2.f74296b
                android.content.res.ColorStateList r2 = r2.f54772k0
                int r2 = r2.getDefaultColor()
                int r2 = r0.getColorForState(r1, r2)
                int r2 = android.graphics.Color.alpha(r2)
                int r3 = r3.getCurrentTextColor()
                int r3 = android.graphics.Color.alpha(r3)
                float r3 = (float) r3
                r0 = 1132396544(0x437f0000, float:255.0)
                float r3 = r3 / r0
                float r2 = (float) r2
                float r3 = r3 / r2
                r2 = 0
                r0 = 1065353216(0x3f800000, float:1.0)
                float r2 = Xe.b.a(r2, r0, r3)
                java.lang.Float r2 = java.lang.Float.valueOf(r2)
                return r2
        }

        @Override // android.util.Property
        public final void set(com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r5, java.lang.Float r6) {
                r4 = this;
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r5 = (com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) r5
                java.lang.Float r6 = (java.lang.Float) r6
                android.content.res.ColorStateList r0 = r5.f54772k0
                int[] r1 = r5.getDrawableState()
                qf.a r4 = r4.f74301a
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r4 = r4.f74296b
                android.content.res.ColorStateList r4 = r4.f54772k0
                int r4 = r4.getDefaultColor()
                int r4 = r0.getColorForState(r1, r4)
                int r0 = android.graphics.Color.alpha(r4)
                float r0 = (float) r0
                r1 = 1132396544(0x437f0000, float:255.0)
                float r0 = r0 / r1
                float r2 = r6.floatValue()
                r3 = 0
                float r0 = Xe.b.a(r3, r0, r2)
                float r0 = r0 * r1
                int r0 = (int) r0
                int r1 = android.graphics.Color.red(r4)
                int r2 = android.graphics.Color.green(r4)
                int r4 = android.graphics.Color.blue(r4)
                int r4 = android.graphics.Color.argb(r0, r1, r2, r4)
                android.content.res.ColorStateList r4 = android.content.res.ColorStateList.valueOf(r4)
                float r6 = r6.floatValue()
                r0 = 1065353216(0x3f800000, float:1.0)
                int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
                if (r6 != 0) goto L4f
                android.content.res.ColorStateList r4 = r5.f54772k0
                r5.f(r4)
                return
            L4f:
                r5.f(r4)
                return
        }
    }

    public a(com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r2, p212k.i r3) {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f74297c = r0
            r1.f74296b = r2
            android.content.Context r2 = r2.getContext()
            r1.f74295a = r2
            r1.f74298d = r3
            return
    }

    public final android.animation.AnimatorSet a(Xe.h r5) {
            r4 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String r1 = "opacity"
            boolean r2 = r5.g(r1)
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r3 = r4.f74296b
            if (r2 == 0) goto L18
            android.util.Property r2 = android.view.View.ALPHA
            android.animation.ObjectAnimator r1 = r5.d(r1, r3, r2)
            r0.add(r1)
        L18:
            java.lang.String r1 = "scale"
            boolean r2 = r5.g(r1)
            if (r2 == 0) goto L32
            android.util.Property r2 = android.view.View.SCALE_Y
            android.animation.ObjectAnimator r2 = r5.d(r1, r3, r2)
            r0.add(r2)
            android.util.Property r2 = android.view.View.SCALE_X
            android.animation.ObjectAnimator r1 = r5.d(r1, r3, r2)
            r0.add(r1)
        L32:
            java.lang.String r1 = "width"
            boolean r2 = r5.g(r1)
            if (r2 == 0) goto L43
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$b r2 = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.f54756n0
            android.animation.ObjectAnimator r1 = r5.d(r1, r3, r2)
            r0.add(r1)
        L43:
            java.lang.String r1 = "height"
            boolean r2 = r5.g(r1)
            if (r2 == 0) goto L54
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$c r2 = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.f54757o0
            android.animation.ObjectAnimator r1 = r5.d(r1, r3, r2)
            r0.add(r1)
        L54:
            java.lang.String r1 = "paddingStart"
            boolean r2 = r5.g(r1)
            if (r2 == 0) goto L65
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$d r2 = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.f54758p0
            android.animation.ObjectAnimator r1 = r5.d(r1, r3, r2)
            r0.add(r1)
        L65:
            java.lang.String r1 = "paddingEnd"
            boolean r2 = r5.g(r1)
            if (r2 == 0) goto L76
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$e r2 = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.f54759q0
            android.animation.ObjectAnimator r1 = r5.d(r1, r3, r2)
            r0.add(r1)
        L76:
            java.lang.String r1 = "labelOpacity"
            boolean r2 = r5.g(r1)
            if (r2 == 0) goto L8a
            qf.a$a r2 = new qf.a$a
            r2.<init>(r4)
            android.animation.ObjectAnimator r4 = r5.d(r1, r3, r2)
            r0.add(r4)
        L8a:
            android.animation.AnimatorSet r4 = new android.animation.AnimatorSet
            r4.<init>()
            N5.b0.i(r4, r0)
            return r4
    }

    @Override // p344qf.g
    public void c() {
            r1 = this;
            r0 = 0
            k.i r1 = r1.f74298d
            r1.f61654a = r0
            return
    }

    @Override // p344qf.g
    public android.animation.AnimatorSet g() {
            r2 = this;
            Xe.h r0 = r2.f74300f
            if (r0 == 0) goto L5
            goto L1a
        L5:
            Xe.h r0 = r2.f74299e
            if (r0 != 0) goto L15
            android.content.Context r0 = r2.f74295a
            int r1 = r2.f()
            Xe.h r0 = Xe.h.b(r0, r1)
            r2.f74299e = r0
        L15:
            Xe.h r0 = r2.f74299e
            r0.getClass()
        L1a:
            android.animation.AnimatorSet r2 = r2.a(r0)
            return r2
    }
}
