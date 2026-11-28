package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class m0<T, B> {
    public m0() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract void a(int r1, int r2, java.lang.Object r3);

    public abstract void b(int r1, long r2, java.lang.Object r4);

    public abstract void c(B r1, int r2, T r3);

    public abstract void d(B r1, int r2, androidx.glance.appwidget.protobuf.AbstractC2886i r3);

    public abstract void e(int r1, long r2, java.lang.Object r4);

    public abstract androidx.glance.appwidget.protobuf.n0 f(java.lang.Object r1);

    public abstract androidx.glance.appwidget.protobuf.n0 g(java.lang.Object r1);

    public abstract int h(T r1);

    public abstract int i(T r1);

    public abstract void j(java.lang.Object r1);

    public abstract androidx.glance.appwidget.protobuf.n0 k(java.lang.Object r1, java.lang.Object r2);

    public final boolean l(int r7, androidx.glance.appwidget.protobuf.C2888k r8, java.lang.Object r9) throws java.io.IOException {
            r6 = this;
            int r0 = r8.f31332b
            int r1 = r0 >>> 3
            r0 = r0 & 7
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L77
            if (r0 == r3) goto L6a
            r4 = 2
            if (r0 == r4) goto L62
            r4 = 3
            r5 = 4
            if (r0 == r4) goto L2b
            if (r0 == r5) goto L2a
            r7 = 5
            if (r0 != r7) goto L25
            r8.v(r7)
            androidx.glance.appwidget.protobuf.j r7 = r8.f31331a
            int r7 = r7.l()
            r6.a(r1, r7, r9)
            return r3
        L25:
            androidx.glance.appwidget.protobuf.A$a r6 = androidx.glance.appwidget.protobuf.A.c()
            throw r6
        L2a:
            return r2
        L2b:
            androidx.glance.appwidget.protobuf.n0 r0 = r6.m()
            int r2 = r1 << 3
            r2 = r2 | r5
            int r7 = r7 + r3
            r4 = 100
            if (r7 >= r4) goto L5a
        L37:
            int r4 = r8.a()
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r5) goto L46
            boolean r4 = r6.l(r7, r8, r0)
            if (r4 != 0) goto L37
        L46:
            int r7 = r8.f31332b
            if (r2 != r7) goto L52
            androidx.glance.appwidget.protobuf.n0 r7 = r6.p(r0)
            r6.c(r9, r1, r7)
            return r3
        L52:
            androidx.glance.appwidget.protobuf.A r6 = new androidx.glance.appwidget.protobuf.A
            java.lang.String r7 = "Protocol message end-group tag did not match expected tag."
            r6.<init>(r7)
            throw r6
        L5a:
            androidx.glance.appwidget.protobuf.A r6 = new androidx.glance.appwidget.protobuf.A
            java.lang.String r7 = "Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit."
            r6.<init>(r7)
            throw r6
        L62:
            androidx.glance.appwidget.protobuf.i r7 = r8.e()
            r6.d(r9, r1, r7)
            return r3
        L6a:
            r8.v(r3)
            androidx.glance.appwidget.protobuf.j r7 = r8.f31331a
            long r7 = r7.m()
            r6.b(r1, r7, r9)
            return r3
        L77:
            r8.v(r2)
            androidx.glance.appwidget.protobuf.j r7 = r8.f31331a
            long r7 = r7.p()
            r6.e(r1, r7, r9)
            return r3
    }

    public abstract androidx.glance.appwidget.protobuf.n0 m();

    public abstract void n(java.lang.Object r1, B r2);

    public abstract void o(java.lang.Object r1, T r2);

    public abstract androidx.glance.appwidget.protobuf.n0 p(java.lang.Object r1);

    public abstract void q(T r1, androidx.glance.appwidget.protobuf.t0 r2) throws java.io.IOException;

    public abstract void r(T r1, androidx.glance.appwidget.protobuf.t0 r2) throws java.io.IOException;
}
