package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t0 extends Uf.AbstractC2476b<java.lang.Object> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.Iterator<java.lang.Object> f22890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Uf.u0 f22891d;

    public t0(Uf.u0 r1) {
            r0 = this;
            r0.f22891d = r1
            r0.<init>()
            Uf.L r1 = r1.f22893a
            java.util.Iterator r1 = r1.iterator()
            r0.f22890c = r1
            return
    }

    @Override // Uf.AbstractC2476b
    public final java.lang.Object a() {
            r2 = this;
        L0:
            java.util.Iterator<java.lang.Object> r0 = r2.f22890c
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L17
            java.lang.Object r0 = r0.next()
            Uf.u0 r1 = r2.f22891d
            Uf.L r1 = r1.f22894b
            boolean r1 = r1.contains(r0)
            if (r1 == 0) goto L0
            return r0
        L17:
            Uf.b$b r0 = Uf.AbstractC2476b.EnumC0237b.DONE
            r2.f22738a = r0
            r2 = 0
            return r2
    }
}
