package Y3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends android.view.GestureDetector.SimpleOnGestureListener implements android.view.View.OnTouchListener, Y3.d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.PointF f26679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.graphics.PointF f26680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Y3.j.a f26681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f26682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.view.GestureDetector f26683e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile float f26684f;

    public k(android.content.Context r2, Y3.j.a r3) {
            r1 = this;
            r1.<init>()
            android.graphics.PointF r0 = new android.graphics.PointF
            r0.<init>()
            r1.f26679a = r0
            android.graphics.PointF r0 = new android.graphics.PointF
            r0.<init>()
            r1.f26680b = r0
            r1.f26681c = r3
            r3 = 1103626240(0x41c80000, float:25.0)
            r1.f26682d = r3
            android.view.GestureDetector r3 = new android.view.GestureDetector
            r3.<init>(r2, r1)
            r1.f26683e = r3
            r2 = 1078530011(0x40490fdb, float:3.1415927)
            r1.f26684f = r2
            return
    }

    @Override // Y3.d.a
    public final void a(float r1, float[] r2) {
            r0 = this;
            float r1 = -r1
            r0.f26684f = r1
            return
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(android.view.MotionEvent r2) {
            r1 = this;
            android.graphics.PointF r1 = r1.f26679a
            float r0 = r2.getX()
            float r2 = r2.getY()
            r1.set(r0, r2)
            r1 = 1
            return r1
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(android.view.MotionEvent r15, android.view.MotionEvent r16, float r17, float r18) {
            r14 = this;
            float r0 = r16.getX()
            android.graphics.PointF r1 = r14.f26679a
            float r1 = r1.x
            float r0 = r0 - r1
            float r1 = r14.f26682d
            float r0 = r0 / r1
            float r1 = r16.getY()
            android.graphics.PointF r2 = r14.f26679a
            float r3 = r2.y
            float r1 = r1 - r3
            float r3 = r14.f26682d
            float r1 = r1 / r3
            float r3 = r16.getX()
            float r4 = r16.getY()
            r2.set(r3, r4)
            float r2 = r14.f26684f
            double r2 = (double) r2
            double r4 = java.lang.Math.cos(r2)
            float r4 = (float) r4
            double r2 = java.lang.Math.sin(r2)
            float r2 = (float) r2
            android.graphics.PointF r3 = r14.f26680b
            float r5 = r3.x
            float r6 = r4 * r0
            float r7 = r2 * r1
            float r6 = r6 - r7
            float r5 = r5 - r6
            r3.x = r5
            float r5 = r3.y
            float r2 = r2 * r0
            float r4 = r4 * r1
            float r4 = r4 + r2
            float r4 = r4 + r5
            r3.y = r4
            r0 = 1110704128(0x42340000, float:45.0)
            float r0 = java.lang.Math.min(r0, r4)
            r1 = -1036779520(0xffffffffc2340000, float:-45.0)
            float r0 = java.lang.Math.max(r1, r0)
            r3.y = r0
            Y3.j$a r1 = r14.f26681c
            android.graphics.PointF r14 = r14.f26680b
            monitor-enter(r1)
            float r0 = r14.y     // Catch: java.lang.Throwable -> L83
            r1.f26675g = r0     // Catch: java.lang.Throwable -> L83
            float r4 = -r0
            float r0 = r1.f26676h     // Catch: java.lang.Throwable -> L83
            double r2 = (double) r0     // Catch: java.lang.Throwable -> L83
            double r2 = java.lang.Math.cos(r2)     // Catch: java.lang.Throwable -> L83
            float r5 = (float) r2     // Catch: java.lang.Throwable -> L83
            float r0 = r1.f26676h     // Catch: java.lang.Throwable -> L83
            double r2 = (double) r0     // Catch: java.lang.Throwable -> L83
            double r2 = java.lang.Math.sin(r2)     // Catch: java.lang.Throwable -> L83
            float r6 = (float) r2     // Catch: java.lang.Throwable -> L83
            float[] r2 = r1.f26673e     // Catch: java.lang.Throwable -> L83
            r3 = 0
            r7 = 0
            android.opengl.Matrix.setRotateM(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L83
            float[] r8 = r1.f26674f     // Catch: java.lang.Throwable -> L83
            float r14 = r14.x     // Catch: java.lang.Throwable -> L83
            float r10 = -r14
            r12 = 1065353216(0x3f800000, float:1.0)
            r13 = 0
            r9 = 0
            r11 = 0
            android.opengl.Matrix.setRotateM(r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L83
            monitor-exit(r1)
            r14 = 1
            return r14
        L83:
            r0 = move-exception
            r14 = r0
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L83
            throw r14
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(android.view.MotionEvent r1) {
            r0 = this;
            Y3.j$a r0 = r0.f26681c
            Y3.j r0 = r0.l
            boolean r0 = r0.performClick()
            return r0
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(android.view.View r1, android.view.MotionEvent r2) {
            r0 = this;
            android.view.GestureDetector r0 = r0.f26683e
            boolean r0 = r0.onTouchEvent(r2)
            return r0
    }
}
