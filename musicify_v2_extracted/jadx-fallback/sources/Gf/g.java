package Gf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends Gf.r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.animation.TimeInterpolator f5414g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final android.animation.TimeInterpolator f5415h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public android.widget.EditText f5416i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Gf.ViewOnClickListenerC1148a f5417j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Gf.b f5418k;
    public android.animation.AnimatorSet l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public android.animation.ValueAnimator f5419m;

    public g(com.google.android.material.textfield.a r4) {
            r3 = this;
            r3.<init>(r4)
            Gf.a r0 = new Gf.a
            r1 = 0
            r0.<init>(r3, r1)
            r3.f5417j = r0
            Gf.b r0 = new Gf.b
            r0.<init>(r3)
            r3.f5418k = r0
            android.content.Context r0 = r4.getContext()
            r1 = 2130969613(0x7f04040d, float:1.7547913E38)
            r2 = 100
            int r0 = p404tf.k.c(r0, r1, r2)
            r3.f5412e = r0
            android.content.Context r0 = r4.getContext()
            r2 = 150(0x96, float:2.1E-43)
            int r0 = p404tf.k.c(r0, r1, r2)
            r3.f5413f = r0
            android.content.Context r0 = r4.getContext()
            android.view.animation.LinearInterpolator r1 = Xe.b.f26355a
            r2 = 2130969622(0x7f040416, float:1.7547931E38)
            android.animation.TimeInterpolator r0 = p404tf.k.d(r0, r2, r1)
            r3.f5414g = r0
            android.content.Context r4 = r4.getContext()
            o3.c r0 = Xe.b.f26358d
            r1 = 2130969620(0x7f040414, float:1.7547927E38)
            android.animation.TimeInterpolator r4 = p404tf.k.d(r4, r1, r0)
            r3.f5415h = r4
            return
    }

    @Override // Gf.r
    public final void a() {
            r1 = this;
            com.google.android.material.textfield.a r0 = r1.f5446b
            java.lang.CharSequence r0 = r0.f55279M
            if (r0 == 0) goto L7
            return
        L7:
            boolean r0 = r1.u()
            r1.t(r0)
            return
    }

    @Override // Gf.r
    public final int c() {
            r0 = this;
            r0 = 2132017925(0x7f140305, float:1.9674142E38)
            return r0
    }

    @Override // Gf.r
    public final int d() {
            r0 = this;
            r0 = 2131232565(0x7f080735, float:1.8081243E38)
            return r0
    }

    @Override // Gf.r
    public final android.view.View.OnFocusChangeListener e() {
            r0 = this;
            Gf.b r0 = r0.f5418k
            return r0
    }

    @Override // Gf.r
    public final android.view.View.OnClickListener f() {
            r0 = this;
            Gf.a r0 = r0.f5417j
            return r0
    }

    @Override // Gf.r
    public final android.view.View.OnFocusChangeListener g() {
            r0 = this;
            Gf.b r0 = r0.f5418k
            return r0
    }

    @Override // Gf.r
    public final void m(android.widget.EditText r1) {
            r0 = this;
            r0.f5416i = r1
            com.google.android.material.textfield.TextInputLayout r1 = r0.f5445a
            boolean r0 = r0.u()
            r1.setEndIconVisible(r0)
            return
    }

    @Override // Gf.r
    public final void p(boolean r2) {
            r1 = this;
            com.google.android.material.textfield.a r0 = r1.f5446b
            java.lang.CharSequence r0 = r0.f55279M
            if (r0 != 0) goto L7
            return
        L7:
            r1.t(r2)
            return
    }

    @Override // Gf.r
    public final void r() {
            r8 = this;
            r0 = 0
            r1 = 2
            float[] r2 = new float[r1]
            r2 = {x0078: FILL_ARRAY_DATA , data: [1061997773, 1065353216} // fill-array
            android.animation.ValueAnimator r2 = android.animation.ValueAnimator.ofFloat(r2)
            android.animation.TimeInterpolator r3 = r8.f5415h
            r2.setInterpolator(r3)
            int r3 = r8.f5413f
            long r3 = (long) r3
            r2.setDuration(r3)
            Gf.d r3 = new Gf.d
            r3.<init>(r8, r0)
            r2.addUpdateListener(r3)
            float[] r3 = new float[r1]
            r3 = {x0080: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ValueAnimator r3 = android.animation.ValueAnimator.ofFloat(r3)
            android.animation.TimeInterpolator r4 = r8.f5414g
            r3.setInterpolator(r4)
            int r5 = r8.f5412e
            long r6 = (long) r5
            r3.setDuration(r6)
            Gf.c r6 = new Gf.c
            r6.<init>(r8)
            r3.addUpdateListener(r6)
            android.animation.AnimatorSet r6 = new android.animation.AnimatorSet
            r6.<init>()
            r8.l = r6
            android.animation.Animator[] r7 = new android.animation.Animator[r1]
            r7[r0] = r2
            r0 = 1
            r7[r0] = r3
            r6.playTogether(r7)
            android.animation.AnimatorSet r0 = r8.l
            Gf.e r2 = new Gf.e
            r2.<init>(r8)
            r0.addListener(r2)
            float[] r0 = new float[r1]
            r0 = {x0088: FILL_ARRAY_DATA , data: [1065353216, 0} // fill-array
            android.animation.ValueAnimator r0 = android.animation.ValueAnimator.ofFloat(r0)
            r0.setInterpolator(r4)
            long r1 = (long) r5
            r0.setDuration(r1)
            Gf.c r1 = new Gf.c
            r1.<init>(r8)
            r0.addUpdateListener(r1)
            r8.f5419m = r0
            Gf.f r1 = new Gf.f
            r1.<init>(r8)
            r0.addListener(r1)
            return
    }

    @Override // Gf.r
    public final void s() {
            r3 = this;
            android.widget.EditText r0 = r3.f5416i
            if (r0 == 0) goto Ld
            Cf.h r1 = new Cf.h
            r2 = 1
            r1.<init>(r3, r2)
            r0.post(r1)
        Ld:
            return
    }

    public final void t(boolean r3) {
            r2 = this;
            com.google.android.material.textfield.a r0 = r2.f5446b
            boolean r0 = r0.d()
            if (r0 != r3) goto La
            r0 = 1
            goto Lb
        La:
            r0 = 0
        Lb:
            if (r3 == 0) goto L27
            android.animation.AnimatorSet r1 = r2.l
            boolean r1 = r1.isRunning()
            if (r1 != 0) goto L27
            android.animation.ValueAnimator r3 = r2.f5419m
            r3.cancel()
            android.animation.AnimatorSet r3 = r2.l
            r3.start()
            if (r0 == 0) goto L3a
            android.animation.AnimatorSet r2 = r2.l
            r2.end()
            return
        L27:
            if (r3 != 0) goto L3a
            android.animation.AnimatorSet r3 = r2.l
            r3.cancel()
            android.animation.ValueAnimator r3 = r2.f5419m
            r3.start()
            if (r0 == 0) goto L3a
            android.animation.ValueAnimator r2 = r2.f5419m
            r2.end()
        L3a:
            return
    }

    public final boolean u() {
            r1 = this;
            android.widget.EditText r0 = r1.f5416i
            if (r0 == 0) goto L20
            boolean r0 = r0.hasFocus()
            if (r0 != 0) goto L12
            com.google.android.material.internal.CheckableImageButton r0 = r1.f5448d
            boolean r0 = r0.hasFocus()
            if (r0 == 0) goto L20
        L12:
            android.widget.EditText r1 = r1.f5416i
            android.text.Editable r1 = r1.getText()
            int r1 = r1.length()
            if (r1 <= 0) goto L20
            r1 = 1
            return r1
        L20:
            r1 = 0
            return r1
    }
}
