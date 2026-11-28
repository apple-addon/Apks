package p581cb;

import ai.InterfaceC8529f;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.p586ui.modal.C15457p;
import kotlin.Unit;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p379S1.C5684H;
import p558b0.C9638T0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: cb.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C10271u implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37722a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4280i f37723b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1852h f37724c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f37725d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f37726e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f37727f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f37728g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC8529f f37729h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f37730j;

    public /* synthetic */ C10271u(String str, InterfaceC21233l interfaceC21233l, String str2, InterfaceC4280i interfaceC4280i, C1852h c1852h, C9638T0 c9638t0, int i10, int i11) {
        this.f37727f = str;
        this.f37729h = interfaceC21233l;
        this.f37728g = str2;
        this.f37723b = interfaceC4280i;
        this.f37724c = c1852h;
        this.f37730j = c9638t0;
        this.f37725d = i10;
        this.f37726e = i11;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f37722a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(this.f37725d | 1);
                C9638T0 c9638t0 = (C9638T0) this.f37730j;
                C10279y.m14758c((String) this.f37727f, (InterfaceC21233l) this.f37729h, (String) this.f37728g, this.f37723b, this.f37724c, c9638t0, (InterfaceC25604n) obj, iM16738m, this.f37726e);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM16738m2 = C13017o.m16738m(this.f37725d | 1);
                C1852h c1852h = (C1852h) this.f37730j;
                C15457p.m19260b((InterfaceC21222a) this.f37727f, this.f37723b, (C5684H) this.f37728g, this.f37724c, (C1852h) this.f37729h, c1852h, (InterfaceC25604n) obj, iM16738m2, this.f37726e);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C10271u(InterfaceC21222a interfaceC21222a, InterfaceC4280i interfaceC4280i, C5684H c5684h, C1852h c1852h, C1852h c1852h2, C1852h c1852h3, int i10, int i11) {
        this.f37727f = interfaceC21222a;
        this.f37723b = interfaceC4280i;
        this.f37728g = c5684h;
        this.f37724c = c1852h;
        this.f37729h = c1852h2;
        this.f37730j = c1852h3;
        this.f37725d = i10;
        this.f37726e = i11;
    }
}
