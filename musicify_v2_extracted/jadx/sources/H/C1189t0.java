package H;

/* JADX INFO: renamed from: H.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1189t0 extends kotlin.jvm.internal.n implements p308oi.l<I.C0.b<EnumC1176m0>, I.E<Float>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ M0 f5885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0 f5886b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1189t0(M0 m10, O0 o10) {
        super(1);
        this.f5885a = m10;
        this.f5886b = o10;
    }

    @Override // p308oi.l
    public final I.E<Float> invoke(I.C0.b<EnumC1176m0> bVar) {
        I.E<Float> e10;
        I.E<Float> e11;
        I.C0.b<EnumC1176m0> bVar2 = bVar;
        EnumC1176m0 enumC1176m0 = EnumC1176m0.PreEnter;
        EnumC1176m0 enumC1176m1 = EnumC1176m0.Visible;
        if (bVar2.d(enumC1176m0, enumC1176m1)) {
            V0 v9 = this.f5885a.a().f5795d;
            return (v9 == null || (e11 = v9.f5705c) == null) ? C1182p0.f5847b : e11;
        }
        if (!bVar2.d(enumC1176m1, EnumC1176m0.PostExit)) {
            return C1182p0.f5847b;
        }
        V0 v10 = this.f5886b.a().f5795d;
        return (v10 == null || (e10 = v10.f5705c) == null) ? C1182p0.f5847b : e10;
    }
}
