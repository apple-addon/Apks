package Qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r0 extends Rj.d<Qj.o0<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f16206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Nj.C1709l f16207b;

    public r0() {
            r2 = this;
            r2.<init>()
            r0 = -1
            r2.f16206a = r0
            return
    }

    @Override // Rj.d
    public final boolean a(Rj.AbstractC2044b r5) {
            r4 = this;
            Qj.o0 r5 = (Qj.o0) r5
            long r0 = r4.f16206a
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto Lc
            r4 = 0
            return r4
        Lc:
            long r0 = r5.f16147j
            long r2 = r5.f16148k
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 >= 0) goto L16
            r5.f16148k = r0
        L16:
            r4.f16206a = r0
            r4 = 1
            return r4
    }

    @Override // Rj.d
    public final kotlin.coroutines.Continuation[] b(Rj.AbstractC2044b r5) {
            r4 = this;
            Qj.o0 r5 = (Qj.o0) r5
            long r0 = r4.f16206a
            r2 = -1
            r4.f16206a = r2
            r2 = 0
            r4.f16207b = r2
            kotlin.coroutines.Continuation[] r4 = r5.v(r0)
            return r4
    }
}
