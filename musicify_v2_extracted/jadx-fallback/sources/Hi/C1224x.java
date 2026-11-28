package Hi;

/* JADX INFO: renamed from: Hi.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1224x implements p308oi.a<java.util.Collection<Ei.InterfaceC1078k>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Hi.C1226z.a f6539a;

    public C1224x(Hi.C1226z.a r1) {
            r0 = this;
            r0.<init>()
            r0.f6539a = r1
            return
    }

    @Override // p308oi.a
    public final java.util.Collection<Ei.InterfaceC1078k> invoke() {
            r5 = this;
            Hi.z$a r5 = r5.f6539a
            r5.getClass()
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            Hi.z r1 = r5.f6548e
            tj.i<java.util.Set<dj.f>> r1 = r1.f6543j
            java.lang.Object r1 = r1.invoke()
            java.util.Set r1 = (java.util.Set) r1
            java.util.Iterator r1 = r1.iterator()
        L18:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L35
            java.lang.Object r2 = r1.next()
            dj.f r2 = (p087dj.f) r2
            Mi.c r3 = Mi.c.FOR_NON_TRACKED_SCOPE
            java.util.Collection r4 = r5.f(r2, r3)
            r0.addAll(r4)
            java.util.Collection r2 = r5.b(r2, r3)
            r0.addAll(r2)
            goto L18
        L35:
            return r0
    }
}
