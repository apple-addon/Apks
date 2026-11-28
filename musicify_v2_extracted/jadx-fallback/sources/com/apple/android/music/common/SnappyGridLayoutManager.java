package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@java.lang.Deprecated
public class SnappyGridLayoutManager extends androidx.recyclerview.widget.RecyclerView.n {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ int f40653Y = 0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f40654M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f40655Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f40656T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f40657U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f40658V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public java.lang.Integer f40659W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public com.apple.android.music.common.x0 f40660X;

    static {
            r0 = 4605200834963974390(0x3fe8f5c28f5c28f6, double:0.78)
            java.lang.Math.log(r0)
            r0 = 4606281698874543309(0x3feccccccccccccd, double:0.9)
            java.lang.Math.log(r0)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final androidx.recyclerview.widget.RecyclerView.o F() {
            r2 = this;
            androidx.recyclerview.widget.RecyclerView$o r2 = new androidx.recyclerview.widget.RecyclerView$o
            r0 = -1
            r1 = -2
            r2.<init>(r0, r1)
            return r2
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int G0(int r9, androidx.recyclerview.widget.RecyclerView.u r10, androidx.recyclerview.widget.RecyclerView.z r11) {
            r8 = this;
            int r0 = r8.J()
            r1 = 0
            if (r0 != 0) goto L8
            goto L65
        L8:
            int r0 = r8.f40656T
            r2 = 1
            if (r0 != 0) goto Lf
            r3 = r2
            goto L10
        Lf:
            r3 = r1
        L10:
            int r4 = r1 / r1
            int r4 = r4 + r0
            int r0 = r8.T()
            if (r4 < r0) goto L1b
            r0 = r2
            goto L1c
        L1b:
            r0 = r1
        L1c:
            if (r3 == 0) goto L21
            if (r0 == 0) goto L21
            goto L65
        L21:
            r4 = r3 ^ 1
            if (r0 == 0) goto L2b
            int r5 = r8.J()
            int r5 = r5 - r2
            goto L31
        L2b:
            int r2 = r8.J()
            int r5 = r2 + (-2)
        L31:
            android.view.View r2 = r8.I(r5)
            android.view.View r4 = r8.I(r4)
            int r5 = -r9
            if (r9 <= 0) goto L56
            if (r0 == 0) goto L63
            if (r2 == 0) goto L63
            int r6 = r8.f33249H
            int r7 = r8.getPaddingRight()
            int r6 = r6 - r7
            int r7 = r8.getPaddingLeft()
            int r6 = r6 - r7
            int r2 = androidx.recyclerview.widget.RecyclerView.n.R(r2)
            int r6 = r6 - r2
            int r5 = java.lang.Math.max(r5, r6)
            goto L63
        L56:
            if (r3 == 0) goto L63
            if (r4 == 0) goto L63
            int r2 = androidx.recyclerview.widget.RecyclerView.n.O(r4)
            int r2 = -r2
            int r5 = java.lang.Math.min(r5, r2)
        L63:
            if (r5 != 0) goto L66
        L65:
            return r1
        L66:
            r8.d0(r5)
            r1 = 1008981770(0x3c23d70a, float:0.01)
            if (r9 < 0) goto L83
            if (r0 != 0) goto L96
            if (r4 == 0) goto L96
            int r9 = androidx.recyclerview.widget.RecyclerView.n.O(r4)
            int r0 = r8.f40654M
            float r0 = (float) r0
            float r0 = r0 * r1
            int r0 = (int) r0
            int r0 = -r0
            if (r9 >= r0) goto L96
            r9 = -2
            r8.U0(r9, r10, r11)
            goto L96
        L83:
            if (r3 != 0) goto L96
            if (r4 == 0) goto L96
            int r9 = androidx.recyclerview.widget.RecyclerView.n.O(r4)
            int r0 = r8.f40654M
            float r0 = (float) r0
            float r0 = r0 * r1
            int r0 = (int) r0
            if (r9 <= r0) goto L96
            r9 = -1
            r8.U0(r9, r10, r11)
        L96:
            int r8 = -r5
            return r8
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void R0(androidx.recyclerview.widget.RecyclerView r2, int r3) {
            r1 = this;
            if (r3 >= 0) goto L3
            return
        L3:
            android.view.View r2 = r1.E(r3)
            r2.getClass()
            android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$o r0 = (androidx.recyclerview.widget.RecyclerView.o) r0
            androidx.recyclerview.widget.RecyclerView.n.O(r2)
            int r0 = r0.leftMargin
            androidx.recyclerview.widget.RecyclerView.n.R(r2)
            r1.getPaddingLeft()
            r1.getPaddingRight()
            if (r3 == 0) goto L24
            int r1 = r1.T()
        L24:
            r1 = 0
            throw r1
    }

    public final void U0(int r8, androidx.recyclerview.widget.RecyclerView.u r9, androidx.recyclerview.widget.RecyclerView.z r10) {
            r7 = this;
            r0 = 0
            r1 = -3
            r2 = 1
            if (r8 == r1) goto L55
            r1 = -2
            if (r8 == r1) goto L37
            r1 = -1
            if (r8 == r1) goto Le
            r8 = r0
            goto L83
        Le:
            int r8 = r7.f40656T
            int r8 = r8 - r2
            r7.f40656T = r8
            if (r8 <= 0) goto L1a
            int r1 = r7.f40655Q
            int r1 = r1 - r2
            r7.f40655Q = r1
        L1a:
            int r1 = r0 / r0
            int r1 = r1 + r8
            int r8 = r7.T()
            if (r1 >= r8) goto L24
            goto L25
        L24:
            r2 = r0
        L25:
            android.view.View r8 = r7.I(r0)
            int r8 = r8.getLeft()
            int r1 = r7.f40656T
            if (r1 != 0) goto L33
            r1 = r0
            goto L35
        L33:
            int r1 = r7.f40654M
        L35:
            int r8 = r8 - r1
            goto L83
        L37:
            int r8 = r7.f40656T
            if (r8 <= 0) goto L40
            int r1 = r7.f40655Q
            int r1 = r1 + r2
            r7.f40655Q = r1
        L40:
            int r8 = r8 + r2
            r7.f40656T = r8
            int r8 = r7.f40655Q
            if (r8 == 0) goto L49
            r8 = r2
            goto L4a
        L49:
            r8 = r0
        L4a:
            android.view.View r1 = r7.I(r2)
            int r1 = r1.getLeft()
            r2 = r8
            r8 = r1
            goto L83
        L55:
            int r8 = r7.f40656T
            if (r8 != 0) goto L5b
        L59:
            r8 = r0
            goto L6f
        L5b:
            android.view.View r8 = r7.I(r0)
            java.lang.Integer r1 = r7.f40659W
            if (r1 == 0) goto L68
            int r8 = r1.intValue()
            goto L6f
        L68:
            if (r8 != 0) goto L6b
            goto L59
        L6b:
            int r8 = r8.getLeft()
        L6f:
            int r1 = r7.f40656T
            if (r1 != 0) goto L74
            goto L83
        L74:
            android.view.View r1 = r7.I(r0)
            java.lang.Integer r3 = r7.f40659W
            if (r3 == 0) goto L7d
            goto L83
        L7d:
            if (r1 != 0) goto L80
            goto L83
        L80:
            r1.getRight()
        L83:
            r1 = 0
            r7.f40659W = r1
            if (r2 == 0) goto L102
            boolean r2 = r7.f40658V
            if (r2 == 0) goto L91
            r9.b()
            r7.f40658V = r0
        L91:
            r7.D(r9)
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 2
            r2.<init>(r3)
            int r3 = r7.f40655Q
            int r10 = r10.b()
            if (r3 >= r10) goto Lbe
            if (r3 >= 0) goto La5
            goto Lbe
        La5:
            android.view.View r8 = r9.e(r3)
            r7.m(r8)
            int r9 = r7.f40654M
            r10 = 1073741824(0x40000000, float:2.0)
            int r9 = android.view.View.MeasureSpec.makeMeasureSpec(r9, r10)
            int r7 = r7.f40654M
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r0)
            r8.measure(r9, r7)
            throw r1
        Lbe:
            java.util.Iterator r9 = r2.iterator()
        Lc2:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L102
            java.lang.Object r10 = r9.next()
            android.view.View r10 = (android.view.View) r10
            r1 = 2131363588(0x7f0a0704, float:1.834699E38)
            android.view.View r1 = r10.findViewById(r1)
            if (r1 == 0) goto Lde
            int r1 = r1.getMeasuredHeight()
            int r1 = 0 - r1
            goto Ldf
        Lde:
            r1 = r0
        Ldf:
            int r2 = r7.f40654M
            int r2 = r2 + r8
            int r3 = r10.getMeasuredHeight()
            int r3 = r3 + r1
            android.view.ViewGroup$LayoutParams r4 = r10.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$o r4 = (androidx.recyclerview.widget.RecyclerView.o) r4
            android.graphics.Rect r4 = r4.f33270b
            int r5 = r4.left
            int r5 = r5 + r8
            int r6 = r4.top
            int r1 = r1 + r6
            int r6 = r4.right
            int r2 = r2 - r6
            int r4 = r4.bottom
            int r3 = r3 - r4
            r10.layout(r5, r1, r2, r3)
            int r10 = r7.f40654M
            int r8 = r8 + r10
            goto Lc2
        L102:
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void g0(androidx.recyclerview.widget.RecyclerView r1) {
            r0 = this;
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void q0(int r2, int r3) {
            r1 = this;
            int r2 = r1.f40656T
            int r3 = r1.T()
            r0 = 1
            int r3 = r3 - r0
            if (r2 > r3) goto L18
            int r2 = r1.f40655Q
            if (r2 <= 0) goto L11
            int r2 = r2 - r0
            r1.f40655Q = r2
        L11:
            int r2 = r1.f40656T
            if (r2 <= 0) goto L18
            int r2 = r2 - r0
            r1.f40656T = r2
        L18:
            r1.f40658V = r0
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean r() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void t0(androidx.recyclerview.widget.RecyclerView.u r4, androidx.recyclerview.widget.RecyclerView.z r5) {
            r3 = this;
            com.apple.android.music.common.x0 r0 = r3.f40660X
            if (r0 == 0) goto Lc
            int r0 = r0.f42694a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3.f40659W = r0
        Lc:
            int r0 = r3.T()
            if (r0 != 0) goto L16
            r3.D(r4)
            return
        L16:
            int r0 = r3.J()
            if (r0 != 0) goto L21
            boolean r0 = r5.f33309g
            if (r0 == 0) goto L21
            return
        L21:
            int r0 = r3.f40654M
            if (r0 == 0) goto L2a
            r0 = -3
            r3.U0(r0, r4, r5)
            return
        L2a:
            r5 = 0
            android.view.View r0 = r4.e(r5)
            float r1 = (float) r5
            float r2 = r1 / r1
            float r2 = r2 - r1
            int r1 = (int) r2
            r3.f40654M = r1
            r2 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r2)
            int r2 = r3.f40654M
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r5)
            r0.measure(r1, r2)
            androidx.recyclerview.widget.RecyclerView.n.P(r0)
            r3.D(r4)
            r4.b()
            r3.f40655Q = r5
            r3.f40656T = r5
            r3 = 0
            throw r3
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void u0(androidx.recyclerview.widget.RecyclerView.z r1) {
            r0 = this;
            r1 = 0
            r0.f40660X = r1
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void v0(android.os.Parcelable r2) {
            r1 = this;
            boolean r0 = r2 instanceof android.os.Bundle
            if (r0 != 0) goto L5
            return
        L5:
            android.os.Bundle r2 = (android.os.Bundle) r2
            java.lang.String r0 = "FIRST_COMPLETELY_VISIBLE_POS"
            int r0 = r2.getInt(r0)
            r1.f40656T = r0
            java.lang.String r0 = "FIRST_VISIBLE_POS"
            int r0 = r2.getInt(r0)
            r1.f40655Q = r0
            java.lang.String r0 = "START_TOWARDS_END"
            boolean r0 = r2.getBoolean(r0)
            r1.f40657U = r0
            java.lang.String r0 = "INVALIDATE_CACHE_VIEWS"
            boolean r0 = r2.getBoolean(r0)
            r1.f40658V = r0
            java.lang.String r0 = "PENDING_STATE"
            java.io.Serializable r2 = r2.getSerializable(r0)
            com.apple.android.music.common.x0 r2 = (com.apple.android.music.common.x0) r2
            r1.f40660X = r2
            r1.F0()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final android.os.Parcelable w0() {
            r4 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "FIRST_COMPLETELY_VISIBLE_POS"
            int r2 = r4.f40656T
            r0.putInt(r1, r2)
            java.lang.String r1 = "FIRST_VISIBLE_POS"
            int r2 = r4.f40655Q
            r0.putInt(r1, r2)
            java.lang.String r1 = "START_TOWARDS_END"
            boolean r2 = r4.f40657U
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "INVALIDATE_CACHE_VIEWS"
            boolean r2 = r4.f40658V
            r0.putBoolean(r1, r2)
            com.apple.android.music.common.x0 r1 = new com.apple.android.music.common.x0
            r1.<init>()
            int r2 = r4.f40656T
            r3 = 0
            if (r2 != 0) goto L2c
            goto L40
        L2c:
            android.view.View r2 = r4.I(r3)
            java.lang.Integer r4 = r4.f40659W
            if (r4 == 0) goto L39
            int r3 = r4.intValue()
            goto L40
        L39:
            if (r2 != 0) goto L3c
            goto L40
        L3c:
            int r3 = r2.getLeft()
        L40:
            r1.f42694a = r3
            java.lang.String r4 = "PENDING_STATE"
            r0.putSerializable(r4, r1)
            return r0
    }
}
