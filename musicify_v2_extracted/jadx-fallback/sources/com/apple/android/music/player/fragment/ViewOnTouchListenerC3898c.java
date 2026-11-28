package com.apple.android.music.player.fragment;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnTouchListenerC3898c implements android.view.View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f46731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.LinkedList f46732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f46733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f46734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f46735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.view.MotionEvent f46736f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.view.GestureDetector f46737g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.AbstractC3902e f46738h;

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.view.GestureDetector.SimpleOnGestureListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.ViewOnTouchListenerC3898c f46739a;

        public a(com.apple.android.music.player.fragment.ViewOnTouchListenerC3898c r1) {
                r0 = this;
                r0.f46739a = r1
                r0.<init>()
                return
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onLongPress(android.view.MotionEvent r4) {
                r3 = this;
                r4 = 1
                com.apple.android.music.player.fragment.c r3 = r3.f46739a
                r3.f46735e = r4
                java.util.LinkedList r4 = r3.f46732b
                boolean r0 = r4.isEmpty()
                com.apple.android.music.player.fragment.e r1 = r3.f46738h
                if (r0 != 0) goto L2e
                java.util.Iterator r3 = r4.iterator()
            L13:
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L2a
                java.lang.Object r0 = r3.next()
                android.view.MotionEvent r0 = (android.view.MotionEvent) r0
                androidx.recyclerview.widget.RecyclerView r2 = r1.getRecyclerView()
                r2.dispatchTouchEvent(r0)
                r0.recycle()
                goto L13
            L2a:
                r4.clear()
                return
            L2e:
                android.view.MotionEvent r4 = r3.f46736f
                if (r4 == 0) goto L43
                androidx.recyclerview.widget.RecyclerView r4 = r1.getRecyclerView()
                android.view.MotionEvent r0 = r3.f46736f
                r4.dispatchTouchEvent(r0)
                android.view.MotionEvent r4 = r3.f46736f
                r4.recycle()
                r4 = 0
                r3.f46736f = r4
            L43:
                return
        }
    }

    public ViewOnTouchListenerC3898c(com.apple.android.music.player.fragment.AbstractC3902e r3) {
            r2 = this;
            r2.<init>()
            r2.f46738h = r3
            android.content.Context r0 = r3.getContext()
            android.view.ViewConfiguration r0 = android.view.ViewConfiguration.get(r0)
            int r0 = r0.getScaledTouchSlop()
            r2.f46731a = r0
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            r2.f46732b = r0
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2.f46733c = r0
            android.view.GestureDetector r0 = new android.view.GestureDetector
            android.content.Context r3 = r3.getContext()
            com.apple.android.music.player.fragment.c$a r1 = new com.apple.android.music.player.fragment.c$a
            r1.<init>(r2)
            r0.<init>(r3, r1)
            r2.f46737g = r0
            return
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
            r7 = this;
            boolean r8 = r8.isClickable()
            r0 = 0
            if (r8 != 0) goto L8
            return r0
        L8:
            android.view.MotionEvent r8 = android.view.MotionEvent.obtain(r9)
            r7.f46736f = r8
            android.view.GestureDetector r8 = r7.f46737g
            r8.onTouchEvent(r9)
            r8 = 2
            int[] r1 = new int[r8]
            com.apple.android.music.player.fragment.e r2 = r7.f46738h
            android.view.View r3 = r2.T1()
            r3.getLocationOnScreen(r1)
            r3 = 1
            r4 = r1[r3]
            androidx.recyclerview.widget.RecyclerView r5 = r2.getRecyclerView()
            r5.getLocationOnScreen(r1)
            r1 = r1[r3]
            android.view.MotionEvent r5 = r7.f46736f
            int r4 = r4 - r1
            float r1 = (float) r4
            r4 = 0
            r5.offsetLocation(r4, r1)
            int r1 = r9.getAction()
            java.util.LinkedList r4 = r7.f46732b
            r5 = 0
            if (r1 == 0) goto Ldc
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 == r3) goto Lae
            if (r1 == r8) goto L43
            goto Lad
        L43:
            boolean r8 = r7.f46734d
            if (r8 != 0) goto L70
            float r8 = r7.f46733c
            int r8 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r8 == 0) goto L63
            float r8 = r9.getY()
            float r9 = r7.f46733c
            float r8 = r8 - r9
            float r8 = java.lang.Math.abs(r8)
            int r9 = r7.f46731a
            float r9 = (float) r9
            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r8 <= 0) goto L60
            r0 = r3
        L60:
            r7.f46734d = r0
            goto L69
        L63:
            float r8 = r9.getY()
            r7.f46733c = r8
        L69:
            android.view.MotionEvent r8 = r7.f46736f
            r4.add(r8)
            r7.f46736f = r5
        L70:
            boolean r8 = r7.f46734d
            if (r8 == 0) goto Lad
            boolean r8 = r4.isEmpty()
            if (r8 != 0) goto L99
            java.util.Iterator r7 = r4.iterator()
        L7e:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L95
            java.lang.Object r8 = r7.next()
            android.view.MotionEvent r8 = (android.view.MotionEvent) r8
            androidx.recyclerview.widget.RecyclerView r9 = r2.getRecyclerView()
            r9.dispatchTouchEvent(r8)
            r8.recycle()
            goto L7e
        L95:
            r4.clear()
            return r3
        L99:
            android.view.MotionEvent r8 = r7.f46736f
            if (r8 == 0) goto Lad
            androidx.recyclerview.widget.RecyclerView r8 = r2.getRecyclerView()
            android.view.MotionEvent r9 = r7.f46736f
            r8.dispatchTouchEvent(r9)
            android.view.MotionEvent r8 = r7.f46736f
            r8.recycle()
            r7.f46736f = r5
        Lad:
            return r3
        Lae:
            r4.clear()
            r7.f46733c = r6
            boolean r8 = r7.f46734d
            if (r8 != 0) goto Lc3
            boolean r8 = r7.f46735e
            if (r8 != 0) goto Lc3
            android.view.View r8 = r2.T1()
            r8.performClick()
            goto Ld7
        Lc3:
            android.view.MotionEvent r8 = r7.f46736f
            if (r8 == 0) goto Ld7
            androidx.recyclerview.widget.RecyclerView r8 = r2.getRecyclerView()
            android.view.MotionEvent r9 = r7.f46736f
            r8.dispatchTouchEvent(r9)
            android.view.MotionEvent r8 = r7.f46736f
            r8.recycle()
            r7.f46736f = r5
        Ld7:
            r7.f46734d = r0
            r7.f46735e = r0
            return r3
        Ldc:
            r7.f46734d = r0
            r7.f46735e = r0
            r4.clear()
            float r8 = r9.getY()
            r7.f46733c = r8
            android.view.MotionEvent r8 = r7.f46736f
            r4.add(r8)
            r7.f46736f = r5
            return r3
    }
}
