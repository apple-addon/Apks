package com.apple.android.music.library3;

import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C10938U0;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p089E1.C0953M;
import p212K.C2942A0;
import p212K.C2980U;
import p212K.C3058w;
import p214K1.C3076h;
import p294O0.InterfaceC4280i;
import p343Q7.C4746e;
import p368Rb.C5068n;
import p375Ri.C5467j;
import p377S.C5589f1;
import p420U1.AbstractC6550D;
import p420U1.AbstractC6565j;
import p420U1.C6551E;
import p420U1.C6562g;
import p420U1.C6569n;
import p424U5.C6663x;
import p438V0.C6981a0;
import p438V0.C7010r;
import p499Y1.C7888a;
import p499Y1.C7893f;
import p499Y1.C7894g;
import p499Y1.C7895h;
import p559b1.C9743d;
import p568bc.C9916a;
import p568bc.C9922g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p888u1.C23396a;
import p888u1.C23401f;
import p920w0.C23995S5;
import p984z0.C25519E1;
import p984z0.C25549S;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import p985z1.C25665X;

/* JADX INFO: renamed from: com.apple.android.music.library3.t0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13035t0 extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC25623t0 f46011a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6569n f46012b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21222a f46013c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C6663x f46014d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C4746e f46015e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C10938U0 f46016f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13035t0(InterfaceC25623t0 interfaceC25623t0, C6569n c6569n, InterfaceC21222a interfaceC21222a, C6663x c6663x, C4746e c4746e, C10938U0 c10938u0) {
        super(2);
        this.f46011a = interfaceC25623t0;
        this.f46012b = c6569n;
        this.f46013c = interfaceC21222a;
        this.f46014d = c6663x;
        this.f46015e = c4746e;
        this.f46016f = c10938u0;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0418  */
    /* JADX WARN: Code duplicated, block: B:63:0x0464  */
    /* JADX WARN: Code duplicated, block: B:67:0x0499  */
    /* JADX WARN: Code duplicated, block: B:70:0x04e8  */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) throws C7894g {
        C6562g c6562g;
        float f10;
        InterfaceC25604n.a.C26305a c26305a;
        C6562g c6562g2;
        float f11;
        InterfaceC4280i.a aVar;
        AbstractC6565j.a aVar2;
        InterfaceC25604n.a.C26305a c26305a2;
        C6562g c6562g3;
        C6562g c6562g4;
        float f12;
        String str;
        AbstractC6565j.b bVar;
        boolean zMo31809O;
        Object objMo31795A;
        C10938U0 c10938u0;
        boolean zMo31809O2;
        Object objMo31795A2;
        InterfaceC25604n interfaceC25604n2;
        InterfaceC25604n.a.C26305a c26305a3;
        float f13;
        AbstractC6565j.a aVar3;
        AbstractC6565j.b bVar2;
        C6562g c6562g5;
        InterfaceC25604n interfaceC25604n3 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n3.mo31820j()) {
            interfaceC25604n3.mo31803I();
        } else {
            this.f46011a.setValue(Unit.f64582a);
            C6569n c6569n = this.f46012b;
            int i10 = c6569n.f22075b;
            c6569n.m8872n();
            interfaceC25604n3.mo31810P(-543272489);
            AbstractC6565j.b bVarM8862f = c6569n.m8862f(C0953M.m1665f(interfaceC25604n3, R.dimen.tooltip_margin_horizontal));
            AbstractC6565j.b bVarM8860d = c6569n.m8860d(C0953M.m1665f(interfaceC25604n3, R.dimen.tooltip_margin_horizontal));
            AbstractC6565j.a aVarM8863g = c6569n.m8863g(C0953M.m1665f(interfaceC25604n3, R.dimen.tooltip_margin_vertical));
            AbstractC6565j.a aVarM8859c = c6569n.m8859c(C0953M.m1665f(interfaceC25604n3, R.dimen.tooltip_margin_vertical));
            C6569n c6569n2 = C6569n.this;
            C6562g c6562gM8870l = c6569n2.m8870l();
            C6562g c6562gM8870l2 = c6569n2.m8870l();
            C6562g c6562gM8870l3 = c6569n2.m8870l();
            C6562g c6562gM8870l4 = c6569n2.m8870l();
            C6562g c6562gM8870l5 = c6569n2.m8870l();
            C6562g c6562gM8870l6 = c6569n2.m8870l();
            AbstractC6550D[] abstractC6550DArr = {c6562gM8870l4, c6562gM8870l3};
            float f14 = 0;
            C6551E c6551e = new C6551E(Integer.valueOf(c6569n.m8864h()));
            C7888a c7888a = new C7888a(new char[0]);
            for (int i11 = 0; i11 < 2; i11++) {
                c7888a.m10358s(C7895h.m10366s(abstractC6550DArr[i11].mo8840a().toString()));
            }
            C7893f c7893fM8858b = c6569n.m8858b(c6551e);
            c7893fM8858b.m10356R("type", "barrier");
            c7893fM8858b.m10356R("direction", "bottom");
            c7893fM8858b.m10355Q("margin", f14);
            c7893fM8858b.m10354P("contains", c7888a);
            c6569n.m8866j(15);
            for (int i12 = 0; i12 < 2; i12++) {
                c6569n.m8866j(abstractC6550DArr[i12].hashCode());
            }
            c6569n.m8866j(Float.hashCode(f14));
            AbstractC6565j.a aVar4 = new AbstractC6565j.a(c6551e.f22034a, 0, c6551e);
            InterfaceC4280i.a aVar5 = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8212w = C5589f1.m8212w(aVar5, null, 3);
            interfaceC25604n3.mo31810P(-987332070);
            C6663x c6663x = this.f46014d;
            boolean zMo31809O3 = interfaceC25604n3.mo31809O(c6663x);
            Object objMo31795A3 = interfaceC25604n3.mo31795A();
            InterfaceC25604n.a.C26305a c26305a4 = InterfaceC25604n.a.f87992a;
            if (zMo31809O3 || objMo31795A3 == c26305a4) {
                objMo31795A3 = new C5467j(c6663x, 1);
                interfaceC25604n3.mo31830t(objMo31795A3);
            }
            interfaceC25604n3.mo31804J();
            InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iM8212w, false, null, null, (InterfaceC21222a) objMo31795A3, 15);
            interfaceC25604n3.mo31810P(-987328815);
            Object objMo31795A4 = interfaceC25604n3.mo31795A();
            if (objMo31795A4 == c26305a4) {
                objMo31795A4 = C12993j0.f45877a;
                interfaceC25604n3.mo31830t(objMo31795A4);
            }
            interfaceC25604n3.mo31804J();
            C13039v0.m16772a(C6569n.m8869k(interfaceC4280iM4801c, c6562gM8870l, (InterfaceC21233l) objMo31795A4), interfaceC25604n3, 0);
            C4746e c4746e = this.f46015e;
            C9743d c9743dM29694b = C23401f.m29694b(c4746e.f15896c, interfaceC25604n3, 6);
            InterfaceC4280i interfaceC4280iM8208s = C5589f1.m8208s(C5589f1.m8195f(aVar5, C0953M.m1665f(interfaceC25604n3, R.dimen.tooltip_symbol_height)), C0953M.m1665f(interfaceC25604n3, R.dimen.tooltip_symbol_height));
            interfaceC25604n3.mo31810P(-987312978);
            boolean zMo31809O4 = interfaceC25604n3.mo31809O(bVarM8862f) | interfaceC25604n3.mo31809O(aVarM8863g) | interfaceC25604n3.mo31809O(aVarM8859c);
            Object objMo31795A5 = interfaceC25604n3.mo31795A();
            if (zMo31809O4 || objMo31795A5 == c26305a4) {
                objMo31795A5 = new C12995k0(bVarM8862f, aVarM8863g, aVarM8859c);
                interfaceC25604n3.mo31830t(objMo31795A5);
            }
            interfaceC25604n3.mo31804J();
            C2942A0.m4780b(c9743dM29694b, "", C6569n.m8869k(interfaceC4280iM8208s, c6562gM8870l2, (InterfaceC21233l) objMo31795A5), new C7010r(C23396a.m29690a(interfaceC25604n3, R.color.secondary_label_color), 5), interfaceC25604n3, 24624, 40);
            float fM1665f = C0953M.m1665f(interfaceC25604n3, R.dimen.tooltip_margin_text_horizontal);
            String str2 = c4746e.f15895b;
            if (str2 == null) {
                str2 = "";
            }
            C25519E1 c25519e1 = C5068n.f17226e;
            C25665X c25665xM24823d = ((C9922g) interfaceC25604n3.mo31835y(c25519e1)).f36260n.m24823d(interfaceC25604n3);
            C25519E1 c25519e2 = C5068n.f17225d;
            String str3 = str2;
            long j10 = ((C9916a) interfaceC25604n3.mo31835y(c25519e2)).f36216z;
            interfaceC25604n3.mo31810P(-987280002);
            boolean zMo31809O5 = interfaceC25604n3.mo31809O(c6562gM8870l2) | interfaceC25604n3.mo31809O(c6562gM8870l) | interfaceC25604n3.mo31814d(fM1665f) | interfaceC25604n3.mo31809O(aVarM8863g) | interfaceC25604n3.mo31809O(aVar4);
            Object objMo31795A6 = interfaceC25604n3.mo31795A();
            if (zMo31809O5 || objMo31795A6 == c26305a4) {
                c6562g = c6562gM8870l2;
                objMo31795A6 = new C12997l0(c6562g, c6562gM8870l, fM1665f, aVarM8863g, aVar4);
                f10 = fM1665f;
                interfaceC25604n3.mo31830t(objMo31795A6);
            } else {
                f10 = fM1665f;
                c6562g = c6562gM8870l2;
            }
            interfaceC25604n3.mo31804J();
            C6562g c6562g6 = c6562g;
            float f15 = f10;
            AbstractC6565j.b bVar3 = bVarM8860d;
            C23995S5.m30325b(str3, C6569n.m8869k(aVar5, c6562gM8870l3, (InterfaceC21233l) objMo31795A6), j10, 0L, null, null, null, 0L, null, new C3076h(5), 0L, 2, false, 0, 0, null, c25665xM24823d, interfaceC25604n3, 0, C13449BR.showDescription, 125944);
            InterfaceC25604n interfaceC25604n4 = interfaceC25604n3;
            interfaceC25604n4.mo31810P(-987263213);
            String str4 = c4746e.f15897d;
            if (str4 == null || str4.length() == 0) {
                c26305a = c26305a4;
                c6562g2 = c6562g6;
                f11 = f15;
                aVar = aVar5;
                aVar2 = aVar4;
            } else {
                C25665X c25665xM24823d2 = ((C9922g) interfaceC25604n4.mo31835y(c25519e1)).f36266t.m24823d(interfaceC25604n4);
                long j11 = ((C9916a) interfaceC25604n4.mo31835y(c25519e2)).f36161A;
                interfaceC25604n4.mo31810P(-987252395);
                boolean zMo31809O6 = interfaceC25604n4.mo31809O(c6562gM8870l3) | interfaceC25604n4.mo31809O(aVar4) | interfaceC25604n4.mo31809O(c6562g6) | interfaceC25604n4.mo31809O(bVar3) | interfaceC25604n4.mo31814d(f15);
                Object objMo31795A7 = interfaceC25604n4.mo31795A();
                if (zMo31809O6) {
                    c26305a3 = c26305a4;
                } else {
                    c26305a3 = c26305a4;
                    if (objMo31795A7 != c26305a3) {
                        aVar3 = aVar4;
                        bVar2 = bVar3;
                        f13 = f15;
                        c6562g5 = c6562g6;
                    }
                    interfaceC25604n4.mo31804J();
                    InterfaceC4280i interfaceC4280iM8869k = C6569n.m8869k(aVar5, c6562gM8870l4, (InterfaceC21233l) objMo31795A7);
                    bVar3 = bVar2;
                    c26305a = c26305a3;
                    aVar = aVar5;
                    c6562g2 = c6562g5;
                    f11 = f13;
                    aVar2 = aVar3;
                    C23995S5.m30325b(c4746e.f15897d, interfaceC4280iM8869k, j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d2, interfaceC25604n4, 0, 0, 131064);
                    interfaceC25604n4 = interfaceC25604n4;
                }
                f13 = f15;
                C13021m0 c13021m0 = new C13021m0(c6562gM8870l3, aVar4, c6562g6, bVar3, f13);
                aVar3 = aVar4;
                bVar2 = bVar3;
                c6562g5 = c6562g6;
                interfaceC25604n4.mo31830t(c13021m0);
                objMo31795A7 = c13021m0;
                interfaceC25604n4.mo31804J();
                InterfaceC4280i interfaceC4280iM8869k2 = C6569n.m8869k(aVar5, c6562gM8870l4, (InterfaceC21233l) objMo31795A7);
                bVar3 = bVar2;
                c26305a = c26305a3;
                aVar = aVar5;
                c6562g2 = c6562g5;
                f11 = f13;
                aVar2 = aVar3;
                C23995S5.m30325b(c4746e.f15897d, interfaceC4280iM8869k2, j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d2, interfaceC25604n4, 0, 0, 131064);
                interfaceC25604n4 = interfaceC25604n4;
            }
            interfaceC25604n4.mo31804J();
            float fM1665f2 = C0953M.m1665f(interfaceC25604n4, R.dimen.tooltip_margin_vertical);
            InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(C5589f1.m8195f(aVar, C0953M.m1665f(interfaceC25604n4, R.dimen.line_divider_stroke)), C23396a.m29690a(interfaceC25604n4, R.color.separator_color), C6981a0.f23513a);
            interfaceC25604n4.mo31810P(-987224044);
            boolean zMo31809O7 = interfaceC25604n4.mo31809O(c6562g2) | interfaceC25604n4.mo31814d(f11) | interfaceC25604n4.mo31809O(aVar2) | interfaceC25604n4.mo31809O(c6562gM8870l6) | interfaceC25604n4.mo31814d(fM1665f2);
            Object objMo31795A8 = interfaceC25604n4.mo31795A();
            if (zMo31809O7) {
                c26305a2 = c26305a;
            } else {
                c26305a2 = c26305a;
                if (objMo31795A8 != c26305a2) {
                    c6562g3 = c6562g2;
                    f12 = fM1665f2;
                    c6562g4 = c6562gM8870l6;
                }
                interfaceC25604n4.mo31804J();
                C0953M.m1662c(C6569n.m8869k(interfaceC4280iM4886b, c6562gM8870l5, (InterfaceC21233l) objMo31795A8), interfaceC25604n4);
                str = c4746e.f15898e;
                if (str == null) {
                    str = "";
                }
                C25665X c25665xM24823d3 = ((C9922g) interfaceC25604n4.mo31835y(c25519e1)).f36258l.m24823d(interfaceC25604n4);
                long jM29690a = C23396a.m29690a(interfaceC25604n4, R.color.color_primary);
                InterfaceC4280i interfaceC4280iM8212w2 = C5589f1.m8212w(aVar, null, 3);
                interfaceC25604n4.mo31810P(-987194192);
                bVar = bVar3;
                zMo31809O = interfaceC25604n4.mo31809O(c6562g3) | interfaceC25604n4.mo31809O(bVar) | interfaceC25604n4.mo31814d(f11) | interfaceC25604n4.mo31809O(c6562gM8870l5) | interfaceC25604n4.mo31809O(aVarM8859c) | interfaceC25604n4.mo31814d(f12);
                objMo31795A = interfaceC25604n4.mo31795A();
                if (zMo31809O || objMo31795A == c26305a2) {
                    C13025o0 c13025o0 = new C13025o0(c6562g3, bVar, f11, c6562gM8870l5, aVarM8859c, f12);
                    interfaceC25604n4.mo31830t(c13025o0);
                    objMo31795A = c13025o0;
                }
                interfaceC25604n4.mo31804J();
                InterfaceC4280i interfaceC4280iM8869k3 = C6569n.m8869k(interfaceC4280iM8212w2, c6562g4, (InterfaceC21233l) objMo31795A);
                interfaceC25604n4.mo31810P(-987174629);
                c10938u0 = this.f46016f;
                zMo31809O2 = interfaceC25604n4.mo31809O(c10938u0);
                objMo31795A2 = interfaceC25604n4.mo31795A();
                if (zMo31809O2 || objMo31795A2 == c26305a2) {
                    objMo31795A2 = new C13027p0(c10938u0, 0);
                    interfaceC25604n4.mo31830t(objMo31795A2);
                }
                interfaceC25604n4.mo31804J();
                interfaceC25604n2 = interfaceC25604n4;
                C23995S5.m30325b(str, C2980U.m4801c(interfaceC4280iM8869k3, false, null, null, (InterfaceC21222a) objMo31795A2, 15), jM29690a, 0L, null, null, null, 0L, null, new C3076h(5), 0L, 0, false, 0, 0, null, c25665xM24823d3, interfaceC25604n2, 0, 0, 130040);
                interfaceC25604n2.mo31804J();
                if (c6569n.f22075b != i10) {
                    C25549S c25549s = C25555V.f87862a;
                    interfaceC25604n2.mo31798D(this.f46013c);
                }
            }
            C6562g c6562g7 = c6562g2;
            objMo31795A8 = new C13023n0(c6562g7, f11, aVar2, c6562gM8870l6, fM1665f2);
            c6562g3 = c6562g7;
            c6562g4 = c6562gM8870l6;
            f12 = fM1665f2;
            interfaceC25604n4.mo31830t(objMo31795A8);
            interfaceC25604n4.mo31804J();
            C0953M.m1662c(C6569n.m8869k(interfaceC4280iM4886b, c6562gM8870l5, (InterfaceC21233l) objMo31795A8), interfaceC25604n4);
            str = c4746e.f15898e;
            if (str == null) {
                str = "";
            }
            C25665X c25665xM24823d4 = ((C9922g) interfaceC25604n4.mo31835y(c25519e1)).f36258l.m24823d(interfaceC25604n4);
            long jM29690a2 = C23396a.m29690a(interfaceC25604n4, R.color.color_primary);
            InterfaceC4280i interfaceC4280iM8212w3 = C5589f1.m8212w(aVar, null, 3);
            interfaceC25604n4.mo31810P(-987194192);
            bVar = bVar3;
            zMo31809O = interfaceC25604n4.mo31809O(c6562g3) | interfaceC25604n4.mo31809O(bVar) | interfaceC25604n4.mo31814d(f11) | interfaceC25604n4.mo31809O(c6562gM8870l5) | interfaceC25604n4.mo31809O(aVarM8859c) | interfaceC25604n4.mo31814d(f12);
            objMo31795A = interfaceC25604n4.mo31795A();
            if (zMo31809O) {
                C13025o0 c13025o1 = new C13025o0(c6562g3, bVar, f11, c6562gM8870l5, aVarM8859c, f12);
                interfaceC25604n4.mo31830t(c13025o1);
                objMo31795A = c13025o1;
            } else {
                C13025o0 c13025o2 = new C13025o0(c6562g3, bVar, f11, c6562gM8870l5, aVarM8859c, f12);
                interfaceC25604n4.mo31830t(c13025o2);
                objMo31795A = c13025o2;
            }
            interfaceC25604n4.mo31804J();
            InterfaceC4280i interfaceC4280iM8869k4 = C6569n.m8869k(interfaceC4280iM8212w3, c6562g4, (InterfaceC21233l) objMo31795A);
            interfaceC25604n4.mo31810P(-987174629);
            c10938u0 = this.f46016f;
            zMo31809O2 = interfaceC25604n4.mo31809O(c10938u0);
            objMo31795A2 = interfaceC25604n4.mo31795A();
            if (zMo31809O2) {
                objMo31795A2 = new C13027p0(c10938u0, 0);
                interfaceC25604n4.mo31830t(objMo31795A2);
            } else {
                objMo31795A2 = new C13027p0(c10938u0, 0);
                interfaceC25604n4.mo31830t(objMo31795A2);
            }
            interfaceC25604n4.mo31804J();
            interfaceC25604n2 = interfaceC25604n4;
            C23995S5.m30325b(str, C2980U.m4801c(interfaceC4280iM8869k4, false, null, null, (InterfaceC21222a) objMo31795A2, 15), jM29690a2, 0L, null, null, null, 0L, null, new C3076h(5), 0L, 0, false, 0, 0, null, c25665xM24823d4, interfaceC25604n2, 0, 0, 130040);
            interfaceC25604n2.mo31804J();
            if (c6569n.f22075b != i10) {
                C25549S c25549s2 = C25555V.f87862a;
                interfaceC25604n2.mo31798D(this.f46013c);
            }
        }
        return Unit.f64582a;
    }
}
