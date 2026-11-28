package p288nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends p082de.AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList<Ei.InterfaceC1078k> f66122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p288nj.g f66123c;

    public f(java.util.ArrayList<Ei.InterfaceC1078k> r1, p288nj.g r2) {
            r0 = this;
            r0.f66122b = r1
            r0.f66123c = r2
            r1 = 17
            r0.<init>(r1)
            return
    }

    @Override // p082de.AbstractC4927f
    public final void E0(Ei.InterfaceC1069b r2) {
            r1 = this;
            java.lang.String r0 = "fakeOverride"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 0
            p151gj.l.r(r2, r0)
            java.util.ArrayList<Ei.k> r1 = r1.f66122b
            r1.add(r2)
            return
    }

    @Override // p082de.AbstractC4927f
    public final void G0(Ei.InterfaceC1069b r4, Ei.InterfaceC1069b r5) {
            r3 = this;
            java.lang.String r0 = "fromCurrent"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Conflict in scope of "
            r1.<init>(r2)
            nj.g r3 = r3.f66123c
            Hi.d r3 = r3.f66125b
            r1.append(r3)
            java.lang.String r3 = ": "
            r1.append(r3)
            r1.append(r4)
            java.lang.String r3 = " vs "
            r1.append(r3)
            r1.append(r5)
            java.lang.String r3 = r1.toString()
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }
}
