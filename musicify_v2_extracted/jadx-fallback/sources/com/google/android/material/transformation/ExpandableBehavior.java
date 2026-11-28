package com.google.android.material.transformation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@java.lang.Deprecated
public abstract class ExpandableBehavior extends androidx.coordinatorlayout.widget.CoordinatorLayout.c<android.view.View> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55346a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.view.View f55347a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f55348b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p325pf.a f55349c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.transformation.ExpandableBehavior f55350d;

        public a(com.google.android.material.transformation.ExpandableBehavior r1, android.view.View r2, int r3, p325pf.a r4) {
                r0 = this;
                r0.<init>()
                r0.f55350d = r1
                r0.f55347a = r2
                r0.f55348b = r3
                r0.f55349c = r4
                return
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
                r5 = this;
                android.view.View r0 = r5.f55347a
                android.view.ViewTreeObserver r1 = r0.getViewTreeObserver()
                r1.removeOnPreDrawListener(r5)
                com.google.android.material.transformation.ExpandableBehavior r1 = r5.f55350d
                int r2 = r1.f55346a
                int r3 = r5.f55348b
                r4 = 0
                if (r2 != r3) goto L1e
                pf.a r5 = r5.f55349c
                r2 = r5
                android.view.View r2 = (android.view.View) r2
                boolean r5 = r5.a()
                r1.x(r2, r0, r5, r4)
            L1e:
                return r4
        }
    }

    public ExpandableBehavior() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f55346a = r0
            return
    }

    public ExpandableBehavior(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            r1 = 0
            r0.f55346a = r1
            return
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public abstract boolean g(androidx.coordinatorlayout.widget.CoordinatorLayout r1, android.view.View r2, android.view.View r3);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean i(androidx.coordinatorlayout.widget.CoordinatorLayout r3, android.view.View r4, android.view.View r5) {
            r2 = this;
            pf.a r5 = (p325pf.a) r5
            boolean r3 = r5.a()
            r0 = 2
            r1 = 1
            if (r3 == 0) goto L11
            int r3 = r2.f55346a
            if (r3 == 0) goto L15
            if (r3 != r0) goto L29
            goto L15
        L11:
            int r3 = r2.f55346a
            if (r3 != r1) goto L29
        L15:
            boolean r3 = r5.a()
            if (r3 == 0) goto L1c
            r0 = r1
        L1c:
            r2.f55346a = r0
            r3 = r5
            android.view.View r3 = (android.view.View) r3
            boolean r5 = r5.a()
            r2.x(r3, r4, r5, r1)
            return r1
        L29:
            r2 = 0
            return r2
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean m(androidx.coordinatorlayout.widget.CoordinatorLayout r7, android.view.View r8, int r9) {
            r6 = this;
            r9 = 1
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            boolean r0 = r8.isLaidOut()
            r1 = 0
            if (r0 != 0) goto L51
            java.util.List r0 = r7.e(r8)
            int r2 = r0.size()
            r3 = r1
        L13:
            if (r3 >= r2) goto L26
            java.lang.Object r4 = r0.get(r3)
            android.view.View r4 = (android.view.View) r4
            boolean r5 = r6.g(r7, r8, r4)
            if (r5 == 0) goto L24
            pf.a r4 = (p325pf.a) r4
            goto L27
        L24:
            int r3 = r3 + r9
            goto L13
        L26:
            r4 = 0
        L27:
            if (r4 == 0) goto L51
            boolean r7 = r4.a()
            r0 = 2
            if (r7 == 0) goto L37
            int r7 = r6.f55346a
            if (r7 == 0) goto L3b
            if (r7 != r0) goto L51
            goto L3b
        L37:
            int r7 = r6.f55346a
            if (r7 != r9) goto L51
        L3b:
            boolean r7 = r4.a()
            if (r7 == 0) goto L42
            goto L43
        L42:
            r9 = r0
        L43:
            r6.f55346a = r9
            android.view.ViewTreeObserver r7 = r8.getViewTreeObserver()
            com.google.android.material.transformation.ExpandableBehavior$a r0 = new com.google.android.material.transformation.ExpandableBehavior$a
            r0.<init>(r6, r8, r9, r4)
            r7.addOnPreDrawListener(r0)
        L51:
            return r1
    }

    public abstract void x(android.view.View r1, android.view.View r2, boolean r3, boolean r4);
}
