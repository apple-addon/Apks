package com.apple.android.music.p586ui.modal;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p377S.InterfaceC5512A;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15440j0 implements InterfaceC21238q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f52300a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21237p f52301b;

    public /* synthetic */ C15440j0(int i10, InterfaceC21237p interfaceC21237p) {
        this.f52300a = i10;
        this.f52301b = interfaceC21237p;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f52300a) {
            case 0:
                InterfaceC5512A BottomSheetScaffold = (InterfaceC5512A) obj;
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj2;
                int iIntValue = ((Number) obj3).intValue();
                C19981l.m26525g(BottomSheetScaffold, "$this$BottomSheetScaffold");
                if ((iIntValue & 6) == 0) {
                    iIntValue |= interfaceC25604n.mo31809O(BottomSheetScaffold) ? 4 : 2;
                }
                if ((iIntValue & 19) == 18 && interfaceC25604n.mo31820j()) {
                    interfaceC25604n.mo31803I();
                } else {
                    ((C1852h) this.f52301b).invoke(BottomSheetScaffold, interfaceC25604n, Integer.valueOf(iIntValue & 14));
                }
                break;
            default:
                InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                if (interfaceC25604n2.mo31829s(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    this.f52301b.invoke(interfaceC25604n2, 0);
                } else {
                    interfaceC25604n2.mo31803I();
                }
                break;
        }
        return Unit.f64582a;
    }
}
