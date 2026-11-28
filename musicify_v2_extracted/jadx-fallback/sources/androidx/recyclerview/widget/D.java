package androidx.recyclerview.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class D extends p468x2.C6757a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.recyclerview.widget.RecyclerView f33047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.recyclerview.widget.D.a f33048e;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p468x2.C6757a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final androidx.recyclerview.widget.D f33049d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.util.WeakHashMap f33050e;

        public a(androidx.recyclerview.widget.D r2) {
                r1 = this;
                r1.<init>()
                java.util.WeakHashMap r0 = new java.util.WeakHashMap
                r0.<init>()
                r1.f33050e = r0
                r1.f33049d = r2
                return
        }

        @Override // p468x2.C6757a
        public final boolean a(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
                r1 = this;
                java.util.WeakHashMap r0 = r1.f33050e
                java.lang.Object r0 = r0.get(r2)
                x2.a r0 = (p468x2.C6757a) r0
                if (r0 == 0) goto Lf
                boolean r1 = r0.a(r2, r3)
                return r1
            Lf:
                android.view.View$AccessibilityDelegate r1 = r1.f82839a
                boolean r1 = r1.dispatchPopulateAccessibilityEvent(r2, r3)
                return r1
        }

        @Override // p468x2.C6757a
        public final p488y2.k b(android.view.View r2) {
                r1 = this;
                java.util.WeakHashMap r0 = r1.f33050e
                java.lang.Object r0 = r0.get(r2)
                x2.a r0 = (p468x2.C6757a) r0
                if (r0 == 0) goto Lf
                y2.k r1 = r0.b(r2)
                return r1
            Lf:
                y2.k r1 = super.b(r2)
                return r1
        }

        @Override // p468x2.C6757a
        public final void c(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
                r1 = this;
                java.util.WeakHashMap r0 = r1.f33050e
                java.lang.Object r0 = r0.get(r2)
                x2.a r0 = (p468x2.C6757a) r0
                if (r0 == 0) goto Le
                r0.c(r2, r3)
                return
            Le:
                super.c(r2, r3)
                return
        }

        @Override // p468x2.C6757a
        public final void d(@android.annotation.SuppressLint({"InvalidNullabilityOverride"}) android.view.View r5, @android.annotation.SuppressLint({"InvalidNullabilityOverride"}) p488y2.j r6) {
                r4 = this;
                androidx.recyclerview.widget.D r0 = r4.f33049d
                androidx.recyclerview.widget.RecyclerView r1 = r0.f33047d
                boolean r1 = r1.R()
                android.view.View$AccessibilityDelegate r2 = r4.f82839a
                android.view.accessibility.AccessibilityNodeInfo r3 = r6.f84798a
                if (r1 != 0) goto L2f
                androidx.recyclerview.widget.RecyclerView r0 = r0.f33047d
                androidx.recyclerview.widget.RecyclerView$n r1 = r0.getLayoutManager()
                if (r1 == 0) goto L2f
                androidx.recyclerview.widget.RecyclerView$n r0 = r0.getLayoutManager()
                r0.l0(r5, r6)
                java.util.WeakHashMap r4 = r4.f33050e
                java.lang.Object r4 = r4.get(r5)
                x2.a r4 = (p468x2.C6757a) r4
                if (r4 == 0) goto L2b
                r4.d(r5, r6)
                return
            L2b:
                r2.onInitializeAccessibilityNodeInfo(r5, r3)
                return
            L2f:
                r2.onInitializeAccessibilityNodeInfo(r5, r3)
                return
        }

        @Override // p468x2.C6757a
        public final void e(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
                r1 = this;
                java.util.WeakHashMap r0 = r1.f33050e
                java.lang.Object r0 = r0.get(r2)
                x2.a r0 = (p468x2.C6757a) r0
                if (r0 == 0) goto Le
                r0.e(r2, r3)
                return
            Le:
                super.e(r2, r3)
                return
        }

        @Override // p468x2.C6757a
        public final boolean f(android.view.ViewGroup r2, android.view.View r3, android.view.accessibility.AccessibilityEvent r4) {
                r1 = this;
                java.util.WeakHashMap r0 = r1.f33050e
                java.lang.Object r0 = r0.get(r2)
                x2.a r0 = (p468x2.C6757a) r0
                if (r0 == 0) goto Lf
                boolean r1 = r0.f(r2, r3, r4)
                return r1
            Lf:
                android.view.View$AccessibilityDelegate r1 = r1.f82839a
                boolean r1 = r1.onRequestSendAccessibilityEvent(r2, r3, r4)
                return r1
        }

        @Override // p468x2.C6757a
        public final boolean g(@android.annotation.SuppressLint({"InvalidNullabilityOverride"}) android.view.View r3, int r4, @android.annotation.SuppressLint({"InvalidNullabilityOverride"}) android.os.Bundle r5) {
                r2 = this;
                androidx.recyclerview.widget.D r0 = r2.f33049d
                androidx.recyclerview.widget.RecyclerView r1 = r0.f33047d
                boolean r1 = r1.R()
                if (r1 != 0) goto L35
                androidx.recyclerview.widget.RecyclerView r0 = r0.f33047d
                androidx.recyclerview.widget.RecyclerView$n r1 = r0.getLayoutManager()
                if (r1 == 0) goto L35
                java.util.WeakHashMap r1 = r2.f33050e
                java.lang.Object r1 = r1.get(r3)
                x2.a r1 = (p468x2.C6757a) r1
                if (r1 == 0) goto L23
                boolean r2 = r1.g(r3, r4, r5)
                if (r2 == 0) goto L2b
                goto L29
            L23:
                boolean r2 = super.g(r3, r4, r5)
                if (r2 == 0) goto L2b
            L29:
                r2 = 1
                return r2
            L2b:
                androidx.recyclerview.widget.RecyclerView$n r2 = r0.getLayoutManager()
                androidx.recyclerview.widget.RecyclerView r2 = r2.f33252b
                androidx.recyclerview.widget.RecyclerView$u r2 = r2.f33172c
                r2 = 0
                return r2
            L35:
                boolean r2 = super.g(r3, r4, r5)
                return r2
        }

        @Override // p468x2.C6757a
        public final void h(android.view.View r2, int r3) {
                r1 = this;
                java.util.WeakHashMap r0 = r1.f33050e
                java.lang.Object r0 = r0.get(r2)
                x2.a r0 = (p468x2.C6757a) r0
                if (r0 == 0) goto Le
                r0.h(r2, r3)
                return
            Le:
                super.h(r2, r3)
                return
        }

        @Override // p468x2.C6757a
        public final void i(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
                r1 = this;
                java.util.WeakHashMap r0 = r1.f33050e
                java.lang.Object r0 = r0.get(r2)
                x2.a r0 = (p468x2.C6757a) r0
                if (r0 == 0) goto Le
                r0.i(r2, r3)
                return
            Le:
                super.i(r2, r3)
                return
        }
    }

    public D(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            r1.<init>()
            r1.f33047d = r2
            x2.a r2 = r1.j()
            if (r2 == 0) goto L14
            boolean r0 = r2 instanceof androidx.recyclerview.widget.D.a
            if (r0 == 0) goto L14
            androidx.recyclerview.widget.D$a r2 = (androidx.recyclerview.widget.D.a) r2
            r1.f33048e = r2
            return
        L14:
            androidx.recyclerview.widget.D$a r2 = new androidx.recyclerview.widget.D$a
            r2.<init>(r1)
            r1.f33048e = r2
            return
    }

    @Override // p468x2.C6757a
    public final void c(@android.annotation.SuppressLint({"InvalidNullabilityOverride"}) android.view.View r2, @android.annotation.SuppressLint({"InvalidNullabilityOverride"}) android.view.accessibility.AccessibilityEvent r3) {
            r1 = this;
            super.c(r2, r3)
            boolean r0 = r2 instanceof androidx.recyclerview.widget.RecyclerView
            if (r0 == 0) goto L1e
            androidx.recyclerview.widget.RecyclerView r1 = r1.f33047d
            boolean r1 = r1.R()
            if (r1 != 0) goto L1e
            androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
            androidx.recyclerview.widget.RecyclerView$n r1 = r2.getLayoutManager()
            if (r1 == 0) goto L1e
            androidx.recyclerview.widget.RecyclerView$n r1 = r2.getLayoutManager()
            r1.j0(r3)
        L1e:
            return
    }

    @Override // p468x2.C6757a
    public void d(@android.annotation.SuppressLint({"InvalidNullabilityOverride"}) android.view.View r3, @android.annotation.SuppressLint({"InvalidNullabilityOverride"}) p488y2.j r4) {
            r2 = this;
            android.view.View$AccessibilityDelegate r0 = r2.f82839a
            android.view.accessibility.AccessibilityNodeInfo r1 = r4.f84798a
            r0.onInitializeAccessibilityNodeInfo(r3, r1)
            androidx.recyclerview.widget.RecyclerView r2 = r2.f33047d
            boolean r3 = r2.R()
            if (r3 != 0) goto L22
            androidx.recyclerview.widget.RecyclerView$n r3 = r2.getLayoutManager()
            if (r3 == 0) goto L22
            androidx.recyclerview.widget.RecyclerView$n r2 = r2.getLayoutManager()
            androidx.recyclerview.widget.RecyclerView r3 = r2.f33252b
            androidx.recyclerview.widget.RecyclerView$u r0 = r3.f33172c
            androidx.recyclerview.widget.RecyclerView$z r3 = r3.f33143K0
            r2.k0(r0, r3, r4)
        L22:
            return
    }

    @Override // p468x2.C6757a
    public final boolean g(@android.annotation.SuppressLint({"InvalidNullabilityOverride"}) android.view.View r2, int r3, @android.annotation.SuppressLint({"InvalidNullabilityOverride"}) android.os.Bundle r4) {
            r1 = this;
            boolean r2 = super.g(r2, r3, r4)
            if (r2 == 0) goto L8
            r1 = 1
            return r1
        L8:
            androidx.recyclerview.widget.RecyclerView r1 = r1.f33047d
            boolean r2 = r1.R()
            if (r2 != 0) goto L25
            androidx.recyclerview.widget.RecyclerView$n r2 = r1.getLayoutManager()
            if (r2 == 0) goto L25
            androidx.recyclerview.widget.RecyclerView$n r1 = r1.getLayoutManager()
            androidx.recyclerview.widget.RecyclerView r2 = r1.f33252b
            androidx.recyclerview.widget.RecyclerView$u r0 = r2.f33172c
            androidx.recyclerview.widget.RecyclerView$z r2 = r2.f33143K0
            boolean r1 = r1.y0(r0, r2, r3, r4)
            return r1
        L25:
            r1 = 0
            return r1
    }

    public p468x2.C6757a j() {
            r0 = this;
            androidx.recyclerview.widget.D$a r0 = r0.f33048e
            return r0
    }
}
