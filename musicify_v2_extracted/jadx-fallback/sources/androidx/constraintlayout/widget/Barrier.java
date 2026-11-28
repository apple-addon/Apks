package androidx.constraintlayout.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class Barrier extends androidx.constraintlayout.widget.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f30176j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f30177k;
    public p048c2.a l;

    public Barrier(android.content.Context r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 8
            super.setVisibility(r1)
            return
    }

    public Barrier(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            r1 = 8
            super.setVisibility(r1)
            return
    }

    public Barrier(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            r1 = 8
            super.setVisibility(r1)
            return
    }

    public boolean getAllowsGoneWidget() {
            r0 = this;
            c2.a r0 = r0.l
            boolean r0 = r0.f36374y0
            return r0
    }

    public int getMargin() {
            r0 = this;
            c2.a r0 = r0.l
            int r0 = r0.f36375z0
            return r0
    }

    public int getType() {
            r0 = this;
            int r0 = r0.f30176j
            return r0
    }

    @Override // androidx.constraintlayout.widget.b
    public final void h(android.util.AttributeSet r7) {
            r6 = this;
            super.h(r7)
            c2.a r0 = new c2.a
            r0.<init>()
            r6.l = r0
            if (r7 == 0) goto L4e
            android.content.Context r0 = r6.getContext()
            int[] r1 = p134g2.d.f58507b
            android.content.res.TypedArray r7 = r0.obtainStyledAttributes(r7, r1)
            int r0 = r7.getIndexCount()
            r1 = 0
            r2 = r1
        L1c:
            if (r2 >= r0) goto L4b
            int r3 = r7.getIndex(r2)
            r4 = 26
            if (r3 != r4) goto L2e
            int r3 = r7.getInt(r3, r1)
            r6.setType(r3)
            goto L48
        L2e:
            r4 = 25
            if (r3 != r4) goto L3c
            c2.a r4 = r6.l
            r5 = 1
            boolean r3 = r7.getBoolean(r3, r5)
            r4.f36374y0 = r3
            goto L48
        L3c:
            r4 = 27
            if (r3 != r4) goto L48
            int r3 = r7.getDimensionPixelSize(r3, r1)
            c2.a r4 = r6.l
            r4.f36375z0 = r3
        L48:
            int r2 = r2 + 1
            goto L1c
        L4b:
            r7.recycle()
        L4e:
            c2.a r7 = r6.l
            r6.f30285d = r7
            r6.k()
            return
    }

    @Override // androidx.constraintlayout.widget.b
    public final void i(androidx.constraintlayout.widget.c.a r1, p048c2.j r2, androidx.constraintlayout.widget.d.a r3, android.util.SparseArray r4) {
            r0 = this;
            super.i(r1, r2, r3, r4)
            boolean r3 = r2 instanceof p048c2.a
            if (r3 == 0) goto L1f
            r3 = r2
            c2.a r3 = (p048c2.a) r3
            c2.e r2 = r2.f36423W
            c2.f r2 = (p048c2.f) r2
            boolean r2 = r2.f36473A0
            androidx.constraintlayout.widget.c$b r1 = r1.f30303e
            int r4 = r1.f30358g0
            r0.l(r3, r4, r2)
            boolean r0 = r1.f30373o0
            r3.f36374y0 = r0
            int r0 = r1.f30360h0
            r3.f36375z0 = r0
        L1f:
            return
    }

    @Override // androidx.constraintlayout.widget.b
    public final void j(p048c2.e r2, boolean r3) {
            r1 = this;
            int r0 = r1.f30176j
            r1.l(r2, r0, r3)
            return
    }

    public final void l(p048c2.e r4, int r5, boolean r6) {
            r3 = this;
            r3.f30177k = r5
            r5 = 0
            r0 = 6
            r1 = 1
            r2 = 5
            if (r6 == 0) goto L14
            int r6 = r3.f30176j
            if (r6 != r2) goto Lf
            r3.f30177k = r1
            goto L1f
        Lf:
            if (r6 != r0) goto L1f
            r3.f30177k = r5
            goto L1f
        L14:
            int r6 = r3.f30176j
            if (r6 != r2) goto L1b
            r3.f30177k = r5
            goto L1f
        L1b:
            if (r6 != r0) goto L1f
            r3.f30177k = r1
        L1f:
            boolean r5 = r4 instanceof p048c2.a
            if (r5 == 0) goto L29
            c2.a r4 = (p048c2.a) r4
            int r3 = r3.f30177k
            r4.f36373x0 = r3
        L29:
            return
    }

    public void setAllowsGoneWidget(boolean r1) {
            r0 = this;
            c2.a r0 = r0.l
            r0.f36374y0 = r1
            return
    }

    public void setDpMargin(int r2) {
            r1 = this;
            android.content.res.Resources r0 = r1.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = r0.density
            float r2 = (float) r2
            float r2 = r2 * r0
            r0 = 1056964608(0x3f000000, float:0.5)
            float r2 = r2 + r0
            int r2 = (int) r2
            c2.a r1 = r1.l
            r1.f36375z0 = r2
            return
    }

    public void setMargin(int r1) {
            r0 = this;
            c2.a r0 = r0.l
            r0.f36375z0 = r1
            return
    }

    public void setType(int r1) {
            r0 = this;
            r0.f30176j = r1
            return
    }
}
