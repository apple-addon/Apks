package p285ng;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Qe.a.InterfaceC0171a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p285ng.c f66058a;

    public b(p285ng.c r1) {
            r0 = this;
            r0.<init>()
            r0.f66058a = r1
            return
    }

    @Override // Re.H1
    public final void a(long r1, android.os.Bundle r3, java.lang.String r4, java.lang.String r5) {
            r0 = this;
            ng.c r0 = r0.f66058a
            java.util.HashSet r1 = r0.f66059a
            boolean r1 = r1.contains(r5)
            if (r1 != 0) goto Lb
            return
        Lb:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            Uf.L<java.lang.String> r2 = p285ng.a.f66054a
            java.lang.String[] r2 = Re.D1.f17222d
            java.lang.String[] r3 = Re.D1.f17220b
            java.lang.String r2 = P0.o.q(r5, r2, r3)
            if (r2 == 0) goto L1d
            r5 = r2
        L1d:
            java.lang.String r2 = "events"
            r1.putString(r2, r5)
            B1.e r0 = r0.f66060b
            r0.e(r1)
            return
    }
}
