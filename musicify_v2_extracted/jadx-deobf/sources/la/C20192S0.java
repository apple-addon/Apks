package la;

import android.content.res.Configuration;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p048C4.C0558f;
import p118F9.C1365k;
import p137G7.C1578f;
import p149Gj.C1708A;
import p149Gj.C1715f;
import p170I.C2047D;
import p170I.C2110g;
import p170I.C2128m;
import p292Nj.C4060K;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p368Rb.C5054I;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.InterfaceC5635v;
import p378S0.C5662l;
import p389Sb.C5890J4;
import p389Sb.C5971V2;
import p389Sb.InterfaceC5943R2;
import p438V0.C6968N;
import p498Y0.C7880e;
import p498Y0.InterfaceC7884i;
import p558b0.C9590D;
import p731k8.C19791f1;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20527k;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p984z0.C25528H1;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: la.S0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20192S0 implements InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ float f65362a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20292v0 f65363b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f65364c;

    public C20192S0(C20254j2 c20254j2, float f10, C20292v0 c20292v0, long j10) {
        this.f65362a = f10;
        this.f65363b = c20292v0;
        this.f65364c = j10;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x025e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0267  */
    /* JADX WARN: Code duplicated, block: B:64:0x026f  */
    /* JADX WARN: Code duplicated, block: B:67:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:70:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:71:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:75:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:79:0x0322  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n.a.C26305a c26305a;
        InterfaceC20508a0 interfaceC20508a0M8225d;
        int iHashCode;
        InterfaceC25533J0 interfaceC25533J0Mo31827q;
        InterfaceC4280i interfaceC4280iM6435c;
        Comparable comparableM16736k;
        C4292f c4292f;
        InterfaceC20527k interfaceC20527k;
        boolean zMo31809O;
        Object objMo31795A;
        InterfaceC5635v BoxWithConstraints = interfaceC5635v;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            float fMo8236d = BoxWithConstraints.mo8236d();
            float f10 = 0;
            if (C4292f.m6471a(fMo8236d, f10) > 0) {
                float f11 = fMo8236d * 0.5f;
                boolean zM7349e = C5054I.m7349e(interfaceC25604n2);
                float f12 = ((Configuration) interfaceC25604n2.mo31835y(AndroidCompositionLocals_androidKt.f30408a)).screenHeightDp;
                float f13 = C20246h2.f65638b;
                float f14 = f12 + f13;
                C4292f c4292f2 = (C4292f) C13017o.m16736k(new C4292f(f11 * 3.0f), new C4292f(f14));
                interfaceC25604n2.mo31810P(-253287028);
                float fM26765h = this.f65362a;
                if (zM7349e) {
                    fM26765h = C20274p0.m26765h(fM26765h, c4292f2.f14580a, interfaceC25604n2);
                }
                float f15 = fM26765h;
                interfaceC25604n2.mo31804J();
                float f16 = f11 * f15;
                float f17 = f16 * 3.0f;
                float f18 = f16 + f17;
                C20704w c20704wM2927m = C1715f.m2927m(interfaceC25604n2);
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                InterfaceC4280i interfaceC4280iM8198i = C5589f1.m8198i(C5589f1.m8194e(aVar, 1.0f), f18);
                C4276e c4276e = InterfaceC4274c.a.f14520a;
                InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(c4276e, false);
                int iHashCode2 = Long.hashCode(interfaceC25604n2.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q2 = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8198i, interfaceC25604n2);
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
                C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, interfaceC25604n2);
                InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
                C25528H1.m31692c(interfaceC25533J0Mo31827q2, eVar, interfaceC25604n2);
                Integer numValueOf = Integer.valueOf(iHashCode2);
                InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
                C25528H1.m31690a(interfaceC25604n2, numValueOf, bVar);
                InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
                C25528H1.m31691b(interfaceC25604n2, c26255a);
                InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
                C25528H1.m31692c(interfaceC4280iM6435c2, dVar, interfaceC25604n2);
                C20292v0 c20292v0 = this.f65363b;
                String str = c20292v0.f65833d;
                if (str == null || C1708A.m2860Q(str)) {
                    str = null;
                }
                interfaceC25604n2.mo31810P(-715404682);
                boolean zMo31809O2 = interfaceC25604n2.mo31809O(str);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                InterfaceC25604n.a.C26305a c26305a2 = InterfaceC25604n.a.f87992a;
                if (zMo31809O2 || objMo31795A2 == c26305a2) {
                    objMo31795A2 = C0558f.m1093h(Boolean.FALSE);
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A2;
                interfaceC25604n2.mo31804J();
                C7880e c7880eM9359a = C6968N.m9359a(interfaceC25604n2);
                C7880e c7880eM9359a2 = C6968N.m9359a(interfaceC25604n2);
                InterfaceC25516D1 interfaceC25516D1M3487b = C2110g.m3487b(((Boolean) interfaceC25623t0.getValue()).booleanValue() ? 0.0f : 1.0f, C2128m.m3509f(C13449BR.sidePadding, 0, C2047D.f6659a, 2), "ArtistHeaderTabletPosterAlpha", interfaceC25604n2, 3072, 20);
                InterfaceC5943R2 interfaceC5943R2M8372b = C5971V2.m8372b(c20292v0.f65831b, fMo8236d, f11, 2.0f, c20292v0.f65832c, interfaceC25604n2);
                InterfaceC25516D1 interfaceC25516D1M8373c = C5971V2.m8373c(interfaceC5943R2M8372b, "ArtistHeaderTabletStillReveal", interfaceC25604n2);
                interfaceC25604n2.mo31810P(-715280686);
                boolean zMo31809O3 = interfaceC25604n2.mo31809O(interfaceC25516D1M3487b) | interfaceC25604n2.mo31809O(interfaceC25516D1M8373c);
                Object objMo31795A3 = interfaceC25604n2.mo31795A();
                if (zMo31809O3 || objMo31795A3 == c26305a2) {
                    objMo31795A3 = new C9590D(interfaceC25516D1M3487b, 2, interfaceC25516D1M8373c);
                    interfaceC25604n2.mo31830t(objMo31795A3);
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A3;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(-715272317);
                boolean zMo31809O4 = interfaceC25604n2.mo31809O(str);
                Object objMo31795A4 = interfaceC25604n2.mo31795A();
                if (zMo31809O4 || objMo31795A4 == c26305a2) {
                    objMo31795A4 = new C5890J4(interfaceC25623t0, 4);
                    interfaceC25604n2.mo31830t(objMo31795A4);
                }
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A4;
                interfaceC25604n2.mo31804J();
                long j10 = this.f65364c;
                String str2 = str;
                C20149D1 c20149d1M26767j = C20274p0.m26767j(f12, j10, f16, false, !zM7349e, f11, interfaceC25604n2, C13449BR.showDescription, 16);
                InterfaceC4280i totalHeight = C5589f1.m8194e(aVar, 1.0f);
                C19981l.m26525g(totalHeight, "$this$totalHeight");
                InterfaceC4280i interfaceC4280iM8195f = C5589f1.m8195f(totalHeight, f18);
                interfaceC25604n2.mo31810P(-715233534);
                boolean zMo31809O5 = interfaceC25604n2.mo31809O(c20149d1M26767j);
                Object objMo31795A5 = interfaceC25604n2.mo31795A();
                if (zMo31809O5) {
                    c26305a = c26305a2;
                } else {
                    c26305a = c26305a2;
                    if (objMo31795A5 == c26305a) {
                    }
                    interfaceC25604n2.mo31804J();
                    InterfaceC4280i interfaceC4280iM8258c = C5662l.m8258c(interfaceC4280iM8195f, (InterfaceC21233l) objMo31795A5);
                    interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
                    iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                    interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                    interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8258c, interfaceC25604n2);
                    if (interfaceC25604n2.mo31821k() != null) {
                        C4060K.m6155g();
                        throw null;
                    }
                    interfaceC25604n2.mo31801G();
                    if (interfaceC25604n2.mo31817g()) {
                        interfaceC25604n2.mo31802H(aVar2);
                    } else {
                        interfaceC25604n2.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d, cVar, interfaceC25604n2);
                    C25528H1.m31692c(interfaceC25533J0Mo31827q, eVar, interfaceC25604n2);
                    C1365k.m2301e(iHashCode, interfaceC25604n2, bVar, interfaceC25604n2, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c, dVar, interfaceC25604n2);
                    comparableM16736k = C13017o.m16736k(new C4292f(f17), C13017o.m16736k(new C4292f((c20149d1M26767j.f65140b + f13) - f16), new C4292f(f14)));
                    c4292f = new C4292f(f10);
                    if (comparableM16736k.compareTo(c4292f) < 0) {
                        comparableM16736k = c4292f;
                    }
                    C4292f c4292f3 = (C4292f) comparableM16736k;
                    if (f15 > 1.0f) {
                        interfaceC20527k = InterfaceC20527k.a.f66630a;
                    } else {
                        interfaceC20527k = InterfaceC20527k.a.f66633d;
                    }
                    interfaceC25604n2.mo31810P(1180934235);
                    zMo31809O = interfaceC25604n2.mo31809O(interfaceC25623t0);
                    objMo31795A = interfaceC25604n2.mo31795A();
                    if (zMo31809O || objMo31795A == c26305a) {
                        objMo31795A = new C19791f1(interfaceC25623t0, 1);
                        interfaceC25604n2.mo31830t(objMo31795A);
                    }
                    interfaceC25604n2.mo31804J();
                    InterfaceC7884i interfaceC7884i = C7880e.f26895y;
                    C20195T0.m26705i(c20292v0, str2, f16, f17, c4292f3.f14580a, c20704wM2927m, interfaceC5943R2M8372b, interfaceC21222a, interfaceC21233l, f11, c7880eM9359a, c7880eM9359a2, (InterfaceC21222a) objMo31795A, zM7349e, interfaceC20527k, f15, interfaceC25604n2, 0);
                    C20195T0.m26702f(c20704wM2927m, C20274p0.m26766i(f11, f16), fMo8236d, c20149d1M26767j.f65140b, j10, interfaceC25604n2, 0);
                    interfaceC25604n2.mo31831u();
                    interfaceC25604n2.mo31831u();
                }
                objMo31795A5 = new C1578f(c20149d1M26767j, 4);
                interfaceC25604n2.mo31830t(objMo31795A5);
                interfaceC25604n2.mo31804J();
                InterfaceC4280i interfaceC4280iM8258c2 = C5662l.m8258c(interfaceC4280iM8195f, (InterfaceC21233l) objMo31795A5);
                interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
                iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8258c2, interfaceC25604n2);
                if (interfaceC25604n2.mo31821k() != null) {
                    C4060K.m6155g();
                    throw null;
                }
                interfaceC25604n2.mo31801G();
                if (interfaceC25604n2.mo31817g()) {
                    interfaceC25604n2.mo31802H(aVar2);
                } else {
                    interfaceC25604n2.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d, cVar, interfaceC25604n2);
                C25528H1.m31692c(interfaceC25533J0Mo31827q, eVar, interfaceC25604n2);
                C1365k.m2301e(iHashCode, interfaceC25604n2, bVar, interfaceC25604n2, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c, dVar, interfaceC25604n2);
                comparableM16736k = C13017o.m16736k(new C4292f(f17), C13017o.m16736k(new C4292f((c20149d1M26767j.f65140b + f13) - f16), new C4292f(f14)));
                c4292f = new C4292f(f10);
                if (comparableM16736k.compareTo(c4292f) < 0) {
                    comparableM16736k = c4292f;
                }
                C4292f c4292f4 = (C4292f) comparableM16736k;
                if (f15 > 1.0f) {
                    interfaceC20527k = InterfaceC20527k.a.f66630a;
                } else {
                    interfaceC20527k = InterfaceC20527k.a.f66633d;
                }
                interfaceC25604n2.mo31810P(1180934235);
                zMo31809O = interfaceC25604n2.mo31809O(interfaceC25623t0);
                objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O) {
                    objMo31795A = new C19791f1(interfaceC25623t0, 1);
                    interfaceC25604n2.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C19791f1(interfaceC25623t0, 1);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                InterfaceC7884i interfaceC7884i2 = C7880e.f26895y;
                C20195T0.m26705i(c20292v0, str2, f16, f17, c4292f4.f14580a, c20704wM2927m, interfaceC5943R2M8372b, interfaceC21222a, interfaceC21233l, f11, c7880eM9359a, c7880eM9359a2, (InterfaceC21222a) objMo31795A, zM7349e, interfaceC20527k, f15, interfaceC25604n2, 0);
                C20195T0.m26702f(c20704wM2927m, C20274p0.m26766i(f11, f16), fMo8236d, c20149d1M26767j.f65140b, j10, interfaceC25604n2, 0);
                interfaceC25604n2.mo31831u();
                interfaceC25604n2.mo31831u();
            }
        }
        return Unit.f64582a;
    }
}
