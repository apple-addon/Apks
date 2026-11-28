package p389Sb;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.C1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5838C1 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19631a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f19632b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f19633c;

    public /* synthetic */ C5838C1(int i10, int i11, InterfaceC4280i interfaceC4280i) {
        this.f19633c = interfaceC4280i;
        this.f19632b = i11;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        Integer num = (Integer) obj2;
        switch (this.f19631a) {
            case 0:
                num.getClass();
                C5852E1.m8326b((InterfaceC4280i) this.f19633c, interfaceC25604n, C13017o.m16738m(1), this.f19632b);
                return Unit.f64582a;
            default:
                return UIKitNavigationBar.Render$lambda$5((UIKitNavigationBar) this.f19633c, this.f19632b, interfaceC25604n, num.intValue());
        }
    }

    public /* synthetic */ C5838C1(UIKitNavigationBar uIKitNavigationBar, int i10) {
        this.f19633c = uIKitNavigationBar;
        this.f19632b = i10;
    }
}
