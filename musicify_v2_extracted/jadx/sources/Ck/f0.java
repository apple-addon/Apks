package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2322a;

    public /* synthetic */ f0(int i10) {
        this.f2322a = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2322a) {
            case 0:
                U0.d draggingItem = (U0.d) obj;
                U0.d item = (U0.d) obj2;
                kotlin.jvm.internal.l.g(draggingItem, "draggingItem");
                kotlin.jvm.internal.l.g(item, "item");
                float fIntBitsToFloat = Float.intBitsToFloat((int) (item.d() & 4294967295L));
                return Boolean.valueOf(fIntBitsToFloat >= draggingItem.f21746b && fIntBitsToFloat < draggingItem.f21748d);
            default:
                O1.p pVar = (O1.p) obj2;
                return pVar == null ? false : O1.p.a(pVar.f14410a, O1.p.f14409c) ? Boolean.FALSE : p042bi.o.p(Float.valueOf(O1.p.c(pVar.f14410a)), p507z1.H.a(new O1.r(O1.p.b(pVar.f14410a)), p507z1.H.f86269y, (L0.w) obj));
        }
    }
}
