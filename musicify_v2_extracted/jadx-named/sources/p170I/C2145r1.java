package p170I;

import p170I.AbstractC2146s;

/* JADX INFO: renamed from: I.r1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2145r1<V extends AbstractC2146s> implements InterfaceC2121j1<V> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2133n1<V> f6915a;

    /* JADX INFO: renamed from: b */
    public final EnumC2114h0 f6916b;

    /* JADX INFO: renamed from: c */
    public final long f6917c;

    /* JADX INFO: renamed from: d */
    public final long f6918d;

    public C2145r1(InterfaceC2133n1 interfaceC2133n1, EnumC2114h0 enumC2114h0, long j10) {
        this.f6915a = interfaceC2133n1;
        this.f6916b = enumC2114h0;
        this.f6917c = ((long) (interfaceC2133n1.mo3513g() + interfaceC2133n1.mo3512e())) * 1000000;
        this.f6918d = j10 * 1000000;
    }

    @Override // p170I.InterfaceC2121j1
    /* JADX INFO: renamed from: a */
    public final boolean mo1507a() {
        return true;
    }

    @Override // p170I.InterfaceC2121j1
    /* JADX INFO: renamed from: b */
    public final long mo1508b(V v9, V v10, V v11) {
        return Long.MAX_VALUE;
    }

    /* JADX INFO: renamed from: c */
    public final long m3522c(long j10) {
        long j11 = this.f6918d;
        if (j10 + j11 <= 0) {
            return 0L;
        }
        long j12 = j10 + j11;
        long j13 = this.f6917c;
        long j14 = j12 / j13;
        return (this.f6916b == EnumC2114h0.Restart || j14 % ((long) 2) == 0) ? j12 - (j14 * j13) : ((j14 + 1) * j13) - j12;
    }

    /* JADX INFO: renamed from: f */
    public final V m3523f(long j10, V v9, V v10, V v11) {
        long j11 = this.f6918d;
        long j12 = j10 + j11;
        long j13 = this.f6917c;
        return j12 > j13 ? this.f6915a.mo1512i(j13 - j11, v9, v11, v10) : v10;
    }

    @Override // p170I.InterfaceC2121j1
    /* JADX INFO: renamed from: h */
    public final V mo1511h(long j10, V v9, V v10, V v11) {
        return this.f6915a.mo1511h(m3522c(j10), v9, v10, m3523f(j10, v9, v11, v10));
    }

    @Override // p170I.InterfaceC2121j1
    /* JADX INFO: renamed from: i */
    public final V mo1512i(long j10, V v9, V v10, V v11) {
        return this.f6915a.mo1512i(m3522c(j10), v9, v10, m3523f(j10, v9, v11, v10));
    }
}
