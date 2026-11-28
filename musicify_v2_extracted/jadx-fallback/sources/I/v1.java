package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v1 implements I.n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6908a;

    public /* synthetic */ v1(int r1) {
            r0 = this;
            r0.f6908a = r1
            r0.<init>()
            return
    }

    @Override // I.n1
    public int e() {
            r0 = this;
            int r0 = r0.f6908a
            return r0
    }

    @Override // I.n1
    public int g() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // I.j1
    public I.AbstractC1262s h(long r5, I.AbstractC1262s r7, I.AbstractC1262s r8, I.AbstractC1262s r9) {
            r4 = this;
            int r4 = r4.f6908a
            long r0 = (long) r4
            r2 = 1000000(0xf4240, double:4.940656E-318)
            long r0 = r0 * r2
            int r4 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r4 >= 0) goto Lc
            return r7
        Lc:
            return r8
    }

    @Override // I.j1
    public I.AbstractC1262s i(long r1, I.AbstractC1262s r3, I.AbstractC1262s r4, I.AbstractC1262s r5) {
            r0 = this;
            return r5
    }
}
