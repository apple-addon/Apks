package L0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ L0.l f11335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f11336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ L0.r f11337c;

    public k(L0.l r1, java.lang.Object r2, L0.r r3) {
            r0 = this;
            r0.<init>()
            r0.f11335a = r1
            r0.f11336b = r2
            r0.f11337c = r3
            return
    }

    @Override // p506z0.Q
    public final void dispose() {
            r3 = this;
            L0.l r0 = r3.f11335a
            F.K<java.lang.Object, L0.n> r1 = r0.f11340b
            java.lang.Object r2 = r3.f11336b
            java.lang.Object r1 = r1.k(r2)
            L0.r r3 = r3.f11337c
            if (r1 != r3) goto L21
            java.util.Map r3 = r3.c()
            boolean r1 = r3.isEmpty()
            java.util.Map<java.lang.Object, java.util.Map<java.lang.String, java.util.List<java.lang.Object>>> r0 = r0.f11339a
            if (r1 == 0) goto L1e
            r0.remove(r2)
            return
        L1e:
            r0.put(r2, r3)
        L21:
            return
    }
}
