package p077d9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends androidx.recyclerview.widget.p.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p077d9.g f56678d;

    public e(p077d9.g r1) {
            r0 = this;
            r0.<init>()
            r0.f56678d = r1
            return
    }

    @Override // androidx.recyclerview.widget.p.d
    public final androidx.recyclerview.widget.RecyclerView.D b(androidx.recyclerview.widget.RecyclerView.D r11, java.util.ArrayList r12, int r13, int r14) {
            r10 = this;
            android.view.View r10 = r11.f33215a
            int r10 = r10.getWidth()
            int r10 = r10 + r13
            android.view.View r11 = r11.f33215a
            int r13 = r11.getHeight()
            int r13 = r13 + r14
            r11.getLeft()
            int r0 = r11.getTop()
            int r0 = r14 - r0
            int r1 = r12.size()
            r2 = 0
            r3 = -1
            r4 = 0
        L1e:
            if (r4 >= r1) goto L6b
            java.lang.Object r5 = r12.get(r4)
            androidx.recyclerview.widget.RecyclerView$D r5 = (androidx.recyclerview.widget.RecyclerView.D) r5
            android.view.View r6 = r5.f33215a
            int r6 = r6.getRight()
            int r6 = r6 - r10
            if (r6 == 0) goto L30
            goto L68
        L30:
            android.view.View r6 = r5.f33215a
            if (r0 >= 0) goto L4d
            int r7 = r6.getTop()
            int r7 = r7 - r14
            if (r7 <= 0) goto L4d
            int r8 = r6.getTop()
            int r9 = r11.getTop()
            if (r8 >= r9) goto L4d
            int r7 = java.lang.Math.abs(r7)
            if (r7 <= r3) goto L4d
            r2 = r5
            r3 = r7
        L4d:
            if (r0 <= 0) goto L68
            int r7 = r6.getBottom()
            int r7 = r7 - r13
            if (r7 >= 0) goto L68
            int r6 = r6.getBottom()
            int r8 = r11.getBottom()
            if (r6 <= r8) goto L68
            int r6 = java.lang.Math.abs(r7)
            if (r6 <= r3) goto L68
            r2 = r5
            r3 = r6
        L68:
            int r4 = r4 + 1
            goto L1e
        L6b:
            return r2
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void c(androidx.recyclerview.widget.RecyclerView r2, androidx.recyclerview.widget.RecyclerView.D r3) {
            r1 = this;
            super.c(r2, r3)
            r3.c()
            d9.g r1 = r1.f56678d
            d9.d r1 = (p077d9.d) r1
            java.util.BitSet r2 = r1.f56675u
            if (r2 == 0) goto L4e
            d9.h r2 = r1.f56674t
            if (r2 == 0) goto L4e
            r2.v0()
            java.util.BitSet r2 = r1.f56675u
            r3 = 0
            int r2 = r2.nextSetBit(r3)
        L1c:
            r3 = -1
            if (r2 == r3) goto L49
            androidx.recyclerview.widget.RecyclerView r3 = r1.f56676v
            boolean r3 = r3.T()
            if (r3 == 0) goto L3d
            android.os.Handler r3 = r1.w
            if (r3 != 0) goto L32
            android.os.Handler r3 = new android.os.Handler
            r3.<init>()
            r1.w = r3
        L32:
            android.os.Handler r3 = r1.w
            d9.b r0 = new d9.b
            r0.<init>(r1, r2)
            r3.post(r0)
            goto L40
        L3d:
            r1.h(r2)
        L40:
            java.util.BitSet r3 = r1.f56675u
            int r2 = r2 + 1
            int r2 = r3.nextSetBit(r2)
            goto L1c
        L49:
            java.util.BitSet r1 = r1.f56675u
            r1.clear()
        L4e:
            return
    }

    @Override // androidx.recyclerview.widget.p.d
    public final int g(androidx.recyclerview.widget.RecyclerView r1, androidx.recyclerview.widget.RecyclerView.D r2) {
            r0 = this;
            d9.g r0 = r0.f56678d
            d9.d r0 = (p077d9.d) r0
            d9.h r0 = r0.f56674t
            r1 = 0
            if (r0 == 0) goto Le
            r0.v0()
            r0 = 3
            goto Lf
        Le:
            r0 = r1
        Lf:
            int r0 = androidx.recyclerview.widget.p.d.n(r0, r1)
            return r0
    }

    @Override // androidx.recyclerview.widget.p.d
    public final int k(androidx.recyclerview.widget.RecyclerView r1, int r2, int r3, int r4, long r5) {
            r0 = this;
            float r0 = (float) r3
            float r0 = java.lang.Math.signum(r0)
            int r0 = (int) r0
            int r0 = r0 * 10
            return r0
    }

    @Override // androidx.recyclerview.widget.p.d
    public final boolean q(androidx.recyclerview.widget.RecyclerView r11, androidx.recyclerview.widget.RecyclerView.D r12, androidx.recyclerview.widget.RecyclerView.D r13) {
            r10 = this;
            int r11 = r12.c()
            int r12 = r13.c()
            d9.g r10 = r10.f56678d
            d9.d r10 = (p077d9.d) r10
            r13 = 1
            if (r12 <= 0) goto L9b
            f9.i r0 = r10.f56673s
            int r0 = r0.getItemCount()
            int r0 = r0 - r13
            if (r12 > r0) goto L9e
            f9.i r0 = r10.f56673s
            boolean r0 = r0.moveItemToIdx(r11, r12)
            if (r0 == 0) goto Lc2
            androidx.recyclerview.widget.RecyclerView$g r0 = r10.f33237a
            r0.c(r11, r12)
            java.util.BitSet r0 = r10.f56675u
            if (r0 != 0) goto L30
            java.util.BitSet r0 = new java.util.BitSet
            r0.<init>()
            r10.f56675u = r0
        L30:
            java.util.BitSet r0 = r10.f56675u
            r0.set(r12)
            androidx.recyclerview.widget.RecyclerView r0 = r10.f56676v
            android.content.Context r0 = r0.getContext()
            java.lang.String r1 = "accessibility"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.view.accessibility.AccessibilityManager r0 = (android.view.accessibility.AccessibilityManager) r0
            boolean r1 = r0.isEnabled()
            if (r1 == 0) goto Lc2
            r0.interrupt()
            android.view.accessibility.AccessibilityEvent r1 = android.view.accessibility.AccessibilityEvent.obtain()
            r2 = 16384(0x4000, float:2.2959E-41)
            r1.setEventType(r2)
            f9.i r2 = r10.f56673s
            com.apple.android.music.model.CollectionItemView r2 = r2.getItemAtIndex(r11)
            java.lang.String r2 = r2.getTitle()
            if (r11 >= r12) goto L6f
            androidx.recyclerview.widget.RecyclerView r10 = r10.f56676v
            android.content.Context r10 = r10.getContext()
            r11 = 2132017543(0x7f140187, float:1.9673367E38)
            java.lang.String r10 = r10.getString(r11)
            goto L7c
        L6f:
            androidx.recyclerview.widget.RecyclerView r10 = r10.f56676v
            android.content.Context r10 = r10.getContext()
            r11 = 2132017767(0x7f140267, float:1.9673822E38)
            java.lang.String r10 = r10.getString(r11)
        L7c:
            java.util.List r11 = r1.getText()
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r10)
            java.lang.String r10 = " "
            r12.append(r10)
            r12.append(r2)
            java.lang.String r10 = r12.toString()
            r11.add(r10)
            r0.sendAccessibilityEvent(r1)
            return r13
        L9b:
            r10.getClass()
        L9e:
            long r2 = android.os.SystemClock.uptimeMillis()
            android.graphics.Rect r11 = new android.graphics.Rect
            r11.<init>()
            r6 = 1
            r7 = 0
            r8 = 0
            r9 = 0
            r4 = r2
            android.view.MotionEvent r11 = android.view.MotionEvent.obtain(r2, r4, r6, r7, r8, r9)
            androidx.recyclerview.widget.RecyclerView r0 = r10.f56676v
            if (r0 == 0) goto Lc2
            r0.dispatchTouchEvent(r11)
            androidx.recyclerview.widget.RecyclerView r11 = r10.f56676v
            d9.a r0 = new d9.a
            r1 = 0
            r0.<init>(r12, r1, r10)
            r11.post(r0)
        Lc2:
            return r13
    }

    @Override // androidx.recyclerview.widget.p.d
    public final void t(androidx.recyclerview.widget.RecyclerView.D r1, int r2) {
            r0 = this;
            int r1 = r1.c()
            d9.g r0 = r0.f56678d
            d9.d r0 = (p077d9.d) r0
            f9.i r0 = r0.f56673s
            r0.removeItem(r1)
            return
    }
}
