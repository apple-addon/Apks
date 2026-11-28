package sj;

import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1144h;
import p127Fi.InterfaceC1441g;
import p168Hi.C1996U;
import p271Mi.EnumC3767c;
import p515Yi.C7997b;
import p659gj.C18788g;
import p803oi.InterfaceC21222a;
import p838qj.C22835F;
import p980yi.AbstractC25459a0;

/* JADX INFO: renamed from: sj.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23213d implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f77446a;

    /* JADX INFO: renamed from: b */
    public final Object f77447b;

    public /* synthetic */ C23213d(Object obj, int i10) {
        this.f77446a = i10;
        this.f77447b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f77446a) {
            case 0:
                C23219j c23219j = (C23219j) this.f77447b;
                C7997b c7997b = c23219j.f77467e;
                if ((c7997b.f27421c & 4) == 4) {
                    InterfaceC1144h interfaceC1144hMo8065g = c23219j.m29511U().mo8065g(C22835F.m29144b(c23219j.f77474x.f76177b, c7997b.f27427f), EnumC3767c.FROM_DESERIALIZATION);
                    if (interfaceC1144hMo8065g instanceof InterfaceC1138e) {
                        return (InterfaceC1138e) interfaceC1144hMo8065g;
                    }
                }
                return null;
            default:
                AbstractC25459a0.b bVar = (AbstractC25459a0.b) this.f77447b;
                C1996U getter = bVar.mo31593w().mo31588r().getGetter();
                return getter == null ? C18788g.m24916c(bVar.mo31593w().mo31588r(), InterfaceC1441g.a.f4468a) : getter;
        }
    }
}
