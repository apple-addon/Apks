package p134g2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class g extends androidx.constraintlayout.widget.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f58541j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f58542k;

    public g(android.content.Context r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public g(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public g(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    @Override // androidx.constraintlayout.widget.b
    public final void e(androidx.constraintlayout.widget.ConstraintLayout r1) {
            r0 = this;
            r0.d(r1)
            return
    }

    @Override // androidx.constraintlayout.widget.b
    public void h(android.util.AttributeSet r6) {
            r5 = this;
            super.h(r6)
            if (r6 == 0) goto L2d
            android.content.Context r0 = r5.getContext()
            int[] r1 = p134g2.d.f58507b
            android.content.res.TypedArray r6 = r0.obtainStyledAttributes(r6, r1)
            int r0 = r6.getIndexCount()
            r1 = 0
        L14:
            if (r1 >= r0) goto L2a
            int r2 = r6.getIndex(r1)
            r3 = 6
            r4 = 1
            if (r2 != r3) goto L21
            r5.f58541j = r4
            goto L27
        L21:
            r3 = 22
            if (r2 != r3) goto L27
            r5.f58542k = r4
        L27:
            int r1 = r1 + 1
            goto L14
        L2a:
            r6.recycle()
        L2d:
            return
    }

    public void l(p048c2.m r1, int r2, int r3) {
            r0 = this;
            return
    }

    @Override // androidx.constraintlayout.widget.b, android.view.View
    public final void onAttachedToWindow() {
            r6 = this;
            super.onAttachedToWindow()
            boolean r0 = r6.f58541j
            if (r0 != 0) goto Lb
            boolean r0 = r6.f58542k
            if (r0 == 0) goto L47
        Lb:
            android.view.ViewParent r0 = r6.getParent()
            boolean r1 = r0 instanceof androidx.constraintlayout.widget.ConstraintLayout
            if (r1 == 0) goto L47
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            int r1 = r6.getVisibility()
            float r2 = r6.getElevation()
            r3 = 0
        L1e:
            int r4 = r6.f30283b
            if (r3 >= r4) goto L47
            int[] r4 = r6.f30282a
            r4 = r4[r3]
            android.view.View r4 = r0.c(r4)
            if (r4 == 0) goto L44
            boolean r5 = r6.f58541j
            if (r5 == 0) goto L33
            r4.setVisibility(r1)
        L33:
            boolean r5 = r6.f58542k
            if (r5 == 0) goto L44
            r5 = 0
            int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r5 <= 0) goto L44
            float r5 = r4.getTranslationZ()
            float r5 = r5 + r2
            r4.setTranslationZ(r5)
        L44:
            int r3 = r3 + 1
            goto L1e
        L47:
            return
    }

    @Override // android.view.View
    public void setElevation(float r2) {
            r1 = this;
            super.setElevation(r2)
            android.view.ViewParent r2 = r1.getParent()
            if (r2 == 0) goto L12
            boolean r0 = r2 instanceof androidx.constraintlayout.widget.ConstraintLayout
            if (r0 == 0) goto L12
            androidx.constraintlayout.widget.ConstraintLayout r2 = (androidx.constraintlayout.widget.ConstraintLayout) r2
            r1.d(r2)
        L12:
            return
    }

    @Override // android.view.View
    public void setVisibility(int r2) {
            r1 = this;
            super.setVisibility(r2)
            android.view.ViewParent r2 = r1.getParent()
            if (r2 == 0) goto L12
            boolean r0 = r2 instanceof androidx.constraintlayout.widget.ConstraintLayout
            if (r0 == 0) goto L12
            androidx.constraintlayout.widget.ConstraintLayout r2 = (androidx.constraintlayout.widget.ConstraintLayout) r2
            r1.d(r2)
        L12:
            return
    }
}
