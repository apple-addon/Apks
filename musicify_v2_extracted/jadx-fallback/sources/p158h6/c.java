package p158h6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f59059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f59060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f59061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f59062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f59063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final jk.t f59064f;

    public c(jk.D r3) {
            r2 = this;
            r2.<init>()
            ai.m r0 = p020ai.m.NONE
            h6.a r1 = new h6.a
            r1.<init>(r2)
            ai.k r1 = p020ai.l.a(r0, r1)
            r2.f59059a = r1
            h6.b r1 = new h6.b
            r1.<init>(r2)
            ai.k r0 = p020ai.l.a(r0, r1)
            r2.f59060b = r0
            long r0 = r3.l
            r2.f59061c = r0
            long r0 = r3.f61303x
            r2.f59062d = r0
            jk.s r0 = r3.f61297e
            if (r0 == 0) goto L29
            r0 = 1
            goto L2a
        L29:
            r0 = 0
        L2a:
            r2.f59063e = r0
            jk.t r3 = r3.f61298f
            r2.f59064f = r3
            return
    }

    public c(wk.C r12) {
            r11 = this;
            r0 = 1
            r11.<init>()
            ai.m r1 = p020ai.m.NONE
            h6.a r2 = new h6.a
            r2.<init>(r11)
            ai.k r2 = p020ai.l.a(r1, r2)
            r11.f59059a = r2
            h6.b r2 = new h6.b
            r2.<init>(r11)
            ai.k r1 = p020ai.l.a(r1, r2)
            r11.f59060b = r1
            r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.lang.String r3 = r12.o(r1)
            long r3 = java.lang.Long.parseLong(r3)
            r11.f59061c = r3
            java.lang.String r3 = r12.o(r1)
            long r3 = java.lang.Long.parseLong(r3)
            r11.f59062d = r3
            java.lang.String r3 = r12.o(r1)
            int r3 = java.lang.Integer.parseInt(r3)
            r4 = 0
            if (r3 <= 0) goto L42
            r3 = r0
            goto L43
        L42:
            r3 = r4
        L43:
            r11.f59063e = r3
            java.lang.String r3 = r12.o(r1)
            int r3 = java.lang.Integer.parseInt(r3)
            jk.t$a r5 = new jk.t$a
            r5.<init>()
            r6 = r4
        L53:
            if (r6 >= r3) goto L93
            java.lang.String r7 = r12.o(r1)
            android.graphics.Bitmap$Config[] r8 = p276n6.g.f65741a
            r8 = 58
            r9 = 6
            int r8 = Gj.A.N(r7, r8, r4, r9)
            r9 = -1
            if (r8 == r9) goto L83
            java.lang.String r9 = r7.substring(r4, r8)
            java.lang.String r10 = "substring(...)"
            kotlin.jvm.internal.l.f(r9, r10)
            java.lang.CharSequence r9 = Gj.A.k0(r9)
            java.lang.String r9 = r9.toString()
            int r8 = r8 + r0
            java.lang.String r7 = r7.substring(r8)
            kotlin.jvm.internal.l.f(r7, r10)
            r5.d(r9, r7)
            int r6 = r6 + r0
            goto L53
        L83:
            java.lang.String r11 = "Unexpected header: "
            java.lang.String r11 = r11.concat(r7)
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r11 = r11.toString()
            r12.<init>(r11)
            throw r12
        L93:
            jk.t r12 = r5.e()
            r11.f59064f = r12
            return
    }

    public final void a(wk.B r5) {
            r4 = this;
            long r0 = r4.f59061c
            r5.Z(r0)
            r0 = 10
            r5.k0(r0)
            long r1 = r4.f59062d
            r5.Z(r1)
            r5.k0(r0)
            boolean r1 = r4.f59063e
            if (r1 == 0) goto L19
            r1 = 1
            goto L1b
        L19:
            r1 = 0
        L1b:
            r5.Z(r1)
            r5.k0(r0)
            jk.t r4 = r4.f59064f
            int r1 = r4.size()
            long r1 = (long) r1
            r5.Z(r1)
            r5.k0(r0)
            int r1 = r4.size()
            r2 = 0
        L33:
            if (r2 >= r1) goto L4e
            java.lang.String r3 = r4.e(r2)
            r5.P(r3)
            java.lang.String r3 = ": "
            r5.P(r3)
            java.lang.String r3 = r4.q(r2)
            r5.P(r3)
            r5.k0(r0)
            int r2 = r2 + 1
            goto L33
        L4e:
            return
    }
}
