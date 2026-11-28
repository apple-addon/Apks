package p054c8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class g extends androidx.recyclerview.widget.u {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.recyclerview.widget.y f36626f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.recyclerview.widget.x f36627g;

    @Override // androidx.recyclerview.widget.u, androidx.recyclerview.widget.G
    public final int g(androidx.recyclerview.widget.RecyclerView.n r10, int r11, int r12) {
            r9 = this;
            boolean r0 = r10 instanceof androidx.recyclerview.widget.RecyclerView.y.b
            r1 = -1
            if (r0 != 0) goto L7
            goto L94
        L7:
            int r2 = r10.T()
            if (r2 != 0) goto Lf
            goto L94
        Lf:
            android.view.View r3 = r9.f(r10)
            if (r3 != 0) goto L17
            goto L94
        L17:
            int r3 = androidx.recyclerview.widget.RecyclerView.n.V(r3)
            if (r3 != r1) goto L1f
            goto L94
        L1f:
            r4 = 0
            if (r0 == 0) goto L26
            r0 = r10
            androidx.recyclerview.widget.RecyclerView$y$b r0 = (androidx.recyclerview.widget.RecyclerView.y.b) r0
            goto L27
        L26:
            r0 = r4
        L27:
            if (r0 == 0) goto L94
            int r5 = r2 + (-1)
            android.graphics.PointF r0 = r0.a(r5)
            if (r0 != 0) goto L33
            goto L94
        L33:
            boolean r6 = r10.r()
            r7 = 0
            r8 = 0
            if (r6 == 0) goto L4b
            androidx.recyclerview.widget.z r6 = r9.n(r10)
            int r11 = r9.m(r10, r6, r11, r8)
            float r6 = r0.x
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 >= 0) goto L4c
            int r11 = -r11
            goto L4c
        L4b:
            r11 = r8
        L4c:
            boolean r6 = r10.s()
            if (r6 == 0) goto L72
            androidx.recyclerview.widget.y r6 = r9.f36626f
            if (r6 == 0) goto L5a
            androidx.recyclerview.widget.RecyclerView$n r6 = r6.f33603a
            if (r6 == r10) goto L61
        L5a:
            androidx.recyclerview.widget.y r6 = new androidx.recyclerview.widget.y
            r6.<init>(r10)
            r9.f36626f = r6
        L61:
            androidx.recyclerview.widget.y r6 = r9.f36626f
            kotlin.jvm.internal.l.d(r6)
            int r9 = r9.m(r10, r6, r8, r12)
            float r12 = r0.y
            int r12 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            if (r12 >= 0) goto L73
            int r9 = -r9
            goto L73
        L72:
            r9 = r8
        L73:
            boolean r12 = r10.s()
            if (r12 == 0) goto L7a
            r11 = r9
        L7a:
            if (r11 != 0) goto L7d
            goto L94
        L7d:
            boolean r9 = r10 instanceof androidx.recyclerview.widget.GridLayoutManager
            if (r9 == 0) goto L84
            r4 = r10
            androidx.recyclerview.widget.GridLayoutManager r4 = (androidx.recyclerview.widget.GridLayoutManager) r4
        L84:
            if (r4 == 0) goto L89
            int r9 = r4.f33058i0
            goto L8a
        L89:
            r9 = 1
        L8a:
            int r11 = r11 * r9
            int r11 = r11 + r3
            if (r11 >= 0) goto L8f
            goto L90
        L8f:
            r8 = r11
        L90:
            if (r8 < r2) goto L93
            return r5
        L93:
            return r8
        L94:
            return r1
    }

    public final int m(androidx.recyclerview.widget.RecyclerView.n r12, androidx.recyclerview.widget.z r13, int r14, int r15) {
            r11 = this;
            int[] r11 = r11.d(r14, r15)
            int r14 = r12.J()
            r15 = 1
            r0 = 0
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r14 != 0) goto L10
            goto L86
        L10:
            r2 = 0
            r3 = 2147483647(0x7fffffff, float:NaN)
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r0
            r6 = r2
            r7 = r6
        L19:
            if (r5 >= r14) goto L33
            android.view.View r8 = r12.I(r5)
            if (r8 == 0) goto L30
            int r9 = androidx.recyclerview.widget.RecyclerView.n.V(r8)
            r10 = -1
            if (r9 == r10) goto L30
            if (r9 >= r3) goto L2c
            r6 = r8
            r3 = r9
        L2c:
            if (r9 <= r4) goto L30
            r7 = r8
            r4 = r9
        L30:
            int r5 = r5 + 1
            goto L19
        L33:
            if (r6 == 0) goto L86
            if (r7 != 0) goto L38
            goto L86
        L38:
            int r14 = r13.e(r6)
            int r5 = r13.e(r7)
            int r14 = java.lang.Math.min(r14, r5)
            int r5 = r13.b(r6)
            int r13 = r13.b(r7)
            int r13 = java.lang.Math.max(r5, r13)
            int r13 = r13 - r14
            if (r13 != 0) goto L54
            goto L86
        L54:
            boolean r14 = r12 instanceof androidx.recyclerview.widget.GridLayoutManager
            if (r14 == 0) goto L5c
            r5 = r12
            androidx.recyclerview.widget.GridLayoutManager r5 = (androidx.recyclerview.widget.GridLayoutManager) r5
            goto L5d
        L5c:
            r5 = r2
        L5d:
            if (r5 == 0) goto L6c
            androidx.recyclerview.widget.GridLayoutManager$c r5 = r5.f33063n0
            if (r5 == 0) goto L6c
            r6 = r12
            androidx.recyclerview.widget.GridLayoutManager r6 = (androidx.recyclerview.widget.GridLayoutManager) r6
            int r6 = r6.f33058i0
            int r4 = r5.d(r4, r6)
        L6c:
            if (r14 == 0) goto L71
            r2 = r12
            androidx.recyclerview.widget.GridLayoutManager r2 = (androidx.recyclerview.widget.GridLayoutManager) r2
        L71:
            if (r2 == 0) goto L7f
            androidx.recyclerview.widget.GridLayoutManager$c r14 = r2.f33063n0
            if (r14 == 0) goto L7f
            androidx.recyclerview.widget.GridLayoutManager r12 = (androidx.recyclerview.widget.GridLayoutManager) r12
            int r12 = r12.f33058i0
            int r3 = r14.d(r3, r12)
        L7f:
            float r12 = (float) r13
            float r12 = r12 * r1
            int r4 = r4 - r3
            int r4 = r4 + r15
            float r13 = (float) r4
            float r1 = r12 / r13
        L86:
            r12 = 0
            int r12 = (r1 > r12 ? 1 : (r1 == r12 ? 0 : -1))
            if (r12 > 0) goto L8c
            return r0
        L8c:
            r12 = r11[r0]
            int r12 = java.lang.Math.abs(r12)
            r13 = r11[r15]
            int r13 = java.lang.Math.abs(r13)
            if (r12 <= r13) goto L9d
            r11 = r11[r0]
            goto L9f
        L9d:
            r11 = r11[r15]
        L9f:
            float r11 = (float) r11
            float r11 = r11 / r1
            int r11 = java.lang.Math.round(r11)
            return r11
    }

    public final androidx.recyclerview.widget.z n(androidx.recyclerview.widget.RecyclerView.n r2) {
            r1 = this;
            androidx.recyclerview.widget.x r0 = r1.f36627g
            if (r0 == 0) goto L8
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.f33603a
            if (r0 == r2) goto Lf
        L8:
            androidx.recyclerview.widget.x r0 = new androidx.recyclerview.widget.x
            r0.<init>(r2)
            r1.f36627g = r0
        Lf:
            androidx.recyclerview.widget.x r1 = r1.f36627g
            kotlin.jvm.internal.l.d(r1)
            return r1
    }
}
