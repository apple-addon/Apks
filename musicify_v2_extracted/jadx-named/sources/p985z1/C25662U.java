package p985z1;

import p067D1.AbstractC0751f;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p808p1.C21471o0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: z1.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25662U {
    /* JADX INFO: renamed from: a */
    public static final C25661T m31983a(InterfaceC25604n interfaceC25604n) {
        AbstractC0751f.a aVar = (AbstractC0751f.a) interfaceC25604n.mo31835y(C21471o0.f69654k);
        InterfaceC4289c interfaceC4289c = (InterfaceC4289c) interfaceC25604n.mo31835y(C21471o0.f69651h);
        EnumC4300n enumC4300n = (EnumC4300n) interfaceC25604n.mo31835y(C21471o0.f69657n);
        boolean zMo31809O = interfaceC25604n.mo31809O(aVar) | interfaceC25604n.mo31809O(interfaceC4289c) | interfaceC25604n.mo31815e(enumC4300n.ordinal()) | interfaceC25604n.mo31815e(8);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = new C25661T(aVar, interfaceC4289c, enumC4300n, 8);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        return (C25661T) objMo31795A;
    }
}
