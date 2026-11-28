package com.apple.android.music.p586ui.modal;

import bi.C10076o;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p214K1.C3081m;
import p234L0.InterfaceC3430w;
import p295O1.C4302p;
import p757m1.InterfaceC20547u;
import p803oi.InterfaceC21237p;
import p817pc.C21611m;
import p984z0.InterfaceC25604n;
import p985z1.C25650H;
import p985z1.C25651I;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C15421d implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f52251a;

    public /* synthetic */ C15421d(int i10) {
        this.f52251a = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f52251a) {
            case 0:
                ((Integer) obj2).getClass();
                AnthemBottomSheetKt.m19244b((InterfaceC25604n) obj, C13017o.m16738m(1));
                return Unit.f64582a;
            case 1:
                ((Integer) obj2).getClass();
                C21611m.m28291a((InterfaceC25604n) obj, C13017o.m16738m(1));
                return Unit.f64582a;
            case 2:
                return Integer.valueOf(((InterfaceC20547u) obj).mo27069x(((Integer) obj2).intValue()));
            default:
                InterfaceC3430w interfaceC3430w = (InterfaceC3430w) obj;
                C3081m c3081m = (C3081m) obj2;
                C4302p c4302p = new C4302p(c3081m.f9997a);
                C25651I c25651i = C25650H.f88185x;
                return C10076o.m14386p(C25650H.m31963a(c4302p, c25651i, interfaceC3430w), C25650H.m31963a(new C4302p(c3081m.f9998b), c25651i, interfaceC3430w));
        }
    }
}
