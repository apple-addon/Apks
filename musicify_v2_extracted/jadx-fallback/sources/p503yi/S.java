package p503yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yi.U.a f85674a;

    public S(yi.U.a r1) {
            r0 = this;
            r0.<init>()
            r0.f85674a = r1
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            yi.U$a r3 = r3.f85674a
            r3.getClass()
            vi.l<java.lang.Object>[] r0 = yi.U.a.f85679g
            r1 = 0
            r0 = r0[r1]
            yi.j0$a r3 = r3.f85680c
            java.lang.Object r3 = r3.invoke()
            Ji.f r3 = (Ji.f) r3
            if (r3 == 0) goto L38
            Xi.a r3 = r3.f9413b
            if (r3 == 0) goto L38
            java.lang.String[] r0 = r3.f26435c
            if (r0 == 0) goto L38
            java.lang.String[] r1 = r3.f26437e
            if (r1 == 0) goto L38
            kotlin.Pair r0 = p065cj.h.h(r0, r1)
            java.lang.Object r1 = r0.component1()
            cj.f r1 = (p065cj.f) r1
            java.lang.Object r0 = r0.component2()
            Yi.k r0 = (Yi.k) r0
            ai.u r2 = new ai.u
            cj.e r3 = r3.f26434b
            r2.<init>(r1, r0, r3)
            return r2
        L38:
            r3 = 0
            return r3
    }
}
