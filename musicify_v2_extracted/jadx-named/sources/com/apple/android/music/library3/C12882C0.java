package com.apple.android.music.library3;

import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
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
import p984z0.C25519E1;
import p984z0.C25549S;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import p985z1.C25665X;

/* JADX INFO: renamed from: com.apple.android.music.library3.C0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12882C0 extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC25623t0 f45543a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6569n f45544b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21222a f45545c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C4746e f45546d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12882C0(InterfaceC25623t0 interfaceC25623t0, C6569n c6569n, InterfaceC21222a interfaceC21222a, C4746e c4746e) {
        super(2);
        this.f45543a = interfaceC25623t0;
        this.f45544b = c6569n;
        this.f45545c = interfaceC21222a;
        this.f45546d = c4746e;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0241  */
    /* JADX WARN: Code duplicated, block: B:38:0x0277  */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) throws C7894g {
        InterfaceC25604n.a.C26305a c26305a;
        C6562g c6562g;
        AbstractC6565j.b bVar;
        boolean zMo31809O;
        Object objMo31795A;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            this.f45543a.setValue(Unit.f64582a);
            C6569n c6569n = this.f45544b;
            int i10 = c6569n.f22075b;
            c6569n.m8872n();
            interfaceC25604n2.mo31810P(1422109125);
            AbstractC6565j.b bVarM8862f = c6569n.m8862f(C0953M.m1665f(interfaceC25604n2, R.dimen.default_padding));
            AbstractC6565j.b bVarM8860d = c6569n.m8860d(C0953M.m1665f(interfaceC25604n2, R.dimen.default_padding));
            AbstractC6565j.a aVarM8863g = c6569n.m8863g(C0953M.m1665f(interfaceC25604n2, R.dimen.margin_26));
            AbstractC6565j.a aVarM8859c = c6569n.m8859c(C0953M.m1665f(interfaceC25604n2, R.dimen.margin_26));
            C6569n c6569n2 = C6569n.this;
            C6562g c6562gM8870l = c6569n2.m8870l();
            C6562g c6562gM8870l2 = c6569n2.m8870l();
            C6562g c6562gM8870l3 = c6569n2.m8870l();
            float fM1665f = C0953M.m1665f(interfaceC25604n2, R.dimen.smaller_margin_4);
            C4746e c4746e = this.f45546d;
            String str = c4746e.f15895b;
            String str2 = str == null ? "" : str;
            C25519E1 c25519e1 = C5068n.f17226e;
            C25665X c25665xM24823d = ((C9922g) interfaceC25604n2.mo31835y(c25519e1)).f36268v.m24823d(interfaceC25604n2);
            C25519E1 c25519e2 = C5068n.f17225d;
            long j10 = ((C9916a) interfaceC25604n2.mo31835y(c25519e2)).f36170J;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            interfaceC25604n2.mo31810P(-1893761798);
            boolean zMo31809O2 = interfaceC25604n2.mo31809O(bVarM8862f) | interfaceC25604n2.mo31809O(bVarM8860d) | interfaceC25604n2.mo31809O(aVarM8863g) | interfaceC25604n2.mo31809O(c6562gM8870l2) | interfaceC25604n2.mo31814d(fM1665f);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a2 = InterfaceC25604n.a.f87992a;
            if (zMo31809O2 || objMo31795A2 == c26305a2) {
                C13043x0 c13043x0 = new C13043x0(fM1665f, c6562gM8870l2, aVarM8863g, bVarM8862f, bVarM8860d);
                interfaceC25604n2.mo31830t(c13043x0);
                objMo31795A2 = c13043x0;
            }
            interfaceC25604n2.mo31804J();
            C23995S5.m30325b(str2, C6569n.m8869k(aVar, c6562gM8870l, (InterfaceC21233l) objMo31795A2), j10, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, c25665xM24823d, interfaceC25604n2, 0, 0, 130040);
            float fM1665f2 = C0953M.m1665f(interfaceC25604n2, R.dimen.smaller_margin_10);
            String str3 = c4746e.f15897d;
            String str4 = str3 == null ? "" : str3;
            C25665X c25665xM24823d2 = ((C9922g) interfaceC25604n2.mo31835y(c25519e1)).f36266t.m24823d(interfaceC25604n2);
            long j11 = ((C9916a) interfaceC25604n2.mo31835y(c25519e2)).f36216z;
            interfaceC25604n2.mo31810P(-1893734131);
            AbstractC6565j.b bVar2 = bVarM8862f;
            boolean zMo31809O3 = interfaceC25604n2.mo31809O(bVar2) | interfaceC25604n2.mo31809O(bVarM8860d) | interfaceC25604n2.mo31809O(c6562gM8870l) | interfaceC25604n2.mo31809O(c6562gM8870l3) | interfaceC25604n2.mo31814d(fM1665f2);
            Object objMo31795A3 = interfaceC25604n2.mo31795A();
            if (zMo31809O3) {
                c26305a = c26305a2;
            } else {
                c26305a = c26305a2;
                if (objMo31795A3 != c26305a) {
                    c6562g = c6562gM8870l3;
                }
                interfaceC25604n2.mo31804J();
                bVar = bVar2;
                InterfaceC25604n.a.C26305a c26305a3 = c26305a;
                C6562g c6562g2 = c6562g;
                C23995S5.m30325b(str4, C6569n.m8869k(aVar, c6562gM8870l2, (InterfaceC21233l) objMo31795A3), j11, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, c25665xM24823d2, interfaceC25604n2, 0, 0, 130040);
                InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(C5589f1.m8194e(aVar, 1.0f), ((C9921f) interfaceC25604n2.mo31835y(C5068n.f17227f)).f36229e);
                interfaceC25604n2.mo31810P(-1893711346);
                zMo31809O = interfaceC25604n2.mo31809O(bVar) | interfaceC25604n2.mo31809O(bVarM8860d) | interfaceC25604n2.mo31809O(c6562gM8870l2) | interfaceC25604n2.mo31809O(aVarM8859c);
                objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O || objMo31795A == c26305a3) {
                    objMo31795A = new C13047z0(c6562gM8870l2, aVarM8859c, bVar, bVarM8860d);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C24218w3.m30445d(C6569n.m8869k(interfaceC4280iM5179f, c6562g2, (InterfaceC21233l) objMo31795A), C23396a.m29690a(interfaceC25604n2, R.color.transfer_progress_bar), C23396a.m29690a(interfaceC25604n2, R.color.primary_fill_color), 0, 0, interfaceC25604n2, 24576, 8);
                interfaceC25604n2.mo31804J();
                if (c6569n.f22075b != i10) {
                    C25549S c25549s = C25555V.f87862a;
                    interfaceC25604n2.mo31798D(this.f45545c);
                }
            }
            C13045y0 c13045y0 = new C13045y0(bVar2, bVarM8860d, c6562gM8870l, c6562gM8870l3, fM1665f2);
            c6562g = c6562gM8870l3;
            bVar2 = bVar2;
            interfaceC25604n2.mo31830t(c13045y0);
            objMo31795A3 = c13045y0;
            interfaceC25604n2.mo31804J();
            bVar = bVar2;
            InterfaceC25604n.a.C26305a c26305a4 = c26305a;
            C6562g c6562g3 = c6562g;
            C23995S5.m30325b(str4, C6569n.m8869k(aVar, c6562gM8870l2, (InterfaceC21233l) objMo31795A3), j11, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, c25665xM24823d2, interfaceC25604n2, 0, 0, 130040);
            InterfaceC4280i interfaceC4280iM5179f2 = C3300f.m5179f(C5589f1.m8194e(aVar, 1.0f), ((C9921f) interfaceC25604n2.mo31835y(C5068n.f17227f)).f36229e);
            interfaceC25604n2.mo31810P(-1893711346);
            zMo31809O = interfaceC25604n2.mo31809O(bVar) | interfaceC25604n2.mo31809O(bVarM8860d) | interfaceC25604n2.mo31809O(c6562gM8870l2) | interfaceC25604n2.mo31809O(aVarM8859c);
            objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O) {
                objMo31795A = new C13047z0(c6562gM8870l2, aVarM8859c, bVar, bVarM8860d);
                interfaceC25604n2.mo31830t(objMo31795A);
            } else {
                objMo31795A = new C13047z0(c6562gM8870l2, aVarM8859c, bVar, bVarM8860d);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C24218w3.m30445d(C6569n.m8869k(interfaceC4280iM5179f2, c6562g3, (InterfaceC21233l) objMo31795A), C23396a.m29690a(interfaceC25604n2, R.color.transfer_progress_bar), C23396a.m29690a(interfaceC25604n2, R.color.primary_fill_color), 0, 0, interfaceC25604n2, 24576, 8);
            interfaceC25604n2.mo31804J();
            if (c6569n.f22075b != i10) {
                C25549S c25549s2 = C25555V.f87862a;
                interfaceC25604n2.mo31798D(this.f45545c);
            }
        }
        return Unit.f64582a;
    }
}
