package p150H;

import android.view.ViewConfiguration;
import p170I.C2166z;
import p170I.InterfaceC2164y;
import p295O1.InterfaceC4289c;
import p808p1.C21471o0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: H.e1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1801e1 {

    /* JADX INFO: renamed from: a */
    public static final float f5834a = ViewConfiguration.getScrollFriction();

    /* JADX INFO: renamed from: a */
    public static final InterfaceC2164y m3035a(InterfaceC25604n interfaceC25604n) {
        InterfaceC4289c interfaceC4289c = (InterfaceC4289c) interfaceC25604n.mo31835y(C21471o0.f69651h);
        boolean zMo31814d = interfaceC25604n.mo31814d(interfaceC4289c.getDensity());
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31814d || objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = new C2166z(new C1798d1(interfaceC4289c));
            interfaceC25604n.mo31830t(objMo31795A);
        }
        return (InterfaceC2164y) objMo31795A;
    }
}
