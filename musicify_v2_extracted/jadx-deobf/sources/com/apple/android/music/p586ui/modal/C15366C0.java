package com.apple.android.music.p586ui.modal;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p822q0.C21750K0;
import p822q0.InterfaceC21738E0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.C0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C15366C0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f52033a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f52034b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f52035c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f52036d;

    public /* synthetic */ C15366C0(int i10, int i11, Object obj, Object obj2) {
        this.f52033a = i11;
        this.f52035c = obj;
        this.f52036d = obj2;
        this.f52034b = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        Integer num = (Integer) obj2;
        switch (this.f52033a) {
            case 0:
                num.intValue();
                C15368D0.m19250a((String) this.f52035c, (InterfaceC21222a) this.f52036d, interfaceC25604n, C13017o.m16738m(this.f52034b | 1));
                break;
            default:
                num.getClass();
                int iM16738m = C13017o.m16738m(this.f52034b | 1);
                C21750K0.m28469a((InterfaceC21738E0) this.f52035c, (InterfaceC4280i) this.f52036d, interfaceC25604n, iM16738m);
                break;
        }
        return Unit.f64582a;
    }
}
