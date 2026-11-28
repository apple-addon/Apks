package com.apple.android.music.p586ui.modal;

import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import p151H0.C1853i;
import p212K.C3061x;
import p559b1.C9743d;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p920w0.C23941L;
import p920w0.C23984R1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.l1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15447l1 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f52333a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f52334b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f52335c;

    public /* synthetic */ C15447l1(Object obj, int i10, Object obj2) {
        this.f52333a = i10;
        this.f52334b = obj;
        this.f52335c = obj2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f52333a) {
            case 0:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && interfaceC25604n.mo31820j()) {
                    interfaceC25604n.mo31803I();
                } else {
                    interfaceC25604n.mo31810P(-269046971);
                    InterfaceC21233l interfaceC21233l = (InterfaceC21233l) this.f52334b;
                    boolean zMo31809O = interfaceC25604n.mo31809O(interfaceC21233l);
                    InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) this.f52335c;
                    boolean zMo31809O2 = zMo31809O | interfaceC25604n.mo31809O(interfaceC25623t0);
                    Object objMo31795A = interfaceC25604n.mo31795A();
                    if (zMo31809O2 || objMo31795A == InterfaceC25604n.a.f87992a) {
                        objMo31795A = new C3061x(interfaceC21233l, 2, interfaceC25623t0);
                        interfaceC25604n.mo31830t(objMo31795A);
                    }
                    interfaceC25604n.mo31804J();
                    C23941L.m30294c((InterfaceC21222a) objMo31795A, null, false, null, null, null, C1853i.m3073c(1812886249, true, new C15444k1(), interfaceC25604n), interfaceC25604n, C16311C.ENCODING_PCM_32BIT, 510);
                }
                break;
            default:
                InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    C23984R1.m30322c((C9743d) this.f52334b, (String) this.f52335c, null, 0L, interfaceC25604n2, 0, 12);
                } else {
                    interfaceC25604n2.mo31803I();
                }
                break;
        }
        return Unit.f64582a;
    }
}
