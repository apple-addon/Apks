package Hi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B implements p308oi.a<java.util.Collection<Ei.InterfaceC1088v>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p426uj.k0 f6331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Hi.D f6332b;

    public B(Hi.D r1, p426uj.k0 r2) {
            r0 = this;
            r0.<init>()
            r0.f6332b = r1
            r0.f6331a = r2
            return
    }

    @Override // p308oi.a
    public final java.util.Collection<Ei.InterfaceC1088v> invoke() {
            r4 = this;
            Dj.d r0 = new Dj.d
            r0.<init>()
            Hi.D r1 = r4.f6332b
            java.util.Collection r1 = r1.k()
            java.util.Iterator r1 = r1.iterator()
        Lf:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L25
            java.lang.Object r2 = r1.next()
            Ei.v r2 = (Ei.InterfaceC1088v) r2
            uj.k0 r3 = r4.f6331a
            Ei.v r2 = r2.b(r3)
            r0.add(r2)
            goto Lf
        L25:
            return r0
    }
}
