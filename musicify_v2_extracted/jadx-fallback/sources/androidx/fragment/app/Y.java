package androidx.fragment.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"UnknownNullness"})
public abstract class Y {
    public Y() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void d(android.view.View r8, java.util.List r9) {
            int r0 = r9.size()
            r1 = 0
            r2 = r1
        L6:
            if (r2 >= r0) goto L12
            java.lang.Object r3 = r9.get(r2)
            if (r3 != r8) goto Lf
            return
        Lf:
            int r2 = r2 + 1
            goto L6
        L12:
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            java.lang.String r2 = x2.E.d.e(r8)
            if (r2 == 0) goto L1d
            r9.add(r8)
        L1d:
            r8 = r0
        L1e:
            int r2 = r9.size()
            if (r8 >= r2) goto L57
            java.lang.Object r2 = r9.get(r8)
            android.view.View r2 = (android.view.View) r2
            boolean r3 = r2 instanceof android.view.ViewGroup
            if (r3 == 0) goto L54
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            int r3 = r2.getChildCount()
            r4 = r1
        L35:
            if (r4 >= r3) goto L54
            android.view.View r5 = r2.getChildAt(r4)
            r6 = r1
        L3c:
            if (r6 >= r0) goto L48
            java.lang.Object r7 = r9.get(r6)
            if (r7 != r5) goto L45
            goto L51
        L45:
            int r6 = r6 + 1
            goto L3c
        L48:
            java.lang.String r6 = x2.E.d.e(r5)
            if (r6 == 0) goto L51
            r9.add(r5)
        L51:
            int r4 = r4 + 1
            goto L35
        L54:
            int r8 = r8 + 1
            goto L1e
        L57:
            return
    }

    public static void g(android.graphics.Rect r4, android.view.View r5) {
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            boolean r0 = r5.isAttachedToWindow()
            if (r0 != 0) goto L9
            return
        L9:
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            int r1 = r5.getWidth()
            float r1 = (float) r1
            int r2 = r5.getHeight()
            float r2 = (float) r2
            r3 = 0
            r0.set(r3, r3, r1, r2)
            android.graphics.Matrix r1 = r5.getMatrix()
            r1.mapRect(r0)
            int r1 = r5.getLeft()
            float r1 = (float) r1
            int r2 = r5.getTop()
            float r2 = (float) r2
            r0.offset(r1, r2)
            android.view.ViewParent r1 = r5.getParent()
        L34:
            boolean r2 = r1 instanceof android.view.View
            if (r2 == 0) goto L62
            android.view.View r1 = (android.view.View) r1
            int r2 = r1.getScrollX()
            int r2 = -r2
            float r2 = (float) r2
            int r3 = r1.getScrollY()
            int r3 = -r3
            float r3 = (float) r3
            r0.offset(r2, r3)
            android.graphics.Matrix r2 = r1.getMatrix()
            r2.mapRect(r0)
            int r2 = r1.getLeft()
            float r2 = (float) r2
            int r3 = r1.getTop()
            float r3 = (float) r3
            r0.offset(r2, r3)
            android.view.ViewParent r1 = r1.getParent()
            goto L34
        L62:
            r1 = 2
            int[] r1 = new int[r1]
            android.view.View r5 = r5.getRootView()
            r5.getLocationOnScreen(r1)
            r5 = 0
            r5 = r1[r5]
            float r5 = (float) r5
            r2 = 1
            r1 = r1[r2]
            float r1 = (float) r1
            r0.offset(r5, r1)
            float r5 = r0.left
            int r5 = java.lang.Math.round(r5)
            float r1 = r0.top
            int r1 = java.lang.Math.round(r1)
            float r2 = r0.right
            int r2 = java.lang.Math.round(r2)
            float r0 = r0.bottom
            int r0 = java.lang.Math.round(r0)
            r4.set(r5, r1, r2, r0)
            return
    }

    public static boolean h(java.util.List r0) {
            if (r0 == 0) goto Lb
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L9
            goto Lb
        L9:
            r0 = 0
            return r0
        Lb:
            r0 = 1
            return r0
    }

    public abstract void a(android.view.View r1, java.lang.Object r2);

    public abstract void b(java.lang.Object r1, java.util.ArrayList<android.view.View> r2);

    public abstract void c(android.view.ViewGroup r1, java.lang.Object r2);

    public abstract boolean e(java.lang.Object r1);

    public abstract java.lang.Object f(java.lang.Object r1);

    public abstract java.lang.Object i(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3);

    public abstract java.lang.Object j(java.lang.Object r1, java.lang.Object r2);

    public abstract void k(java.lang.Object r1, android.view.View r2, java.util.ArrayList<android.view.View> r3);

    public abstract void l(java.lang.Object r1, java.lang.Object r2, java.util.ArrayList r3, java.lang.Object r4, java.util.ArrayList r5);

    public abstract void m(android.view.View r1, java.lang.Object r2);

    public abstract void n(java.lang.Object r1, android.graphics.Rect r2);

    public void o(java.lang.Object r1, p352r2.d r2, C3.RunnableC0987e r3) {
            r0 = this;
            r3.run()
            return
    }

    public abstract void p(java.lang.Object r1, android.view.View r2, java.util.ArrayList<android.view.View> r3);

    public abstract void q(java.lang.Object r1, java.util.ArrayList<android.view.View> r2, java.util.ArrayList<android.view.View> r3);

    public abstract java.lang.Object r(java.lang.Object r1);
}
