package p032Ba;

import android.app.Activity;
import com.apple.android.music.R;
import com.apple.android.music.utils.ExtensionsKt;
import eightbitlab.com.blurview.BlurTarget;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20689h;
import mh.C20704w;
import mh.C20705x;
import mh.C20707z;
import p010Aa.C0102h;
import p025B3.C0236h;
import p089E1.C0953M;
import p118F9.C1365k;
import p151H0.C1852h;
import p212K.C2949E;
import p212K.C3058w;
import p228Kf.C3300f;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p358R1.C4926e;
import p368Rb.C5068n;
import p377S.C5515B;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p377S.C5641x;
import p377S.C5647z;
import p377S.InterfaceC5512A;
import p378S0.C5662l;
import p438V0.C7017y;
import p539a0.C8364g;
import p568bc.C9916a;
import p628f.C18348g;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Ba.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C0281D implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8364g f999a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0326l0 f1000b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1852h f1001c;

    public C0281D(C8364g c8364g, C0326l0 c0326l0, C1852h c1852h) {
        this.f999a = c8364g;
        this.f1000b = c0326l0;
        this.f1001c = c1852h;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC21000g.a.d dVar;
        InterfaceC5512A DropdownMenu = interfaceC5512A;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(DropdownMenu, "$this$DropdownMenu");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, interfaceC25604n2);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar2);
            } else {
                interfaceC25604n2.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, interfaceC25604n2);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0Mo31827q, eVar, interfaceC25604n2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(interfaceC25604n2, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(interfaceC25604n2, c26255a);
            InterfaceC21000g.a.d dVar2 = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar2, interfaceC25604n2);
            C5620q c5620q = C5620q.f19077a;
            Activity activity = (Activity) interfaceC25604n2.mo31835y(C18348g.f58979a);
            BlurTarget blurTarget = (BlurTarget) interfaceC25604n2.mo31835y(C5068n.f17222a);
            C20704w c20704w = (C20704w) interfaceC25604n2.mo31835y(C5068n.f17223b);
            C8364g c8364g = this.f999a;
            C0326l0 c0326l0 = this.f1000b;
            if (activity == null || blurTarget == null) {
                dVar = dVar2;
                if (c20704w != null) {
                    interfaceC25604n2.mo31810P(-1542818512);
                    C0326l0 c0326l1 = c0326l0 == null ? C0326l0.f1142c : c0326l0;
                    interfaceC25604n2.mo31810P(1197160504);
                    boolean zM492m = C19981l.m26521c(c0326l1, C0326l0.f1142c) ? C0236h.m492m(interfaceC25604n2) : c0326l1.f1143a;
                    interfaceC25604n2.mo31804J();
                    C5605l.m8222a(C20689h.m27240b(C3300f.m5179f(c5620q.m8229b(), c8364g), c20704w, new C20705x(zM492m ? C7017y.f23605b : C7017y.f23608e, (C20707z) null, 16.0f, 0.0f, 24), null, 4), interfaceC25604n2, 0);
                    interfaceC25604n2.mo31804J();
                } else {
                    interfaceC25604n2.mo31810P(-1541753724);
                    interfaceC25604n2.mo31804J();
                }
            } else {
                interfaceC25604n2.mo31810P(-1543836862);
                InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(c5620q.m8229b(), c8364g);
                interfaceC25604n2.mo31810P(1197131177);
                boolean zMo31797C = interfaceC25604n2.mo31797C(activity) | interfaceC25604n2.mo31797C(blurTarget);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C0102h(activity, 1, blurTarget);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A;
                interfaceC25604n2.mo31804J();
                dVar = dVar2;
                C4926e.m7171b(interfaceC21233l, interfaceC4280iM5179f, null, interfaceC25604n2, 0, 4);
                interfaceC25604n2.mo31804J();
            }
            C0322j0 c0322j0 = C0322j0.f1125a;
            InterfaceC4280i applyColorSchemeRoundRect = C5589f1.m8194e(aVar, 1.0f);
            float fM19294B = ExtensionsKt.m19294B(C0953M.m1665f(interfaceC25604n2, R.dimen.corner_radius_xxl), interfaceC25604n2);
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fM19294B)) << 32) | (((long) Float.floatToRawIntBits(fM19294B)) & 4294967295L);
            C19981l.m26525g(applyColorSchemeRoundRect, "$this$applyColorSchemeRoundRect");
            if (c0326l0 != null && !c0326l0.equals(C0326l0.f1142c)) {
                applyColorSchemeRoundRect = C5662l.m8256a(applyColorSchemeRoundRect, new C0318h0(c0326l0, jFloatToRawIntBits));
            }
            InterfaceC4280i interfaceC4280iM19298d = ExtensionsKt.m19298d(applyColorSchemeRoundRect, C0953M.m1665f(interfaceC25604n2, R.dimen.floating_view_elevation), c8364g);
            C25519E1 c25519e1 = C5068n.f17225d;
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C2949E.m4782a(C0953M.m1665f(interfaceC25604n2, R.dimen.apple_material_bg_stroke), ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36180T, C3058w.m4886b(interfaceC4280iM19298d, ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36179S, c8364g), c8364g), 0.0f, C0297U.f1031a, 1);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n2, 0);
            int iHashCode2 = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q2 = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8150h, interfaceC25604n2);
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar2);
            } else {
                interfaceC25604n2.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, cVar, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q2, eVar, interfaceC25604n2);
            C1365k.m2301e(iHashCode2, interfaceC25604n2, bVar, interfaceC25604n2, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, interfaceC25604n2);
            this.f1001c.invoke(C5515B.f18790a, interfaceC25604n2, 6);
            interfaceC25604n2.mo31831u();
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
