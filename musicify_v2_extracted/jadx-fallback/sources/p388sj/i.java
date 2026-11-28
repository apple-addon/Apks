package p388sj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends p082de.AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f75721b;

    public i(java.util.ArrayList r1) {
            r0 = this;
            r0.f75721b = r1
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
            java.util.ArrayList r1 = r1.f75721b
            r1.add(r2)
            return
    }

    @Override // p082de.AbstractC4927f
    public final void G0(Ei.InterfaceC1069b r1, Ei.InterfaceC1069b r2) {
            r0 = this;
            java.lang.String r0 = "fromCurrent"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r2 instanceof Hi.D
            if (r0 == 0) goto L10
            Hi.D r2 = (Hi.D) r2
            Ei.s r0 = Ei.C1085s.f3471a
            r2.S0(r0, r1)
        L10:
            return
    }
}
