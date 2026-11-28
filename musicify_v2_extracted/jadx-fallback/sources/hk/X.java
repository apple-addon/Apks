package hk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class X extends hk.AbstractC5019a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f59327e;

    public X(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f59327e = r2
            return
    }

    @Override // hk.AbstractC5019a
    public boolean c() {
            r4 = this;
            int r0 = r4.f59330a
            r1 = -1
            r2 = 0
            if (r0 != r1) goto L7
            return r2
        L7:
            java.lang.String r1 = r4.f59327e
            int r3 = r1.length()
            if (r0 >= r3) goto L2e
            char r1 = r1.charAt(r0)
            r3 = 32
            if (r1 == r3) goto L2b
            r3 = 10
            if (r1 == r3) goto L2b
            r3 = 13
            if (r1 == r3) goto L2b
            r3 = 9
            if (r1 != r3) goto L24
            goto L2b
        L24:
            r4.f59330a = r0
            boolean r4 = hk.AbstractC5019a.u(r1)
            return r4
        L2b:
            int r0 = r0 + 1
            goto L7
        L2e:
            r4.f59330a = r0
            return r2
    }

    @Override // hk.AbstractC5019a
    public final java.lang.String e() {
            r6 = this;
            r0 = 34
            r6.h(r0)
            int r1 = r6.f59330a
            java.lang.String r2 = r6.f59327e
            r3 = 4
            int r0 = Gj.A.N(r2, r0, r1, r3)
            r4 = -1
            if (r0 != r4) goto L37
            r6.l()
            int r0 = r6.f59330a
            int r1 = r2.length()
            if (r0 == r1) goto L28
            if (r0 >= 0) goto L1f
            goto L28
        L1f:
            char r1 = r2.charAt(r0)
            java.lang.String r1 = java.lang.String.valueOf(r1)
            goto L2a
        L28:
            java.lang.String r1 = "EOF"
        L2a:
            java.lang.String r2 = "Expected quotation mark '\"', but had '"
            java.lang.String r4 = "' instead"
            java.lang.String r1 = F9.j.c(r2, r1, r4)
            r2 = 0
            hk.AbstractC5019a.r(r6, r1, r0, r2, r3)
            throw r2
        L37:
            r3 = r1
        L38:
            if (r3 >= r0) goto L4c
            char r4 = r2.charAt(r3)
            r5 = 92
            if (r4 != r5) goto L49
            int r0 = r6.f59330a
            java.lang.String r6 = r6.k(r0, r3, r2)
            return r6
        L49:
            int r3 = r3 + 1
            goto L38
        L4c:
            int r3 = r0 + 1
            r6.f59330a = r3
            java.lang.String r6 = r2.substring(r1, r0)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.l.f(r6, r0)
            return r6
    }

    @Override // hk.AbstractC5019a
    public byte f() {
            r4 = this;
            int r0 = r4.f59330a
        L2:
            r1 = -1
            r2 = 10
            java.lang.String r3 = r4.f59327e
            if (r0 == r1) goto L2d
            int r1 = r3.length()
            if (r0 >= r1) goto L2d
            int r1 = r0 + 1
            char r0 = r3.charAt(r0)
            r3 = 32
            if (r0 == r3) goto L2b
            if (r0 == r2) goto L2b
            r2 = 13
            if (r0 == r2) goto L2b
            r2 = 9
            if (r0 != r2) goto L24
            goto L2b
        L24:
            r4.f59330a = r1
            byte r4 = Re.C1906e.c(r0)
            return r4
        L2b:
            r0 = r1
            goto L2
        L2d:
            int r0 = r3.length()
            r4.f59330a = r0
            return r2
    }

    @Override // hk.AbstractC5019a
    public void h(char r6) {
            r5 = this;
            int r0 = r5.f59330a
            r1 = 0
            r2 = -1
            if (r0 == r2) goto L36
        L6:
            java.lang.String r3 = r5.f59327e
            int r4 = r3.length()
            if (r0 >= r4) goto L30
            int r4 = r0 + 1
            char r0 = r3.charAt(r0)
            r3 = 32
            if (r0 == r3) goto L2e
            r3 = 10
            if (r0 == r3) goto L2e
            r3 = 13
            if (r0 == r3) goto L2e
            r3 = 9
            if (r0 != r3) goto L25
            goto L2e
        L25:
            r5.f59330a = r4
            if (r0 != r6) goto L2a
            return
        L2a:
            r5.D(r6)
            throw r1
        L2e:
            r0 = r4
            goto L6
        L30:
            r5.f59330a = r2
            r5.D(r6)
            throw r1
        L36:
            r5.D(r6)
            throw r1
    }

    @Override // hk.AbstractC5019a
    public final java.lang.CharSequence t() {
            r0 = this;
            java.lang.String r0 = r0.f59327e
            return r0
    }

    @Override // hk.AbstractC5019a
    public final java.lang.String v(java.lang.String r5, boolean r6) {
            r4 = this;
            java.lang.String r0 = "keyToMatch"
            kotlin.jvm.internal.l.g(r5, r0)
            int r0 = r4.f59330a
            r1 = 0
            byte r2 = r4.f()     // Catch: java.lang.Throwable -> L3a
            r3 = 6
            if (r2 == r3) goto L14
            r4.f59330a = r0
            r4.f59332c = r1
            return r1
        L14:
            java.lang.String r2 = r4.x(r6)     // Catch: java.lang.Throwable -> L3a
            boolean r5 = kotlin.jvm.internal.l.c(r2, r5)     // Catch: java.lang.Throwable -> L3a
            if (r5 != 0) goto L23
            r4.f59330a = r0
            r4.f59332c = r1
            return r1
        L23:
            r4.f59332c = r1     // Catch: java.lang.Throwable -> L3a
            byte r5 = r4.f()     // Catch: java.lang.Throwable -> L3a
            r2 = 5
            if (r5 == r2) goto L31
            r4.f59330a = r0
            r4.f59332c = r1
            return r1
        L31:
            java.lang.String r5 = r4.x(r6)     // Catch: java.lang.Throwable -> L3a
            r4.f59330a = r0
            r4.f59332c = r1
            return r5
        L3a:
            r5 = move-exception
            r4.f59330a = r0
            r4.f59332c = r1
            throw r5
    }

    @Override // hk.AbstractC5019a
    public final int y(int r1) {
            r0 = this;
            java.lang.String r0 = r0.f59327e
            int r0 = r0.length()
            if (r1 >= r0) goto L9
            return r1
        L9:
            r0 = -1
            return r0
    }

    @Override // hk.AbstractC5019a
    public int z() {
            r3 = this;
            int r0 = r3.f59330a
            r1 = -1
            if (r0 != r1) goto L6
            return r0
        L6:
            java.lang.String r1 = r3.f59327e
            int r2 = r1.length()
            if (r0 >= r2) goto L25
            char r1 = r1.charAt(r0)
            r2 = 32
            if (r1 == r2) goto L22
            r2 = 10
            if (r1 == r2) goto L22
            r2 = 13
            if (r1 == r2) goto L22
            r2 = 9
            if (r1 != r2) goto L25
        L22:
            int r0 = r0 + 1
            goto L6
        L25:
            r3.f59330a = r0
            return r0
    }
}
