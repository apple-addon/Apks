package I;

import I.AbstractC1262s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r1<V extends I.AbstractC1262s> implements I.j1<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I.n1<V> f6850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I.EnumC1242h0 f6851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f6853d;

    public r1(I.n1 r3, I.EnumC1242h0 r4, long r5) {
            r2 = this;
            r2.<init>()
            r2.f6850a = r3
            r2.f6851b = r4
            int r4 = r3.e()
            int r3 = r3.g()
            int r3 = r3 + r4
            long r3 = (long) r3
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r3 * r0
            r2.f6852c = r3
            long r5 = r5 * r0
            r2.f6853d = r5
            return
    }

    @Override // I.j1
    public final boolean a() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // I.j1
    public final long b(V r1, V r2, V r3) {
            r0 = this;
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            return r0
    }

    public final long c(long r9) {
            r8 = this;
            long r0 = r8.f6853d
            long r2 = r9 + r0
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 > 0) goto Lb
            return r4
        Lb:
            long r9 = r9 + r0
            long r0 = r8.f6852c
            long r2 = r9 / r0
            I.h0 r8 = r8.f6851b
            I.h0 r6 = I.EnumC1242h0.Restart
            if (r8 == r6) goto L25
            r8 = 2
            long r6 = (long) r8
            long r6 = r2 % r6
            int r8 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r8 != 0) goto L1f
            goto L25
        L1f:
            r4 = 1
            long r2 = r2 + r4
            long r2 = r2 * r0
            long r2 = r2 - r9
            return r2
        L25:
            long r2 = r2 * r0
            long r9 = r9 - r2
            return r9
    }

    public final V f(long r11, V r13, V r14, V r15) {
            r10 = this;
            long r0 = r10.f6853d
            long r11 = r11 + r0
            long r2 = r10.f6852c
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r11 <= 0) goto L15
            I.n1<V extends I.s> r4 = r10.f6850a
            long r5 = r2 - r0
            r7 = r13
            r9 = r14
            r8 = r15
            I.s r10 = r4.i(r5, r7, r8, r9)
            return r10
        L15:
            r9 = r14
            return r9
    }

    @Override // I.j1
    public final V h(long r7, V r9, V r10, V r11) {
            r6 = this;
            r1 = r7
            long r7 = r6.c(r1)
            r0 = r6
            r3 = r9
            r5 = r10
            r4 = r11
            I.s r11 = r0.f(r1, r3, r4, r5)
            I.n1<V extends I.s> r6 = r0.f6850a
            I.s r6 = r6.h(r7, r9, r10, r11)
            return r6
    }

    @Override // I.j1
    public final V i(long r7, V r9, V r10, V r11) {
            r6 = this;
            r1 = r7
            long r7 = r6.c(r1)
            r0 = r6
            r3 = r9
            r5 = r10
            r4 = r11
            I.s r11 = r0.f(r1, r3, r4, r5)
            I.n1<V extends I.s> r6 = r0.f6850a
            I.s r6 = r6.i(r7, r9, r10, r11)
            return r6
    }
}
