package p070d2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f56553f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.ArrayList<p048c2.e> f56554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f56555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f56556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.util.ArrayList<d2.o.a> f56557d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f56558e;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
    }

    public final void a(java.util.ArrayList<p070d2.o> r6) {
            r5 = this;
            java.util.ArrayList<c2.e> r0 = r5.f56554a
            int r0 = r0.size()
            int r1 = r5.f56558e
            r2 = -1
            if (r1 == r2) goto L28
            if (r0 <= 0) goto L28
            r1 = 0
        Le:
            int r2 = r6.size()
            if (r1 >= r2) goto L28
            java.lang.Object r2 = r6.get(r1)
            d2.o r2 = (p070d2.o) r2
            int r3 = r5.f56558e
            int r4 = r2.f56555b
            if (r3 != r4) goto L25
            int r3 = r5.f56556c
            r5.c(r3, r2)
        L25:
            int r1 = r1 + 1
            goto Le
        L28:
            if (r0 != 0) goto L2d
            r6.remove(r5)
        L2d:
            return
    }

    public final int b(V1.d r9, int r10) {
            r8 = this;
            java.util.ArrayList<c2.e> r0 = r8.f56554a
            int r1 = r0.size()
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            java.lang.Object r1 = r0.get(r2)
            c2.e r1 = (p048c2.e) r1
            c2.e r1 = r1.f36423W
            c2.f r1 = (p048c2.f) r1
            r9.t()
            r1.f(r9, r2)
            r3 = r2
        L1b:
            int r4 = r0.size()
            if (r3 >= r4) goto L2d
            java.lang.Object r4 = r0.get(r3)
            c2.e r4 = (p048c2.e) r4
            r4.f(r9, r2)
            int r3 = r3 + 1
            goto L1b
        L2d:
            if (r10 != 0) goto L36
            int r3 = r1.f36477E0
            if (r3 <= 0) goto L36
            p048c2.b.a(r1, r9, r0, r2)
        L36:
            r3 = 1
            if (r10 != r3) goto L40
            int r4 = r1.f36478F0
            if (r4 <= 0) goto L40
            p048c2.b.a(r1, r9, r0, r3)
        L40:
            r9.p()     // Catch: java.lang.Exception -> L44
            goto L82
        L44:
            r3 = move-exception
            java.io.PrintStream r4 = java.lang.System.err
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = r3.toString()
            r5.append(r6)
            java.lang.String r6 = "\n"
            r5.append(r6)
            java.lang.StackTraceElement[] r3 = r3.getStackTrace()
            java.lang.String r3 = java.util.Arrays.toString(r3)
            java.lang.String r6 = "["
            java.lang.String r7 = "   at "
            java.lang.String r3 = r3.replace(r6, r7)
            java.lang.String r6 = ","
            java.lang.String r7 = "\n   at"
            java.lang.String r3 = r3.replace(r6, r7)
            java.lang.String r6 = "]"
            java.lang.String r7 = ""
            java.lang.String r3 = r3.replace(r6, r7)
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            r4.println(r3)
        L82:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r8.f56557d = r3
        L89:
            int r3 = r0.size()
            if (r2 >= r3) goto Lc0
            java.lang.Object r3 = r0.get(r2)
            c2.e r3 = (p048c2.e) r3
            d2.o$a r4 = new d2.o$a
            r4.<init>()
            java.lang.ref.WeakReference r5 = new java.lang.ref.WeakReference
            r5.<init>(r3)
            c2.d r5 = r3.f36411K
            V1.d.n(r5)
            c2.d r5 = r3.f36412L
            V1.d.n(r5)
            c2.d r5 = r3.f36413M
            V1.d.n(r5)
            c2.d r5 = r3.f36414N
            V1.d.n(r5)
            c2.d r3 = r3.f36415O
            V1.d.n(r3)
            java.util.ArrayList<d2.o$a> r3 = r8.f56557d
            r3.add(r4)
            int r2 = r2 + 1
            goto L89
        Lc0:
            if (r10 != 0) goto Ld3
            c2.d r8 = r1.f36411K
            int r8 = V1.d.n(r8)
            c2.d r10 = r1.f36413M
            int r10 = V1.d.n(r10)
            r9.t()
        Ld1:
            int r10 = r10 - r8
            goto Le3
        Ld3:
            c2.d r8 = r1.f36412L
            int r8 = V1.d.n(r8)
            c2.d r10 = r1.f36414N
            int r10 = V1.d.n(r10)
            r9.t()
            goto Ld1
        Le3:
            return r10
    }

    public final void c(int r5, p070d2.o r6) {
            r4 = this;
            java.util.ArrayList<c2.e> r0 = r4.f56554a
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L28
            java.lang.Object r1 = r0.next()
            c2.e r1 = (p048c2.e) r1
            java.util.ArrayList<c2.e> r2 = r6.f56554a
            boolean r3 = r2.contains(r1)
            if (r3 == 0) goto L1b
            goto L1e
        L1b:
            r2.add(r1)
        L1e:
            int r2 = r6.f56555b
            if (r5 != 0) goto L25
            r1.f36465t0 = r2
            goto L6
        L25:
            r1.f36467u0 = r2
            goto L6
        L28:
            int r5 = r6.f56555b
            r4.f56558e = r5
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r1 = r3.f56556c
            if (r1 != 0) goto Lc
            java.lang.String r1 = "Horizontal"
            goto L1a
        Lc:
            r2 = 1
            if (r1 != r2) goto L12
            java.lang.String r1 = "Vertical"
            goto L1a
        L12:
            r2 = 2
            if (r1 != r2) goto L18
            java.lang.String r1 = "Both"
            goto L1a
        L18:
            java.lang.String r1 = "Unknown"
        L1a:
            r0.append(r1)
            java.lang.String r1 = " ["
            r0.append(r1)
            int r1 = r3.f56555b
            java.lang.String r2 = "] <"
            java.lang.String r0 = G8.m.b(r1, r2, r0)
            java.util.ArrayList<c2.e> r3 = r3.f56554a
            java.util.Iterator r3 = r3.iterator()
        L30:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L4c
            java.lang.Object r1 = r3.next()
            c2.e r1 = (p048c2.e) r1
            java.lang.String r2 = " "
            java.lang.StringBuilder r0 = A.e.e(r0, r2)
            java.lang.String r1 = r1.f36449l0
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            goto L30
        L4c:
            java.lang.String r3 = " >"
            java.lang.String r3 = A.c.d(r0, r3)
            return r3
    }
}
