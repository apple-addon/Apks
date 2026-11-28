package p293O;

import com.apple.android.music.library3.librarypin.C13017o;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19961C;
import mc.C20615L;
import p294O0.InterfaceC4280i;
import p712ja.C19374E0;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: O.T0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4181T0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14060a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f14061b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f14062c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f14063d;

    public /* synthetic */ C4181T0(List list, C19374E0 c19374e0, InterfaceC4280i interfaceC4280i, int i10) {
        this.f14061b = list;
        this.f14062c = c19374e0;
        this.f14063d = interfaceC4280i;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f14060a) {
            case 0:
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                C19961C c19961c = (C19961C) this.f14061b;
                float f10 = fFloatValue - c19961c.f64584a;
                C4232m1 c4232m1 = (C4232m1) this.f14062c;
                c19961c.f64584a += c4232m1.m6389d(c4232m1.m6392g(((InterfaceC4145B0) this.f14063d).mo6306a(c4232m1.m6393h(c4232m1.m6389d(f10)))));
                break;
            default:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(1);
                C20615L.m27169b((List) this.f14061b, (C19374E0) this.f14062c, (InterfaceC4280i) this.f14063d, (InterfaceC25604n) obj, iM16738m);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C4181T0(C19961C c19961c, C4232m1 c4232m1, InterfaceC4145B0 interfaceC4145B0) {
        this.f14061b = c19961c;
        this.f14062c = c4232m1;
        this.f14063d = interfaceC4145B0;
    }
}
