package androidx.recyclerview.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.RecyclerView f33046a;

    public C(androidx.recyclerview.widget.RecyclerView r1) {
            r0 = this;
            r0.<init>()
            r0.f33046a = r1
            return
    }

    public final void a(androidx.recyclerview.widget.C2957a.C0398a r3) {
            r2 = this;
            int r0 = r3.f33378a
            androidx.recyclerview.widget.RecyclerView r2 = r2.f33046a
            r1 = 1
            if (r0 == r1) goto L30
            r1 = 2
            if (r0 == r1) goto L26
            r1 = 4
            if (r0 == r1) goto L1c
            r1 = 8
            if (r0 == r1) goto L12
            return
        L12:
            androidx.recyclerview.widget.RecyclerView$n r2 = r2.f33139H
            int r0 = r3.f33379b
            int r3 = r3.f33381d
            r2.p0(r0, r3)
            return
        L1c:
            androidx.recyclerview.widget.RecyclerView$n r0 = r2.f33139H
            int r1 = r3.f33379b
            int r3 = r3.f33381d
            r0.s0(r2, r1, r3)
            return
        L26:
            androidx.recyclerview.widget.RecyclerView$n r2 = r2.f33139H
            int r0 = r3.f33379b
            int r3 = r3.f33381d
            r2.q0(r0, r3)
            return
        L30:
            androidx.recyclerview.widget.RecyclerView$n r2 = r2.f33139H
            int r0 = r3.f33379b
            int r3 = r3.f33381d
            r2.n0(r0, r3)
            return
    }

    public final androidx.recyclerview.widget.RecyclerView.D b(int r7) {
            r6 = this;
            androidx.recyclerview.widget.RecyclerView r6 = r6.f33046a
            androidx.recyclerview.widget.f r0 = r6.f33179f
            int r0 = r0.h()
            r1 = 0
            r2 = 0
            r3 = r1
        Lb:
            if (r2 >= r0) goto L37
            androidx.recyclerview.widget.f r4 = r6.f33179f
            android.view.View r4 = r4.g(r2)
            androidx.recyclerview.widget.RecyclerView$D r4 = androidx.recyclerview.widget.RecyclerView.O(r4)
            if (r4 == 0) goto L34
            boolean r5 = r4.j()
            if (r5 != 0) goto L34
            int r5 = r4.f33217c
            if (r5 == r7) goto L24
            goto L34
        L24:
            androidx.recyclerview.widget.f r3 = r6.f33179f
            java.util.ArrayList r3 = r3.f33406c
            android.view.View r5 = r4.f33215a
            boolean r3 = r3.contains(r5)
            if (r3 == 0) goto L32
            r3 = r4
            goto L34
        L32:
            r3 = r4
            goto L37
        L34:
            int r2 = r2 + 1
            goto Lb
        L37:
            if (r3 != 0) goto L3a
            goto L46
        L3a:
            androidx.recyclerview.widget.f r6 = r6.f33179f
            java.util.ArrayList r6 = r6.f33406c
            android.view.View r7 = r3.f33215a
            boolean r6 = r6.contains(r7)
            if (r6 == 0) goto L47
        L46:
            return r1
        L47:
            return r3
    }

    public final void c(int r8, int r9, java.lang.Object r10) {
            r7 = this;
            androidx.recyclerview.widget.RecyclerView r7 = r7.f33046a
            androidx.recyclerview.widget.f r0 = r7.f33179f
            int r0 = r0.h()
            int r9 = r9 + r8
            r1 = 0
        La:
            r2 = 1
            r3 = 2
            if (r1 >= r0) goto L58
            androidx.recyclerview.widget.f r4 = r7.f33179f
            android.view.View r4 = r4.g(r1)
            androidx.recyclerview.widget.RecyclerView$D r5 = androidx.recyclerview.widget.RecyclerView.O(r4)
            if (r5 == 0) goto L55
            boolean r6 = r5.q()
            if (r6 == 0) goto L21
            goto L55
        L21:
            int r6 = r5.f33217c
            if (r6 < r8) goto L55
            if (r6 >= r9) goto L55
            r5.a(r3)
            r3 = 1024(0x400, float:1.435E-42)
            if (r10 != 0) goto L32
            r5.a(r3)
            goto L4d
        L32:
            int r6 = r5.f33224j
            r3 = r3 & r6
            if (r3 != 0) goto L4d
            java.util.ArrayList r3 = r5.f33225k
            if (r3 != 0) goto L48
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r5.f33225k = r3
            java.util.List r3 = java.util.Collections.unmodifiableList(r3)
            r5.l = r3
        L48:
            java.util.ArrayList r3 = r5.f33225k
            r3.add(r10)
        L4d:
            android.view.ViewGroup$LayoutParams r3 = r4.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$o r3 = (androidx.recyclerview.widget.RecyclerView.o) r3
            r3.f33271c = r2
        L55:
            int r1 = r1 + 1
            goto La
        L58:
            androidx.recyclerview.widget.RecyclerView$u r10 = r7.f33172c
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r10.f33282c
            int r1 = r0.size()
            int r1 = r1 - r2
        L61:
            if (r1 < 0) goto L7b
            java.lang.Object r4 = r0.get(r1)
            androidx.recyclerview.widget.RecyclerView$D r4 = (androidx.recyclerview.widget.RecyclerView.D) r4
            if (r4 != 0) goto L6c
            goto L78
        L6c:
            int r5 = r4.f33217c
            if (r5 < r8) goto L78
            if (r5 >= r9) goto L78
            r4.a(r3)
            r10.i(r1)
        L78:
            int r1 = r1 + (-1)
            goto L61
        L7b:
            r7.f33149O0 = r2
            return
    }

    public final void d(int r8, int r9) {
            r7 = this;
            androidx.recyclerview.widget.RecyclerView r7 = r7.f33046a
            androidx.recyclerview.widget.f r0 = r7.f33179f
            int r0 = r0.h()
            r1 = 0
            r2 = r1
        La:
            r3 = 1
            if (r2 >= r0) goto L2d
            androidx.recyclerview.widget.f r4 = r7.f33179f
            android.view.View r4 = r4.g(r2)
            androidx.recyclerview.widget.RecyclerView$D r4 = androidx.recyclerview.widget.RecyclerView.O(r4)
            if (r4 == 0) goto L2a
            boolean r5 = r4.q()
            if (r5 != 0) goto L2a
            int r5 = r4.f33217c
            if (r5 < r8) goto L2a
            r4.n(r9, r1)
            androidx.recyclerview.widget.RecyclerView$z r4 = r7.f33143K0
            r4.f33308f = r3
        L2a:
            int r2 = r2 + 1
            goto La
        L2d:
            androidx.recyclerview.widget.RecyclerView$u r0 = r7.f33172c
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r0.f33282c
            int r2 = r0.size()
            r4 = r1
        L36:
            if (r4 >= r2) goto L4a
            java.lang.Object r5 = r0.get(r4)
            androidx.recyclerview.widget.RecyclerView$D r5 = (androidx.recyclerview.widget.RecyclerView.D) r5
            if (r5 == 0) goto L47
            int r6 = r5.f33217c
            if (r6 < r8) goto L47
            r5.n(r9, r1)
        L47:
            int r4 = r4 + 1
            goto L36
        L4a:
            r7.requestLayout()
            r7.f33148N0 = r3
            return
    }

    public final void e(int r11, int r12) {
            r10 = this;
            androidx.recyclerview.widget.RecyclerView r10 = r10.f33046a
            androidx.recyclerview.widget.f r0 = r10.f33179f
            int r0 = r0.h()
            r1 = 1
            r2 = -1
            if (r11 >= r12) goto L10
            r3 = r11
            r4 = r12
            r5 = r2
            goto L13
        L10:
            r4 = r11
            r3 = r12
            r5 = r1
        L13:
            r6 = 0
            r7 = r6
        L15:
            if (r7 >= r0) goto L3c
            androidx.recyclerview.widget.f r8 = r10.f33179f
            android.view.View r8 = r8.g(r7)
            androidx.recyclerview.widget.RecyclerView$D r8 = androidx.recyclerview.widget.RecyclerView.O(r8)
            if (r8 == 0) goto L39
            int r9 = r8.f33217c
            if (r9 < r3) goto L39
            if (r9 <= r4) goto L2a
            goto L39
        L2a:
            if (r9 != r11) goto L32
            int r9 = r12 - r11
            r8.n(r9, r6)
            goto L35
        L32:
            r8.n(r5, r6)
        L35:
            androidx.recyclerview.widget.RecyclerView$z r8 = r10.f33143K0
            r8.f33308f = r1
        L39:
            int r7 = r7 + 1
            goto L15
        L3c:
            androidx.recyclerview.widget.RecyclerView$u r0 = r10.f33172c
            r0.getClass()
            if (r11 >= r12) goto L46
            r3 = r11
            r4 = r12
            goto L49
        L46:
            r4 = r11
            r3 = r12
            r2 = r1
        L49:
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r0.f33282c
            int r5 = r0.size()
            r7 = r6
        L50:
            if (r7 >= r5) goto L6f
            java.lang.Object r8 = r0.get(r7)
            androidx.recyclerview.widget.RecyclerView$D r8 = (androidx.recyclerview.widget.RecyclerView.D) r8
            if (r8 == 0) goto L6c
            int r9 = r8.f33217c
            if (r9 < r3) goto L6c
            if (r9 <= r4) goto L61
            goto L6c
        L61:
            if (r9 != r11) goto L69
            int r9 = r12 - r11
            r8.n(r9, r6)
            goto L6c
        L69:
            r8.n(r2, r6)
        L6c:
            int r7 = r7 + 1
            goto L50
        L6f:
            r10.requestLayout()
            r10.f33148N0 = r1
            return
    }
}
