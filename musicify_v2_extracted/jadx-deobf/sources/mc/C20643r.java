package mc;

import android.os.Bundle;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0280C;
import p053C9.C0595k;
import p089E1.C0953M;
import p118F9.C1365k;
import p170I.C2050E0;
import p212K.C3018i1;
import p212K.C3039p1;
import p292Nj.C4060K;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5641x;
import p377S.C5647z;
import p377S.InterfaceC5635v;
import p389Sb.C5894K1;
import p568bc.C9927l;
import p757m1.C20542r0;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p837qi.C22829a;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25617r0;

/* JADX INFO: renamed from: mc.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C20643r implements InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ float f67063a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3039p1 f67064b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25617r0 f67065c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25617r0 f67066d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC25617r0 f67067e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AbstractC20644s f67068f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ float f67069g;

    public C20643r(float f10, C3039p1 c3039p1, InterfaceC25617r0 interfaceC25617r0, InterfaceC25617r0 interfaceC25617r1, InterfaceC25617r0 interfaceC25617r2, AbstractC20644s abstractC20644s, float f11) {
        this.f67063a = f10;
        this.f67064b = c3039p1;
        this.f67065c = interfaceC25617r0;
        this.f67066d = interfaceC25617r1;
        this.f67067e = interfaceC25617r2;
        this.f67068f = abstractC20644s;
        this.f67069g = f11;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n, Integer num) {
        int iMo31950p;
        String string;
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
            int iM29134b = C22829a.m29134b(ExtensionsKt.m19294B(BoxWithConstraints.mo8237e(), interfaceC25604n2));
            int iM29134b2 = C22829a.m29134b(ExtensionsKt.m19294B(this.f67063a, interfaceC25604n2));
            InterfaceC25617r0 interfaceC25617r0 = this.f67065c;
            int iMo31950p2 = interfaceC25617r0.mo31950p();
            InterfaceC25617r0 interfaceC25617r1 = this.f67067e;
            InterfaceC25617r0 interfaceC25617r2 = this.f67066d;
            if (iMo31950p2 <= 0 || interfaceC25617r2.mo31950p() <= 0 || (iMo31950p = (((iM29134b - iM29134b2) - interfaceC25617r0.mo31950p()) - interfaceC25617r1.mo31950p()) - interfaceC25617r2.mo31950p()) < 0) {
                iMo31950p = 0;
            }
            int i10 = iMo31950p / 2;
            float fM19316v = ExtensionsKt.m19316v(interfaceC25604n2, i10);
            float fM19316v2 = ExtensionsKt.m19316v(interfaceC25604n2, iMo31950p - i10);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM4850c = C3018i1.m4850c(C5589f1.m8194e(aVar, 1.0f), this.f67064b, true, true);
            C25519E1 c25519e1 = C5068n.f17224c;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(interfaceC4280iM4850c, ((C9927l) interfaceC25604n2.mo31835y(c25519e1)).f36370b, this.f67063a, ((C9927l) interfaceC25604n2.mo31835y(c25519e1)).f36370b, 0.0f, 8);
            C5584e.l lVar = C5584e.f18974c;
            C4276e.a aVar2 = InterfaceC4274c.a.f14532m;
            C5647z c5647zM8244a = C5641x.m8244a(lVar, aVar2, interfaceC25604n2, 0);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8152j, interfaceC25604n2);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar3);
            } else {
                interfaceC25604n2.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a, cVar, interfaceC25604n2);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0Mo31827q, eVar, interfaceC25604n2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(interfaceC25604n2, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(interfaceC25604n2, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, interfaceC25604n2);
            interfaceC25604n2.mo31810P(424059868);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C2050E0(interfaceC25617r0, 8);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM27077a = C20542r0.m27077a(aVar, (InterfaceC21233l) objMo31795A);
            C4276e c4276e = InterfaceC4274c.a.f14520a;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
            int iHashCode2 = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q2 = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM27077a, interfaceC25604n2);
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar3);
            } else {
                interfaceC25604n2.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q2, eVar, interfaceC25604n2);
            C1365k.m2301e(iHashCode2, interfaceC25604n2, bVar, interfaceC25604n2, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, interfaceC25604n2);
            C0280C c0280c = C0280C.f970a;
            AbstractC20644s abstractC20644s = this.f67068f;
            Bundle arguments = abstractC20644s.getArguments();
            if (arguments == null || (string = arguments.getString("toolbar-title")) == null) {
                string = "";
            }
            c0280c.m530d(string, 0, interfaceC25604n2, C13449BR.showDescription, 2);
            interfaceC25604n2.mo31831u();
            C0953M.m1662c(C5589f1.m8195f(aVar, fM19316v), interfaceC25604n2);
            interfaceC25604n2.mo31810P(424067358);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = new C0595k(interfaceC25617r1, 12);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM27077a2 = C20542r0.m27077a(aVar, (InterfaceC21233l) objMo31795A2);
            InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(c4276e, false);
            int iHashCode3 = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q3 = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM27077a2, interfaceC25604n2);
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar3);
            } else {
                interfaceC25604n2.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q3, eVar, interfaceC25604n2);
            C1365k.m2301e(iHashCode3, interfaceC25604n2, bVar, interfaceC25604n2, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, interfaceC25604n2);
            abstractC20644s.m27208f1(interfaceC25604n2, 0);
            interfaceC25604n2.mo31831u();
            C0953M.m1662c(C5589f1.m8195f(aVar, fM19316v2), interfaceC25604n2);
            interfaceC25604n2.mo31810P(424080895);
            Object objMo31795A3 = interfaceC25604n2.mo31795A();
            if (objMo31795A3 == c26305a) {
                objMo31795A3 = new C5894K1(interfaceC25617r2, 10);
                interfaceC25604n2.mo31830t(objMo31795A3);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM27077a3 = C20542r0.m27077a(aVar, (InterfaceC21233l) objMo31795A3);
            C5647z c5647zM8244a2 = C5641x.m8244a(lVar, aVar2, interfaceC25604n2, 0);
            int iHashCode4 = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q4 = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM27077a3, interfaceC25604n2);
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar3);
            } else {
                interfaceC25604n2.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a2, cVar, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q4, eVar, interfaceC25604n2);
            C1365k.m2301e(iHashCode4, interfaceC25604n2, bVar, interfaceC25604n2, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c4, dVar, interfaceC25604n2);
            ArrayList arrayListMo27210h1 = abstractC20644s.mo27210h1(interfaceC25604n2);
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            C20615L.m27169b(arrayListMo27210h1, AppleMusicApplication.C10541a.m15195c().m15187e(), null, interfaceC25604n2, 0);
            C0953M.m1662c(C5589f1.m8195f(aVar, this.f67069g), interfaceC25604n2);
            interfaceC25604n2.mo31831u();
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
