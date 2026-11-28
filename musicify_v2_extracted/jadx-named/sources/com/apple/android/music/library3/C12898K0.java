package com.apple.android.music.library3;

import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p000A.C0001b;
import p089E1.C0953M;
import p214K1.C3076h;
import p228Kf.C3300f;
import p294O0.InterfaceC4280i;
import p343Q7.C4746e;
import p368Rb.C5068n;
import p377S.C5589f1;
import p420U1.AbstractC6565j;
import p420U1.C6562g;
import p420U1.C6569n;
import p499Y1.C7894g;
import p568bc.C9916a;
import p568bc.C9921f;
import p568bc.C9922g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p888u1.C23396a;
import p920w0.C23995S5;
import p920w0.C24218w3;
import p984z0.C25549S;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import p985z1.C25665X;

/* JADX INFO: renamed from: com.apple.android.music.library3.K0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12898K0 extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC25623t0 f45596a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6569n f45597b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21222a f45598c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C4746e f45599d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12898K0(InterfaceC25623t0 interfaceC25623t0, C6569n c6569n, InterfaceC21222a interfaceC21222a, C4746e c4746e) {
        super(2);
        this.f45596a = interfaceC25623t0;
        this.f45597b = c6569n;
        this.f45598c = interfaceC21222a;
        this.f45599d = c4746e;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) throws C7894g {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            this.f45596a.setValue(Unit.f64582a);
            C6569n c6569n = this.f45597b;
            int i10 = c6569n.f22075b;
            c6569n.m8872n();
            interfaceC25604n2.mo31810P(1074205375);
            AbstractC6565j.a aVarM8863g = c6569n.m8863g(C0953M.m1665f(interfaceC25604n2, R.dimen.margin_26));
            AbstractC6565j.a aVarM8859c = c6569n.m8859c(C0953M.m1665f(interfaceC25604n2, R.dimen.margin_26));
            AbstractC6565j.b bVarM8862f = c6569n.m8862f(C0953M.m1665f(interfaceC25604n2, R.dimen.default_padding));
            AbstractC6565j.b bVarM8860d = c6569n.m8860d(C0953M.m1665f(interfaceC25604n2, R.dimen.default_padding));
            C6569n c6569n2 = C6569n.this;
            C6562g c6562gM8870l = c6569n2.m8870l();
            C6562g c6562gM8870l2 = c6569n2.m8870l();
            C4746e c4746e = this.f45599d;
            String str = c4746e.f15895b;
            if (str == null) {
                str = "";
            }
            C25665X c25665xM24823d = ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36266t.m24823d(interfaceC25604n2);
            long j10 = ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36216z;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            interfaceC25604n2.mo31810P(1974336342);
            boolean zMo31809O = interfaceC25604n2.mo31809O(bVarM8862f) | interfaceC25604n2.mo31809O(bVarM8860d) | interfaceC25604n2.mo31809O(aVarM8863g) | interfaceC25604n2.mo31809O(c6562gM8870l2);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = new C12884D0(c6562gM8870l2, aVarM8863g, bVarM8862f, bVarM8860d);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C23995S5.m30325b(str, C6569n.m8869k(aVar, c6562gM8870l, (InterfaceC21233l) objMo31795A), j10, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, c25665xM24823d, interfaceC25604n2, 0, 0, 130040);
            InterfaceC25604n interfaceC25604n3 = interfaceC25604n2;
            float fM1665f = C0953M.m1665f(interfaceC25604n3, R.dimen.smaller_margin_10);
            Float f10 = c4746e.f15899f;
            if ((f10 != null ? f10.floatValue() : -1.0f) <= 0.0f) {
                interfaceC25604n3.mo31810P(1075261823);
                InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(C5589f1.m8194e(aVar, 1.0f), ((C9921f) interfaceC25604n3.mo31835y(C5068n.f17227f)).f36229e);
                interfaceC25604n3.mo31810P(1974357421);
                boolean zMo31809O2 = interfaceC25604n3.mo31809O(bVarM8862f) | interfaceC25604n3.mo31809O(bVarM8860d) | interfaceC25604n3.mo31809O(c6562gM8870l) | interfaceC25604n3.mo31809O(aVarM8859c) | interfaceC25604n3.mo31814d(fM1665f);
                Object objMo31795A2 = interfaceC25604n3.mo31795A();
                if (zMo31809O2 || objMo31795A2 == c26305a) {
                    C12886E0 c12886e0 = new C12886E0(fM1665f, c6562gM8870l, aVarM8859c, bVarM8862f, bVarM8860d);
                    interfaceC25604n3.mo31830t(c12886e0);
                    objMo31795A2 = c12886e0;
                }
                interfaceC25604n3.mo31804J();
                C24218w3.m30445d(C6569n.m8869k(interfaceC4280iM5179f, c6562gM8870l2, (InterfaceC21233l) objMo31795A2), C23396a.m29690a(interfaceC25604n3, R.color.label_color), C23396a.m29690a(interfaceC25604n3, R.color.primary_fill_color), 0, 0, interfaceC25604n3, 24576, 8);
                interfaceC25604n3.mo31804J();
            } else {
                interfaceC25604n3.mo31810P(1076269602);
                InterfaceC4280i interfaceC4280iM5179f2 = C3300f.m5179f(C5589f1.m8194e(aVar, 1.0f), ((C9921f) interfaceC25604n3.mo31835y(C5068n.f17227f)).f36229e);
                interfaceC25604n3.mo31810P(1974388653);
                boolean zMo31809O3 = interfaceC25604n3.mo31809O(bVarM8862f) | interfaceC25604n3.mo31809O(bVarM8860d) | interfaceC25604n3.mo31809O(c6562gM8870l) | interfaceC25604n3.mo31809O(aVarM8859c) | interfaceC25604n3.mo31814d(fM1665f);
                Object objMo31795A3 = interfaceC25604n3.mo31795A();
                if (zMo31809O3 || objMo31795A3 == c26305a) {
                    objMo31795A3 = new C12888F0(fM1665f, c6562gM8870l, aVarM8859c, bVarM8862f, bVarM8860d);
                    interfaceC25604n3.mo31830t(objMo31795A3);
                }
                interfaceC25604n3.mo31804J();
                InterfaceC4280i interfaceC4280iM8869k = C6569n.m8869k(interfaceC4280iM5179f2, c6562gM8870l2, (InterfaceC21233l) objMo31795A3);
                long jM29690a = C23396a.m29690a(interfaceC25604n3, R.color.label_color);
                long jM29690a2 = C23396a.m29690a(interfaceC25604n3, R.color.primary_fill_color);
                float f11 = 0;
                interfaceC25604n3.mo31810P(1974409897);
                boolean zMo31797C = interfaceC25604n3.mo31797C(c4746e);
                Object objMo31795A4 = interfaceC25604n3.mo31795A();
                if (zMo31797C || objMo31795A4 == c26305a) {
                    objMo31795A4 = new C12890G0(c4746e);
                    interfaceC25604n3.mo31830t(objMo31795A4);
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A4;
                Object objM3c = C0001b.m3c(interfaceC25604n3, 1974413847);
                if (objM3c == c26305a) {
                    objM3c = C12892H0.f45575a;
                    interfaceC25604n3.mo31830t(objM3c);
                }
                interfaceC25604n3.mo31804J();
                C24218w3.m30444c(interfaceC21222a, interfaceC4280iM8869k, jM29690a, jM29690a2, 0, f11, (InterfaceC21233l) objM3c, interfaceC25604n3, 1769472);
                interfaceC25604n3 = interfaceC25604n3;
                interfaceC25604n3.mo31804J();
            }
            interfaceC25604n3.mo31804J();
            if (c6569n.f22075b != i10) {
                C25549S c25549s = C25555V.f87862a;
                interfaceC25604n3.mo31798D(this.f45598c);
            }
        }
        return Unit.f64582a;
    }
}
