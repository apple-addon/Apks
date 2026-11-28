package p457W;

import com.apple.mediaservices.amsuikit.pageview.PageViewKt;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import kotlin.Unit;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: W.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7292I implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24731a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f24732b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f24733c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f24734d;

    public /* synthetic */ C7292I(int i10, InterfaceC7298L interfaceC7298L, Object obj) {
        this.f24733c = interfaceC7298L;
        this.f24732b = i10;
        this.f24734d = obj;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f24731a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i10) {
            case 0:
                if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ((InterfaceC7298L) this.f24733c).mo8791h(this.f24732b, this.f24734d, interfaceC25604n, 0);
                } else {
                    interfaceC25604n.mo31803I();
                }
                return Unit.f64582a;
            default:
                return PageViewKt.PageViewDialog$lambda$19((PageViewState) this.f24733c, (InterfaceC21222a) this.f24734d, this.f24732b, interfaceC25604n, iIntValue);
        }
    }

    public /* synthetic */ C7292I(PageViewState pageViewState, InterfaceC21222a interfaceC21222a, int i10) {
        this.f24733c = pageViewState;
        this.f24734d = interfaceC21222a;
        this.f24732b = i10;
    }
}
