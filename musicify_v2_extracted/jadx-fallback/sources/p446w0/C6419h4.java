package p446w0;

/* JADX INFO: renamed from: w0.h4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6419h4 implements p154h1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p446w0.C6461n4 f79210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Float, kotlin.Unit> f79211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O.D0 f79212c;

    public C6419h4(p446w0.C6461n4 r1, p308oi.l<? super java.lang.Float, kotlin.Unit> r2, O.D0 r3) {
            r0 = this;
            r0.<init>()
            r0.f79210a = r1
            r0.f79211b = r2
            r0.f79212c = r3
            return
    }

    @Override // p154h1.a
    public final java.lang.Object F1(long r4, kotlin.coroutines.Continuation<? super O1.s> r6) {
            r3 = this;
            O.D0 r6 = r3.f79212c
            O.D0 r0 = O.D0.Horizontal
            if (r6 != r0) goto Lb
            float r6 = O1.s.b(r4)
            goto Lf
        Lb:
            float r6 = O1.s.c(r4)
        Lf:
            w0.n4 r0 = r3.f79210a
            x0.v<w0.o4> r1 = r0.f79432d
            float r1 = r1.g()
            x0.v<w0.o4> r0 = r0.f79432d
            x0.V r0 = r0.e()
            float r0 = r0.d()
            r2 = 0
            int r2 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r2 >= 0) goto L35
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L35
            java.lang.Float r0 = new java.lang.Float
            r0.<init>(r6)
            oi.l<java.lang.Float, kotlin.Unit> r3 = r3.f79211b
            r3.invoke(r0)
            goto L37
        L35:
            r4 = 0
        L37:
            O1.s r3 = new O1.s
            r3.<init>(r4)
            return r3
    }

    @Override // p154h1.a
    public final long V(int r3, long r4) {
            r2 = this;
            O.D0 r0 = r2.f79212c
            O.D0 r1 = O.D0.Horizontal
            if (r0 != r1) goto Lf
            r0 = 32
            long r4 = r4 >> r0
        L9:
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            goto L16
        Lf:
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r0
            goto L9
        L16:
            r5 = 0
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r5 >= 0) goto L2b
            r5 = 1
            if (r3 != r5) goto L2b
            w0.n4 r3 = r2.f79210a
            x0.v<w0.o4> r3 = r3.f79432d
            float r3 = r3.d(r4)
            long r2 = r2.a(r3)
            return r2
        L2b:
            r2 = 0
            return r2
    }

    public final long a(float r5) {
            r4 = this;
            O.D0 r0 = O.D0.Horizontal
            r1 = 0
            O.D0 r4 = r4.f79212c
            if (r4 != r0) goto L9
            r0 = r5
            goto La
        L9:
            r0 = r1
        La:
            O.D0 r2 = O.D0.Vertical
            if (r4 != r2) goto Lf
            goto L10
        Lf:
            r5 = r1
        L10:
            int r4 = java.lang.Float.floatToRawIntBits(r0)
            long r0 = (long) r4
            int r4 = java.lang.Float.floatToRawIntBits(r5)
            long r4 = (long) r4
            r2 = 32
            long r0 = r0 << r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            return r4
    }

    @Override // p154h1.a
    public final long w0(int r1, long r2, long r4) {
            r0 = this;
            r2 = 1
            if (r1 != r2) goto L27
            w0.n4 r1 = r0.f79210a
            x0.v<w0.o4> r1 = r1.f79432d
            O.D0 r2 = r0.f79212c
            O.D0 r3 = O.D0.Horizontal
            if (r2 != r3) goto L17
            r2 = 32
            long r2 = r4 >> r2
        L11:
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            goto L1e
        L17:
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            goto L11
        L1e:
            float r1 = r1.d(r2)
            long r0 = r0.a(r1)
            return r0
        L27:
            r0 = 0
            return r0
    }

    @Override // p154h1.a
    public final java.lang.Object z(long r1, long r3, kotlin.coroutines.Continuation<? super O1.s> r5) {
            r0 = this;
            O.D0 r1 = r0.f79212c
            O.D0 r2 = O.D0.Horizontal
            if (r1 != r2) goto Lb
            float r1 = O1.s.b(r3)
            goto Lf
        Lb:
            float r1 = O1.s.c(r3)
        Lf:
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r1)
            oi.l<java.lang.Float, kotlin.Unit> r0 = r0.f79211b
            r0.invoke(r2)
            O1.s r0 = new O1.s
            r0.<init>(r3)
            return r0
    }
}
