package W;

/* JADX INFO: renamed from: W.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC2629a implements W.G0, W.I0, android.view.View.OnAttachStateChangeListener, java.lang.Runnable, android.view.Choreographer.FrameCallback {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static long f24449h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.view.View f24450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.PriorityQueue<W.J0> f24451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f24452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.view.Choreographer f24453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final W.ViewOnAttachStateChangeListenerC2629a.C0255a f24454e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f24455f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f24456g;

    /* JADX INFO: renamed from: W.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0255a implements W.F0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f24457a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f24458b;

        @Override // W.F0
        public final long a() {
                r4 = this;
                boolean r0 = r4.f24457a
                if (r0 == 0) goto La
                r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                return r0
            La:
                long r0 = r4.f24458b
                long r2 = java.lang.System.nanoTime()
                long r0 = r0 - r2
                r2 = 0
                long r0 = java.lang.Math.max(r2, r0)
                return r0
        }
    }

    public ViewOnAttachStateChangeListenerC2629a(android.view.View r5) {
            r4 = this;
            r4.<init>()
            r4.f24450a = r5
            java.util.PriorityQueue r0 = new java.util.PriorityQueue
            U3.o r1 = new U3.o
            r2 = 1
            r1.<init>(r2)
            r2 = 11
            r0.<init>(r2, r1)
            r4.f24451b = r0
            android.view.Choreographer r0 = android.view.Choreographer.getInstance()
            r4.f24453d = r0
            W.a$a r0 = new W.a$a
            r0.<init>()
            r4.f24454e = r0
            long r0 = W.ViewOnAttachStateChangeListenerC2629a.f24449h
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L4a
            android.view.Display r0 = r5.getDisplay()
            boolean r1 = r5.isInEditMode()
            if (r1 != 0) goto L40
            if (r0 == 0) goto L40
            float r0 = r0.getRefreshRate()
            r1 = 1106247680(0x41f00000, float:30.0)
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 < 0) goto L40
            goto L42
        L40:
            r0 = 1114636288(0x42700000, float:60.0)
        L42:
            r1 = 1000000000(0x3b9aca00, float:0.0047237873)
            float r1 = (float) r1
            float r1 = r1 / r0
            long r0 = (long) r1
            W.ViewOnAttachStateChangeListenerC2629a.f24449h = r0
        L4a:
            r5.addOnAttachStateChangeListener(r4)
            boolean r5 = r5.isAttachedToWindow()
            if (r5 == 0) goto L56
            r5 = 1
            r4.f24455f = r5
        L56:
            return
    }

    @Override // W.I0
    public final void b(W.D0.a r4) {
            r3 = this;
            java.util.PriorityQueue<W.J0> r0 = r3.f24451b
            W.J0 r1 = new W.J0
            r2 = 0
            r1.<init>(r2, r4)
            r0.add(r1)
            boolean r4 = r3.f24452c
            if (r4 != 0) goto L17
            r4 = 1
            r3.f24452c = r4
            android.view.View r4 = r3.f24450a
            r4.post(r3)
        L17:
            return
    }

    @Override // W.I0
    public final void c(W.D0.a r4) {
            r3 = this;
            java.util.PriorityQueue<W.J0> r0 = r3.f24451b
            W.J0 r1 = new W.J0
            r2 = 1
            r1.<init>(r2, r4)
            r0.add(r1)
            boolean r4 = r3.f24452c
            if (r4 != 0) goto L16
            r3.f24452c = r2
            android.view.View r4 = r3.f24450a
            r4.post(r3)
        L16:
            return
    }

    public final boolean d() {
            r5 = this;
            W.a$a r0 = r5.f24454e
            long r1 = r0.a()
            java.lang.String r3 = "compose:lazy:prefetch:available_time_nanos"
            android.os.Trace.setCounter(r3, r1)
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r2 = 1
            if (r1 <= 0) goto L2d
            java.util.PriorityQueue<W.J0> r5 = r5.f24451b
            java.lang.Object r1 = r5.peek()
            kotlin.jvm.internal.l.d(r1)
            W.J0 r1 = (W.J0) r1
            W.D0$a r1 = r1.f24421b
            boolean r1 = r1.d(r0)
            r3 = 0
            if (r1 == 0) goto L27
            goto L2b
        L27:
            r5.poll()
            r2 = r3
        L2b:
            r0.f24457a = r3
        L2d:
            return r2
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long r2) {
            r1 = this;
            boolean r0 = r1.f24455f
            if (r0 == 0) goto Lb
            r1.f24456g = r2
            android.view.View r2 = r1.f24450a
            r2.post(r1)
        Lb:
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(android.view.View r1) {
            r0 = this;
            r1 = 1
            r0.f24455f = r1
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(android.view.View r1) {
            r0 = this;
            r1 = 0
            r0.f24455f = r1
            android.view.View r1 = r0.f24450a
            r1.removeCallbacks(r0)
            android.view.Choreographer r1 = r0.f24453d
            r1.removeFrameCallback(r0)
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r11 = this;
            java.util.PriorityQueue<W.J0> r0 = r11.f24451b
            boolean r1 = r0.isEmpty()
            r2 = 0
            if (r1 != 0) goto L7a
            boolean r1 = r11.f24452c
            if (r1 == 0) goto L7a
            boolean r1 = r11.f24455f
            if (r1 == 0) goto L7a
            android.view.View r1 = r11.f24450a
            int r3 = r1.getWindowVisibility()
            if (r3 == 0) goto L1a
            goto L7a
        L1a:
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r4 = r1.getDrawingTime()
            long r3 = r3.toNanos(r4)
            long r5 = java.lang.System.nanoTime()
            r1 = 2
            long r7 = (long) r1
            long r9 = W.ViewOnAttachStateChangeListenerC2629a.f24449h
            long r7 = r7 * r9
            long r7 = r7 + r3
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r1 <= 0) goto L34
            r1 = 1
            goto L35
        L34:
            r1 = r2
        L35:
            W.a$a r5 = r11.f24454e
            r5.f24457a = r1
            long r6 = r11.f24456g
            long r3 = java.lang.Math.max(r6, r3)
            long r6 = W.ViewOnAttachStateChangeListenerC2629a.f24449h
            long r3 = r3 + r6
            r5.f24458b = r3
            r1 = r2
        L45:
            boolean r3 = r0.isEmpty()
            if (r3 != 0) goto L68
            if (r1 != 0) goto L68
            boolean r1 = r5.f24457a
            if (r1 == 0) goto L63
            java.lang.String r1 = "compose:lazy:prefetch:idle_frame"
            android.os.Trace.beginSection(r1)
            boolean r1 = r11.d()     // Catch: java.lang.Throwable -> L5e
            android.os.Trace.endSection()
            goto L45
        L5e:
            r11 = move-exception
            android.os.Trace.endSection()
            throw r11
        L63:
            boolean r1 = r11.d()
            goto L45
        L68:
            if (r1 == 0) goto L70
            android.view.Choreographer r0 = r11.f24453d
            r0.postFrameCallback(r11)
            goto L72
        L70:
            r11.f24452c = r2
        L72:
            java.lang.String r11 = "compose:lazy:prefetch:available_time_nanos"
            r0 = 0
            android.os.Trace.setCounter(r11, r0)
            return
        L7a:
            r11.f24452c = r2
            return
    }
}
