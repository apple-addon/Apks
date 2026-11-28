package p213k0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements java.lang.Appendable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p233l0.D0 f61729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p233l0.E0 f61730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p233l0.C5294n f61731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f61732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p507z1.W f61733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public B0.c<p507z1.C7015c.d<p507z1.C7015c.a>> f61734f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public kotlin.Pair<p213k0.g, p507z1.W> f61735g;

    public a(p213k0.b r3, p233l0.C5294n r4, p233l0.D0 r5, int r6) {
            r2 = this;
            r0 = r6 & 2
            r1 = 0
            if (r0 == 0) goto L6
            r4 = r1
        L6:
            r6 = r6 & 8
            if (r6 == 0) goto Lb
            r5 = r1
        Lb:
            r2.<init>()
            r2.f61729a = r5
            l0.E0 r5 = new l0.E0
            r5.<init>()
            r5.f63031a = r3
            r6 = -1
            r5.f63033c = r6
            r5.f63034d = r6
            r2.f61730b = r5
            if (r4 == 0) goto L26
            l0.n r5 = new l0.n
            r5.<init>(r4)
            goto L27
        L26:
            r5 = r1
        L27:
            r2.f61731c = r5
            long r4 = r3.f61739d
            r2.f61732d = r4
            z1.W r4 = r3.f61740e
            r2.f61733e = r4
            java.util.List<z1.c$d<z1.c$a>> r3 = r3.f61736a
            r4 = r3
            java.util.Collection r4 = (java.util.Collection) r4
            if (r4 == 0) goto L58
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L3f
            goto L58
        L3f:
            int r4 = r3.size()
            z1.c$d[] r5 = new p507z1.C7015c.d[r4]
            r6 = 0
        L46:
            if (r6 >= r4) goto L53
            java.lang.Object r0 = r3.get(r6)
            z1.c$d r0 = (p507z1.C7015c.d) r0
            r5[r6] = r0
            int r6 = r6 + 1
            goto L46
        L53:
            B0.c r1 = new B0.c
            r1.<init>(r4, r5)
        L58:
            r2.f61734f = r1
            return
    }

    public static p213k0.b g(p213k0.a r9, long r10, p507z1.W r12, int r13) {
            r0 = r13 & 1
            if (r0 == 0) goto L6
            long r10 = r9.f61732d
        L6:
            r2 = r10
            r10 = r13 & 2
            if (r10 == 0) goto Ld
            z1.W r12 = r9.f61733e
        Ld:
            r4 = r12
            B0.c<z1.c$d<z1.c$a>> r10 = r9.f61734f
            r11 = 0
            if (r10 == 0) goto L1f
            java.util.List r10 = r10.n()
            boolean r12 = r10.isEmpty()
            if (r12 != 0) goto L1f
            r6 = r10
            goto L20
        L1f:
            r6 = r11
        L20:
            k0.b r0 = new k0.b
            l0.E0 r9 = r9.f61730b
            java.lang.String r1 = r9.toString()
            r5 = 0
            r8 = 8
            r7 = 0
            r0.<init>(r1, r2, r4, r5, r6, r7, r8)
            return r0
    }

    public final p233l0.C5294n a() {
            r2 = this;
            l0.n r0 = r2.f61731c
            if (r0 != 0) goto Lc
            l0.n r0 = new l0.n
            r1 = 0
            r0.<init>(r1)
            r2.f61731c = r0
        Lc:
            return r0
    }

    @Override // java.lang.Appendable
    public final java.lang.Appendable append(char r5) {
            r4 = this;
            l0.E0 r0 = r4.f61730b
            int r1 = r0.length()
            int r2 = r0.length()
            r3 = 1
            r4.b(r1, r2, r3)
            int r1 = r0.length()
            int r2 = r0.length()
            java.lang.String r5 = java.lang.String.valueOf(r5)
            p233l0.E0.b(r0, r1, r2, r5)
            return r4
    }

    @Override // java.lang.Appendable
    public final java.lang.Appendable append(java.lang.CharSequence r5) {
            r4 = this;
            if (r5 == 0) goto L22
            l0.E0 r0 = r4.f61730b
            int r1 = r0.length()
            int r2 = r0.length()
            int r3 = r5.length()
            r4.b(r1, r2, r3)
            int r1 = r0.length()
            int r2 = r0.length()
            int r3 = r5.length()
            r0.a(r1, r2, r3, r5)
        L22:
            return r4
    }

    @Override // java.lang.Appendable
    public final java.lang.Appendable append(java.lang.CharSequence r5, int r6, int r7) {
            r4 = this;
            if (r5 == 0) goto L20
            l0.E0 r0 = r4.f61730b
            int r1 = r0.length()
            int r2 = r0.length()
            int r3 = r7 - r6
            r4.b(r1, r2, r3)
            int r1 = r0.length()
            int r2 = r0.length()
            java.lang.CharSequence r5 = r5.subSequence(r6, r7)
            p233l0.E0.b(r0, r1, r2, r5)
        L20:
            return r4
    }

    public final void b(int r11, int r12, int r13) {
            r10 = this;
            l0.n r0 = r10.a()
            if (r11 != r12) goto La
            if (r13 != 0) goto La
            goto L76
        La:
            int r1 = java.lang.Math.min(r11, r12)
            int r2 = java.lang.Math.max(r11, r12)
            int r3 = r2 - r1
            int r3 = r13 - r3
            r4 = 0
            r5 = 0
            r6 = r5
            r5 = r4
        L1a:
            B0.c<l0.n$a> r7 = r0.f63333a
            int r8 = r7.f757c
            if (r4 >= r8) goto L66
            T[] r7 = r7.f755a
            r7 = r7[r4]
            l0.n$a r7 = (p233l0.C5294n.a) r7
            int r8 = r7.f63335a
            if (r1 > r8) goto L2d
            if (r8 > r2) goto L2d
            goto L3d
        L2d:
            int r9 = r7.f63336b
            if (r1 > r9) goto L34
            if (r9 > r2) goto L34
            goto L3d
        L34:
            if (r1 > r9) goto L39
            if (r8 > r1) goto L39
            goto L3d
        L39:
            if (r2 > r9) goto L4c
            if (r8 > r2) goto L4c
        L3d:
            if (r6 != 0) goto L41
            r6 = r7
            goto L49
        L41:
            int r8 = r7.f63336b
            r6.f63336b = r8
            int r7 = r7.f63338d
            r6.f63338d = r7
        L49:
            int r4 = r4 + 1
            goto L1a
        L4c:
            if (r8 <= r2) goto L54
            if (r5 != 0) goto L54
            r0.a(r6, r1, r2, r3)
            r5 = 1
        L54:
            if (r5 == 0) goto L60
            int r8 = r7.f63335a
            int r8 = r8 + r3
            r7.f63335a = r8
            int r8 = r7.f63336b
            int r8 = r8 + r3
            r7.f63336b = r8
        L60:
            B0.c<l0.n$a> r8 = r0.f63334b
            r8.e(r7)
            goto L49
        L66:
            if (r5 != 0) goto L6b
            r0.a(r6, r1, r2, r3)
        L6b:
            B0.c<l0.n$a> r1 = r0.f63333a
            B0.c<l0.n$a> r2 = r0.f63334b
            r0.f63333a = r2
            r0.f63334b = r1
            r1.o()
        L76:
            l0.D0 r0 = r10.f61729a
            if (r0 == 0) goto L7d
            r0.c(r11, r12, r13)
        L7d:
            long r0 = r10.f61732d
            long r11 = Re.M.b(r11, r12, r0, r13)
            r10.f61732d = r11
            return
    }

    public final void c(int r4, int r5, java.lang.CharSequence r6) {
            r3 = this;
            int r0 = r6.length()
            if (r4 > r5) goto L7
            goto L20
        L7:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected start="
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r2 = " <= end="
            r1.append(r2)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            R.d.a(r1)
        L20:
            if (r0 < 0) goto L23
            goto L34
        L23:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected textStart=0 <= textEnd="
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            R.d.a(r1)
        L34:
            r3.b(r4, r5, r0)
            l0.E0 r1 = r3.f61730b
            r1.a(r4, r5, r0, r6)
            r4 = 0
            r3.e(r4)
            r3.f61735g = r4
            return
    }

    public final void d(java.util.ArrayList r8, int r9, int r10) {
            r7 = this;
            l0.E0 r0 = r7.f61730b
            java.lang.String r1 = ") offset is outside of text region "
            if (r9 < 0) goto L8b
            int r2 = r0.length()
            if (r9 > r2) goto L8b
            if (r10 < 0) goto L74
            int r2 = r0.length()
            if (r10 > r2) goto L74
            if (r9 >= r10) goto L66
            long r0 = Nj.C1727u0.d(r9, r10)
            z1.W r10 = new z1.W
            r10.<init>(r0)
            r7.e(r10)
            B0.c<z1.c$d<z1.c$a>> r10 = r7.f61734f
            if (r10 == 0) goto L29
            r10.o()
        L29:
            if (r8 == 0) goto L65
            boolean r10 = r8.isEmpty()
            if (r10 == 0) goto L32
            goto L65
        L32:
            B0.c<z1.c$d<z1.c$a>> r10 = r7.f61734f
            r0 = 0
            if (r10 != 0) goto L42
            B0.c r10 = new B0.c
            r1 = 16
            z1.c$d[] r1 = new p507z1.C7015c.d[r1]
            r10.<init>(r0, r1)
            r7.f61734f = r10
        L42:
            int r10 = r8.size()
        L46:
            if (r0 >= r10) goto L65
            java.lang.Object r1 = r8.get(r0)
            z1.c$d r1 = (p507z1.C7015c.d) r1
            B0.c<z1.c$d<z1.c$a>> r2 = r7.f61734f
            if (r2 == 0) goto L62
            int r3 = r1.f86358b
            int r3 = r3 + r9
            int r4 = r1.f86359c
            int r4 = r4 + r9
            r5 = 9
            r6 = 0
            z1.c$d r1 = p507z1.C7015c.d.a(r1, r6, r3, r4, r5)
            r2.e(r1)
        L62:
            int r0 = r0 + 1
            goto L46
        L65:
            return
        L66:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "Do not set reversed or empty range: "
            java.lang.String r0 = " > "
            java.lang.String r8 = J3.r.d(r9, r10, r8, r0)
            r7.<init>(r8)
            throw r7
        L74:
            java.lang.IndexOutOfBoundsException r7 = new java.lang.IndexOutOfBoundsException
            java.lang.String r8 = "end ("
            java.lang.StringBuilder r8 = J3.C1334e.c(r10, r8, r1)
            int r9 = r0.length()
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L8b:
            java.lang.IndexOutOfBoundsException r7 = new java.lang.IndexOutOfBoundsException
            java.lang.String r8 = "start ("
            java.lang.StringBuilder r8 = J3.C1334e.c(r9, r8, r1)
            int r9 = r0.length()
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
    }

    public final void e(p507z1.W r3) {
            r2 = this;
            if (r3 == 0) goto Le
            long r0 = r3.f86329a
            boolean r0 = p507z1.W.d(r0)
            if (r0 == 0) goto Lb
            goto Le
        Lb:
            r2.f61733e = r3
            return
        Le:
            r3 = 0
            r2.f61733e = r3
            B0.c<z1.c$d<z1.c$a>> r2 = r2.f61734f
            if (r2 == 0) goto L18
            r2.o()
        L18:
            return
    }

    public final void f(long r5) {
            r4 = this;
            l0.E0 r0 = r4.f61730b
            int r0 = r0.length()
            r1 = 0
            long r0 = Nj.C1727u0.d(r1, r0)
            boolean r2 = p507z1.W.a(r0, r5)
            if (r2 != 0) goto L32
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Expected "
            r2.<init>(r3)
            java.lang.String r3 = p507z1.W.i(r5)
            r2.append(r3)
            java.lang.String r3 = " to be in "
            r2.append(r3)
            java.lang.String r0 = p507z1.W.i(r0)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            R.d.a(r0)
        L32:
            r4.f61732d = r5
            r5 = 0
            r4.f61735g = r5
            return
    }

    public final java.lang.String toString() {
            r0 = this;
            l0.E0 r0 = r0.f61730b
            java.lang.String r0 = r0.toString()
            return r0
    }
}
