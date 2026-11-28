package Vi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a0 extends Vi.AbstractC2607d<Fi.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ei.InterfaceC1079l f24291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f24292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Qi.i f24293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ni.EnumC1676b f24294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f24295e;

    public a0(Ei.InterfaceC1079l r2, boolean r3, Qi.i r4, Ni.EnumC1676b r5, boolean r6) {
            r1 = this;
            java.lang.String r0 = "containerContext"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "containerApplicabilityType"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.f24291a = r2
            r1.f24292b = r3
            r1.f24293c = r4
            r1.f24294d = r5
            r1.f24295e = r6
            return
    }

    public final Ni.C1677c e() {
            r0 = this;
            Qi.i r0 = r0.f24293c
            Qi.c r0 = r0.f15907a
            Ni.c r0 = r0.f15889q
            return r0
    }

    public final p087dj.d f(p426uj.H r2) {
            r1 = this;
            wj.i r1 = p426uj.m0.f77065a
            uj.Y r1 = r2.n0()
            Ei.h r1 = r1.d()
            boolean r2 = r1 instanceof Ei.InterfaceC1072e
            r0 = 0
            if (r2 == 0) goto L12
            Ei.e r1 = (Ei.InterfaceC1072e) r1
            goto L13
        L12:
            r1 = r0
        L13:
            if (r1 == 0) goto L1a
            dj.d r1 = p151gj.h.g(r1)
            return r1
        L1a:
            return r0
    }
}
