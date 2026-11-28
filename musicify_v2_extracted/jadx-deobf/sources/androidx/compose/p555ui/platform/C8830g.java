package androidx.compose.p555ui.platform;

import android.view.View;
import com.apple.android.music.R;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19968J;
import p151H0.C1853i;
import p274N0.C3797m;
import p803oi.InterfaceC21237p;
import p984z0.C25520F;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: androidx.compose.ui.platform.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8830g extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8831h f30604a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21237p<InterfaceC25604n, Integer, Unit> f30605b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C8830g(C8831h c8831h, InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p) {
        super(2);
        this.f30604a = c8831h;
        this.f30605b = interfaceC21237p;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            C8831h c8831h = this.f30604a;
            Object tag = c8831h.f30606a.getTag(R.id.inspection_slot_table_set);
            Set set = C19968J.m26509g(tag) ? (Set) tag : null;
            ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = c8831h.f30606a;
            if (set == null) {
                Object parent = viewTreeObserverOnGlobalLayoutListenerC8824a.getParent();
                View view = parent instanceof View ? (View) parent : null;
                Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                set = C19968J.m26509g(tag2) ? (Set) tag2 : null;
            }
            if (set != null) {
                set.add(interfaceC25604n2.mo31796B());
                interfaceC25604n2.mo31832v();
            }
            boolean zMo31797C = interfaceC25604n2.mo31797C(c8831h);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == c26305a) {
                objMo31795A = new C8827d(c8831h, null);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            C25555V.m31754g(viewTreeObserverOnGlobalLayoutListenerC8824a, (InterfaceC21237p) objMo31795A, interfaceC25604n2);
            boolean zMo31797C2 = interfaceC25604n2.mo31797C(c8831h);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31797C2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C8828e(c8831h, null);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            C25555V.m31754g(viewTreeObserverOnGlobalLayoutListenerC8824a, (InterfaceC21237p) objMo31795A2, interfaceC25604n2);
            C25520F.m31681a(C3797m.f12810a.mo31680b(set), C1853i.m3073c(-280240369, true, new C8829f(c8831h, this.f30605b), interfaceC25604n2), interfaceC25604n2, 56);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
