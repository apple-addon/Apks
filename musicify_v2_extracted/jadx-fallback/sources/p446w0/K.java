package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f78315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ S.T0 f78316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<S.InterfaceC2050b1, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> f78317c;

    public K(long r1, S.T0 r3, p308oi.q r4) {
            r0 = this;
            r0.<init>()
            r0.f78315a = r1
            r0.f78316b = r3
            r0.f78317c = r4
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r7, java.lang.Integer r8) {
            r6 = this;
            r4 = r7
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r8 = (java.lang.Number) r8
            int r7 = r8.intValue()
            r8 = r7 & 3
            r0 = 2
            r1 = 1
            if (r8 == r0) goto L11
            r8 = r1
            goto L12
        L11:
            r8 = 0
        L12:
            r7 = r7 & r1
            boolean r7 = r4.s(r7, r8)
            if (r7 == 0) goto L3b
            z0.E1 r7 = p446w0.o6.f79570a
            java.lang.Object r7 = r4.y(r7)
            w0.n6 r7 = (p446w0.n6) r7
            z1.X r2 = r7.f79460m
            w0.J r7 = new w0.J
            S.T0 r8 = r6.f78316b
            oi.q<S.b1, z0.n, java.lang.Integer, kotlin.Unit> r0 = r6.f78317c
            r7.<init>(r8, r0)
            r8 = 417635459(0x18e49c83, float:5.9094655E-24)
            H0.h r3 = H0.i.c(r8, r1, r7, r4)
            r5 = 384(0x180, float:5.38E-43)
            long r0 = r6.f78315a
            Qd.b.d(r0, r2, r3, r4, r5)
            goto L3e
        L3b:
            r4.I()
        L3e:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
