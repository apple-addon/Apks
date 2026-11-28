package V1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static boolean f23333q = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f23335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f23336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V1.f f23337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23338e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f23339f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public V1.b[] f23340g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f23341h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean[] f23342i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f23343j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f23344k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final V1.c f23345m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public V1.g[] f23346n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f23347o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public V1.b f23348p;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        V1.g a(boolean[] r1);
    }

    public d() {
            r5 = this;
            r5.<init>()
            r0 = 1000(0x3e8, float:1.401E-42)
            r5.f23334a = r0
            r1 = 0
            r5.f23335b = r1
            r5.f23336c = r1
            r2 = 32
            r5.f23338e = r2
            r5.f23339f = r2
            r5.f23341h = r1
            boolean[] r3 = new boolean[r2]
            r5.f23342i = r3
            r3 = 1
            r5.f23343j = r3
            r5.f23344k = r1
            r5.l = r2
            V1.g[] r0 = new V1.g[r0]
            r5.f23346n = r0
            r5.f23347o = r1
            V1.b[] r0 = new V1.b[r2]
            r5.f23340g = r0
            r5.s()
            V1.c r0 = new V1.c
            r0.<init>()
            V1.e r3 = new V1.e
            r3.<init>()
            r0.f23330a = r3
            V1.e r3 = new V1.e
            r3.<init>()
            r0.f23331b = r3
            V1.g[] r2 = new V1.g[r2]
            r0.f23332c = r2
            r5.f23345m = r0
            V1.f r2 = new V1.f
            r2.<init>(r0)
            r3 = 128(0x80, float:1.8E-43)
            V1.g[] r4 = new V1.g[r3]
            r2.f23351f = r4
            V1.g[] r3 = new V1.g[r3]
            r2.f23352g = r3
            r2.f23353h = r1
            V1.f$b r1 = new V1.f$b
            r1.<init>(r2)
            r2.f23354i = r1
            r5.f23337d = r2
            V1.b r1 = new V1.b
            r1.<init>(r0)
            r5.f23348p = r1
            return
    }

    public static int n(java.lang.Object r1) {
            c2.d r1 = (p048c2.d) r1
            V1.g r1 = r1.f36400i
            if (r1 == 0) goto Ld
            float r1 = r1.f23361e
            r0 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 + r0
            int r1 = (int) r1
            return r1
        Ld:
            r1 = 0
            return r1
    }

    public final V1.g a(V1.g.a r6) {
            r5 = this;
            V1.c r0 = r5.f23345m
            V1.e r0 = r0.f23331b
            int r1 = r0.f23350b
            r2 = 0
            if (r1 <= 0) goto L14
            int r1 = r1 + (-1)
            java.lang.Object[] r3 = r0.f23349a
            r4 = r3[r1]
            r3[r1] = r2
            r0.f23350b = r1
            r2 = r4
        L14:
            V1.g r2 = (V1.g) r2
            if (r2 != 0) goto L20
            V1.g r2 = new V1.g
            r2.<init>(r6)
            r2.f23365j = r6
            goto L25
        L20:
            r2.g()
            r2.f23365j = r6
        L25:
            int r6 = r5.f23347o
            int r0 = r5.f23334a
            if (r6 < r0) goto L39
            int r0 = r0 * 2
            r5.f23334a = r0
            V1.g[] r6 = r5.f23346n
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r0)
            V1.g[] r6 = (V1.g[]) r6
            r5.f23346n = r6
        L39:
            V1.g[] r6 = r5.f23346n
            int r0 = r5.f23347o
            int r1 = r0 + 1
            r5.f23347o = r1
            r6[r0] = r2
            return r2
    }

    public final void b(V1.g r7, V1.g r8, int r9, float r10, V1.g r11, V1.g r12, int r13, int r14) {
            r6 = this;
            V1.b r0 = r6.l()
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r8 != r11) goto L1b
            V1.b$a r9 = r0.f23328d
            r9.j(r7, r1)
            V1.b$a r7 = r0.f23328d
            r7.j(r12, r1)
            V1.b$a r7 = r0.f23328d
            r9 = -1073741824(0xffffffffc0000000, float:-2.0)
            r7.j(r8, r9)
            goto L8f
        L1b:
            r2 = 1056964608(0x3f000000, float:0.5)
            int r2 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r2 != 0) goto L41
            V1.b$a r10 = r0.f23328d
            r10.j(r7, r1)
            V1.b$a r7 = r0.f23328d
            r7.j(r8, r3)
            V1.b$a r7 = r0.f23328d
            r7.j(r11, r3)
            V1.b$a r7 = r0.f23328d
            r7.j(r12, r1)
            if (r9 > 0) goto L3b
            if (r13 <= 0) goto L8f
        L3b:
            int r7 = -r9
            int r7 = r7 + r13
            float r7 = (float) r7
            r0.f23326b = r7
            goto L8f
        L41:
            r2 = 0
            int r2 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r2 > 0) goto L54
            V1.b$a r10 = r0.f23328d
            r10.j(r7, r3)
            V1.b$a r7 = r0.f23328d
            r7.j(r8, r1)
            float r7 = (float) r9
            r0.f23326b = r7
            goto L8f
        L54:
            int r2 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r2 < 0) goto L67
            V1.b$a r7 = r0.f23328d
            r7.j(r12, r3)
            V1.b$a r7 = r0.f23328d
            r7.j(r11, r1)
            int r7 = -r13
            float r7 = (float) r7
            r0.f23326b = r7
            goto L8f
        L67:
            V1.b$a r2 = r0.f23328d
            float r4 = r1 - r10
            float r5 = r4 * r1
            r2.j(r7, r5)
            V1.b$a r7 = r0.f23328d
            float r2 = r4 * r3
            r7.j(r8, r2)
            V1.b$a r7 = r0.f23328d
            float r3 = r3 * r10
            r7.j(r11, r3)
            V1.b$a r7 = r0.f23328d
            float r1 = r1 * r10
            r7.j(r12, r1)
            if (r9 > 0) goto L87
            if (r13 <= 0) goto L8f
        L87:
            int r7 = -r9
            float r7 = (float) r7
            float r7 = r7 * r4
            float r8 = (float) r13
            float r8 = r8 * r10
            float r8 = r8 + r7
            r0.f23326b = r8
        L8f:
            r7 = 8
            if (r14 == r7) goto L96
            r0.b(r6, r14)
        L96:
            r6.c(r0)
            return
    }

    public final void c(V1.b r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r0.f23344k
            r3 = 1
            int r2 = r2 + r3
            int r4 = r0.l
            if (r2 >= r4) goto L13
            int r2 = r0.f23343j
            int r2 = r2 + r3
            int r4 = r0.f23339f
            if (r2 < r4) goto L16
        L13:
            r0.o()
        L16:
            boolean r2 = r1.f23329e
            if (r2 != 0) goto L1ad
            V1.b[] r2 = r0.f23340g
            int r2 = r2.length
            r5 = -1
            if (r2 != 0) goto L21
            goto L7d
        L21:
            r2 = 0
        L22:
            if (r2 != 0) goto L6d
            V1.b$a r6 = r1.f23328d
            int r6 = r6.e()
            r7 = 0
        L2b:
            java.util.ArrayList<V1.g> r8 = r1.f23327c
            if (r7 >= r6) goto L44
            V1.b$a r9 = r1.f23328d
            V1.g r9 = r9.a(r7)
            int r10 = r9.f23359c
            if (r10 != r5) goto L3e
            boolean r10 = r9.f23362f
            if (r10 != 0) goto L3e
            goto L41
        L3e:
            r8.add(r9)
        L41:
            int r7 = r7 + 1
            goto L2b
        L44:
            int r6 = r8.size()
            if (r6 <= 0) goto L6b
            r7 = 0
        L4b:
            if (r7 >= r6) goto L67
            java.lang.Object r9 = r8.get(r7)
            V1.g r9 = (V1.g) r9
            boolean r10 = r9.f23362f
            if (r10 == 0) goto L5b
            r1.h(r0, r9, r3)
            goto L64
        L5b:
            V1.b[] r10 = r0.f23340g
            int r9 = r9.f23359c
            r9 = r10[r9]
            r1.i(r0, r9, r3)
        L64:
            int r7 = r7 + 1
            goto L4b
        L67:
            r8.clear()
            goto L22
        L6b:
            r2 = r3
            goto L22
        L6d:
            V1.g r2 = r1.f23325a
            if (r2 == 0) goto L7d
            V1.b$a r2 = r1.f23328d
            int r2 = r2.e()
            if (r2 != 0) goto L7d
            r1.f23329e = r3
            r0.f23335b = r3
        L7d:
            boolean r2 = r1.e()
            if (r2 == 0) goto L85
            goto L1b3
        L85:
            float r2 = r1.f23326b
            r6 = 0
            int r7 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r7 >= 0) goto L96
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r2 = r2 * r7
            r1.f23326b = r2
            V1.b$a r2 = r1.f23328d
            r2.b()
        L96:
            V1.b$a r2 = r1.f23328d
            int r2 = r2.e()
            r7 = 0
            r11 = r6
            r13 = r11
            r9 = r7
            r10 = r9
            r8 = 0
            r12 = 0
            r14 = 0
        La4:
            if (r8 >= r2) goto Lfe
            V1.b$a r15 = r1.f23328d
            float r15 = r15.g(r8)
            V1.b$a r4 = r1.f23328d
            V1.g r4 = r4.a(r8)
            r16 = r6
            V1.g$a r6 = r4.f23365j
            V1.g$a r5 = V1.g.a.UNRESTRICTED
            if (r6 != r5) goto Ld6
            if (r9 != 0) goto Lc5
            int r5 = r4.f23367x
            if (r5 > r3) goto Lc1
            goto Ld4
        Lc1:
            r12 = 0
        Lc2:
            r9 = r4
            r11 = r15
            goto Lf8
        Lc5:
            int r5 = (r11 > r15 ? 1 : (r11 == r15 ? 0 : -1))
            if (r5 <= 0) goto Lce
            int r5 = r4.f23367x
            if (r5 > r3) goto Lc1
            goto Ld4
        Lce:
            if (r12 != 0) goto Lf8
            int r5 = r4.f23367x
            if (r5 > r3) goto Lf8
        Ld4:
            r12 = r3
            goto Lc2
        Ld6:
            if (r9 != 0) goto Lf8
            int r5 = (r15 > r16 ? 1 : (r15 == r16 ? 0 : -1))
            if (r5 >= 0) goto Lf8
            if (r10 != 0) goto Le7
            int r5 = r4.f23367x
            if (r5 > r3) goto Le3
            goto Lf6
        Le3:
            r14 = 0
        Le4:
            r10 = r4
            r13 = r15
            goto Lf8
        Le7:
            int r5 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r5 <= 0) goto Lf0
            int r5 = r4.f23367x
            if (r5 > r3) goto Le3
            goto Lf6
        Lf0:
            if (r14 != 0) goto Lf8
            int r5 = r4.f23367x
            if (r5 > r3) goto Lf8
        Lf6:
            r14 = r3
            goto Le4
        Lf8:
            int r8 = r8 + 1
            r6 = r16
            r5 = -1
            goto La4
        Lfe:
            r16 = r6
            if (r9 == 0) goto L103
            goto L104
        L103:
            r9 = r10
        L104:
            if (r9 != 0) goto L108
            r2 = r3
            goto L10c
        L108:
            r1.g(r9)
            r2 = 0
        L10c:
            V1.b$a r4 = r1.f23328d
            int r4 = r4.e()
            if (r4 != 0) goto L116
            r1.f23329e = r3
        L116:
            if (r2 == 0) goto L19a
            int r2 = r0.f23343j
            int r2 = r2 + r3
            int r4 = r0.f23339f
            if (r2 < r4) goto L122
            r0.o()
        L122:
            V1.g$a r2 = V1.g.a.SLACK
            V1.g r2 = r0.a(r2)
            int r4 = r0.f23336c
            int r4 = r4 + r3
            r0.f23336c = r4
            int r5 = r0.f23343j
            int r5 = r5 + r3
            r0.f23343j = r5
            r2.f23358b = r4
            V1.c r5 = r0.f23345m
            V1.g[] r6 = r5.f23332c
            r6[r4] = r2
            r1.f23325a = r2
            int r4 = r0.f23344k
            r17.h(r18)
            int r6 = r0.f23344k
            int r4 = r4 + r3
            if (r6 != r4) goto L19a
            V1.b r4 = r0.f23348p
            r4.getClass()
            r4.f23325a = r7
            V1.b$a r6 = r4.f23328d
            r6.clear()
            r6 = 0
        L153:
            V1.b$a r8 = r1.f23328d
            int r8 = r8.e()
            if (r6 >= r8) goto L16f
            V1.b$a r8 = r1.f23328d
            V1.g r8 = r8.a(r6)
            V1.b$a r9 = r1.f23328d
            float r9 = r9.g(r6)
            V1.b$a r10 = r4.f23328d
            r10.f(r8, r9, r3)
            int r6 = r6 + 1
            goto L153
        L16f:
            V1.b r4 = r0.f23348p
            r0.r(r4)
            int r4 = r2.f23359c
            r6 = -1
            if (r4 != r6) goto L19b
            V1.g r4 = r1.f23325a
            if (r4 != r2) goto L186
            V1.g r2 = r1.f(r7, r2)
            if (r2 == 0) goto L186
            r1.g(r2)
        L186:
            boolean r2 = r1.f23329e
            if (r2 != 0) goto L18f
            V1.g r2 = r1.f23325a
            r2.o(r0, r1)
        L18f:
            V1.e r2 = r5.f23330a
            r2.a(r1)
            int r2 = r0.f23344k
            int r2 = r2 - r3
            r0.f23344k = r2
            goto L19b
        L19a:
            r3 = 0
        L19b:
            V1.g r2 = r1.f23325a
            if (r2 == 0) goto L1b3
            V1.g$a r2 = r2.f23365j
            V1.g$a r4 = V1.g.a.UNRESTRICTED
            if (r2 == r4) goto L1ab
            float r2 = r1.f23326b
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 < 0) goto L1b3
        L1ab:
            r4 = r3
            goto L1ae
        L1ad:
            r4 = 0
        L1ae:
            if (r4 != 0) goto L1b3
            r17.h(r18)
        L1b3:
            return
    }

    public final void d(V1.g r5, int r6) {
            r4 = this;
            int r0 = r5.f23359c
            r1 = 1
            r2 = -1
            if (r0 != r2) goto L1a
            float r6 = (float) r6
            r5.n(r4, r6)
            r5 = 0
        Lb:
            int r6 = r4.f23336c
            int r6 = r6 + r1
            if (r5 >= r6) goto L19
            V1.c r6 = r4.f23345m
            V1.g[] r6 = r6.f23332c
            r6 = r6[r5]
            int r5 = r5 + 1
            goto Lb
        L19:
            return
        L1a:
            if (r0 == r2) goto L56
            V1.b[] r3 = r4.f23340g
            r0 = r3[r0]
            boolean r3 = r0.f23329e
            if (r3 == 0) goto L28
            float r4 = (float) r6
            r0.f23326b = r4
            return
        L28:
            V1.b$a r3 = r0.f23328d
            int r3 = r3.e()
            if (r3 != 0) goto L36
            r0.f23329e = r1
            float r4 = (float) r6
            r0.f23326b = r4
            return
        L36:
            V1.b r0 = r4.l()
            if (r6 >= 0) goto L48
            int r6 = r6 * r2
            float r6 = (float) r6
            r0.f23326b = r6
            V1.b$a r6 = r0.f23328d
            r1 = 1065353216(0x3f800000, float:1.0)
            r6.j(r5, r1)
            goto L52
        L48:
            float r6 = (float) r6
            r0.f23326b = r6
            V1.b$a r6 = r0.f23328d
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            r6.j(r5, r1)
        L52:
            r4.c(r0)
            return
        L56:
            V1.b r0 = r4.l()
            r0.f23325a = r5
            float r6 = (float) r6
            r5.f23361e = r6
            r0.f23326b = r6
            r0.f23329e = r1
            r4.c(r0)
            return
    }

    public final void e(V1.g r5, V1.g r6, int r7, int r8) {
            r4 = this;
            r0 = 8
            if (r8 != r0) goto L15
            boolean r1 = r6.f23362f
            if (r1 == 0) goto L15
            int r1 = r5.f23359c
            r2 = -1
            if (r1 != r2) goto L15
            float r6 = r6.f23361e
            float r7 = (float) r7
            float r6 = r6 + r7
            r5.n(r4, r6)
            return
        L15:
            V1.b r1 = r4.l()
            r2 = 0
            if (r7 == 0) goto L24
            if (r7 >= 0) goto L21
            int r7 = r7 * (-1)
            r2 = 1
        L21:
            float r7 = (float) r7
            r1.f23326b = r7
        L24:
            r7 = 1065353216(0x3f800000, float:1.0)
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r2 != 0) goto L35
            V1.b$a r2 = r1.f23328d
            r2.j(r5, r3)
            V1.b$a r5 = r1.f23328d
            r5.j(r6, r7)
            goto L3f
        L35:
            V1.b$a r2 = r1.f23328d
            r2.j(r5, r7)
            V1.b$a r5 = r1.f23328d
            r5.j(r6, r3)
        L3f:
            if (r8 == r0) goto L44
            r1.b(r4, r8)
        L44:
            r4.c(r1)
            return
    }

    public final void f(V1.g r4, V1.g r5, int r6, int r7) {
            r3 = this;
            V1.b r0 = r3.l()
            V1.g r1 = r3.m()
            r2 = 0
            r1.f23360d = r2
            r0.c(r4, r5, r1, r6)
            r4 = 8
            if (r7 == r4) goto L26
            V1.b$a r4 = r0.f23328d
            float r4 = r4.h(r1)
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r4 = r4 * r5
            int r4 = (int) r4
            V1.g r5 = r3.j(r7)
            V1.b$a r6 = r0.f23328d
            float r4 = (float) r4
            r6.j(r5, r4)
        L26:
            r3.c(r0)
            return
    }

    public final void g(V1.g r4, V1.g r5, int r6, int r7) {
            r3 = this;
            V1.b r0 = r3.l()
            V1.g r1 = r3.m()
            r2 = 0
            r1.f23360d = r2
            r0.d(r4, r5, r1, r6)
            r4 = 8
            if (r7 == r4) goto L26
            V1.b$a r4 = r0.f23328d
            float r4 = r4.h(r1)
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r4 = r4 * r5
            int r4 = (int) r4
            V1.g r5 = r3.j(r7)
            V1.b$a r6 = r0.f23328d
            float r4 = (float) r4
            r6.j(r5, r4)
        L26:
            r3.c(r0)
            return
    }

    public final void h(V1.b r8) {
            r7 = this;
            boolean r0 = r8.f23329e
            if (r0 == 0) goto Lc
            V1.g r0 = r8.f23325a
            float r8 = r8.f23326b
            r0.n(r7, r8)
            goto L1d
        Lc:
            V1.b[] r0 = r7.f23340g
            int r1 = r7.f23344k
            r0[r1] = r8
            V1.g r0 = r8.f23325a
            r0.f23359c = r1
            int r1 = r1 + 1
            r7.f23344k = r1
            r0.o(r7, r8)
        L1d:
            boolean r8 = r7.f23335b
            if (r8 == 0) goto L7f
            r8 = 0
            r0 = r8
        L23:
            int r1 = r7.f23344k
            if (r0 >= r1) goto L7d
            V1.b[] r1 = r7.f23340g
            r1 = r1[r0]
            if (r1 != 0) goto L34
            java.io.PrintStream r1 = java.lang.System.out
            java.lang.String r2 = "WTF"
            r1.println(r2)
        L34:
            V1.b[] r1 = r7.f23340g
            r1 = r1[r0]
            if (r1 == 0) goto L7a
            boolean r2 = r1.f23329e
            if (r2 == 0) goto L7a
            V1.g r2 = r1.f23325a
            float r3 = r1.f23326b
            r2.n(r7, r3)
            V1.c r2 = r7.f23345m
            V1.e r2 = r2.f23330a
            r2.a(r1)
            V1.b[] r1 = r7.f23340g
            r2 = 0
            r1[r0] = r2
            int r1 = r0 + 1
            r3 = r1
        L54:
            int r4 = r7.f23344k
            if (r1 >= r4) goto L6e
            V1.b[] r3 = r7.f23340g
            int r4 = r1 + (-1)
            r5 = r3[r1]
            r3[r4] = r5
            V1.g r3 = r5.f23325a
            int r5 = r3.f23359c
            if (r5 != r1) goto L68
            r3.f23359c = r4
        L68:
            int r3 = r1 + 1
            r6 = r3
            r3 = r1
            r1 = r6
            goto L54
        L6e:
            if (r3 >= r4) goto L74
            V1.b[] r1 = r7.f23340g
            r1[r3] = r2
        L74:
            int r4 = r4 + (-1)
            r7.f23344k = r4
            int r0 = r0 + (-1)
        L7a:
            int r0 = r0 + 1
            goto L23
        L7d:
            r7.f23335b = r8
        L7f:
            return
    }

    public final void i() {
            r3 = this;
            r0 = 0
        L1:
            int r1 = r3.f23344k
            if (r0 >= r1) goto L12
            V1.b[] r1 = r3.f23340g
            r1 = r1[r0]
            V1.g r2 = r1.f23325a
            float r1 = r1.f23326b
            r2.f23361e = r1
            int r0 = r0 + 1
            goto L1
        L12:
            return
    }

    public final V1.g j(int r4) {
            r3 = this;
            int r0 = r3.f23343j
            int r0 = r0 + 1
            int r1 = r3.f23339f
            if (r0 < r1) goto Lb
            r3.o()
        Lb:
            V1.g$a r0 = V1.g.a.ERROR
            V1.g r0 = r3.a(r0)
            int r1 = r3.f23336c
            int r1 = r1 + 1
            r3.f23336c = r1
            int r2 = r3.f23343j
            int r2 = r2 + 1
            r3.f23343j = r2
            r0.f23358b = r1
            r0.f23360d = r4
            V1.c r4 = r3.f23345m
            V1.g[] r4 = r4.f23332c
            r4[r1] = r0
            V1.f r3 = r3.f23337d
            V1.f$b r4 = r3.f23354i
            r4.f23355a = r0
            float[] r4 = r0.f23364h
            r1 = 0
            java.util.Arrays.fill(r4, r1)
            int r1 = r0.f23360d
            r2 = 1065353216(0x3f800000, float:1.0)
            r4[r1] = r2
            r3.j(r0)
            return r0
    }

    public final V1.g k(java.lang.Object r5) {
            r4 = this;
            if (r5 != 0) goto L3
            goto L4c
        L3:
            int r0 = r4.f23343j
            int r0 = r0 + 1
            int r1 = r4.f23339f
            if (r0 < r1) goto Le
            r4.o()
        Le:
            boolean r0 = r5 instanceof p048c2.d
            if (r0 == 0) goto L4c
            c2.d r5 = (p048c2.d) r5
            V1.g r0 = r5.f36400i
            if (r0 != 0) goto L1d
            r5.k()
            V1.g r0 = r5.f36400i
        L1d:
            int r5 = r0.f23358b
            V1.c r1 = r4.f23345m
            r2 = -1
            if (r5 == r2) goto L30
            int r3 = r4.f23336c
            if (r5 > r3) goto L30
            V1.g[] r3 = r1.f23332c
            r3 = r3[r5]
            if (r3 != 0) goto L2f
            goto L30
        L2f:
            return r0
        L30:
            if (r5 == r2) goto L35
            r0.g()
        L35:
            int r5 = r4.f23336c
            int r5 = r5 + 1
            r4.f23336c = r5
            int r2 = r4.f23343j
            int r2 = r2 + 1
            r4.f23343j = r2
            r0.f23358b = r5
            V1.g$a r4 = V1.g.a.UNRESTRICTED
            r0.f23365j = r4
            V1.g[] r4 = r1.f23332c
            r4[r5] = r0
            return r0
        L4c:
            r4 = 0
            return r4
    }

    public final V1.b l() {
            r5 = this;
            V1.c r5 = r5.f23345m
            V1.e r0 = r5.f23330a
            int r1 = r0.f23350b
            r2 = 0
            if (r1 <= 0) goto L14
            int r1 = r1 + (-1)
            java.lang.Object[] r3 = r0.f23349a
            r4 = r3[r1]
            r3[r1] = r2
            r0.f23350b = r1
            goto L15
        L14:
            r4 = r2
        L15:
            V1.b r4 = (V1.b) r4
            if (r4 != 0) goto L1f
            V1.b r4 = new V1.b
            r4.<init>(r5)
            goto L2c
        L1f:
            r4.f23325a = r2
            V1.b$a r5 = r4.f23328d
            r5.clear()
            r5 = 0
            r4.f23326b = r5
            r5 = 0
            r4.f23329e = r5
        L2c:
            return r4
    }

    public final V1.g m() {
            r3 = this;
            int r0 = r3.f23343j
            int r0 = r0 + 1
            int r1 = r3.f23339f
            if (r0 < r1) goto Lb
            r3.o()
        Lb:
            V1.g$a r0 = V1.g.a.SLACK
            V1.g r0 = r3.a(r0)
            int r1 = r3.f23336c
            int r1 = r1 + 1
            r3.f23336c = r1
            int r2 = r3.f23343j
            int r2 = r2 + 1
            r3.f23343j = r2
            r0.f23358b = r1
            V1.c r3 = r3.f23345m
            V1.g[] r3 = r3.f23332c
            r3[r1] = r0
            return r0
    }

    public final void o() {
            r3 = this;
            int r0 = r3.f23338e
            int r0 = r0 * 2
            r3.f23338e = r0
            V1.b[] r1 = r3.f23340g
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r0)
            V1.b[] r0 = (V1.b[]) r0
            r3.f23340g = r0
            V1.c r0 = r3.f23345m
            V1.g[] r1 = r0.f23332c
            int r2 = r3.f23338e
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r2)
            V1.g[] r1 = (V1.g[]) r1
            r0.f23332c = r1
            int r0 = r3.f23338e
            boolean[] r1 = new boolean[r0]
            r3.f23342i = r1
            r3.f23339f = r0
            r3.l = r0
            return
    }

    public final void p() throws java.lang.Exception {
            r3 = this;
            V1.f r0 = r3.f23337d
            boolean r1 = r0.e()
            if (r1 == 0) goto Lc
            r3.i()
            return
        Lc:
            boolean r1 = r3.f23341h
            if (r1 == 0) goto L28
            r1 = 0
        L11:
            int r2 = r3.f23344k
            if (r1 >= r2) goto L24
            V1.b[] r2 = r3.f23340g
            r2 = r2[r1]
            boolean r2 = r2.f23329e
            if (r2 != 0) goto L21
            r3.q(r0)
            return
        L21:
            int r1 = r1 + 1
            goto L11
        L24:
            r3.i()
            return
        L28:
            r3.q(r0)
            return
    }

    public final void q(V1.f r19) throws java.lang.Exception {
            r18 = this;
            r0 = r18
            r2 = 0
        L3:
            int r3 = r0.f23344k
            if (r2 >= r3) goto Laf
            V1.b[] r3 = r0.f23340g
            r3 = r3[r2]
            V1.g r4 = r3.f23325a
            V1.g$a r4 = r4.f23365j
            V1.g$a r5 = V1.g.a.UNRESTRICTED
            if (r4 != r5) goto L15
            goto Lab
        L15:
            float r3 = r3.f23326b
            r4 = 0
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 >= 0) goto Lab
            r2 = 0
            r3 = 0
        L1e:
            if (r2 != 0) goto Laf
            r5 = 1
            int r3 = r3 + r5
            r6 = -1
            r7 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r9 = r6
            r10 = r9
            r8 = 0
            r11 = 0
        L2a:
            int r12 = r0.f23344k
            if (r8 >= r12) goto L85
            V1.b[] r12 = r0.f23340g
            r12 = r12[r8]
            V1.g r13 = r12.f23325a
            V1.g$a r13 = r13.f23365j
            V1.g$a r14 = V1.g.a.UNRESTRICTED
            if (r13 != r14) goto L3b
            goto L80
        L3b:
            boolean r13 = r12.f23329e
            if (r13 == 0) goto L40
            goto L80
        L40:
            float r13 = r12.f23326b
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r13 >= 0) goto L80
            V1.b$a r13 = r12.f23328d
            int r13 = r13.e()
            r14 = 0
        L4d:
            if (r14 >= r13) goto L80
            V1.b$a r15 = r12.f23328d
            V1.g r15 = r15.a(r14)
            V1.b$a r1 = r12.f23328d
            float r1 = r1.h(r15)
            int r16 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r16 > 0) goto L60
            goto L7b
        L60:
            r4 = 0
        L61:
            r5 = 9
            if (r4 >= r5) goto L7b
            float[] r5 = r15.f23363g
            r5 = r5[r4]
            float r5 = r5 / r1
            int r17 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r17 >= 0) goto L70
            if (r4 == r11) goto L72
        L70:
            if (r4 <= r11) goto L78
        L72:
            int r7 = r15.f23358b
            r11 = r4
            r10 = r7
            r9 = r8
            r7 = r5
        L78:
            int r4 = r4 + 1
            goto L61
        L7b:
            int r14 = r14 + 1
            r4 = 0
            r5 = 1
            goto L4d
        L80:
            int r8 = r8 + 1
            r4 = 0
            r5 = 1
            goto L2a
        L85:
            if (r9 == r6) goto La0
            V1.b[] r1 = r0.f23340g
            r1 = r1[r9]
            V1.g r4 = r1.f23325a
            r4.f23359c = r6
            V1.c r4 = r0.f23345m
            V1.g[] r4 = r4.f23332c
            r4 = r4[r10]
            r1.g(r4)
            V1.g r4 = r1.f23325a
            r4.f23359c = r9
            r4.o(r0, r1)
            goto La1
        La0:
            r2 = 1
        La1:
            int r1 = r0.f23343j
            int r1 = r1 / 2
            if (r3 <= r1) goto La8
            r2 = 1
        La8:
            r4 = 0
            goto L1e
        Lab:
            int r2 = r2 + 1
            goto L3
        Laf:
            r18.r(r19)
            r0.i()
            return
    }

    public final void r(V1.b r12) {
            r11 = this;
            r0 = 0
            r1 = r0
        L2:
            int r2 = r11.f23343j
            if (r1 >= r2) goto Ld
            boolean[] r2 = r11.f23342i
            r2[r1] = r0
            int r1 = r1 + 1
            goto L2
        Ld:
            r1 = r0
            r2 = r1
        Lf:
            if (r1 != 0) goto L8d
            r3 = 1
            int r2 = r2 + r3
            int r4 = r11.f23343j
            int r4 = r4 * 2
            if (r2 < r4) goto L1b
            goto L8d
        L1b:
            V1.g r4 = r12.f23325a
            if (r4 == 0) goto L25
            boolean[] r5 = r11.f23342i
            int r4 = r4.f23358b
            r5[r4] = r3
        L25:
            boolean[] r4 = r11.f23342i
            V1.g r4 = r12.a(r4)
            if (r4 == 0) goto L38
            boolean[] r5 = r11.f23342i
            int r6 = r4.f23358b
            boolean r7 = r5[r6]
            if (r7 == 0) goto L36
            goto L8d
        L36:
            r5[r6] = r3
        L38:
            if (r4 == 0) goto L8b
            r3 = -1
            r5 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r6 = r0
            r7 = r3
        L40:
            int r8 = r11.f23344k
            if (r6 >= r8) goto L76
            V1.b[] r8 = r11.f23340g
            r8 = r8[r6]
            V1.g r9 = r8.f23325a
            V1.g$a r9 = r9.f23365j
            V1.g$a r10 = V1.g.a.UNRESTRICTED
            if (r9 != r10) goto L51
            goto L73
        L51:
            boolean r9 = r8.f23329e
            if (r9 == 0) goto L56
            goto L73
        L56:
            V1.b$a r9 = r8.f23328d
            boolean r9 = r9.i(r4)
            if (r9 == 0) goto L73
            V1.b$a r9 = r8.f23328d
            float r9 = r9.h(r4)
            r10 = 0
            int r10 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r10 >= 0) goto L73
            float r8 = r8.f23326b
            float r8 = -r8
            float r8 = r8 / r9
            int r9 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r9 >= 0) goto L73
            r7 = r6
            r5 = r8
        L73:
            int r6 = r6 + 1
            goto L40
        L76:
            if (r7 <= r3) goto Lf
            V1.b[] r5 = r11.f23340g
            r5 = r5[r7]
            V1.g r6 = r5.f23325a
            r6.f23359c = r3
            r5.g(r4)
            V1.g r3 = r5.f23325a
            r3.f23359c = r7
            r3.o(r11, r5)
            goto Lf
        L8b:
            r1 = r3
            goto Lf
        L8d:
            return
    }

    public final void s() {
            r3 = this;
            r0 = 0
        L1:
            int r1 = r3.f23344k
            if (r0 >= r1) goto L1a
            V1.b[] r1 = r3.f23340g
            r1 = r1[r0]
            if (r1 == 0) goto L12
            V1.c r2 = r3.f23345m
            V1.e r2 = r2.f23330a
            r2.a(r1)
        L12:
            V1.b[] r1 = r3.f23340g
            r2 = 0
            r1[r0] = r2
            int r0 = r0 + 1
            goto L1
        L1a:
            return
    }

    public final void t() {
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            V1.c r2 = r10.f23345m
            V1.g[] r3 = r2.f23332c
            int r4 = r3.length
            if (r1 >= r4) goto L13
            r2 = r3[r1]
            if (r2 == 0) goto L10
            r2.g()
        L10:
            int r1 = r1 + 1
            goto L2
        L13:
            V1.e r1 = r2.f23331b
            V1.g[] r3 = r10.f23346n
            int r4 = r10.f23347o
            r1.getClass()
            int r5 = r3.length
            if (r4 <= r5) goto L20
            int r4 = r3.length
        L20:
            r5 = r0
        L21:
            if (r5 >= r4) goto L35
            r6 = r3[r5]
            int r7 = r1.f23350b
            java.lang.Object[] r8 = r1.f23349a
            int r9 = r8.length
            if (r7 >= r9) goto L32
            r8[r7] = r6
            int r7 = r7 + 1
            r1.f23350b = r7
        L32:
            int r5 = r5 + 1
            goto L21
        L35:
            r10.f23347o = r0
            V1.g[] r1 = r2.f23332c
            r3 = 0
            java.util.Arrays.fill(r1, r3)
            r10.f23336c = r0
            V1.f r1 = r10.f23337d
            r1.f23353h = r0
            r3 = 0
            r1.f23326b = r3
            r1 = 1
            r10.f23343j = r1
            r1 = r0
        L4a:
            int r3 = r10.f23344k
            if (r1 >= r3) goto L55
            V1.b[] r3 = r10.f23340g
            r3 = r3[r1]
            int r1 = r1 + 1
            goto L4a
        L55:
            r10.s()
            r10.f23344k = r0
            V1.b r0 = new V1.b
            r0.<init>(r2)
            r10.f23348p = r0
            return
    }
}
