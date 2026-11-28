package p377S;

import kotlin.Unit;
import p295O1.C4296j;
import p295O1.EnumC4300n;
import p757m1.AbstractC20556y0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: S.s0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5627s0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19090a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC20556y0 f19091b;

    public /* synthetic */ C5627s0(int i10, AbstractC20556y0 abstractC20556y0) {
        this.f19090a = i10;
        this.f19091b = abstractC20556y0;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        AbstractC20556y0.a aVar = (AbstractC20556y0.a) obj;
        switch (this.f19090a) {
            case 0:
                EnumC4300n enumC4300nMo27020f = aVar.mo27020f();
                EnumC4300n enumC4300n = EnumC4300n.Ltr;
                AbstractC20556y0 abstractC20556y0 = this.f19091b;
                if (enumC4300nMo27020f == enumC4300n || aVar.mo27021g() == 0) {
                    AbstractC20556y0.a.m27085b(aVar, abstractC20556y0);
                    abstractC20556y0.mo27070X(C4296j.m6484d(0L, abstractC20556y0.f66674e), 0.0f, null);
                } else {
                    int i10 = (int) 0;
                    long jMo27021g = ((long) ((aVar.mo27021g() - abstractC20556y0.f66670a) - i10)) << 32;
                    AbstractC20556y0.a.m27085b(aVar, abstractC20556y0);
                    abstractC20556y0.mo27070X(C4296j.m6484d((((long) i10) & 4294967295L) | jMo27021g, abstractC20556y0.f66674e), 0.0f, null);
                }
                break;
            default:
                aVar.m27094h(this.f19091b, 0, 0, 0.0f);
                break;
        }
        return Unit.f64582a;
    }
}
