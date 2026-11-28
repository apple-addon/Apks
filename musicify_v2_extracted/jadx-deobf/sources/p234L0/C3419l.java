package p234L0;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import p108F.C1184K;
import p108F.C1195W;
import p151H0.C1852h;
import p170I.C2103d1;
import p745l5.C20127a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25519E1;
import p984z0.C25520F;
import p984z0.C25545P0;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: L0.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3419l implements InterfaceC3413f {

    /* JADX INFO: renamed from: e */
    public static final C3428u f11464e = new C3428u(new C3415h(0), new C2103d1(1));

    /* JADX INFO: renamed from: a */
    public final Map<Object, Map<String, List<Object>>> f11465a;

    /* JADX INFO: renamed from: b */
    public final C1184K<Object, InterfaceC3421n> f11466b;

    /* JADX INFO: renamed from: c */
    public InterfaceC3421n f11467c;

    /* JADX INFO: renamed from: d */
    public final C3414g f11468d;

    public C3419l() {
        this(0);
    }

    @Override // p234L0.InterfaceC3413f
    /* JADX INFO: renamed from: e */
    public final void mo5326e(final Object obj, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        int i12 = 0;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(533563200);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(obj) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(this) ? 256 : 128;
        }
        if (c25613qMo31819i.mo31829s(1 & i11, (i11 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            c25613qMo31819i.mo31799E(obj);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                C3414g c3414g = this.f11468d;
                if (!((Boolean) c3414g.invoke(obj)).booleanValue()) {
                    throw new IllegalArgumentException(("Type of the key " + obj + " is not supported. On Android you can only use types which can be stored inside the Bundle.").toString());
                }
                Map<String, List<Object>> map = this.f11465a.get(obj);
                C25519E1 c25519e1 = C3424q.f11477a;
                C3425r c3425r = new C3425r(new C3422o(map, c3414g));
                c25613qMo31819i.mo31830t(c3425r);
                objMo31795A = c3425r;
            }
            C3425r c3425r2 = (C3425r) objMo31795A;
            C25520F.m31682b(new C25545P0[]{C3424q.f11477a.mo31680b(c3425r2), C20127a.f65053a.mo31680b(c3425r2)}, c1852h, c25613qMo31819i, (i11 & 112) | 8);
            Unit unit = Unit.f64582a;
            boolean zMo31797C = c25613qMo31819i.mo31797C(this) | c25613qMo31819i.mo31797C(obj) | c25613qMo31819i.mo31797C(c3425r2);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                objMo31795A2 = new C3416i(this, obj, c3425r2, i12);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            C25555V.m31750c(unit, (InterfaceC21233l) objMo31795A2, c25613qMo31819i);
            c25613qMo31819i.mo31834x();
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: L0.j
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h2 = c1852h;
                    this.f11457a.mo5326e(obj, c1852h2, (InterfaceC25604n) obj2, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    public C3419l(Map<Object, Map<String, List<Object>>> map) {
        this.f11465a = map;
        this.f11466b = C1195W.m2076b();
        this.f11468d = new C3414g(this, 0);
    }

    public /* synthetic */ C3419l(int i10) {
        this(new LinkedHashMap());
    }
}
