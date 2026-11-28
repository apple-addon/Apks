package sc;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p343Q7.C4747f;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p984z0.C25520F;
import p984z0.C25545P0;
import p984z0.C25550S0;
import p984z0.C25551T;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: sc.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23159A {

    /* JADX INFO: renamed from: a */
    public static final C25551T f77329a = new C25551T(new C4747f(6));

    /* JADX INFO: renamed from: a */
    public static final void m29471a(final C23176q colors, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10) {
        C19981l.m26525g(colors, "colors");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(2075500264);
        if ((((c25613qMo31819i.mo31809O(colors) ? 4 : 2) | i10) & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C25520F.m31682b(new C25545P0[]{f77329a.mo31680b(colors), C23995S5.f80362a.mo31680b(C25665X.f88248d)}, c1852h, c25613qMo31819i, 56);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(c1852h, i10) { // from class: sc.z

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C1852h f77408b;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(49);
                    C1852h c1852h2 = this.f77408b;
                    C23159A.m29471a(this.f77407a, c1852h2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
