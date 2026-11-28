package androidx.recyclerview.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class u extends androidx.recyclerview.widget.G {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.recyclerview.widget.y f33598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.recyclerview.widget.x f33599e;

    public static android.view.View j(androidx.recyclerview.widget.RecyclerView.n r8, androidx.recyclerview.widget.z r9) {
            int r0 = r8.J()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            int r2 = r9.k()
            int r3 = r9.l()
            int r3 = r3 / 2
            int r3 = r3 + r2
            r2 = 2147483647(0x7fffffff, float:NaN)
            r4 = 0
        L17:
            if (r4 >= r0) goto L34
            android.view.View r5 = r8.I(r4)
            int r6 = r9.e(r5)
            int r7 = r9.c(r5)
            int r7 = r7 / 2
            int r7 = r7 + r6
            int r7 = r7 - r3
            int r6 = java.lang.Math.abs(r7)
            if (r6 >= r2) goto L31
            r1 = r5
            r2 = r6
        L31:
            int r4 = r4 + 1
            goto L17
        L34:
            return r1
    }

    @Override // androidx.recyclerview.widget.G
    public int[] c(androidx.recyclerview.widget.RecyclerView.n r7, android.view.View r8) {
            r6 = this;
            r0 = 2
            int[] r1 = new int[r0]
            boolean r2 = r7.r()
            r3 = 0
            if (r2 == 0) goto L26
            androidx.recyclerview.widget.z r2 = r6.k(r7)
            int r4 = r2.e(r8)
            int r5 = r2.c(r8)
            int r5 = r5 / r0
            int r5 = r5 + r4
            int r4 = r2.k()
            int r2 = r2.l()
            int r2 = r2 / r0
            int r2 = r2 + r4
            int r5 = r5 - r2
            r1[r3] = r5
            goto L28
        L26:
            r1[r3] = r3
        L28:
            boolean r2 = r7.s()
            r4 = 1
            if (r2 == 0) goto L4b
            androidx.recyclerview.widget.z r6 = r6.l(r7)
            int r7 = r6.e(r8)
            int r8 = r6.c(r8)
            int r8 = r8 / r0
            int r8 = r8 + r7
            int r7 = r6.k()
            int r6 = r6.l()
            int r6 = r6 / r0
            int r6 = r6 + r7
            int r8 = r8 - r6
            r1[r4] = r8
            return r1
        L4b:
            r1[r4] = r3
            return r1
    }

    @Override // androidx.recyclerview.widget.G
    public android.view.View f(androidx.recyclerview.widget.RecyclerView.n r2) {
            r1 = this;
            boolean r0 = r2.s()
            if (r0 == 0) goto Lf
            androidx.recyclerview.widget.z r1 = r1.l(r2)
            android.view.View r1 = j(r2, r1)
            return r1
        Lf:
            boolean r0 = r2.r()
            if (r0 == 0) goto L1e
            androidx.recyclerview.widget.z r1 = r1.k(r2)
            android.view.View r1 = j(r2, r1)
            return r1
        L1e:
            r1 = 0
            return r1
    }

    @Override // androidx.recyclerview.widget.G
    public int g(androidx.recyclerview.widget.RecyclerView.n r9, int r10, int r11) {
            r8 = this;
            boolean r0 = r9 instanceof androidx.recyclerview.widget.RecyclerView.y.b
            r1 = -1
            if (r0 != 0) goto L6
            goto L60
        L6:
            int r0 = r9.T()
            if (r0 != 0) goto Ld
            goto L60
        Ld:
            android.view.View r2 = r8.f(r9)
            if (r2 != 0) goto L14
            goto L60
        L14:
            int r2 = androidx.recyclerview.widget.RecyclerView.n.V(r2)
            if (r2 != r1) goto L1b
            goto L60
        L1b:
            r3 = r9
            androidx.recyclerview.widget.RecyclerView$y$b r3 = (androidx.recyclerview.widget.RecyclerView.y.b) r3
            int r4 = r0 + (-1)
            android.graphics.PointF r3 = r3.a(r4)
            if (r3 != 0) goto L27
            goto L60
        L27:
            boolean r5 = r9.r()
            r6 = 0
            r7 = 0
            if (r5 == 0) goto L3f
            androidx.recyclerview.widget.z r5 = r8.k(r9)
            int r10 = r8.i(r9, r5, r10, r7)
            float r5 = r3.x
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 >= 0) goto L40
            int r10 = -r10
            goto L40
        L3f:
            r10 = r7
        L40:
            boolean r5 = r9.s()
            if (r5 == 0) goto L56
            androidx.recyclerview.widget.z r5 = r8.l(r9)
            int r8 = r8.i(r9, r5, r7, r11)
            float r11 = r3.y
            int r11 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r11 >= 0) goto L57
            int r8 = -r8
            goto L57
        L56:
            r8 = r7
        L57:
            boolean r9 = r9.s()
            if (r9 == 0) goto L5e
            r10 = r8
        L5e:
            if (r10 != 0) goto L61
        L60:
            return r1
        L61:
            int r2 = r2 + r10
            if (r2 >= 0) goto L65
            goto L66
        L65:
            r7 = r2
        L66:
            if (r7 < r0) goto L69
            return r4
        L69:
            return r7
    }

    public final int i(androidx.recyclerview.widget.RecyclerView.n r11, androidx.recyclerview.widget.z r12, int r13, int r14) {
            r10 = this;
            int[] r10 = r10.d(r13, r14)
            int r13 = r11.J()
            r14 = 1
            r0 = 0
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r13 != 0) goto Lf
            goto L5a
        Lf:
            r2 = 0
            r3 = 2147483647(0x7fffffff, float:NaN)
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r0
            r5 = r4
            r4 = r3
            r3 = r2
        L19:
            if (r6 >= r13) goto L32
            android.view.View r7 = r11.I(r6)
            int r8 = androidx.recyclerview.widget.RecyclerView.n.V(r7)
            r9 = -1
            if (r8 != r9) goto L27
            goto L2f
        L27:
            if (r8 >= r4) goto L2b
            r2 = r7
            r4 = r8
        L2b:
            if (r8 <= r5) goto L2f
            r3 = r7
            r5 = r8
        L2f:
            int r6 = r6 + 1
            goto L19
        L32:
            if (r2 == 0) goto L5a
            if (r3 != 0) goto L37
            goto L5a
        L37:
            int r11 = r12.e(r2)
            int r13 = r12.e(r3)
            int r11 = java.lang.Math.min(r11, r13)
            int r13 = r12.b(r2)
            int r12 = r12.b(r3)
            int r12 = java.lang.Math.max(r13, r12)
            int r12 = r12 - r11
            if (r12 != 0) goto L53
            goto L5a
        L53:
            float r11 = (float) r12
            float r11 = r11 * r1
            int r5 = r5 - r4
            int r5 = r5 + r14
            float r12 = (float) r5
            float r1 = r11 / r12
        L5a:
            r11 = 0
            int r11 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r11 > 0) goto L60
            return r0
        L60:
            r11 = r10[r0]
            int r11 = java.lang.Math.abs(r11)
            r12 = r10[r14]
            int r12 = java.lang.Math.abs(r12)
            if (r11 <= r12) goto L71
            r10 = r10[r0]
            goto L73
        L71:
            r10 = r10[r14]
        L73:
            float r10 = (float) r10
            float r10 = r10 / r1
            int r10 = java.lang.Math.round(r10)
            return r10
    }

    public final androidx.recyclerview.widget.z k(androidx.recyclerview.widget.RecyclerView.n r2) {
            r1 = this;
            androidx.recyclerview.widget.x r0 = r1.f33599e
            if (r0 == 0) goto L8
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.f33603a
            if (r0 == r2) goto Lf
        L8:
            androidx.recyclerview.widget.x r0 = new androidx.recyclerview.widget.x
            r0.<init>(r2)
            r1.f33599e = r0
        Lf:
            androidx.recyclerview.widget.x r1 = r1.f33599e
            return r1
    }

    public final androidx.recyclerview.widget.z l(androidx.recyclerview.widget.RecyclerView.n r2) {
            r1 = this;
            androidx.recyclerview.widget.y r0 = r1.f33598d
            if (r0 == 0) goto L8
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.f33603a
            if (r0 == r2) goto Lf
        L8:
            androidx.recyclerview.widget.y r0 = new androidx.recyclerview.widget.y
            r0.<init>(r2)
            r1.f33598d = r0
        Lf:
            androidx.recyclerview.widget.y r1 = r1.f33598d
            return r1
    }
}
