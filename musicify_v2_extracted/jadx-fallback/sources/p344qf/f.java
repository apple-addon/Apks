package p344qf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends com.google.android.material.floatingactionbutton.e {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public android.animation.StateListAnimator f74326N;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Bf.g {
        @Override // Bf.g, android.graphics.drawable.Drawable
        public final boolean isStateful() {
                r0 = this;
                r0 = 1
                return r0
        }
    }

    @Override // com.google.android.material.floatingactionbutton.e
    public final float e() {
            r0 = this;
            com.google.android.material.floatingactionbutton.FloatingActionButton r0 = r0.f54845v
            float r0 = r0.getElevation()
            return r0
    }

    @Override // com.google.android.material.floatingactionbutton.e
    public final void f(android.graphics.Rect r3) {
            r2 = this;
            com.google.android.material.floatingactionbutton.FloatingActionButton$b r0 = r2.w
            com.google.android.material.floatingactionbutton.FloatingActionButton r0 = r0.f54801a
            boolean r0 = r0.l
            if (r0 == 0) goto Lc
            super.f(r3)
            return
        Lc:
            boolean r0 = r2.f54830f
            if (r0 == 0) goto L26
            com.google.android.material.floatingactionbutton.FloatingActionButton r0 = r2.f54845v
            int r1 = r0.getSizeDimension()
            int r2 = r2.f54835k
            if (r1 < r2) goto L1b
            goto L26
        L1b:
            int r0 = r0.getSizeDimension()
            int r2 = r2 - r0
            int r2 = r2 / 2
            r3.set(r2, r2, r2, r2)
            return
        L26:
            r2 = 0
            r3.set(r2, r2, r2, r2)
            return
    }

    @Override // com.google.android.material.floatingactionbutton.e
    public final void g(android.content.res.ColorStateList r8, android.graphics.PorterDuff.Mode r9, android.content.res.ColorStateList r10, int r11) {
            r7 = this;
            r0 = 1
            Bf.j r1 = r7.f54825a
            r1.getClass()
            qf.f$a r2 = new qf.f$a
            r2.<init>(r1)
            r7.f54826b = r2
            r2.setTintList(r8)
            if (r9 == 0) goto L17
            Bf.g r1 = r7.f54826b
            r1.setTintMode(r9)
        L17:
            Bf.g r9 = r7.f54826b
            com.google.android.material.floatingactionbutton.FloatingActionButton r1 = r7.f54845v
            android.content.Context r2 = r1.getContext()
            r9.k(r2)
            r9 = 0
            if (r11 <= 0) goto L9d
            android.content.Context r1 = r1.getContext()
            qf.b r2 = new qf.b
            Bf.j r3 = r7.f54825a
            r3.getClass()
            r2.<init>(r3)
            r3 = 2131099836(0x7f0600bc, float:1.7812036E38)
            int r3 = r1.getColor(r3)
            r4 = 2131099835(0x7f0600bb, float:1.7812034E38)
            int r4 = r1.getColor(r4)
            r5 = 2131099833(0x7f0600b9, float:1.781203E38)
            int r5 = r1.getColor(r5)
            r6 = 2131099834(0x7f0600ba, float:1.7812032E38)
            int r1 = r1.getColor(r6)
            r2.f74310i = r3
            r2.f74311j = r4
            r2.f74312k = r5
            r2.l = r1
            float r11 = (float) r11
            float r1 = r2.f74309h
            int r1 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r1 == 0) goto L6e
            r2.f74309h = r11
            android.graphics.Paint r1 = r2.f74303b
            r3 = 1068149139(0x3faaa993, float:1.3333)
            float r11 = r11 * r3
            r1.setStrokeWidth(r11)
            r2.f74314n = r0
            r2.invalidateSelf()
        L6e:
            if (r8 == 0) goto L7c
            int[] r11 = r2.getState()
            int r1 = r2.f74313m
            int r11 = r8.getColorForState(r11, r1)
            r2.f74313m = r11
        L7c:
            r2.f74316p = r8
            r2.f74314n = r0
            r2.invalidateSelf()
            r7.f54828d = r2
            android.graphics.drawable.LayerDrawable r8 = new android.graphics.drawable.LayerDrawable
            qf.b r11 = r7.f54828d
            r11.getClass()
            Bf.g r1 = r7.f54826b
            r1.getClass()
            r2 = 2
            android.graphics.drawable.Drawable[] r2 = new android.graphics.drawable.Drawable[r2]
            r3 = 0
            r2[r3] = r11
            r2[r0] = r1
            r8.<init>(r2)
            goto La1
        L9d:
            r7.f54828d = r9
            Bf.g r8 = r7.f54826b
        La1:
            android.graphics.drawable.RippleDrawable r11 = new android.graphics.drawable.RippleDrawable
            android.content.res.ColorStateList r10 = p500yf.a.c(r10)
            r11.<init>(r10, r8, r9)
            r7.f54827c = r11
            r7.f54829e = r11
            return
    }

    @Override // com.google.android.material.floatingactionbutton.e
    public final void h() {
            r0 = this;
            return
    }

    @Override // com.google.android.material.floatingactionbutton.e
    public final void i() {
            r0 = this;
            r0.q()
            return
    }

    @Override // com.google.android.material.floatingactionbutton.e
    public final void j(int[] r1) {
            r0 = this;
            return
    }

    @Override // com.google.android.material.floatingactionbutton.e
    public final void k(float r8, float r9, float r10) {
            r7 = this;
            r0 = 1
            r1 = 0
            com.google.android.material.floatingactionbutton.FloatingActionButton r2 = r7.f54845v
            android.animation.StateListAnimator r3 = r2.getStateListAnimator()
            android.animation.StateListAnimator r4 = r7.f74326N
            if (r3 != r4) goto L89
            android.animation.StateListAnimator r3 = new android.animation.StateListAnimator
            r3.<init>()
            android.animation.AnimatorSet r10 = r7.r(r8, r10)
            int[] r4 = com.google.android.material.floatingactionbutton.e.f54817H
            r3.addState(r4, r10)
            android.animation.AnimatorSet r10 = r7.r(r8, r9)
            int[] r4 = com.google.android.material.floatingactionbutton.e.f54818I
            r3.addState(r4, r10)
            android.animation.AnimatorSet r10 = r7.r(r8, r9)
            int[] r4 = com.google.android.material.floatingactionbutton.e.f54819J
            r3.addState(r4, r10)
            android.animation.AnimatorSet r9 = r7.r(r8, r9)
            int[] r10 = com.google.android.material.floatingactionbutton.e.f54820K
            r3.addState(r10, r9)
            android.animation.AnimatorSet r9 = new android.animation.AnimatorSet
            r9.<init>()
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.lang.String r4 = "elevation"
            float[] r5 = new float[r0]
            r5[r1] = r8
            android.animation.ObjectAnimator r8 = android.animation.ObjectAnimator.ofFloat(r2, r4, r5)
            r4 = 0
            android.animation.ObjectAnimator r8 = r8.setDuration(r4)
            r10.add(r8)
            android.util.Property r8 = android.view.View.TRANSLATION_Z
            r4 = 0
            float[] r0 = new float[r0]
            r0[r1] = r4
            android.animation.ObjectAnimator r8 = android.animation.ObjectAnimator.ofFloat(r2, r8, r0)
            r5 = 100
            android.animation.ObjectAnimator r8 = r8.setDuration(r5)
            r10.add(r8)
            android.animation.Animator[] r8 = new android.animation.Animator[r1]
            java.lang.Object[] r8 = r10.toArray(r8)
            android.animation.Animator[] r8 = (android.animation.Animator[]) r8
            r9.playSequentially(r8)
            o3.a r8 = com.google.android.material.floatingactionbutton.e.f54812C
            r9.setInterpolator(r8)
            int[] r8 = com.google.android.material.floatingactionbutton.e.f54821L
            r3.addState(r8, r9)
            android.animation.AnimatorSet r8 = r7.r(r4, r4)
            int[] r9 = com.google.android.material.floatingactionbutton.e.f54822M
            r3.addState(r9, r8)
            r7.f74326N = r3
            r2.setStateListAnimator(r3)
        L89:
            boolean r8 = r7.o()
            if (r8 == 0) goto L92
            r7.q()
        L92:
            return
    }

    @Override // com.google.android.material.floatingactionbutton.e
    public final void m(android.content.res.ColorStateList r3) {
            r2 = this;
            android.graphics.drawable.Drawable r0 = r2.f54827c
            boolean r1 = r0 instanceof android.graphics.drawable.RippleDrawable
            if (r1 == 0) goto L10
            android.graphics.drawable.RippleDrawable r0 = (android.graphics.drawable.RippleDrawable) r0
            android.content.res.ColorStateList r2 = p500yf.a.c(r3)
            r0.setColor(r2)
            return
        L10:
            super.m(r3)
            return
    }

    @Override // com.google.android.material.floatingactionbutton.e
    public final boolean o() {
            r1 = this;
            com.google.android.material.floatingactionbutton.FloatingActionButton$b r0 = r1.w
            com.google.android.material.floatingactionbutton.FloatingActionButton r0 = r0.f54801a
            boolean r0 = r0.l
            if (r0 != 0) goto L18
            boolean r0 = r1.f54830f
            if (r0 == 0) goto L16
            com.google.android.material.floatingactionbutton.FloatingActionButton r0 = r1.f54845v
            int r0 = r0.getSizeDimension()
            int r1 = r1.f54835k
            if (r0 < r1) goto L18
        L16:
            r1 = 0
            return r1
        L18:
            r1 = 1
            return r1
    }

    @Override // com.google.android.material.floatingactionbutton.e
    public final void p() {
            r0 = this;
            return
    }

    public final android.animation.AnimatorSet r(float r7, float r8) {
            r6 = this;
            android.animation.AnimatorSet r0 = new android.animation.AnimatorSet
            r0.<init>()
            r1 = 1
            float[] r2 = new float[r1]
            r3 = 0
            r2[r3] = r7
            com.google.android.material.floatingactionbutton.FloatingActionButton r6 = r6.f54845v
            java.lang.String r7 = "elevation"
            android.animation.ObjectAnimator r7 = android.animation.ObjectAnimator.ofFloat(r6, r7, r2)
            r4 = 0
            android.animation.ObjectAnimator r7 = r7.setDuration(r4)
            android.animation.AnimatorSet$Builder r7 = r0.play(r7)
            android.util.Property r2 = android.view.View.TRANSLATION_Z
            float[] r1 = new float[r1]
            r1[r3] = r8
            android.animation.ObjectAnimator r6 = android.animation.ObjectAnimator.ofFloat(r6, r2, r1)
            r1 = 100
            android.animation.ObjectAnimator r6 = r6.setDuration(r1)
            r7.with(r6)
            o3.a r6 = com.google.android.material.floatingactionbutton.e.f54812C
            r0.setInterpolator(r6)
            return r0
    }
}
