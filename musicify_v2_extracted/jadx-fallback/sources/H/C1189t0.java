package H;

/* JADX INFO: renamed from: H.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1189t0 extends kotlin.jvm.internal.n implements p308oi.l<I.C0.b<H.EnumC1176m0>, I.E<java.lang.Float>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H.M0 f5885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H.O0 f5886b;

    public C1189t0(H.M0 r1, H.O0 r2) {
            r0 = this;
            r0.f5885a = r1
            r0.f5886b = r2
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final I.E<java.lang.Float> invoke(I.C0.b<H.EnumC1176m0> r3) {
            r2 = this;
            I.C0$b r3 = (I.C0.b) r3
            H.m0 r0 = H.EnumC1176m0.PreEnter
            H.m0 r1 = H.EnumC1176m0.Visible
            boolean r0 = r3.d(r0, r1)
            if (r0 == 0) goto L1f
            H.M0 r2 = r2.f5885a
            H.f1 r2 = r2.a()
            H.V0 r2 = r2.f5795d
            if (r2 == 0) goto L1c
            I.E<java.lang.Float> r2 = r2.f5705c
            if (r2 != 0) goto L1b
            goto L1c
        L1b:
            return r2
        L1c:
            I.l0<java.lang.Float> r2 = H.C1182p0.f5847b
            return r2
        L1f:
            H.m0 r0 = H.EnumC1176m0.PostExit
            boolean r3 = r3.d(r1, r0)
            if (r3 == 0) goto L3a
            H.O0 r2 = r2.f5886b
            H.f1 r2 = r2.a()
            H.V0 r2 = r2.f5795d
            if (r2 == 0) goto L37
            I.E<java.lang.Float> r2 = r2.f5705c
            if (r2 != 0) goto L36
            goto L37
        L36:
            return r2
        L37:
            I.l0<java.lang.Float> r2 = H.C1182p0.f5847b
            return r2
        L3a:
            I.l0<java.lang.Float> r2 = H.C1182p0.f5847b
            return r2
    }
}
