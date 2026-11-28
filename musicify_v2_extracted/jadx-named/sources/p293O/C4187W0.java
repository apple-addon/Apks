package p293O;

import ai.InterfaceC8529f;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt;
import kotlin.Unit;
import p151H0.C1852h;
import p292Nj.C4101g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p927w7.C24329I;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: O.W0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4187W0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14087a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f14088b;

    public /* synthetic */ C4187W0(C4196a1 c4196a1) {
        this.f14087a = 0;
        this.f14088b = c4196a1;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f14087a) {
            case 0:
                float fFloatValue = ((Float) obj).floatValue();
                float fFloatValue2 = ((Float) obj2).floatValue();
                C4196a1 c4196a1 = (C4196a1) this.f14088b;
                C4101g.m6221c(c4196a1.m6437f2(), null, null, new C4202c1(c4196a1, fFloatValue, fFloatValue2, null), 3);
                return Boolean.TRUE;
            case 1:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(7);
                AccountSettingsSubscriptionFragmentKt.m18989b((C1852h) this.f14088b, (InterfaceC25604n) obj, iM16738m);
                return Unit.f64582a;
            default:
                ((Integer) obj2).getClass();
                int iM16738m2 = C13017o.m16738m(1);
                C24329I.m30537b((InterfaceC21222a) this.f14088b, (InterfaceC25604n) obj, iM16738m2);
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C4187W0(InterfaceC8529f interfaceC8529f, int i10, int i11) {
        this.f14087a = i11;
        this.f14088b = interfaceC8529f;
    }
}
