package p457W;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar;
import kotlin.Unit;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25557W;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: W.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7294J implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24735a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f24736b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f24737c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f24738d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f24739e;

    public /* synthetic */ C7294J(InterfaceC7298L interfaceC7298L, Object obj, int i10, Object obj2, int i11) {
        this.f24737c = interfaceC7298L;
        this.f24738d = obj;
        this.f24736b = i10;
        this.f24739e = obj2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f24735a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(1);
                InterfaceC7298L interfaceC7298L = (InterfaceC7298L) this.f24737c;
                int i10 = this.f24736b;
                Object obj3 = this.f24739e;
                C7296K.m9759b(interfaceC7298L, this.f24738d, i10, obj3, (InterfaceC25604n) obj, iM16738m);
                return Unit.f64582a;
            default:
                return UIKitNavigationBar.Render$lambda$7((UIKitNavigationBar) this.f24737c, (InterfaceC25557W) this.f24738d, (InterfaceC21233l) this.f24739e, this.f24736b, (InterfaceC25604n) obj, ((Integer) obj2).intValue());
        }
    }

    public /* synthetic */ C7294J(UIKitNavigationBar uIKitNavigationBar, InterfaceC25557W interfaceC25557W, InterfaceC21233l interfaceC21233l, int i10) {
        this.f24737c = uIKitNavigationBar;
        this.f24738d = interfaceC25557W;
        this.f24739e = interfaceC21233l;
        this.f24736b = i10;
    }
}
