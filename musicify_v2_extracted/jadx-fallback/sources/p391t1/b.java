package p391t1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends kotlin.jvm.internal.n implements p308oi.a<U0.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<U0.d> f75822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p291o1.AbstractC5558d0 f75823b;

    public b(p308oi.a r1, p291o1.AbstractC5558d0 r2) {
            r0 = this;
            r0.f75822a = r1
            r0.f75823b = r2
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final U0.d invoke() {
            r4 = this;
            oi.a<U0.d> r0 = r4.f75822a
            if (r0 == 0) goto Le
            java.lang.Object r0 = r0.invoke()
            U0.d r0 = (U0.d) r0
            if (r0 != 0) goto Ld
            goto Le
        Ld:
            return r0
        Le:
            o1.d0 r4 = r4.f75823b
            O0.i$c r0 = r4.n1()
            boolean r0 = r0.f14366H
            r1 = 0
            if (r0 == 0) goto L1a
            goto L1b
        L1a:
            r4 = r1
        L1b:
            if (r4 == 0) goto L2a
            long r0 = r4.f65021c
            long r0 = O1.m.c(r0)
            r2 = 0
            U0.d r4 = L0.a.e(r2, r0)
            return r4
        L2a:
            return r1
    }
}
