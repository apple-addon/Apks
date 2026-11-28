package p389Sb;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p449Vb.C7118X;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.D1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5845D1 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19646a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f19647b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f19648c;

    public /* synthetic */ C5845D1(int i10, int i11, InterfaceC4280i interfaceC4280i) {
        this.f19646a = 0;
        this.f19648c = interfaceC4280i;
        this.f19647b = i11;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        Integer num = (Integer) obj2;
        switch (this.f19646a) {
            case 0:
                num.getClass();
                C5852E1.m8325a((InterfaceC4280i) this.f19648c, interfaceC25604n, C13017o.m16738m(1), this.f19647b);
                return Unit.f64582a;
            case 1:
                num.intValue();
                C7118X.m9625b((String) this.f19648c, interfaceC25604n, C13017o.m16738m(this.f19647b | 1));
                return Unit.f64582a;
            default:
                return ServiceMultiPlatterViewKt.HeaderView$lambda$13((PageViewContents.DisplayPage.ServiceMultiPlatter) this.f19648c, this.f19647b, interfaceC25604n, num.intValue());
        }
    }

    public /* synthetic */ C5845D1(int i10, int i11, Object obj) {
        this.f19646a = i11;
        this.f19648c = obj;
        this.f19647b = i10;
    }
}
