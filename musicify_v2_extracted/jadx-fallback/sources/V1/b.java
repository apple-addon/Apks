package V1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class b implements V1.d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public V1.g f23325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f23326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList<V1.g> f23327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V1.b.a f23328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f23329e;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        V1.g a(int r1);

        void b();

        float c(V1.g r1, boolean r2);

        void clear();

        float d(V1.b r1, boolean r2);

        int e();

        void f(V1.g r1, float r2, boolean r3);

        float g(int r1);

        float h(V1.g r1);

        boolean i(V1.g r1);

        void j(V1.g r1, float r2);

        void k(float r1);
    }

    public b() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f23325a = r0
            r0 = 0
            r1.f23326b = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f23327c = r0
            r0 = 0
            r1.f23329e = r0
            return
    }

    public b(V1.c r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f23325a = r0
            r0 = 0
            r1.f23326b = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f23327c = r0
            r0 = 0
            r1.f23329e = r0
            V1.a r0 = new V1.a
            r0.<init>(r1, r2)
            r1.f23328d = r0
            return
    }

    @Override // V1.d.a
    public V1.g a(boolean[] r2) {
            r1 = this;
            r0 = 0
            V1.g r1 = r1.f(r2, r0)
            return r1
    }

    public final void b(V1.d r4, int r5) {
            r3 = this;
            V1.b$a r0 = r3.f23328d
            V1.g r1 = r4.j(r5)
            r2 = 1065353216(0x3f800000, float:1.0)
            r0.j(r1, r2)
            V1.b$a r3 = r3.f23328d
            V1.g r4 = r4.j(r5)
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            r3.j(r4, r5)
            return
    }

    public final void c(V1.g r3, V1.g r4, V1.g r5, int r6) {
            r2 = this;
            r0 = 0
            if (r6 == 0) goto Lb
            if (r6 >= 0) goto L8
            int r6 = r6 * (-1)
            r0 = 1
        L8:
            float r6 = (float) r6
            r2.f23326b = r6
        Lb:
            r6 = 1065353216(0x3f800000, float:1.0)
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r0 != 0) goto L21
            V1.b$a r0 = r2.f23328d
            r0.j(r3, r1)
            V1.b$a r3 = r2.f23328d
            r3.j(r4, r6)
            V1.b$a r2 = r2.f23328d
            r2.j(r5, r6)
            return
        L21:
            V1.b$a r0 = r2.f23328d
            r0.j(r3, r6)
            V1.b$a r3 = r2.f23328d
            r3.j(r4, r1)
            V1.b$a r2 = r2.f23328d
            r2.j(r5, r1)
            return
    }

    public final void d(V1.g r3, V1.g r4, V1.g r5, int r6) {
            r2 = this;
            r0 = 0
            if (r6 == 0) goto Lb
            if (r6 >= 0) goto L8
            int r6 = r6 * (-1)
            r0 = 1
        L8:
            float r6 = (float) r6
            r2.f23326b = r6
        Lb:
            r6 = 1065353216(0x3f800000, float:1.0)
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r0 != 0) goto L21
            V1.b$a r0 = r2.f23328d
            r0.j(r3, r1)
            V1.b$a r3 = r2.f23328d
            r3.j(r4, r6)
            V1.b$a r2 = r2.f23328d
            r2.j(r5, r1)
            return
        L21:
            V1.b$a r0 = r2.f23328d
            r0.j(r3, r6)
            V1.b$a r3 = r2.f23328d
            r3.j(r4, r1)
            V1.b$a r2 = r2.f23328d
            r2.j(r5, r6)
            return
    }

    public boolean e() {
            r2 = this;
            V1.g r0 = r2.f23325a
            if (r0 != 0) goto L15
            float r0 = r2.f23326b
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L15
            V1.b$a r2 = r2.f23328d
            int r2 = r2.e()
            if (r2 != 0) goto L15
            r2 = 1
            return r2
        L15:
            r2 = 0
            return r2
    }

    public final V1.g f(boolean[] r10, V1.g r11) {
            r9 = this;
            V1.b$a r0 = r9.f23328d
            int r0 = r0.e()
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = r1
        La:
            if (r3 >= r0) goto L39
            V1.b$a r5 = r9.f23328d
            float r5 = r5.g(r3)
            int r6 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r6 >= 0) goto L36
            V1.b$a r6 = r9.f23328d
            V1.g r6 = r6.a(r3)
            if (r10 == 0) goto L24
            int r7 = r6.f23358b
            boolean r7 = r10[r7]
            if (r7 != 0) goto L36
        L24:
            if (r6 == r11) goto L36
            V1.g$a r7 = r6.f23365j
            V1.g$a r8 = V1.g.a.SLACK
            if (r7 == r8) goto L30
            V1.g$a r8 = V1.g.a.ERROR
            if (r7 != r8) goto L36
        L30:
            int r7 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r7 >= 0) goto L36
            r4 = r5
            r2 = r6
        L36:
            int r3 = r3 + 1
            goto La
        L39:
            return r2
    }

    public final void g(V1.g r4) {
            r3 = this;
            V1.g r0 = r3.f23325a
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r0 == 0) goto L13
            V1.b$a r2 = r3.f23328d
            r2.j(r0, r1)
            V1.g r0 = r3.f23325a
            r2 = -1
            r0.f23359c = r2
            r0 = 0
            r3.f23325a = r0
        L13:
            V1.b$a r0 = r3.f23328d
            r2 = 1
            float r0 = r0.c(r4, r2)
            float r0 = r0 * r1
            r3.f23325a = r4
            r4 = 1065353216(0x3f800000, float:1.0)
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 != 0) goto L24
            return
        L24:
            float r4 = r3.f23326b
            float r4 = r4 / r0
            r3.f23326b = r4
            V1.b$a r3 = r3.f23328d
            r3.k(r0)
            return
    }

    public final void h(V1.d r4, V1.g r5, boolean r6) {
            r3 = this;
            if (r5 == 0) goto L2c
            boolean r0 = r5.f23362f
            if (r0 != 0) goto L7
            goto L2c
        L7:
            V1.b$a r0 = r3.f23328d
            float r0 = r0.h(r5)
            float r1 = r3.f23326b
            float r2 = r5.f23361e
            float r2 = r2 * r0
            float r2 = r2 + r1
            r3.f23326b = r2
            V1.b$a r0 = r3.f23328d
            r0.c(r5, r6)
            if (r6 == 0) goto L1f
            r5.e(r3)
        L1f:
            V1.b$a r5 = r3.f23328d
            int r5 = r5.e()
            if (r5 != 0) goto L2c
            r5 = 1
            r3.f23329e = r5
            r4.f23335b = r5
        L2c:
            return
    }

    public void i(V1.d r4, V1.b r5, boolean r6) {
            r3 = this;
            V1.b$a r0 = r3.f23328d
            float r0 = r0.d(r5, r6)
            float r1 = r3.f23326b
            float r2 = r5.f23326b
            float r2 = r2 * r0
            float r2 = r2 + r1
            r3.f23326b = r2
            if (r6 == 0) goto L15
            V1.g r5 = r5.f23325a
            r5.e(r3)
        L15:
            V1.g r5 = r3.f23325a
            if (r5 == 0) goto L26
            V1.b$a r5 = r3.f23328d
            int r5 = r5.e()
            if (r5 != 0) goto L26
            r5 = 1
            r3.f23329e = r5
            r4.f23335b = r5
        L26:
            return
    }

    public java.lang.String toString() {
            r10 = this;
            V1.g r0 = r10.f23325a
            if (r0 != 0) goto L7
            java.lang.String r0 = "0"
            goto L17
        L7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = ""
            r0.<init>(r1)
            V1.g r1 = r10.f23325a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L17:
            java.lang.String r1 = " = "
            java.lang.String r0 = A.c.d(r0, r1)
            float r1 = r10.f23326b
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L35
            java.lang.StringBuilder r0 = G3.f.c(r0)
            float r1 = r10.f23326b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = r3
            goto L36
        L35:
            r1 = r4
        L36:
            V1.b$a r5 = r10.f23328d
            int r5 = r5.e()
        L3c:
            if (r4 >= r5) goto L9c
            V1.b$a r6 = r10.f23328d
            V1.g r6 = r6.a(r4)
            if (r6 != 0) goto L47
            goto L99
        L47:
            V1.b$a r7 = r10.f23328d
            float r7 = r7.g(r4)
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 != 0) goto L52
            goto L99
        L52:
            java.lang.String r6 = r6.toString()
            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 != 0) goto L66
            int r1 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r1 >= 0) goto L76
            java.lang.String r1 = "- "
            java.lang.String r0 = A.c.d(r0, r1)
        L64:
            float r7 = r7 * r9
            goto L76
        L66:
            if (r8 <= 0) goto L6f
            java.lang.String r1 = " + "
            java.lang.String r0 = A.c.d(r0, r1)
            goto L76
        L6f:
            java.lang.String r1 = " - "
            java.lang.String r0 = A.c.d(r0, r1)
            goto L64
        L76:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 != 0) goto L81
            java.lang.String r0 = A.c.d(r0, r6)
            goto L98
        L81:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = r1.toString()
        L98:
            r1 = r3
        L99:
            int r4 = r4 + 1
            goto L3c
        L9c:
            if (r1 != 0) goto La5
            java.lang.String r10 = "0.0"
            java.lang.String r10 = A.c.d(r0, r10)
            return r10
        La5:
            return r0
    }
}
