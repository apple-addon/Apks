package com.apple.android.music.p586ui.modal;

import kotlin.Unit;
import p368Rb.C5068n;
import p568bc.C9922g;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15474x implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f52427a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f52428b;

    public /* synthetic */ C15474x(String str, int i10) {
        this.f52427a = i10;
        this.f52428b = str;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f52427a) {
            case 0:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && interfaceC25604n.mo31820j()) {
                    interfaceC25604n.mo31803I();
                } else {
                    String str = this.f52428b;
                    if (str != null) {
                        C23995S5.m30325b(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, ((C9922g) interfaceC25604n.mo31835y(C5068n.f17226e)).f36254h.m24823d(interfaceC25604n), interfaceC25604n, 0, 24960, 110590);
                    }
                }
                break;
            default:
                InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                    interfaceC25604n2.mo31803I();
                } else {
                    String str2 = this.f52428b;
                    if (str2 != null) {
                        C23995S5.m30325b(str2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36254h.m24823d(interfaceC25604n2), interfaceC25604n2, 0, 24960, 110590);
                    }
                }
                break;
        }
        return Unit.f64582a;
    }
}
