package p436Uj;

import p292Nj.InterfaceC4065M0;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;
import p985z1.C25669a0;

/* JADX INFO: renamed from: Uj.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C6867B implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23196a;

    public /* synthetic */ C6867B(int i10) {
        this.f23196a = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f23196a) {
            case 0:
                C6873H c6873h = (C6873H) obj;
                InterfaceC18310e.a aVar = (InterfaceC18310e.a) obj2;
                if (aVar instanceof InterfaceC4065M0) {
                    InterfaceC4065M0<Object> interfaceC4065M0 = (InterfaceC4065M0) aVar;
                    Object objMo6168f0 = interfaceC4065M0.mo6168f0(c6873h.f23207a);
                    int i10 = c6873h.f23210d;
                    c6873h.f23208b[i10] = objMo6168f0;
                    c6873h.f23210d = i10 + 1;
                    c6873h.f23209c[i10] = interfaceC4065M0;
                }
                return c6873h;
            default:
                return ((C25669a0) obj2).f88254a;
        }
    }
}
