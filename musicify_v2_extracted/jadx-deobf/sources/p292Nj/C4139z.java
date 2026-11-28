package p292Nj;

import bi.C10076o;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt;
import kotlin.Unit;
import p234L0.C3428u;
import p234L0.InterfaceC3430w;
import p418U.C6509L;
import p480X2.InterfaceC7616s;
import p520Z2.C8071L;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import p985z1.C25650H;
import p985z1.C25654L;
import p985z1.C25660S;

/* JADX INFO: renamed from: Nj.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C4139z implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13860a;

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f13860a) {
            case 0:
                InterfaceC18310e interfaceC18310e = (InterfaceC18310e) obj;
                InterfaceC18310e.a aVar = (InterfaceC18310e.a) obj2;
                return aVar instanceof InterfaceC4133w ? interfaceC18310e.plus(((InterfaceC4133w) aVar).m6274r()) : interfaceC18310e.plus(aVar);
            case 1:
                C6509L c6509l = (C6509L) obj2;
                return C10076o.m14390t(Integer.valueOf(c6509l.m8757h()), Integer.valueOf(c6509l.m8758i()));
            case 2:
                ((C8071L) obj).f28050d = (InterfaceC7616s) obj2;
                return Unit.f64582a;
            case 3:
                ((Integer) obj2).getClass();
                AccountSettingsSubscriptionFragmentKt.m18994g((InterfaceC25604n) obj, C13017o.m16738m(1));
                return Unit.f64582a;
            case 4:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    interfaceC25604n.mo31803I();
                }
                return Unit.f64582a;
            default:
                InterfaceC3430w interfaceC3430w = (InterfaceC3430w) obj;
                C25660S c25660s = (C25660S) obj2;
                C25654L c25654l = c25660s.f88237a;
                C3428u c3428u = C25650H.f88170i;
                return C10076o.m14386p(C25650H.m31963a(c25654l, c3428u, interfaceC3430w), C25650H.m31963a(c25660s.f88238b, c3428u, interfaceC3430w), C25650H.m31963a(c25660s.f88239c, c3428u, interfaceC3430w), C25650H.m31963a(c25660s.f88240d, c3428u, interfaceC3430w));
        }
    }

    public /* synthetic */ C4139z(int i10, byte b10) {
        this.f13860a = i10;
    }
}
