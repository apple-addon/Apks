package com.apple.android.music.player.fragment;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnTouchListenerC3932z implements android.view.View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f46904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.LinkedList f46905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f46906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f46907d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.view.MotionEvent f46908e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.NewPlayerQueueViewFragment f46909f;

    public ViewOnTouchListenerC3932z(com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f46909f = r1
            android.content.Context r1 = r1.getContext()
            kotlin.jvm.internal.l.d(r1)
            android.view.ViewConfiguration r1 = android.view.ViewConfiguration.get(r1)
            int r1 = r1.getScaledTouchSlop()
            r0.f46904a = r1
            java.util.LinkedList r1 = new java.util.LinkedList
            r1.<init>()
            r0.f46905b = r1
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0.f46906c = r1
            return
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(android.view.View r7, android.view.MotionEvent r8) {
            r6 = this;
            java.lang.String r0 = "v"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r8, r0)
            boolean r7 = r7.isClickable()
            r0 = 0
            if (r7 != 0) goto L12
            return r0
        L12:
            android.view.MotionEvent r7 = android.view.MotionEvent.obtain(r8)
            r6.f46908e = r7
            if (r7 == 0) goto L23
            float r1 = r8.getX()
            float r1 = -r1
            r2 = 0
            r7.offsetLocation(r1, r2)
        L23:
            int r7 = r8.getAction()
            java.util.LinkedList r1 = r6.f46905b
            r2 = 1
            if (r7 == 0) goto Lc2
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r3 = r6.f46909f
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r7 == r2) goto L9e
            r5 = 2
            if (r7 == r5) goto L36
            goto L9d
        L36:
            boolean r7 = r6.f46907d
            if (r7 != 0) goto L61
            float r7 = r6.f46906c
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 != 0) goto L47
            float r7 = r8.getY()
            r6.f46906c = r7
            goto L5c
        L47:
            float r7 = r8.getY()
            float r8 = r6.f46906c
            float r7 = r7 - r8
            float r7 = java.lang.Math.abs(r7)
            int r8 = r6.f46904a
            float r8 = (float) r8
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 <= 0) goto L5a
            r0 = r2
        L5a:
            r6.f46907d = r0
        L5c:
            android.view.MotionEvent r7 = r6.f46908e
            r1.add(r7)
        L61:
            boolean r7 = r6.f46907d
            if (r7 == 0) goto L9d
            boolean r7 = r1.isEmpty()
            if (r7 != 0) goto L8d
            java.util.Iterator r6 = r1.iterator()
        L6f:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L89
            java.lang.Object r7 = r6.next()
            android.view.MotionEvent r7 = (android.view.MotionEvent) r7
            androidx.recyclerview.widget.RecyclerView r8 = r3.getRecyclerView()
            r8.dispatchTouchEvent(r7)
            kotlin.jvm.internal.l.d(r7)
            r7.recycle()
            goto L6f
        L89:
            r1.clear()
            return r2
        L8d:
            androidx.recyclerview.widget.RecyclerView r7 = r3.getRecyclerView()
            android.view.MotionEvent r8 = r6.f46908e
            r7.dispatchTouchEvent(r8)
            android.view.MotionEvent r6 = r6.f46908e
            if (r6 == 0) goto L9d
            r6.recycle()
        L9d:
            return r2
        L9e:
            r1.clear()
            r6.f46906c = r4
            boolean r7 = r6.f46907d
            if (r7 != 0) goto Laf
            android.view.View r7 = r3.S1()
            r7.performClick()
            goto Lbf
        Laf:
            androidx.recyclerview.widget.RecyclerView r7 = r3.getRecyclerView()
            android.view.MotionEvent r8 = r6.f46908e
            r7.dispatchTouchEvent(r8)
            android.view.MotionEvent r7 = r6.f46908e
            if (r7 == 0) goto Lbf
            r7.recycle()
        Lbf:
            r6.f46907d = r0
            return r2
        Lc2:
            r6.f46907d = r0
            r1.clear()
            float r7 = r8.getY()
            r6.f46906c = r7
            android.view.MotionEvent r6 = r6.f46908e
            r1.add(r6)
            return r2
    }
}
