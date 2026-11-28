package p330q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class I implements android.view.View.OnTouchListener, android.view.View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f68692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f68693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f68694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.view.View f68695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public q.I.a f68696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public q.I.b f68697f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f68698g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f68699h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f68700j;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p330q.I f68701a;

        public a(p330q.I r1) {
                r0 = this;
                r0.<init>()
                r0.f68701a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                q.I r1 = r1.f68701a
                android.view.View r1 = r1.f68695d
                android.view.ViewParent r1 = r1.getParent()
                if (r1 == 0) goto Le
                r0 = 1
                r1.requestDisallowInterceptTouchEvent(r0)
            Le:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p330q.I f68702a;

        public b(p330q.I r1) {
                r0 = this;
                r0.<init>()
                r0.f68702a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r11 = this;
                q.I r11 = r11.f68702a
                r11.a()
                android.view.View r0 = r11.f68695d
                boolean r1 = r0.isEnabled()
                if (r1 == 0) goto L38
                boolean r1 = r0.isLongClickable()
                if (r1 == 0) goto L14
                goto L38
            L14:
                boolean r1 = r11.c()
                if (r1 != 0) goto L1b
                goto L38
            L1b:
                android.view.ViewParent r1 = r0.getParent()
                r2 = 1
                r1.requestDisallowInterceptTouchEvent(r2)
                long r3 = android.os.SystemClock.uptimeMillis()
                r7 = 3
                r8 = 0
                r9 = 0
                r10 = 0
                r5 = r3
                android.view.MotionEvent r1 = android.view.MotionEvent.obtain(r3, r5, r7, r8, r9, r10)
                r0.onTouchEvent(r1)
                r1.recycle()
                r11.f68698g = r2
            L38:
                return
        }
    }

    public I(android.view.View r3) {
            r2 = this;
            r2.<init>()
            r0 = 2
            int[] r1 = new int[r0]
            r2.f68700j = r1
            r2.f68695d = r3
            r1 = 1
            r3.setLongClickable(r1)
            r3.addOnAttachStateChangeListener(r2)
            android.content.Context r3 = r3.getContext()
            android.view.ViewConfiguration r3 = android.view.ViewConfiguration.get(r3)
            int r3 = r3.getScaledTouchSlop()
            float r3 = (float) r3
            r2.f68692a = r3
            int r3 = android.view.ViewConfiguration.getTapTimeout()
            r2.f68693b = r3
            int r1 = android.view.ViewConfiguration.getLongPressTimeout()
            int r1 = r1 + r3
            int r1 = r1 / r0
            r2.f68694c = r1
            return
    }

    public final void a() {
            r2 = this;
            q.I$b r0 = r2.f68697f
            android.view.View r1 = r2.f68695d
            if (r0 == 0) goto L9
            r1.removeCallbacks(r0)
        L9:
            q.I$a r2 = r2.f68696e
            if (r2 == 0) goto L10
            r1.removeCallbacks(r2)
        L10:
            return
    }

    public abstract p310p.f b();

    public abstract boolean c();

    public boolean d() {
            r1 = this;
            p.f r1 = r1.b()
            if (r1 == 0) goto Lf
            boolean r0 = r1.b()
            if (r0 == 0) goto Lf
            r1.dismiss()
        Lf:
            r1 = 1
            return r1
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(android.view.View r13, android.view.MotionEvent r14) {
            r12 = this;
            boolean r13 = r12.f68698g
            android.view.View r0 = r12.f68695d
            r1 = 3
            r2 = 1
            r3 = 0
            if (r13 == 0) goto L68
            p.f r4 = r12.b()
            if (r4 == 0) goto L5c
            boolean r5 = r4.b()
            if (r5 != 0) goto L16
            goto L5c
        L16:
            q.G r4 = r4.o()
            if (r4 == 0) goto L5c
            boolean r5 = r4.isShown()
            if (r5 != 0) goto L23
            goto L5c
        L23:
            android.view.MotionEvent r5 = android.view.MotionEvent.obtainNoHistory(r14)
            int[] r6 = r12.f68700j
            r0.getLocationOnScreen(r6)
            r0 = r6[r3]
            float r0 = (float) r0
            r7 = r6[r2]
            float r7 = (float) r7
            r5.offsetLocation(r0, r7)
            r4.getLocationOnScreen(r6)
            r0 = r6[r3]
            int r0 = -r0
            float r0 = (float) r0
            r6 = r6[r2]
            int r6 = -r6
            float r6 = (float) r6
            r5.offsetLocation(r0, r6)
            int r0 = r12.f68699h
            boolean r0 = r4.b(r5, r0)
            r5.recycle()
            int r14 = r14.getActionMasked()
            if (r14 == r2) goto L56
            if (r14 == r1) goto L56
            r14 = r2
            goto L57
        L56:
            r14 = r3
        L57:
            if (r0 == 0) goto L5c
            if (r14 == 0) goto L5c
            goto L62
        L5c:
            boolean r14 = r12.d()
            if (r14 != 0) goto L65
        L62:
            r14 = r2
            goto L111
        L65:
            r14 = r3
            goto L111
        L68:
            boolean r4 = r0.isEnabled()
            if (r4 != 0) goto L70
            goto Lfb
        L70:
            int r4 = r14.getActionMasked()
            if (r4 == 0) goto Lcf
            if (r4 == r2) goto Lcb
            r5 = 2
            if (r4 == r5) goto L7f
            if (r4 == r1) goto Lcb
            goto Lfb
        L7f:
            int r1 = r12.f68699h
            int r1 = r14.findPointerIndex(r1)
            if (r1 < 0) goto Lfb
            float r4 = r14.getX(r1)
            float r14 = r14.getY(r1)
            float r1 = r12.f68692a
            float r5 = -r1
            int r6 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r6 < 0) goto Lb9
            int r5 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r5 < 0) goto Lb9
            int r5 = r0.getRight()
            int r6 = r0.getLeft()
            int r5 = r5 - r6
            float r5 = (float) r5
            float r5 = r5 + r1
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 >= 0) goto Lb9
            int r4 = r0.getBottom()
            int r5 = r0.getTop()
            int r4 = r4 - r5
            float r4 = (float) r4
            float r4 = r4 + r1
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r14 >= 0) goto Lb9
            goto Lfb
        Lb9:
            r12.a()
            android.view.ViewParent r14 = r0.getParent()
            r14.requestDisallowInterceptTouchEvent(r2)
            boolean r14 = r12.c()
            if (r14 == 0) goto Lfb
            r14 = r2
            goto Lfc
        Lcb:
            r12.a()
            goto Lfb
        Lcf:
            int r14 = r14.getPointerId(r3)
            r12.f68699h = r14
            q.I$a r14 = r12.f68696e
            if (r14 != 0) goto Le0
            q.I$a r14 = new q.I$a
            r14.<init>(r12)
            r12.f68696e = r14
        Le0:
            q.I$a r14 = r12.f68696e
            int r1 = r12.f68693b
            long r4 = (long) r1
            r0.postDelayed(r14, r4)
            q.I$b r14 = r12.f68697f
            if (r14 != 0) goto Lf3
            q.I$b r14 = new q.I$b
            r14.<init>(r12)
            r12.f68697f = r14
        Lf3:
            q.I$b r14 = r12.f68697f
            int r1 = r12.f68694c
            long r4 = (long) r1
            r0.postDelayed(r14, r4)
        Lfb:
            r14 = r3
        Lfc:
            if (r14 == 0) goto L111
            long r4 = android.os.SystemClock.uptimeMillis()
            r8 = 3
            r9 = 0
            r10 = 0
            r11 = 0
            r6 = r4
            android.view.MotionEvent r1 = android.view.MotionEvent.obtain(r4, r6, r8, r9, r10, r11)
            r0.onTouchEvent(r1)
            r1.recycle()
        L111:
            r12.f68698g = r14
            if (r14 != 0) goto L119
            if (r13 == 0) goto L118
            goto L119
        L118:
            return r3
        L119:
            return r2
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(android.view.View r1) {
            r0 = this;
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(android.view.View r1) {
            r0 = this;
            r1 = 0
            r0.f68698g = r1
            r1 = -1
            r0.f68699h = r1
            q.I$a r1 = r0.f68696e
            if (r1 == 0) goto Lf
            android.view.View r0 = r0.f68695d
            r0.removeCallbacks(r1)
        Lf:
            return
    }
}
