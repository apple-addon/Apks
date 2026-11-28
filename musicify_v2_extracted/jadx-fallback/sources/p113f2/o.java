package p113f2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class o extends androidx.constraintlayout.widget.b implements f2.q.i {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f57619j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f57620k;
    public float l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public android.view.View[] f57621x;

    public o(android.content.Context r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 0
            r0.f57619j = r1
            r0.f57620k = r1
            return
    }

    public o(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            r1 = 0
            r0.f57619j = r1
            r0.f57620k = r1
            r0.h(r2)
            return
    }

    public o(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            r1 = 0
            r0.f57619j = r1
            r0.f57620k = r1
            r0.h(r2)
            return
    }

    public float getProgress() {
            r0 = this;
            float r0 = r0.l
            return r0
    }

    @Override // androidx.constraintlayout.widget.b
    public final void h(android.util.AttributeSet r5) {
            r4 = this;
            super.h(r5)
            if (r5 == 0) goto L36
            android.content.Context r0 = r4.getContext()
            int[] r1 = p134g2.d.f58518n
            android.content.res.TypedArray r5 = r0.obtainStyledAttributes(r5, r1)
            int r0 = r5.getIndexCount()
            r1 = 0
        L14:
            if (r1 >= r0) goto L33
            int r2 = r5.getIndex(r1)
            r3 = 1
            if (r2 != r3) goto L26
            boolean r3 = r4.f57619j
            boolean r2 = r5.getBoolean(r2, r3)
            r4.f57619j = r2
            goto L30
        L26:
            if (r2 != 0) goto L30
            boolean r3 = r4.f57620k
            boolean r2 = r5.getBoolean(r2, r3)
            r4.f57620k = r2
        L30:
            int r1 = r1 + 1
            goto L14
        L33:
            r5.recycle()
        L36:
            return
    }

    public void setProgress(float r5) {
            r4 = this;
            r4.l = r5
            int r5 = r4.f30283b
            r0 = 0
            if (r5 <= 0) goto L3f
            android.view.ViewParent r5 = r4.getParent()
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            android.view.View[] r1 = r4.f30288g
            if (r1 == 0) goto L16
            int r1 = r1.length
            int r2 = r4.f30283b
            if (r1 == r2) goto L1c
        L16:
            int r1 = r4.f30283b
            android.view.View[] r1 = new android.view.View[r1]
            r4.f30288g = r1
        L1c:
            r1 = r0
        L1d:
            int r2 = r4.f30283b
            if (r1 >= r2) goto L30
            int[] r2 = r4.f30282a
            r2 = r2[r1]
            android.view.View[] r3 = r4.f30288g
            android.view.View r2 = r5.c(r2)
            r3[r1] = r2
            int r1 = r1 + 1
            goto L1d
        L30:
            android.view.View[] r5 = r4.f30288g
            r4.f57621x = r5
        L34:
            int r5 = r4.f30283b
            if (r0 >= r5) goto L54
            android.view.View[] r5 = r4.f57621x
            r5 = r5[r0]
            int r0 = r0 + 1
            goto L34
        L3f:
            android.view.ViewParent r4 = r4.getParent()
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            int r5 = r4.getChildCount()
        L49:
            if (r0 >= r5) goto L54
            android.view.View r1 = r4.getChildAt(r0)
            boolean r1 = r1 instanceof p113f2.o
            int r0 = r0 + 1
            goto L49
        L54:
            return
    }
}
