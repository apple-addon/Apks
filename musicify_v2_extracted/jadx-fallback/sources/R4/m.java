package R4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O4.C1812w f16889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F7.C1131j f16890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public O4.H f16891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.os.Bundle f16892d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.os.Bundle[] f16893e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p042bi.C3148l<O4.C1808s> f16894f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Qj.y0 f16895g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Qj.l0 f16896h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Qj.y0 f16897i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.util.LinkedHashMap f16898j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.LinkedHashMap f16899k;
    public final java.util.LinkedHashMap l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final java.util.LinkedHashMap f16900m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public androidx.lifecycle.C f16901n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public androidx.navigation.NavControllerViewModel f16902o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final java.util.ArrayList f16903p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public androidx.lifecycle.AbstractC2922u.b f16904q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final R4.g f16905r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final O4.T f16906s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final java.util.LinkedHashMap f16907t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public p308oi.l<? super O4.C1808s, kotlin.Unit> f16908u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public R4.h f16909v;
    public final java.util.LinkedHashMap w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f16910x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final java.util.ArrayList f16911y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Qj.o0 f16912z;

    public m(O4.C1812w r3, F7.C1131j r4) {
            r2 = this;
            java.lang.String r0 = "navController"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            r2.f16889a = r3
            r2.f16890b = r4
            bi.l r3 = new bi.l
            r3.<init>()
            r2.f16894f = r3
            bi.x r3 = p042bi.x.f36258a
            Qj.y0 r4 = Qj.z0.a(r3)
            r2.f16895g = r4
            Qj.l0 r4 = com.apple.android.music.library3.Q0.f(r4)
            r2.f16896h = r4
            Qj.y0 r3 = Qj.z0.a(r3)
            r2.f16897i = r3
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            r2.f16898j = r3
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            r2.f16899k = r3
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            r2.l = r3
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            r2.f16900m = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.f16903p = r3
            androidx.lifecycle.u$b r3 = androidx.lifecycle.AbstractC2922u.b.INITIALIZED
            r2.f16904q = r3
            R4.g r3 = new R4.g
            r3.<init>(r2)
            r2.f16905r = r3
            O4.T r3 = new O4.T
            r3.<init>()
            r2.f16906s = r3
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            r2.f16907t = r3
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            r2.w = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.f16911y = r3
            Pj.a r3 = Pj.a.DROP_OLDEST
            r4 = 1
            r0 = 0
            r1 = 2
            Qj.o0 r3 = Qj.q0.b(r4, r0, r3, r1)
            r2.f16912z = r3
            return
    }

    public static O4.G d(int r2, O4.G r3, O4.G r4, boolean r5) {
            R4.o r0 = r3.f14633b
            int r0 = r0.f16919e
            if (r0 != r2) goto L19
            if (r4 == 0) goto L18
            boolean r0 = r3.equals(r4)
            if (r0 == 0) goto L19
            O4.H r0 = r3.f14634c
            O4.H r1 = r4.f14634c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L19
        L18:
            return r3
        L19:
            boolean r0 = r3 instanceof O4.H
            if (r0 == 0) goto L21
            r0 = r3
            O4.H r0 = (O4.H) r0
            goto L22
        L21:
            r0 = 0
        L22:
            if (r0 != 0) goto L29
            O4.H r0 = r3.f14634c
            kotlin.jvm.internal.l.d(r0)
        L29:
            R4.q r3 = r0.f14644g
            O4.G r2 = r3.b(r2, r0, r4, r5)
            return r2
    }

    public static /* synthetic */ void o(R4.m r2, O4.C1808s r3) {
            bi.l r0 = new bi.l
            r0.<init>()
            r1 = 0
            r2.n(r3, r1, r0)
            return
    }

    public final void a(O4.G r12, android.os.Bundle r13, O4.C1808s r14, java.util.List<O4.C1808s> r15) {
            r11 = this;
            O4.G r0 = r14.f14721b
            boolean r1 = r0 instanceof O4.InterfaceC1800j
            r2 = 1
            bi.l<O4.s> r3 = r11.f16894f
            if (r1 != 0) goto L2e
        L9:
            boolean r1 = r3.isEmpty()
            if (r1 != 0) goto L2e
            java.lang.Object r1 = r3.last()
            O4.s r1 = (O4.C1808s) r1
            O4.G r1 = r1.f14721b
            boolean r1 = r1 instanceof O4.InterfaceC1800j
            if (r1 == 0) goto L2e
            java.lang.Object r1 = r3.last()
            O4.s r1 = (O4.C1808s) r1
            O4.G r1 = r1.f14721b
            R4.o r1 = r1.f14633b
            int r1 = r1.f16919e
            r4 = 0
            boolean r1 = r11.m(r1, r2, r4)
            if (r1 != 0) goto L9
        L2e:
            bi.l r1 = new bi.l
            r1.<init>()
            boolean r4 = r12 instanceof O4.H
            O4.w r5 = r11.f16889a
            r6 = 0
            if (r4 == 0) goto L91
            r4 = r0
        L3b:
            kotlin.jvm.internal.l.d(r4)
            O4.H r4 = r4.f14634c
            if (r4 == 0) goto L8d
            int r7 = r15.size()
            java.util.ListIterator r7 = r15.listIterator(r7)
        L4a:
            boolean r8 = r7.hasPrevious()
            if (r8 == 0) goto L60
            java.lang.Object r8 = r7.previous()
            r9 = r8
            O4.s r9 = (O4.C1808s) r9
            O4.G r9 = r9.f14721b
            boolean r9 = kotlin.jvm.internal.l.c(r9, r4)
            if (r9 == 0) goto L4a
            goto L61
        L60:
            r8 = r6
        L61:
            O4.s r8 = (O4.C1808s) r8
            if (r8 != 0) goto L71
            R4.e r7 = r5.f14736c
            androidx.lifecycle.u$b r8 = r11.h()
            androidx.navigation.NavControllerViewModel r9 = r11.f16902o
            O4.s r8 = O4.C1808s.a.a(r7, r4, r13, r8, r9)
        L71:
            r1.addFirst(r8)
            boolean r7 = r3.isEmpty()
            if (r7 != 0) goto L8d
            java.lang.Object r7 = r3.last()
            O4.s r7 = (O4.C1808s) r7
            O4.G r7 = r7.f14721b
            if (r7 != r4) goto L8d
            java.lang.Object r7 = r3.last()
            O4.s r7 = (O4.C1808s) r7
            o(r11, r7)
        L8d:
            if (r4 == 0) goto L91
            if (r4 != r12) goto L3b
        L91:
            boolean r4 = r1.isEmpty()
            if (r4 == 0) goto L99
            r4 = r0
            goto La1
        L99:
            java.lang.Object r4 = r1.first()
            O4.s r4 = (O4.C1808s) r4
            O4.G r4 = r4.f14721b
        La1:
            if (r4 == 0) goto Lf3
            R4.o r7 = r4.f14633b
            int r7 = r7.f16919e
            O4.G r7 = r11.c(r7, r4)
            if (r7 == r4) goto Lf3
            O4.H r4 = r4.f14634c
            if (r4 == 0) goto La1
            if (r13 == 0) goto Lbb
            boolean r7 = r13.isEmpty()
            if (r7 != r2) goto Lbb
            r7 = r6
            goto Lbc
        Lbb:
            r7 = r13
        Lbc:
            int r8 = r15.size()
            java.util.ListIterator r8 = r15.listIterator(r8)
        Lc4:
            boolean r9 = r8.hasPrevious()
            if (r9 == 0) goto Lda
            java.lang.Object r9 = r8.previous()
            r10 = r9
            O4.s r10 = (O4.C1808s) r10
            O4.G r10 = r10.f14721b
            boolean r10 = kotlin.jvm.internal.l.c(r10, r4)
            if (r10 == 0) goto Lc4
            goto Ldb
        Lda:
            r9 = r6
        Ldb:
            O4.s r9 = (O4.C1808s) r9
            if (r9 != 0) goto Lef
            R4.e r8 = r5.f14736c
            android.os.Bundle r7 = r4.d(r7)
            androidx.lifecycle.u$b r9 = r11.h()
            androidx.navigation.NavControllerViewModel r10 = r11.f16902o
            O4.s r9 = O4.C1808s.a.a(r8, r4, r7, r9, r10)
        Lef:
            r1.addFirst(r9)
            goto La1
        Lf3:
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto Lfa
            goto L102
        Lfa:
            java.lang.Object r0 = r1.first()
            O4.s r0 = (O4.C1808s) r0
            O4.G r0 = r0.f14721b
        L102:
            boolean r2 = r3.isEmpty()
            if (r2 != 0) goto L13b
            java.lang.Object r2 = r3.last()
            O4.s r2 = (O4.C1808s) r2
            O4.G r2 = r2.f14721b
            boolean r2 = r2 instanceof O4.H
            if (r2 == 0) goto L13b
            java.lang.Object r2 = r3.last()
            O4.s r2 = (O4.C1808s) r2
            O4.G r2 = r2.f14721b
            java.lang.String r4 = "null cannot be cast to non-null type androidx.navigation.NavGraph"
            kotlin.jvm.internal.l.e(r2, r4)
            O4.H r2 = (O4.H) r2
            R4.q r2 = r2.f14644g
            F.c0<O4.G> r2 = r2.f16925b
            R4.o r4 = r0.f14633b
            int r4 = r4.f16919e
            java.lang.Object r2 = r2.e(r4)
            if (r2 != 0) goto L13b
            java.lang.Object r2 = r3.last()
            O4.s r2 = (O4.C1808s) r2
            o(r11, r2)
            goto L102
        L13b:
            java.lang.Object r0 = r3.q()
            O4.s r0 = (O4.C1808s) r0
            if (r0 != 0) goto L149
            java.lang.Object r0 = r1.q()
            O4.s r0 = (O4.C1808s) r0
        L149:
            if (r0 == 0) goto L14e
            O4.G r0 = r0.f14721b
            goto L14f
        L14e:
            r0 = r6
        L14f:
            O4.H r2 = r11.f16891c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 != 0) goto L19b
            int r0 = r15.size()
            java.util.ListIterator r15 = r15.listIterator(r0)
        L15f:
            boolean r0 = r15.hasPrevious()
            if (r0 == 0) goto L17a
            java.lang.Object r0 = r15.previous()
            r2 = r0
            O4.s r2 = (O4.C1808s) r2
            O4.G r2 = r2.f14721b
            O4.H r4 = r11.f16891c
            kotlin.jvm.internal.l.d(r4)
            boolean r2 = kotlin.jvm.internal.l.c(r2, r4)
            if (r2 == 0) goto L15f
            r6 = r0
        L17a:
            O4.s r6 = (O4.C1808s) r6
            if (r6 != 0) goto L198
            R4.e r15 = r5.f14736c
            O4.H r0 = r11.f16891c
            kotlin.jvm.internal.l.d(r0)
            O4.H r2 = r11.f16891c
            kotlin.jvm.internal.l.d(r2)
            android.os.Bundle r13 = r2.d(r13)
            androidx.lifecycle.u$b r2 = r11.h()
            androidx.navigation.NavControllerViewModel r4 = r11.f16902o
            O4.s r6 = O4.C1808s.a.a(r15, r0, r13, r2, r4)
        L198:
            r1.addFirst(r6)
        L19b:
            java.util.Iterator r13 = r1.iterator()
        L19f:
            boolean r15 = r13.hasNext()
            if (r15 == 0) goto L1dc
            java.lang.Object r15 = r13.next()
            O4.s r15 = (O4.C1808s) r15
            O4.G r0 = r15.f14721b
            java.lang.String r0 = r0.f14632a
            O4.T r2 = r11.f16906s
            O4.S r0 = r2.b(r0)
            java.util.LinkedHashMap r2 = r11.f16907t
            java.lang.Object r0 = r2.get(r0)
            if (r0 == 0) goto L1c3
            O4.w$a r0 = (O4.C1812w.a) r0
            r0.j(r15)
            goto L19f
        L1c3:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r13 = "NavigatorBackStack for "
            r11.<init>(r13)
            java.lang.String r12 = r12.f14632a
            java.lang.String r13 = " should already be created"
            java.lang.String r11 = J3.B.a(r11, r12, r13)
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r11 = r11.toString()
            r12.<init>(r11)
            throw r12
        L1dc:
            r3.addAll(r1)
            r3.addLast(r14)
            java.util.ArrayList r12 = p042bi.v.v0(r14, r1)
            java.util.Iterator r12 = r12.iterator()
        L1ea:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto L208
            java.lang.Object r13 = r12.next()
            O4.s r13 = (O4.C1808s) r13
            O4.G r14 = r13.f14721b
            O4.H r14 = r14.f14634c
            if (r14 == 0) goto L1ea
            R4.o r14 = r14.f14633b
            int r14 = r14.f16919e
            O4.s r14 = r11.e(r14)
            r11.j(r13, r14)
            goto L1ea
        L208:
            return
    }

    public final boolean b() {
            r10 = this;
        L0:
            bi.l<O4.s> r0 = r10.f16894f
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L1e
            java.lang.Object r1 = r0.last()
            O4.s r1 = (O4.C1808s) r1
            O4.G r1 = r1.f14721b
            boolean r1 = r1 instanceof O4.H
            if (r1 == 0) goto L1e
            java.lang.Object r0 = r0.last()
            O4.s r0 = (O4.C1808s) r0
            o(r10, r0)
            goto L0
        L1e:
            java.lang.Object r1 = r0.u()
            O4.s r1 = (O4.C1808s) r1
            java.util.ArrayList r2 = r10.f16911y
            if (r1 == 0) goto L2b
            r2.add(r1)
        L2b:
            int r3 = r10.f16910x
            r4 = 1
            int r3 = r3 + r4
            r10.f16910x = r3
            r10.t()
            int r3 = r10.f16910x
            int r3 = r3 + (-1)
            r10.f16910x = r3
            if (r3 != 0) goto L96
            java.util.ArrayList r3 = p042bi.v.O0(r2)
            r2.clear()
            java.util.Iterator r2 = r3.iterator()
        L47:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L7d
            java.lang.Object r3 = r2.next()
            O4.s r3 = (O4.C1808s) r3
            java.util.ArrayList r5 = r10.f16903p
            java.util.List r5 = p042bi.v.M0(r5)
            java.util.Iterator r5 = r5.iterator()
        L5d:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L77
            java.lang.Object r6 = r5.next()
            O4.w$b r6 = (O4.C1812w.b) r6
            O4.G r7 = r3.f14721b
            R4.c r8 = r3.f14727h
            android.os.Bundle r8 = r8.a()
            O4.w r9 = r10.f16889a
            r6.a(r9, r7, r8)
            goto L5d
        L77:
            Qj.o0 r5 = r10.f16912z
            r5.a(r3)
            goto L47
        L7d:
            java.util.ArrayList r0 = p042bi.v.O0(r0)
            Qj.y0 r2 = r10.f16895g
            r2.getClass()
            r3 = 0
            r2.j(r3, r0)
            java.util.ArrayList r0 = r10.p()
            Qj.y0 r10 = r10.f16897i
            r10.getClass()
            r10.j(r3, r0)
        L96:
            if (r1 == 0) goto L99
            return r4
        L99:
            r10 = 0
            return r10
    }

    public final O4.G c(int r3, O4.G r4) {
            r2 = this;
            O4.H r0 = r2.f16891c
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L6:
            R4.o r1 = r0.f14633b
            int r1 = r1.f16919e
            if (r1 != r3) goto L1c
            if (r4 == 0) goto L1b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r4)
            if (r0 == 0) goto L1c
            O4.H r0 = r4.f14634c
            if (r0 != 0) goto L1c
            O4.H r2 = r2.f16891c
            return r2
        L1b:
            return r0
        L1c:
            bi.l<O4.s> r0 = r2.f16894f
            java.lang.Object r0 = r0.u()
            O4.s r0 = (O4.C1808s) r0
            if (r0 == 0) goto L2a
            O4.G r0 = r0.f14721b
            if (r0 != 0) goto L2f
        L2a:
            O4.H r0 = r2.f16891c
            kotlin.jvm.internal.l.d(r0)
        L2f:
            r2 = 0
            O4.G r2 = d(r3, r0, r4, r2)
            return r2
    }

    public final O4.C1808s e(int r4) {
            r3 = this;
            bi.l<O4.s> r0 = r3.f16894f
            int r1 = r0.size()
            java.util.ListIterator r0 = r0.listIterator(r1)
        La:
            boolean r1 = r0.hasPrevious()
            if (r1 == 0) goto L20
            java.lang.Object r1 = r0.previous()
            r2 = r1
            O4.s r2 = (O4.C1808s) r2
            O4.G r2 = r2.f14721b
            R4.o r2 = r2.f14633b
            int r2 = r2.f16919e
            if (r2 != r4) goto La
            goto L21
        L20:
            r1 = 0
        L21:
            O4.s r1 = (O4.C1808s) r1
            if (r1 == 0) goto L26
            return r1
        L26:
            java.lang.String r0 = "No destination with ID "
            java.lang.String r1 = " is on the NavController's back stack. The current destination is "
            java.lang.StringBuilder r4 = J3.C1334e.c(r4, r0, r1)
            O4.G r3 = r3.f()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    public final O4.G f() {
            r0 = this;
            bi.l<O4.s> r0 = r0.f16894f
            java.lang.Object r0 = r0.u()
            O4.s r0 = (O4.C1808s) r0
            if (r0 == 0) goto Ld
            O4.G r0 = r0.f14721b
            return r0
        Ld:
            r0 = 0
            return r0
    }

    public final O4.H g() {
            r1 = this;
            O4.H r1 = r1.f16891c
            if (r1 == 0) goto La
            java.lang.String r0 = "null cannot be cast to non-null type androidx.navigation.NavGraph"
            kotlin.jvm.internal.l.e(r1, r0)
            return r1
        La:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "You must call setGraph() before calling getGraph()"
            r1.<init>(r0)
            throw r1
    }

    public final androidx.lifecycle.AbstractC2922u.b h() {
            r1 = this;
            androidx.lifecycle.C r0 = r1.f16901n
            if (r0 != 0) goto L7
            androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.CREATED
            return r1
        L7:
            androidx.lifecycle.u$b r1 = r1.f16904q
            return r1
    }

    public final O4.H i() {
            r1 = this;
            bi.l<O4.s> r0 = r1.f16894f
            java.lang.Object r0 = r0.u()
            O4.s r0 = (O4.C1808s) r0
            if (r0 == 0) goto Le
            O4.G r0 = r0.f14721b
            if (r0 != 0) goto L13
        Le:
            O4.H r0 = r1.f16891c
            kotlin.jvm.internal.l.d(r0)
        L13:
            boolean r1 = r0 instanceof O4.H
            if (r1 == 0) goto L1b
            r1 = r0
            O4.H r1 = (O4.H) r1
            goto L1c
        L1b:
            r1 = 0
        L1c:
            if (r1 != 0) goto L23
            O4.H r1 = r0.f14634c
            kotlin.jvm.internal.l.d(r1)
        L23:
            return r1
    }

    public final void j(O4.C1808s r2, O4.C1808s r3) {
            r1 = this;
            java.util.LinkedHashMap r0 = r1.f16898j
            r0.put(r2, r3)
            java.util.LinkedHashMap r1 = r1.f16899k
            java.lang.Object r2 = r1.get(r3)
            if (r2 != 0) goto L15
            R4.a r2 = new R4.a
            r2.<init>()
            r1.put(r3, r2)
        L15:
            java.lang.Object r1 = r1.get(r3)
            kotlin.jvm.internal.l.d(r1)
            R4.a r1 = (R4.a) r1
            java.util.concurrent.atomic.AtomicInteger r1 = r1.f16847a
            r1.incrementAndGet()
            return
    }

    public final void k(O4.G r26, android.os.Bundle r27, O4.L r28, O4.S.a r29) {
            r25 = this;
            r2 = r25
            r3 = r26
            r6 = r28
            r7 = r29
            r0 = 1
            java.lang.String r1 = "node"
            kotlin.jvm.internal.l.g(r3, r1)
            java.util.LinkedHashMap r8 = r2.f16907t
            java.util.Collection r1 = r8.values()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L1a:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L29
            java.lang.Object r4 = r1.next()
            O4.w$a r4 = (O4.C1812w.a) r4
            r4.f14701d = r0
            goto L1a
        L29:
            kotlin.jvm.internal.B r1 = new kotlin.jvm.internal.B
            r1.<init>()
            r4 = -1
            if (r6 == 0) goto L3f
            int r5 = r6.f14651c
            if (r5 == r4) goto L3f
            boolean r10 = r6.f14652d
            boolean r11 = r6.f14653e
            boolean r5 = r2.m(r5, r10, r11)
            r10 = r5
            goto L40
        L3f:
            r10 = 0
        L40:
            android.os.Bundle r5 = r26.d(r27)
            R4.o r11 = r3.f14633b
            if (r6 == 0) goto L68
            boolean r12 = r6.f14650b
            if (r12 != r0) goto L68
            java.util.LinkedHashMap r12 = r2.l
            int r13 = r11.f16919e
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            boolean r12 = r12.containsKey(r13)
            if (r12 == 0) goto L68
            int r0 = r11.f16919e
            boolean r0 = r2.q(r0, r5, r6, r7)
            r1.f62965a = r0
            r18 = r8
            r16 = 0
            goto L1ed
        L68:
            O4.T r12 = r2.f16906s
            if (r6 == 0) goto L1b9
            boolean r13 = r6.f14649a
            if (r13 != r0) goto L1b9
            bi.l<O4.s> r13 = r2.f16894f
            java.lang.Object r14 = r13.u()
            O4.s r14 = (O4.C1808s) r14
            int r15 = r13.d()
            java.util.ListIterator r15 = r13.listIterator(r15)
        L80:
            boolean r16 = r15.hasPrevious()
            if (r16 == 0) goto L97
            java.lang.Object r16 = r15.previous()
            r9 = r16
            O4.s r9 = (O4.C1808s) r9
            O4.G r9 = r9.f14721b
            if (r9 != r3) goto L80
            int r9 = r15.nextIndex()
            goto L98
        L97:
            r9 = r4
        L98:
            if (r9 != r4) goto L9c
            goto L1b9
        L9c:
            boolean r4 = r3 instanceof O4.H
            if (r4 == 0) goto Lff
            int r4 = O4.H.f14643h
            r4 = r3
            O4.H r4 = (O4.H) r4
            I.a1 r11 = new I.a1
            r11.<init>(r0)
            Fj.i r4 = Fj.p.x(r11, r4)
            I.e1 r11 = new I.e1
            r11.<init>(r0)
            Fj.x r4 = Fj.t.H(r4, r11)
            java.util.List r4 = Fj.t.M(r4)
            int r11 = r13.f36250c
            int r11 = r11 - r9
            int r14 = r4.size()
            if (r11 == r14) goto Lc6
            goto L1b9
        Lc6:
            int r11 = r13.f36250c
            java.util.List r11 = r13.subList(r9, r11)
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.ArrayList r14 = new java.util.ArrayList
            r15 = 10
            int r15 = p042bi.p.A(r11, r15)
            r14.<init>(r15)
            java.util.Iterator r11 = r11.iterator()
        Ldd:
            boolean r15 = r11.hasNext()
            if (r15 == 0) goto Lf7
            java.lang.Object r15 = r11.next()
            O4.s r15 = (O4.C1808s) r15
            O4.G r15 = r15.f14721b
            R4.o r15 = r15.f14633b
            int r15 = r15.f16919e
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            r14.add(r15)
            goto Ldd
        Lf7:
            boolean r4 = r14.equals(r4)
            if (r4 != 0) goto L10d
            goto L1b9
        Lff:
            if (r14 == 0) goto L1b9
            O4.G r4 = r14.f14721b
            if (r4 == 0) goto L1b9
            int r11 = r11.f16919e
            R4.o r4 = r4.f14633b
            int r4 = r4.f16919e
            if (r11 != r4) goto L1b9
        L10d:
            bi.l r4 = new bi.l
            r4.<init>()
        L112:
            int r11 = p042bi.o.s(r13)
            if (r11 < r9) goto L171
            java.lang.Object r11 = p042bi.s.M(r13)
            O4.s r11 = (O4.C1808s) r11
            r2.s(r11)
            O4.s r17 = new O4.s
            O4.G r14 = r11.f14721b
            r15 = r27
            android.os.Bundle r20 = r14.d(r15)
            O4.G r14 = r11.f14721b
            androidx.lifecycle.u$b r0 = r11.f14723d
            r21 = r0
            java.lang.String r0 = r11.f14725f
            r23 = r0
            android.os.Bundle r0 = r11.f14726g
            r24 = r0
            R4.e r0 = r11.f14720a
            r18 = r0
            O4.P r0 = r11.f14724e
            r22 = r0
            r19 = r14
            r17.<init>(r18, r19, r20, r21, r22, r23, r24)
            r0 = r17
            androidx.lifecycle.u$b r14 = r11.f14723d
            r17 = r1
            R4.c r1 = r0.f14727h
            r1.getClass()
            r18 = r8
            java.lang.String r8 = "<set-?>"
            kotlin.jvm.internal.l.g(r14, r8)
            r1.f16852d = r14
            R4.c r8 = r11.f14727h
            androidx.lifecycle.u$b r8 = r8.f16859k
            java.lang.String r11 = "maxState"
            kotlin.jvm.internal.l.g(r8, r11)
            r1.f16859k = r8
            r1.b()
            r4.addFirst(r0)
            r1 = r17
            r8 = r18
            r0 = 1
            goto L112
        L171:
            r17 = r1
            r18 = r8
            java.util.Iterator r0 = r4.iterator()
        L179:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L19a
            java.lang.Object r1 = r0.next()
            O4.s r1 = (O4.C1808s) r1
            O4.G r8 = r1.f14721b
            O4.H r8 = r8.f14634c
            if (r8 == 0) goto L196
            R4.o r8 = r8.f14633b
            int r8 = r8.f16919e
            O4.s r8 = r2.e(r8)
            r2.j(r1, r8)
        L196:
            r13.addLast(r1)
            goto L179
        L19a:
            java.util.Iterator r0 = r4.iterator()
        L19e:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1b6
            java.lang.Object r1 = r0.next()
            O4.s r1 = (O4.C1808s) r1
            O4.G r4 = r1.f14721b
            java.lang.String r4 = r4.f14632a
            O4.S r4 = r12.b(r4)
            r4.f(r1)
            goto L19e
        L1b6:
            r16 = 1
            goto L1bf
        L1b9:
            r17 = r1
            r18 = r8
            r16 = 0
        L1bf:
            if (r16 != 0) goto L1eb
            O4.w r0 = r2.f16889a
            R4.e r0 = r0.f14736c
            androidx.lifecycle.u$b r1 = r2.h()
            androidx.navigation.NavControllerViewModel r4 = r2.f16902o
            O4.s r0 = O4.C1808s.a.a(r0, r3, r5, r1, r4)
            java.lang.String r1 = r3.f14632a
            O4.S r8 = r12.b(r1)
            java.util.List r9 = Bd.c.l(r0)
            R4.f r0 = new R4.f
            r4 = r5
            r5 = 0
            r1 = r17
            r0.<init>(r1, r2, r3, r4, r5)
            r2.f16908u = r0
            r8.d(r9, r6, r7)
            r0 = 0
            r2.f16908u = r0
            goto L1ed
        L1eb:
            r1 = r17
        L1ed:
            F7.j r0 = r2.f16890b
            r0.invoke()
            java.util.Collection r0 = r18.values()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L1fc:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L20c
            java.lang.Object r3 = r0.next()
            O4.w$a r3 = (O4.C1812w.a) r3
            r4 = 0
            r3.f14701d = r4
            goto L1fc
        L20c:
            if (r10 != 0) goto L219
            boolean r0 = r1.f62965a
            if (r0 != 0) goto L219
            if (r16 == 0) goto L215
            goto L219
        L215:
            r2.t()
            return
        L219:
            r2.b()
            return
    }

    public final boolean l(int r2, boolean r3) {
            r1 = this;
            r0 = 0
            boolean r2 = r1.m(r2, r3, r0)
            if (r2 == 0) goto Lf
            boolean r1 = r1.b()
            if (r1 == 0) goto Lf
            r1 = 1
            return r1
        Lf:
            return r0
    }

    public final boolean m(int r13, boolean r14, boolean r15) {
            r12 = this;
            r0 = 0
            bi.l<O4.s> r1 = r12.f16894f
            boolean r2 = r1.isEmpty()
            r3 = 0
            if (r2 == 0) goto Lb
            return r3
        Lb:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.List r4 = p042bi.v.x0(r1)
            java.util.Iterator r4 = r4.iterator()
        L18:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L3e
            java.lang.Object r5 = r4.next()
            O4.s r5 = (O4.C1808s) r5
            O4.G r5 = r5.f14721b
            java.lang.String r6 = r5.f14632a
            O4.T r7 = r12.f16906s
            O4.S r6 = r7.b(r6)
            R4.o r7 = r5.f14633b
            if (r14 != 0) goto L36
            int r8 = r7.f16919e
            if (r8 == r13) goto L39
        L36:
            r2.add(r6)
        L39:
            int r6 = r7.f16919e
            if (r6 != r13) goto L18
            goto L3f
        L3e:
            r5 = r0
        L3f:
            if (r5 != 0) goto L64
            int r14 = O4.G.f14631f
            O4.w r12 = r12.f16889a
            R4.e r12 = r12.f14736c
            java.lang.String r12 = O4.G.a.a(r12, r13)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = "Ignoring popBackStack to destination "
            r13.<init>(r14)
            r13.append(r12)
            java.lang.String r12 = " as it was not found on the current back stack"
            r13.append(r12)
            java.lang.String r12 = r13.toString()
            java.lang.String r13 = "message"
            kotlin.jvm.internal.l.g(r12, r13)
            return r3
        L64:
            kotlin.jvm.internal.B r8 = new kotlin.jvm.internal.B
            r8.<init>()
            bi.l r11 = new bi.l
            r11.<init>()
            java.util.Iterator r13 = r2.iterator()
        L72:
            boolean r2 = r13.hasNext()
            if (r2 == 0) goto La9
            java.lang.Object r2 = r13.next()
            O4.S r2 = (O4.S) r2
            kotlin.jvm.internal.B r7 = new kotlin.jvm.internal.B
            r7.<init>()
            java.lang.Object r4 = r1.last()
            O4.s r4 = (O4.C1808s) r4
            R4.h r6 = new R4.h
            r9 = r12
            r10 = r15
            r6.<init>(r7, r8, r9, r10, r11)
            java.lang.String r12 = "navigator"
            kotlin.jvm.internal.l.g(r2, r12)
            java.lang.String r12 = "popUpTo"
            kotlin.jvm.internal.l.g(r4, r12)
            r9.f16909v = r6
            r2.i(r4, r10)
            r9.f16909v = r0
            boolean r12 = r7.f62965a
            if (r12 != 0) goto La6
            goto Lab
        La6:
            r12 = r9
            r15 = r10
            goto L72
        La9:
            r9 = r12
            r10 = r15
        Lab:
            if (r10 == 0) goto L14c
            java.util.LinkedHashMap r12 = r9.l
            if (r14 != 0) goto Lf0
            I.a1 r13 = new I.a1
            r14 = 2
            r13.<init>(r14)
            Fj.i r13 = Fj.p.x(r13, r5)
            R4.i r14 = new R4.i
            r14.<init>(r9, r3)
            Fj.w r15 = new Fj.w
            r15.<init>(r13, r14)
            Fj.w$a r13 = new Fj.w$a
            r13.<init>(r15)
        Lca:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto Lf0
            java.lang.Object r14 = r13.next()
            O4.G r14 = (O4.G) r14
            R4.o r14 = r14.f14633b
            int r14 = r14.f16919e
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.Object r15 = r11.q()
            O4.t r15 = (O4.C1809t) r15
            if (r15 == 0) goto Leb
            R4.d r15 = r15.f14728a
            java.lang.String r15 = r15.f16862a
            goto Lec
        Leb:
            r15 = r0
        Lec:
            r12.put(r14, r15)
            goto Lca
        Lf0:
            boolean r13 = r11.isEmpty()
            if (r13 != 0) goto L14c
            java.lang.Object r13 = r11.first()
            O4.t r13 = (O4.C1809t) r13
            R4.d r14 = r13.f14728a
            int r14 = r14.f16863b
            O4.G r14 = r9.c(r14, r0)
            I.c1 r15 = new I.c1
            r0 = 1
            r15.<init>(r0)
            Fj.i r14 = Fj.p.x(r15, r14)
            R4.j r15 = new R4.j
            r15.<init>(r9, r3)
            Fj.w r0 = new Fj.w
            r0.<init>(r14, r15)
            Fj.w$a r14 = new Fj.w$a
            r14.<init>(r0)
        L11d:
            boolean r15 = r14.hasNext()
            R4.d r0 = r13.f14728a
            if (r15 == 0) goto L139
            java.lang.Object r15 = r14.next()
            O4.G r15 = (O4.G) r15
            R4.o r15 = r15.f14633b
            int r15 = r15.f16919e
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            java.lang.String r0 = r0.f16862a
            r12.put(r15, r0)
            goto L11d
        L139:
            java.util.Collection r12 = r12.values()
            java.lang.String r13 = r0.f16862a
            boolean r12 = r12.contains(r13)
            if (r12 == 0) goto L14c
            java.util.LinkedHashMap r12 = r9.f16900m
            java.lang.String r13 = r0.f16862a
            r12.put(r13, r11)
        L14c:
            F7.j r12 = r9.f16890b
            r12.invoke()
            boolean r12 = r8.f62965a
            return r12
    }

    public final void n(O4.C1808s r4, boolean r5, p042bi.C3148l<O4.C1809t> r6) {
            r3 = this;
            java.lang.String r0 = "popUpTo"
            kotlin.jvm.internal.l.g(r4, r0)
            bi.l<O4.s> r0 = r3.f16894f
            java.lang.Object r1 = r0.last()
            O4.s r1 = (O4.C1808s) r1
            boolean r2 = kotlin.jvm.internal.l.c(r1, r4)
            if (r2 == 0) goto L81
            p042bi.s.M(r0)
            O4.G r4 = r1.f14721b
            java.lang.String r4 = r4.f14632a
            O4.T r0 = r3.f16906s
            O4.S r4 = r0.b(r4)
            java.util.LinkedHashMap r0 = r3.f16907t
            java.lang.Object r4 = r0.get(r4)
            O4.w$a r4 = (O4.C1812w.a) r4
            r0 = 1
            if (r4 == 0) goto L40
            Qj.l0 r4 = r4.f14703f
            if (r4 == 0) goto L40
            Qj.j0 r4 = r4.f16135a
            java.lang.Object r4 = r4.getValue()
            java.util.Set r4 = (java.util.Set) r4
            if (r4 == 0) goto L40
            boolean r4 = r4.contains(r1)
            if (r4 != r0) goto L40
            goto L4a
        L40:
            java.util.LinkedHashMap r4 = r3.f16899k
            boolean r4 = r4.containsKey(r1)
            if (r4 == 0) goto L49
            goto L4a
        L49:
            r0 = 0
        L4a:
            R4.c r4 = r1.f14727h
            androidx.lifecycle.D r4 = r4.f16858j
            androidx.lifecycle.u$b r4 = r4.f31431d
            androidx.lifecycle.u$b r2 = androidx.lifecycle.AbstractC2922u.b.CREATED
            boolean r4 = r4.a(r2)
            if (r4 == 0) goto L73
            if (r5 == 0) goto L65
            r1.a(r2)
            O4.t r4 = new O4.t
            r4.<init>(r1)
            r6.addFirst(r4)
        L65:
            if (r0 != 0) goto L70
            androidx.lifecycle.u$b r4 = androidx.lifecycle.AbstractC2922u.b.DESTROYED
            r1.a(r4)
            r3.s(r1)
            goto L73
        L70:
            r1.a(r2)
        L73:
            if (r5 != 0) goto L80
            if (r0 != 0) goto L80
            androidx.navigation.NavControllerViewModel r3 = r3.f16902o
            if (r3 == 0) goto L80
            java.lang.String r4 = r1.f14725f
            r3.clear(r4)
        L80:
            return
        L81:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "Attempted to pop "
            r3.<init>(r5)
            O4.G r4 = r4.f14721b
            r3.append(r4)
            java.lang.String r4 = ", which is not the top of the back stack ("
            r3.append(r4)
            O4.G r4 = r1.f14721b
            r3.append(r4)
            r4 = 41
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    public final java.util.ArrayList p() {
            r7 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.LinkedHashMap r1 = r7.f16907t
            java.util.Collection r1 = r1.values()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L11:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L57
            java.lang.Object r2 = r1.next()
            O4.w$a r2 = (O4.C1812w.a) r2
            Qj.l0 r2 = r2.f14703f
            Qj.j0 r2 = r2.f16135a
            java.lang.Object r2 = r2.getValue()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
        L30:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L53
            java.lang.Object r4 = r2.next()
            r5 = r4
            O4.s r5 = (O4.C1808s) r5
            boolean r6 = r0.contains(r5)
            if (r6 != 0) goto L30
            R4.c r5 = r5.f14727h
            androidx.lifecycle.u$b r5 = r5.f16859k
            androidx.lifecycle.u$b r6 = androidx.lifecycle.AbstractC2922u.b.STARTED
            boolean r5 = r5.a(r6)
            if (r5 != 0) goto L30
            r3.add(r4)
            goto L30
        L53:
            p042bi.s.D(r3, r0)
            goto L11
        L57:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            bi.l<O4.s> r7 = r7.f16894f
            java.util.Iterator r7 = r7.iterator()
        L62:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L85
            java.lang.Object r2 = r7.next()
            r3 = r2
            O4.s r3 = (O4.C1808s) r3
            boolean r4 = r0.contains(r3)
            if (r4 != 0) goto L62
            R4.c r3 = r3.f14727h
            androidx.lifecycle.u$b r3 = r3.f16859k
            androidx.lifecycle.u$b r4 = androidx.lifecycle.AbstractC2922u.b.STARTED
            boolean r3 = r3.a(r4)
            if (r3 == 0) goto L62
            r1.add(r2)
            goto L62
        L85:
            p042bi.s.D(r1, r0)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r0 = r0.iterator()
        L91:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto La8
            java.lang.Object r1 = r0.next()
            r2 = r1
            O4.s r2 = (O4.C1808s) r2
            O4.G r2 = r2.f14721b
            boolean r2 = r2 instanceof O4.H
            if (r2 != 0) goto L91
            r7.add(r1)
            goto L91
        La8:
            return r7
    }

    public final boolean q(int r17, android.os.Bundle r18, O4.L r19, O4.S.a r20) {
            r16 = this;
            r4 = r16
            r0 = 0
            java.util.LinkedHashMap r1 = r4.l
            java.lang.Integer r2 = java.lang.Integer.valueOf(r17)
            boolean r2 = r1.containsKey(r2)
            if (r2 != 0) goto L10
            return r0
        L10:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r17)
            java.lang.Object r2 = r1.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            java.util.Collection r1 = r1.values()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            R4.k r3 = new R4.k
            r3.<init>(r2, r0)
            p042bi.s.J(r1, r3)
            java.util.LinkedHashMap r0 = r4.f16900m
            java.util.Map r0 = kotlin.jvm.internal.J.b(r0)
            java.lang.Object r0 = r0.remove(r2)
            bi.l r0 = (p042bi.C3148l) r0
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            bi.l<O4.s> r1 = r4.f16894f
            java.lang.Object r1 = r1.u()
            O4.s r1 = (O4.C1808s) r1
            if (r1 == 0) goto L47
            O4.G r1 = r1.f14721b
            if (r1 != 0) goto L4b
        L47:
            O4.H r1 = r4.g()
        L4b:
            r6 = 0
            if (r0 == 0) goto Lcc
            java.util.Iterator r0 = r0.iterator()
        L52:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto Lcc
            java.lang.Object r3 = r0.next()
            O4.t r3 = (O4.C1809t) r3
            R4.d r5 = r3.f14728a
            int r5 = r5.f16863b
            r7 = 1
            O4.G r10 = d(r5, r1, r6, r7)
            R4.d r3 = r3.f14728a
            O4.w r5 = r4.f16889a
            if (r10 == 0) goto La2
            R4.e r9 = r5.f14736c
            androidx.lifecycle.u$b r12 = r4.h()
            androidx.navigation.NavControllerViewModel r13 = r4.f16902o
            java.lang.String r1 = "context"
            kotlin.jvm.internal.l.g(r9, r1)
            java.lang.String r1 = "hostLifecycleState"
            kotlin.jvm.internal.l.g(r12, r1)
            android.os.Bundle r1 = r3.f16864c
            if (r1 == 0) goto L8e
            android.content.Context r5 = r9.f16866a
            java.lang.ClassLoader r5 = r5.getClassLoader()
            r1.setClassLoader(r5)
            r11 = r1
            goto L8f
        L8e:
            r11 = r6
        L8f:
            java.lang.String r14 = r3.f16862a
            java.lang.String r1 = "id"
            kotlin.jvm.internal.l.g(r14, r1)
            O4.s r8 = new O4.s
            android.os.Bundle r15 = r3.f16865d
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
            r2.add(r8)
            r1 = r10
            goto L52
        La2:
            int r0 = O4.G.f14631f
            R4.e r0 = r5.f14736c
            int r2 = r3.f16863b
            java.lang.String r0 = O4.G.a.a(r0, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Restore State failed: destination "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = " cannot be found from the current destination "
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = r2.toString()
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        Lcc:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r3 = r2.iterator()
        Lda:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto Lf1
            java.lang.Object r5 = r3.next()
            r7 = r5
            O4.s r7 = (O4.C1808s) r7
            O4.G r7 = r7.f14721b
            boolean r7 = r7 instanceof O4.H
            if (r7 != 0) goto Lda
            r1.add(r5)
            goto Lda
        Lf1:
            java.util.Iterator r1 = r1.iterator()
        Lf5:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L135
            java.lang.Object r3 = r1.next()
            O4.s r3 = (O4.C1808s) r3
            java.lang.Object r5 = p042bi.v.m0(r0)
            java.util.List r5 = (java.util.List) r5
            if (r5 == 0) goto L118
            java.lang.Object r7 = p042bi.v.l0(r5)
            O4.s r7 = (O4.C1808s) r7
            if (r7 == 0) goto L118
            O4.G r7 = r7.f14721b
            if (r7 == 0) goto L118
            java.lang.String r7 = r7.f14632a
            goto L119
        L118:
            r7 = r6
        L119:
            O4.G r8 = r3.f14721b
            java.lang.String r8 = r8.f14632a
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 == 0) goto L129
            java.util.Collection r5 = (java.util.Collection) r5
            r5.add(r3)
            goto Lf5
        L129:
            O4.s[] r3 = new O4.C1808s[]{r3}
            java.util.ArrayList r3 = p042bi.o.v(r3)
            r0.add(r3)
            goto Lf5
        L135:
            kotlin.jvm.internal.B r1 = new kotlin.jvm.internal.B
            r1.<init>()
            java.util.Iterator r7 = r0.iterator()
        L13e:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L173
            java.lang.Object r0 = r7.next()
            r8 = r0
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r0 = p042bi.v.b0(r8)
            O4.s r0 = (O4.C1808s) r0
            O4.G r0 = r0.f14721b
            java.lang.String r0 = r0.f14632a
            O4.T r3 = r4.f16906s
            O4.S r9 = r3.b(r0)
            kotlin.jvm.internal.D r3 = new kotlin.jvm.internal.D
            r3.<init>()
            R4.l r0 = new R4.l
            r5 = r18
            r0.<init>(r1, r2, r3, r4, r5)
            r4.f16908u = r0
            r0 = r19
            r3 = r20
            r9.d(r8, r0, r3)
            r4.f16908u = r6
            goto L13e
        L173:
            boolean r0 = r1.f62965a
            return r0
    }

    public final void r(O4.H r21, android.os.Bundle r22) {
            r20 = this;
            r0 = r20
            r1 = r21
            r2 = 1
            bi.l<O4.s> r3 = r0.f16894f
            boolean r4 = r3.isEmpty()
            if (r4 != 0) goto L1e
            androidx.lifecycle.u$b r4 = r0.h()
            androidx.lifecycle.u$b r5 = androidx.lifecycle.AbstractC2922u.b.DESTROYED
            if (r4 == r5) goto L16
            goto L1e
        L16:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "You cannot set a new graph on a NavController with entries on the back stack after the NavController has been destroyed. Please ensure that your NavHost has the same lifetime as your NavController."
            r0.<init>(r1)
            throw r0
        L1e:
            O4.H r4 = r0.f16891c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r1)
            r5 = 0
            if (r4 != 0) goto L22f
            O4.H r4 = r0.f16891c
            java.util.LinkedHashMap r6 = r0.f16907t
            r7 = 0
            if (r4 == 0) goto Lb7
            java.util.ArrayList r8 = new java.util.ArrayList
            java.util.LinkedHashMap r9 = r0.l
            java.util.Set r9 = r9.keySet()
            java.util.Collection r9 = (java.util.Collection) r9
            r8.<init>(r9)
            java.util.Iterator r8 = r8.iterator()
        L3f:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto Lb0
            java.lang.Object r9 = r8.next()
            java.lang.Integer r9 = (java.lang.Integer) r9
            kotlin.jvm.internal.l.d(r9)
            int r9 = r9.intValue()
            java.util.Collection r10 = r6.values()
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.Iterator r10 = r10.iterator()
        L5c:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L6b
            java.lang.Object r11 = r10.next()
            O4.w$a r11 = (O4.C1812w.a) r11
            r11.f14701d = r2
            goto L5c
        L6b:
            O4.M r10 = new O4.M
            r10.<init>()
            r10.f14669c = r2
            kotlin.Unit r11 = kotlin.Unit.f62964a
            boolean r11 = r10.f14668b
            O4.L$a r12 = r10.f14667a
            r12.f14658a = r11
            boolean r11 = r10.f14669c
            r12.f14659b = r11
            int r11 = r10.f14670d
            boolean r10 = r10.f14671e
            r12.f14660c = r11
            r12.f14661d = r5
            r12.f14662e = r10
            O4.L r10 = r12.a()
            boolean r10 = r0.q(r9, r7, r10, r7)
            java.util.Collection r11 = r6.values()
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r11 = r11.iterator()
        L9a:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto La9
            java.lang.Object r12 = r11.next()
            O4.w$a r12 = (O4.C1812w.a) r12
            r12.f14701d = r5
            goto L9a
        La9:
            if (r10 == 0) goto L3f
            boolean r9 = r0.m(r9, r2, r5)
            goto L3f
        Lb0:
            R4.o r4 = r4.f14633b
            int r4 = r4.f16919e
            r0.m(r4, r2, r5)
        Lb7:
            r0.f16891c = r1
            android.os.Bundle r1 = r0.f16892d
            O4.T r4 = r0.f16906s
            if (r1 == 0) goto Lf3
            java.lang.String r8 = "android-support-nav:controller:navigatorState:names"
            boolean r9 = r1.containsKey(r8)
            if (r9 == 0) goto Lf3
            java.util.ArrayList r9 = r1.getStringArrayList(r8)
            if (r9 == 0) goto Lef
            java.util.Iterator r8 = r9.iterator()
        Ld1:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto Lf3
            java.lang.Object r9 = r8.next()
            java.lang.String r9 = (java.lang.String) r9
            O4.S r10 = r4.b(r9)
            boolean r11 = r1.containsKey(r9)
            if (r11 == 0) goto Ld1
            android.os.Bundle r9 = p218k5.b.b(r9, r1)
            r10.g(r9)
            goto Ld1
        Lef:
            B3.h.n(r8)
            throw r7
        Lf3:
            android.os.Bundle[] r1 = r0.f16893e
            O4.w r8 = r0.f16889a
            if (r1 == 0) goto L1ac
            int r9 = r1.length
        Lfa:
            if (r5 >= r9) goto L1a5
            r10 = r1[r5]
            java.lang.String r11 = "state"
            kotlin.jvm.internal.l.g(r10, r11)
            java.lang.Class<O4.t> r11 = O4.C1809t.class
            java.lang.ClassLoader r11 = r11.getClassLoader()
            r10.setClassLoader(r11)
            java.lang.String r11 = "nav-entry-state:id"
            java.lang.String r18 = r10.getString(r11)
            if (r18 == 0) goto L1a1
            java.lang.String r11 = "nav-entry-state:destination-id"
            int r11 = p218k5.b.a(r11, r10)
            java.lang.String r12 = "nav-entry-state:args"
            android.os.Bundle r15 = p218k5.b.b(r12, r10)
            java.lang.String r12 = "nav-entry-state:saved-state"
            android.os.Bundle r19 = p218k5.b.b(r12, r10)
            O4.G r14 = r0.c(r11, r7)
            if (r14 == 0) goto L180
            R4.e r13 = r8.f14736c
            androidx.lifecycle.u$b r10 = r0.h()
            androidx.navigation.NavControllerViewModel r11 = r0.f16902o
            java.lang.String r12 = "context"
            kotlin.jvm.internal.l.g(r13, r12)
            java.lang.String r12 = "hostLifecycleState"
            kotlin.jvm.internal.l.g(r10, r12)
            android.content.Context r12 = r13.f16866a
            java.lang.ClassLoader r12 = r12.getClassLoader()
            r15.setClassLoader(r12)
            O4.s r12 = new O4.s
            r16 = r10
            r17 = r11
            r12.<init>(r13, r14, r15, r16, r17, r18, r19)
            java.lang.String r10 = r14.f14632a
            O4.S r10 = r4.b(r10)
            java.lang.Object r11 = r6.get(r10)
            if (r11 != 0) goto L164
            O4.w$a r11 = new O4.w$a
            r11.<init>(r8, r10)
            r6.put(r10, r11)
        L164:
            O4.w$a r11 = (O4.C1812w.a) r11
            r3.addLast(r12)
            r11.j(r12)
            O4.G r10 = r12.f14721b
            O4.H r10 = r10.f14634c
            if (r10 == 0) goto L17d
            R4.o r10 = r10.f14633b
            int r10 = r10.f16919e
            O4.s r10 = r0.e(r10)
            r0.j(r12, r10)
        L17d:
            int r5 = r5 + r2
            goto Lfa
        L180:
            int r1 = O4.G.f14631f
            R4.e r1 = r8.f14736c
            java.lang.String r1 = O4.G.a.a(r1, r11)
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Restoring the Navigation back stack failed: destination "
            java.lang.String r4 = " cannot be found from the current destination "
            java.lang.StringBuilder r1 = H.C1151a.h(r3, r1, r4)
            O4.G r0 = r0.f()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r2.<init>(r0)
            throw r2
        L1a1:
            B3.h.n(r11)
            throw r7
        L1a5:
            F7.j r1 = r0.f16890b
            r1.invoke()
            r0.f16893e = r7
        L1ac:
            java.util.LinkedHashMap r1 = r4.f14697a
            java.util.Map r1 = p042bi.H.z(r1)
            java.util.Collection r1 = r1.values()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        L1c1:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L1d6
            java.lang.Object r4 = r1.next()
            r5 = r4
            O4.S r5 = (O4.S) r5
            boolean r5 = r5.f14695b
            if (r5 != 0) goto L1c1
            r2.add(r4)
            goto L1c1
        L1d6:
            java.util.Iterator r1 = r2.iterator()
        L1da:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L202
            java.lang.Object r2 = r1.next()
            O4.S r2 = (O4.S) r2
            java.lang.Object r4 = r6.get(r2)
            if (r4 != 0) goto L1fc
            r8.getClass()
            java.lang.String r4 = "navigator"
            kotlin.jvm.internal.l.g(r2, r4)
            O4.w$a r4 = new O4.w$a
            r4.<init>(r8, r2)
            r6.put(r2, r4)
        L1fc:
            O4.w$a r4 = (O4.C1812w.a) r4
            r2.e(r4)
            goto L1da
        L202:
            O4.H r1 = r0.f16891c
            if (r1 == 0) goto L22b
            boolean r1 = r3.isEmpty()
            if (r1 == 0) goto L22b
            boolean r1 = r8.f14738e
            if (r1 != 0) goto L220
            android.app.Activity r1 = r8.f14737d
            if (r1 == 0) goto L220
            android.content.Intent r1 = r1.getIntent()
            boolean r1 = r8.d(r1)
            if (r1 == 0) goto L220
            goto L2d3
        L220:
            O4.H r1 = r0.f16891c
            kotlin.jvm.internal.l.d(r1)
            r2 = r22
            r0.k(r1, r2, r7, r7)
            return
        L22b:
            r0.b()
            return
        L22f:
            R4.q r4 = r1.f14644g
            F.c0<O4.G> r6 = r4.f16925b
            int r6 = r6.h()
        L237:
            if (r5 >= r6) goto L270
            F.c0<O4.G> r7 = r4.f16925b
            java.lang.Object r7 = r7.i(r5)
            O4.G r7 = (O4.G) r7
            O4.H r8 = r0.f16891c
            kotlin.jvm.internal.l.d(r8)
            R4.q r8 = r8.f14644g
            F.c0<O4.G> r8 = r8.f16925b
            int r8 = r8.f(r5)
            O4.H r9 = r0.f16891c
            kotlin.jvm.internal.l.d(r9)
            R4.q r9 = r9.f14644g
            F.c0<O4.G> r9 = r9.f16925b
            boolean r10 = r9.f3595a
            if (r10 == 0) goto L25e
            F.d0.a(r9)
        L25e:
            int[] r10 = r9.f3596b
            int r11 = r9.f3598d
            int r8 = G.a.a(r11, r8, r10)
            if (r8 < 0) goto L26e
            java.lang.Object[] r9 = r9.f3597c
            r10 = r9[r8]
            r9[r8] = r7
        L26e:
            int r5 = r5 + r2
            goto L237
        L270:
            java.util.Iterator r2 = r3.iterator()
        L274:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L2d3
            java.lang.Object r3 = r2.next()
            O4.s r3 = (O4.C1808s) r3
            int r4 = O4.G.f14631f
            O4.G r4 = r3.f14721b
            Fj.i r4 = O4.G.a.b(r4)
            java.util.List r4 = Fj.t.M(r4)
            bi.J r4 = p042bi.s.F(r4)
            O4.H r5 = r0.f16891c
            kotlin.jvm.internal.l.d(r5)
            java.util.Iterator r4 = r4.iterator()
        L299:
            r6 = r4
            bi.J$a r6 = (bi.J.a) r6
            java.util.ListIterator<T> r6 = r6.f36218a
            boolean r7 = r6.hasPrevious()
            if (r7 == 0) goto L2cb
            java.lang.Object r6 = r6.previous()
            O4.G r6 = (O4.G) r6
            O4.H r7 = r0.f16891c
            boolean r7 = kotlin.jvm.internal.l.c(r6, r7)
            if (r7 == 0) goto L2b9
            boolean r7 = kotlin.jvm.internal.l.c(r5, r1)
            if (r7 == 0) goto L2b9
            goto L299
        L2b9:
            boolean r7 = r5 instanceof O4.H
            if (r7 == 0) goto L299
            O4.H r5 = (O4.H) r5
            R4.o r6 = r6.f14633b
            int r6 = r6.f16919e
            O4.G r5 = r5.y(r6)
            kotlin.jvm.internal.l.d(r5)
            goto L299
        L2cb:
            java.lang.String r4 = "<set-?>"
            kotlin.jvm.internal.l.g(r5, r4)
            r3.f14721b = r5
            goto L274
        L2d3:
            return
    }

    public final void s(O4.C1808s r4) {
            r3 = this;
            java.lang.String r0 = "child"
            kotlin.jvm.internal.l.g(r4, r0)
            java.util.LinkedHashMap r0 = r3.f16898j
            java.lang.Object r4 = r0.remove(r4)
            O4.s r4 = (O4.C1808s) r4
            if (r4 != 0) goto L10
            goto L49
        L10:
            java.util.LinkedHashMap r0 = r3.f16899k
            java.lang.Object r1 = r0.get(r4)
            R4.a r1 = (R4.a) r1
            if (r1 == 0) goto L25
            java.util.concurrent.atomic.AtomicInteger r1 = r1.f16847a
            int r1 = r1.decrementAndGet()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L26
        L25:
            r1 = 0
        L26:
            if (r1 != 0) goto L29
            goto L49
        L29:
            int r1 = r1.intValue()
            if (r1 != 0) goto L49
            O4.G r1 = r4.f14721b
            java.lang.String r1 = r1.f14632a
            O4.T r2 = r3.f16906s
            O4.S r1 = r2.b(r1)
            java.util.LinkedHashMap r3 = r3.f16907t
            java.lang.Object r3 = r3.get(r1)
            O4.w$a r3 = (O4.C1812w.a) r3
            if (r3 == 0) goto L46
            r3.b(r4)
        L46:
            r0.remove(r4)
        L49:
            return
    }

    public final void t() {
            r10 = this;
            bi.l<O4.s> r0 = r10.f16894f
            java.util.ArrayList r0 = p042bi.v.O0(r0)
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Le
            goto L157
        Le:
            java.lang.Object r1 = p042bi.v.l0(r0)
            O4.s r1 = (O4.C1808s) r1
            O4.G r1 = r1.f14721b
            O4.G[] r1 = new O4.G[]{r1}
            java.util.ArrayList r1 = p042bi.o.v(r1)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.Object r3 = p042bi.v.l0(r1)
            boolean r3 = r3 instanceof O4.InterfaceC1800j
            if (r3 == 0) goto L4c
            java.util.List r3 = p042bi.v.x0(r0)
            java.util.Iterator r3 = r3.iterator()
        L33:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L4c
            java.lang.Object r4 = r3.next()
            O4.s r4 = (O4.C1808s) r4
            O4.G r4 = r4.f14721b
            r2.add(r4)
            boolean r5 = r4 instanceof O4.InterfaceC1800j
            if (r5 != 0) goto L33
            boolean r4 = r4 instanceof O4.H
            if (r4 != 0) goto L33
        L4c:
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.util.List r4 = p042bi.v.x0(r0)
            java.util.Iterator r4 = r4.iterator()
        L59:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L135
            java.lang.Object r5 = r4.next()
            O4.s r5 = (O4.C1808s) r5
            R4.c r6 = r5.f14727h
            androidx.lifecycle.u$b r6 = r6.f16859k
            O4.G r7 = r5.f14721b
            java.lang.Object r8 = p042bi.v.d0(r1)
            O4.G r8 = (O4.G) r8
            if (r8 == 0) goto Lf2
            R4.o r8 = r8.f14633b
            int r8 = r8.f16919e
            R4.o r9 = r7.f14633b
            int r9 = r9.f16919e
            if (r8 != r9) goto Lf2
            androidx.lifecycle.u$b r8 = androidx.lifecycle.AbstractC2922u.b.RESUMED
            if (r6 == r8) goto Ld1
            O4.G r6 = r5.f14721b
            java.lang.String r6 = r6.f14632a
            O4.T r9 = r10.f16906s
            O4.S r6 = r9.b(r6)
            java.util.LinkedHashMap r9 = r10.f16907t
            java.lang.Object r6 = r9.get(r6)
            O4.w$a r6 = (O4.C1812w.a) r6
            if (r6 == 0) goto Lac
            Qj.l0 r6 = r6.f14703f
            if (r6 == 0) goto Lac
            Qj.j0 r6 = r6.f16135a
            java.lang.Object r6 = r6.getValue()
            java.util.Set r6 = (java.util.Set) r6
            if (r6 == 0) goto Lac
            boolean r6 = r6.contains(r5)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            goto Lad
        Lac:
            r6 = 0
        Lad:
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            boolean r6 = kotlin.jvm.internal.l.c(r6, r9)
            if (r6 != 0) goto Lcc
            java.util.LinkedHashMap r6 = r10.f16899k
            java.lang.Object r6 = r6.get(r5)
            R4.a r6 = (R4.a) r6
            if (r6 == 0) goto Lc8
            java.util.concurrent.atomic.AtomicInteger r6 = r6.f16847a
            int r6 = r6.get()
            if (r6 != 0) goto Lc8
            goto Lcc
        Lc8:
            r3.put(r5, r8)
            goto Ld1
        Lcc:
            androidx.lifecycle.u$b r6 = androidx.lifecycle.AbstractC2922u.b.STARTED
            r3.put(r5, r6)
        Ld1:
            java.lang.Object r5 = p042bi.v.d0(r2)
            O4.G r5 = (O4.G) r5
            if (r5 == 0) goto Le6
            R4.o r5 = r5.f14633b
            int r5 = r5.f16919e
            R4.o r6 = r7.f14633b
            int r6 = r6.f16919e
            if (r5 != r6) goto Le6
            p042bi.s.L(r2)
        Le6:
            p042bi.s.L(r1)
            O4.H r5 = r7.f14634c
            if (r5 == 0) goto L59
            r1.add(r5)
            goto L59
        Lf2:
            boolean r8 = r2.isEmpty()
            if (r8 != 0) goto L12e
            R4.o r7 = r7.f14633b
            int r7 = r7.f16919e
            java.lang.Object r8 = p042bi.v.b0(r2)
            O4.G r8 = (O4.G) r8
            R4.o r8 = r8.f14633b
            int r8 = r8.f16919e
            if (r7 != r8) goto L12e
            java.lang.Object r7 = p042bi.s.L(r2)
            O4.G r7 = (O4.G) r7
            androidx.lifecycle.u$b r8 = androidx.lifecycle.AbstractC2922u.b.RESUMED
            if (r6 != r8) goto L118
            androidx.lifecycle.u$b r6 = androidx.lifecycle.AbstractC2922u.b.STARTED
            r5.a(r6)
            goto L11f
        L118:
            androidx.lifecycle.u$b r8 = androidx.lifecycle.AbstractC2922u.b.STARTED
            if (r6 == r8) goto L11f
            r3.put(r5, r8)
        L11f:
            O4.H r5 = r7.f14634c
            if (r5 == 0) goto L59
            boolean r6 = r2.contains(r5)
            if (r6 != 0) goto L59
            r2.add(r5)
            goto L59
        L12e:
            androidx.lifecycle.u$b r6 = androidx.lifecycle.AbstractC2922u.b.CREATED
            r5.a(r6)
            goto L59
        L135:
            java.util.Iterator r10 = r0.iterator()
        L139:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L157
            java.lang.Object r0 = r10.next()
            O4.s r0 = (O4.C1808s) r0
            java.lang.Object r1 = r3.get(r0)
            androidx.lifecycle.u$b r1 = (androidx.lifecycle.AbstractC2922u.b) r1
            if (r1 == 0) goto L151
            r0.a(r1)
            goto L139
        L151:
            R4.c r0 = r0.f14727h
            r0.b()
            goto L139
        L157:
            return
    }
}
