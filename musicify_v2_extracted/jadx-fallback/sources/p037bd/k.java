package p037bd;

import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@java.lang.Deprecated
public abstract class k<T extends android.view.View, Z> extends p037bd.a<Z> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f35883g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f35884h = 2131363337;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.widget.ImageView f35885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bd.k.a f35886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p037bd.j f35887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f35888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f35889f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static java.lang.Integer f35890d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.widget.ImageView f35891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.ArrayList f35892b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public bd.k.a.ViewTreeObserverOnPreDrawListenerC0431a f35893c;

        /* JADX INFO: renamed from: bd.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class ViewTreeObserverOnPreDrawListenerC0431a implements android.view.ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final java.lang.ref.WeakReference<bd.k.a> f35894a;

            public ViewTreeObserverOnPreDrawListenerC0431a(bd.k.a r2) {
                    r1 = this;
                    r1.<init>()
                    java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                    r0.<init>(r2)
                    r1.f35894a = r0
                    return
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                    r6 = this;
                    java.lang.String r0 = "ViewTarget"
                    r1 = 2
                    android.util.Log.isLoggable(r0, r1)
                    java.lang.ref.WeakReference<bd.k$a> r6 = r6.f35894a
                    java.lang.Object r6 = r6.get()
                    bd.k$a r6 = (bd.k.a) r6
                    if (r6 == 0) goto L89
                    java.util.ArrayList r0 = r6.f35892b
                    boolean r1 = r0.isEmpty()
                    if (r1 == 0) goto L1a
                    goto L89
                L1a:
                    android.widget.ImageView r1 = r6.f35891a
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
                    bd.k$a$a r2 = r6.f35893c
                    r1.removeOnPreDrawListener(r2)
                L83:
                    r1 = 0
                    r6.f35893c = r1
                    r0.clear()
                L89:
                    r6 = 1
                    return r6
            }
        }

        public a(android.widget.ImageView r2) {
                r1 = this;
                r1.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.f35892b = r0
                r1.f35891a = r2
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
                android.widget.ImageView r1 = r1.f35891a
                boolean r2 = r1.isLayoutRequested()
                if (r2 != 0) goto L50
                r2 = -2
                if (r3 != r2) goto L50
                java.lang.String r2 = "ViewTarget"
                r3 = 4
                android.util.Log.isLoggable(r2, r3)
                android.content.Context r1 = r1.getContext()
                java.lang.Integer r2 = bd.k.a.f35890d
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
                bd.k.a.f35890d = r1
            L49:
                java.lang.Integer r1 = bd.k.a.f35890d
                int r1 = r1.intValue()
                return r1
            L50:
                r1 = 0
                return r1
        }
    }

    public k(android.widget.ImageView r2) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "Argument must not be null"
            P0.o.h(r2, r0)
            r1.f35885b = r2
            bd.k$a r0 = new bd.k$a
            r0.<init>(r2)
            r1.f35886c = r0
            return
    }

    @Override // p037bd.a, p037bd.i
    public final void b(p015ad.d r2) {
            r1 = this;
            r0 = 1
            p037bd.k.f35883g = r0
            android.widget.ImageView r1 = r1.f35885b
            int r0 = p037bd.k.f35884h
            r1.setTag(r0, r2)
            return
    }

    public final void c() {
            r2 = this;
            bd.j r0 = r2.f35887d
            if (r0 == 0) goto L11
            boolean r1 = r2.f35889f
            if (r1 == 0) goto L9
            goto L11
        L9:
            android.widget.ImageView r1 = r2.f35885b
            r1.addOnAttachStateChangeListener(r0)
            r0 = 1
            r2.f35889f = r0
        L11:
            return
    }

    @Override // p037bd.i
    public final void e(p015ad.i r1) {
            r0 = this;
            bd.k$a r0 = r0.f35886c
            java.util.ArrayList r0 = r0.f35892b
            r0.remove(r1)
            return
    }

    @Override // p037bd.a, p037bd.i
    public void g(android.graphics.drawable.Drawable r3) {
            r2 = this;
            bd.k$a r3 = r2.f35886c
            android.widget.ImageView r0 = r3.f35891a
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            boolean r1 = r0.isAlive()
            if (r1 == 0) goto L13
            bd.k$a$a r1 = r3.f35893c
            r0.removeOnPreDrawListener(r1)
        L13:
            r0 = 0
            r3.f35893c = r0
            java.util.ArrayList r3 = r3.f35892b
            r3.clear()
            boolean r3 = r2.f35888e
            if (r3 != 0) goto L30
            bd.j r3 = r2.f35887d
            if (r3 == 0) goto L30
            boolean r0 = r2.f35889f
            if (r0 != 0) goto L28
            goto L30
        L28:
            android.widget.ImageView r0 = r2.f35885b
            r0.removeOnAttachStateChangeListener(r3)
            r3 = 0
            r2.f35889f = r3
        L30:
            return
    }

    @Override // p037bd.a, p037bd.i
    public final p015ad.d getRequest() {
            r1 = this;
            android.widget.ImageView r1 = r1.f35885b
            int r0 = p037bd.k.f35884h
            java.lang.Object r1 = r1.getTag(r0)
            if (r1 == 0) goto L19
            boolean r0 = r1 instanceof p015ad.d
            if (r0 == 0) goto L11
            ad.d r1 = (p015ad.d) r1
            return r1
        L11:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "You must not call setTag() on a view Glide is targeting"
            r1.<init>(r0)
            throw r1
        L19:
            r1 = 0
            return r1
    }

    @Override // p037bd.i
    public final void h(p015ad.i r6) {
            r5 = this;
            bd.k$a r5 = r5.f35886c
            android.widget.ImageView r0 = r5.f35891a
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
            android.widget.ImageView r1 = r5.f35891a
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
            java.util.ArrayList r0 = r5.f35892b
            boolean r2 = r0.contains(r6)
            if (r2 != 0) goto L51
            r0.add(r6)
        L51:
            bd.k$a$a r6 = r5.f35893c
            if (r6 != 0) goto L63
            android.view.ViewTreeObserver r6 = r1.getViewTreeObserver()
            bd.k$a$a r0 = new bd.k$a$a
            r0.<init>(r5)
            r5.f35893c = r0
            r6.addOnPreDrawListener(r0)
        L63:
            return
        L64:
            r6.c(r0, r2)
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Target for: "
            r0.<init>(r1)
            android.widget.ImageView r2 = r2.f35885b
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
