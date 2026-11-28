package p782nj;

import bi.C10076o;
import bi.C10085x;
import p659gj.C18788g;
import p803oi.InterfaceC21222a;
import p980yi.C25457Z;

/* JADX INFO: renamed from: nj.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20901p implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f67796a;

    /* JADX INFO: renamed from: b */
    public final Object f67797b;

    public /* synthetic */ C20901p(Object obj, int i10) {
        this.f67796a = i10;
        this.f67797b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f67796a) {
            case 0:
                C20902q c20902q = (C20902q) this.f67797b;
                return c20902q.f67800c ? C10076o.m14391u(C18788g.m24918e(c20902q.f67799b)) : C10085x.f36819a;
            default:
                return new C25457Z.a((C25457Z) this.f67797b);
        }
    }
}
