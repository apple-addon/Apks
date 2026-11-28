package p037bd;

import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class d<T extends android.view.View, Z> implements p037bd.i<Z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bd.d.a f35874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f35875b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static java.lang.Integer f35876d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.view.View f35877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.ArrayList f35878b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public bd.d.a.ViewTreeObserverOnPreDrawListenerC0430a f35879c;

        /* JADX INFO: renamed from: bd.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class ViewTreeObserverOnPreDrawListenerC0430a implements android.view.ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final java.lang.ref.WeakReference<bd.d.a> f35880a;

            public ViewTreeObserverOnPreDrawListenerC0430a(bd.d.a r2) {
                    r1 = this;
                    r1.<init>()
                    java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                    r0.<init>(r2)
                    r1.f35880a = r0
                    return
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                    r6 = this;
                    java.lang.String r0 = "CustomViewTarget"
                    r1 = 2
                    android.util.Log.isLoggable(r0, r1)
                    java.lang.ref.WeakReference<bd.d$a> r6 = r6.f35880a
                    java.lang.Object r6 = r6.get()
                    bd.d$a r6 = (bd.d.a) r6
                    if (r6 == 0) goto L89
                    java.util.ArrayList r0 = r6.f35878b
                    boolean r1 = r0.isEmpty()
                    if (r1 == 0) goto L1a
                    goto L89
                L1a:
                    android.view.View r1 = r6.f35877a
                    int r2 = r1.getPaddingLeft()
                    int r3 = r1.getPaddingRight()
                    int r3 = r3 + r2
                    android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
                    r4 = 0
                    if (r2 == 0) goto L2f
                    int r2 = r2.width
                    goto L30
                L2f:
                    r2 = r4
                L30:
                    int r5 = r1.getWidth()
                    int r2 = r6.a(r5, r2, r3)
                    int r3 = r1.getPaddingTop()
                    int r5 = r1.getPaddingBottom()
                    int r5 = r5 + r3
                    android.view.ViewGroup$LayoutParams r3 = r1.getLayoutParams()
                    if (r3 == 0) goto L49
                    int r4 = r3.height
                L49:
                    int r3 = r1.getHeight()
                    int r3 = r6.a(r3, r4, r5)
                    r4 = -2147483648(0xffffffff80000000, float:-0.0)
                    if (r2 > 0) goto L57
                    if (r2 != r4) goto L89
                L57:
                    if (r3 > 0) goto L5b
                    if (r3 != r4) goto L89
                L5b:
                    java.util.ArrayList r4 = new java.util.ArrayList
                    r4.<init>(r0)
                    java.util.Iterator r4 = r4.iterator()
                L64:
                    boolean r5 = r4.hasNext()
                    if (r5 == 0) goto L74
                    java.lang.Object r5 = r4.next()
                    bd.h r5 = (p037bd.h) r5
                    r5.c(r2, r3)
                    goto L64
                L74:
                    android.view.ViewTreeObserver r1 = r1.getViewTreeObserver()
                    boolean r2 = r1.isAlive()
                    if (r2 == 0) goto L83
                    bd.d$a$a r2 = r6.f35879c
                    r1.removeOnPreDrawListener(r2)
                L83:
                    r1 = 0
                    r6.f35879c = r1
                    r0.clear()
                L89:
                    r6 = 1
                    return r6
            }
        }

        public a(android.view.View r2) {
                r1 = this;
                r1.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.f35878b = r0
                r1.f35877a = r2
                return
        }

        public final int a(int r2, int r3, int r4) {
                r1 = this;
                int r0 = r3 - r4
                if (r0 <= 0) goto L5
                return r0
            L5:
                int r2 = r2 - r4
                if (r2 <= 0) goto L9
                return r2
            L9:
                android.view.View r1 = r1.f35877a
                boolean r2 = r1.isLayoutRequested()
                if (r2 != 0) goto L50
                r2 = -2
                if (r3 != r2) goto L50
                java.lang.String r2 = "CustomViewTarget"
                r3 = 4
                android.util.Log.isLoggable(r2, r3)
                android.content.Context r1 = r1.getContext()
                java.lang.Integer r2 = bd.d.a.f35876d
                if (r2 != 0) goto L49
                java.lang.String r2 = "window"
                java.lang.Object r1 = r1.getSystemService(r2)
                android.view.WindowManager r1 = (android.view.WindowManager) r1
                java.lang.String r2 = "Argument must not be null"
                P0.o.h(r1, r2)
                android.view.Display r1 = r1.getDefaultDisplay()
                android.graphics.Point r2 = new android.graphics.Point
                r2.<init>()
                r1.getSize(r2)
                int r1 = r2.x
                int r2 = r2.y
                int r1 = java.lang.Math.max(r1, r2)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                bd.d.a.f35876d = r1
            L49:
                java.lang.Integer r1 = bd.d.a.f35876d
                int r1 = r1.intValue()
                return r1
            L50:
                r1 = 0
                return r1
        }
    }

    public d(T r2) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "Argument must not be null"
            P0.o.h(r2, r0)
            r1.f35875b = r2
            bd.d$a r0 = new bd.d$a
            r0.<init>(r2)
            r1.f35874a = r0
            return
    }

    @Override // Xc.f
    public final void a() {
            r0 = this;
            return
    }

    @Override // p037bd.i
    public final void b(p015ad.d r2) {
            r1 = this;
            T extends android.view.View r1 = r1.f35875b
            r0 = 2131363337(0x7f0a0609, float:1.834648E38)
            r1.setTag(r0, r2)
            return
    }

    @Override // p037bd.i
    public final void e(p015ad.i r1) {
            r0 = this;
            bd.d$a r0 = r0.f35874a
            java.util.ArrayList r0 = r0.f35878b
            r0.remove(r1)
            return
    }

    @Override // p037bd.i
    public final void f(android.graphics.drawable.Drawable r1) {
            r0 = this;
            return
    }

    @Override // p037bd.i
    public final void g(android.graphics.drawable.Drawable r2) {
            r1 = this;
            bd.d$a r1 = r1.f35874a
            android.view.View r2 = r1.f35877a
            android.view.ViewTreeObserver r2 = r2.getViewTreeObserver()
            boolean r0 = r2.isAlive()
            if (r0 == 0) goto L13
            bd.d$a$a r0 = r1.f35879c
            r2.removeOnPreDrawListener(r0)
        L13:
            r2 = 0
            r1.f35879c = r2
            java.util.ArrayList r1 = r1.f35878b
            r1.clear()
            return
    }

    @Override // p037bd.i
    public final p015ad.d getRequest() {
            r1 = this;
            T extends android.view.View r1 = r1.f35875b
            r0 = 2131363337(0x7f0a0609, float:1.834648E38)
            java.lang.Object r1 = r1.getTag(r0)
            if (r1 == 0) goto L1a
            boolean r0 = r1 instanceof p015ad.d
            if (r0 == 0) goto L12
            ad.d r1 = (p015ad.d) r1
            return r1
        L12:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "You must not pass non-R.id ids to setTag(id)"
            r1.<init>(r0)
            throw r1
        L1a:
            r1 = 0
            return r1
    }

    @Override // p037bd.i
    public final void h(p015ad.i r6) {
            r5 = this;
            bd.d$a r5 = r5.f35874a
            android.view.View r0 = r5.f35877a
            int r1 = r0.getPaddingLeft()
            int r2 = r0.getPaddingRight()
            int r2 = r2 + r1
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            r3 = 0
            if (r1 == 0) goto L17
            int r1 = r1.width
            goto L18
        L17:
            r1 = r3
        L18:
            int r0 = r0.getWidth()
            int r0 = r5.a(r0, r1, r2)
            android.view.View r1 = r5.f35877a
            int r2 = r1.getPaddingTop()
            int r4 = r1.getPaddingBottom()
            int r4 = r4 + r2
            android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
            if (r2 == 0) goto L33
            int r3 = r2.height
        L33:
            int r2 = r1.getHeight()
            int r2 = r5.a(r2, r3, r4)
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 > 0) goto L41
            if (r0 != r3) goto L46
        L41:
            if (r2 > 0) goto L64
            if (r2 != r3) goto L46
            goto L64
        L46:
            java.util.ArrayList r0 = r5.f35878b
            boolean r2 = r0.contains(r6)
            if (r2 != 0) goto L51
            r0.add(r6)
        L51:
            bd.d$a$a r6 = r5.f35879c
            if (r6 != 0) goto L63
            android.view.ViewTreeObserver r6 = r1.getViewTreeObserver()
            bd.d$a$a r0 = new bd.d$a$a
            r0.<init>(r5)
            r5.f35879c = r0
            r6.addOnPreDrawListener(r0)
        L63:
            return
        L64:
            r6.c(r0, r2)
            return
    }

    @Override // Xc.f
    public final void k() {
            r0 = this;
            return
    }

    @Override // Xc.f
    public final void onDestroy() {
            r0 = this;
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Target for: "
            r0.<init>(r1)
            T extends android.view.View r2 = r2.f35875b
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
