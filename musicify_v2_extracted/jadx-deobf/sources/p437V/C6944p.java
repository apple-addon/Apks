package p437V;

import com.apple.applemediaservices.onboardingkit.PrivacyBottomSheetTopBarKt;
import kotlin.Unit;
import p457W.C7326g;
import p457W.C7363y0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: V.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6944p implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23446a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f23447b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f23448c;

    public /* synthetic */ C6944p(int i10, int i11, Object obj) {
        this.f23446a = i11;
        this.f23448c = obj;
        this.f23447b = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f23446a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i10) {
            case 0:
                if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    C7363y0<C6937i> c7363y0 = ((C6946r) this.f23448c).f23454b.f23444b;
                    int i11 = this.f23447b;
                    C7326g<C6937i> c7326gM9806b = c7363y0.m9806b(i11);
                    ((C6937i) c7326gM9806b.f24825c).f23438d.invoke(C6951w.f23461a, Integer.valueOf(i11 - c7326gM9806b.f24823a), interfaceC25604n, 6);
                } else {
                    interfaceC25604n.mo31803I();
                }
                return Unit.f64582a;
            default:
                return PrivacyBottomSheetTopBarKt.xButton$lambda$6((InterfaceC21222a) this.f23448c, this.f23447b, interfaceC25604n, iIntValue);
        }
    }
}
