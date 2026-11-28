package p418U;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p449Vb.C7118X;
import p457W.C7326g;
import p457W.C7363y0;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: U.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6528n implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21944a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f21945b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f21946c;

    public /* synthetic */ C6528n(int i10, int i11, Object obj) {
        this.f21944a = i11;
        this.f21946c = obj;
        this.f21945b = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        Integer num = (Integer) obj2;
        switch (this.f21944a) {
            case 0:
                int iIntValue = num.intValue();
                if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    C6530p c6530p = (C6530p) this.f21946c;
                    C7363y0<C6522h> c7363y0 = c6530p.f21951b.f21942a;
                    int i10 = this.f21945b;
                    C7326g<C6522h> c7326gM9806b = c7363y0.m9806b(i10);
                    ((C6522h) c7326gM9806b.f24825c).f21938c.invoke(c6530p.f21952c, Integer.valueOf(i10 - c7326gM9806b.f24823a), interfaceC25604n, 0);
                } else {
                    interfaceC25604n.mo31803I();
                }
                break;
            default:
                num.intValue();
                C7118X.m9626c((String) this.f21946c, interfaceC25604n, C13017o.m16738m(this.f21945b | 1));
                break;
        }
        return Unit.f64582a;
    }
}
