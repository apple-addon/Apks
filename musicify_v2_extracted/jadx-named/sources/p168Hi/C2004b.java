package p168Hi;

import bi.C10060L;
import kotlin.jvm.internal.C19981l;
import p375Ri.C5479v;
import p782nj.C20893h;
import p782nj.InterfaceC20897l;
import p803oi.InterfaceC21222a;
import p980yi.AbstractC25437E;
import p980yi.C25499y;

/* JADX INFO: renamed from: Hi.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2004b implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6533a;

    /* JADX INFO: renamed from: b */
    public final Object f6534b;

    public /* synthetic */ C2004b(Object obj, int i10) {
        this.f6533a = i10;
        this.f6534b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f6533a) {
            case 0:
                return new C20893h(((AbstractC2008d) this.f6534b).mo1870W());
            case 1:
                C5479v c5479v = (C5479v) this.f6534b;
                return C10060L.m14338u(c5479v.mo3364a(), c5479v.mo3366c());
            default:
                C25499y c25499y = (C25499y) this.f6534b;
                InterfaceC20897l interfaceC20897lMo1228j0 = c25499y.getDescriptor().mo1228j0();
                C19981l.m26524f(interfaceC20897lMo1228j0, "getStaticScope(...)");
                return c25499y.m31580r(interfaceC20897lMo1228j0, AbstractC25437E.c.DECLARED);
        }
    }
}
