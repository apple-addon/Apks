package p446w0;

/* JADX INFO: renamed from: w0.w1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6520w1 implements V0.C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p446w0.C6527x1 f79897a;

    public C6520w1(p446w0.C6527x1 r1) {
            r0 = this;
            r0.<init>()
            r0.f79897a = r1
            return
    }

    @Override // V0.C
    public final long a() {
            r5 = this;
            w0.x1 r5 = r5.f79897a
            V0.C r0 = r5.f79960V
            long r0 = r0.a()
            r2 = 16
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto Lf
            return r0
        Lf:
            z0.T r0 = p446w0.C3.f78021a
            java.lang.Object r0 = p291o1.C5567i.a(r5, r0)
            w0.A3 r0 = (p446w0.A3) r0
            if (r0 == 0) goto L20
            long r0 = r0.f77945a
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L20
            return r0
        L20:
            z0.T r0 = p446w0.C6519w0.f79895a
            java.lang.Object r5 = p291o1.C5567i.a(r5, r0)
            V0.y r5 = (V0.C2558y) r5
            long r0 = r5.f23313a
            return r0
    }
}
