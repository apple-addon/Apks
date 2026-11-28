package p195j3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u extends p108ei.a implements Nj.D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p195j3.G f60112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p195j3.AbstractC5090j f60113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f60114c;

    public u(p195j3.G r2, p195j3.AbstractC5090j r3, android.content.Context r4) {
            r1 = this;
            Nj.D$a r0 = Nj.D.a.f13561a
            r1.f60112a = r2
            r1.f60113b = r3
            r1.f60114c = r4
            r1.<init>(r0)
            return
    }

    @Override // Nj.D
    public final void handleException(p108ei.e r7, java.lang.Throwable r8) {
            r6 = this;
            j3.A r0 = new j3.A
            j3.j r1 = r6.f60113b
            android.content.Context r2 = r6.f60114c
            j3.G r4 = r6.f60112a
            r5 = 0
            r3 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r6 = 3
            r7 = 0
            Nj.C1699g.c(r4, r7, r7, r0, r6)
            return
    }
}
