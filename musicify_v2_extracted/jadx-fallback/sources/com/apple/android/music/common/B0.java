package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B0 implements android.view.View.OnTouchListener {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f40336g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.recyclerview.widget.RecyclerView f40337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.view.View f40338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f40339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f40340d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f40341e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f40342f;

    public final void a(android.view.View r4, android.view.MotionEvent r5) {
            r3 = this;
            if (r4 == 0) goto L25
            androidx.recyclerview.widget.RecyclerView r3 = r3.f40337a
            int r0 = r3.getScrollX()
            int r1 = r4.getLeft()
            int r0 = r0 - r1
            int r3 = r3.getScrollY()
            int r1 = r4.getTop()
            int r3 = r3 - r1
            float r1 = (float) r0
            float r2 = (float) r3
            r5.offsetLocation(r1, r2)
            r4.dispatchTouchEvent(r5)
            int r4 = -r0
            float r4 = (float) r4
            int r3 = -r3
            float r3 = (float) r3
            r5.offsetLocation(r4, r3)
        L25:
            return
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(android.view.View r13, android.view.MotionEvent r14) {
            r12 = this;
            float r13 = r14.getX()
            float r0 = r14.getY()
            int r1 = r14.getAction()
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L7a
            if (r1 == r3) goto L6a
            r4 = 2
            if (r1 == r4) goto L1a
            r13 = 3
            if (r1 == r13) goto L6a
            goto Laf
        L1a:
            android.view.View r1 = r12.f40338b
            if (r1 == 0) goto Laf
            boolean r1 = r12.f40340d
            if (r1 != 0) goto L60
            float r1 = r12.f40341e
            float r13 = r13 - r1
            float r13 = java.lang.Math.abs(r13)
            int r1 = com.apple.android.music.common.B0.f40336g
            float r1 = (float) r1
            int r13 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1))
            if (r13 <= 0) goto L34
            r12.f40339c = r3
            r12.f40340d = r3
        L34:
            float r13 = r12.f40342f
            float r0 = r0 - r13
            float r13 = java.lang.Math.abs(r0)
            int r0 = com.apple.android.music.common.B0.f40336g
            float r0 = (float) r0
            int r13 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r13 <= 0) goto L60
            r12.f40339c = r2
            r12.f40340d = r3
            android.view.View r13 = r12.f40338b
            long r4 = r14.getDownTime()
            long r6 = r14.getEventTime()
            float r9 = r12.f40341e
            float r10 = r12.f40342f
            int r11 = r14.getMetaState()
            r8 = 3
            android.view.MotionEvent r0 = android.view.MotionEvent.obtain(r4, r6, r8, r9, r10, r11)
            r12.a(r13, r0)
        L60:
            boolean r13 = r12.f40339c
            if (r13 == 0) goto Laf
            android.view.View r13 = r12.f40338b
            r12.a(r13, r14)
            goto Laf
        L6a:
            android.view.View r13 = r12.f40338b
            if (r13 == 0) goto Laf
            boolean r0 = r12.f40339c
            if (r0 != 0) goto L76
            boolean r0 = r12.f40340d
            if (r0 != 0) goto Laf
        L76:
            r12.a(r13, r14)
            goto Laf
        L7a:
            r12.f40341e = r13
            r12.f40342f = r0
            r12.f40340d = r2
            r12.f40339c = r2
            float r13 = r14.getX()
            float r0 = r14.getY()
            androidx.recyclerview.widget.RecyclerView r1 = r12.f40337a
            android.view.View r13 = r1.E(r13, r0)
            r12.f40338b = r13
            long r4 = r14.getDownTime()
            long r6 = r14.getEventTime()
            float r9 = r12.f40341e
            float r10 = r12.f40342f
            int r11 = r14.getMetaState()
            r8 = 3
            android.view.MotionEvent r0 = android.view.MotionEvent.obtain(r4, r6, r8, r9, r10, r11)
            r12.a(r13, r0)
            android.view.View r13 = r12.f40338b
            r12.a(r13, r14)
        Laf:
            android.view.View r13 = r12.f40338b
            if (r13 == 0) goto Lb8
            boolean r12 = r12.f40339c
            if (r12 == 0) goto Lb8
            return r3
        Lb8:
            return r2
    }
}
