package p389Sb;

import com.apple.android.music.R;
import com.apple.android.music.library3.C13039v0;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p089E1.C0953M;
import p212K.C2942A0;
import p212K.C2980U;
import p214K1.C3076h;
import p228Kf.C3300f;
import p294O0.C4276e;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p295O1.C4294h;
import p368Rb.C5068n;
import p377S.C5589f1;
import p420U1.AbstractC6565j;
import p420U1.C6562g;
import p420U1.C6569n;
import p438V0.C7010r;
import p438V0.C7017y;
import p499Y1.C7894g;
import p518Z0.AbstractC8041c;
import p539a0.C8364g;
import p568bc.C9916a;
import p568bc.C9922g;
import p757m1.InterfaceC20527k;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p888u1.C23398c;
import p920w0.C23995S5;
import p984z0.C25549S;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import p985z1.C25665X;

/* JADX INFO: renamed from: Sb.B0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5830B0 extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC25623t0 f19595a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6569n f19596b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21222a f19597c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f19598d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21222a f19599e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Integer f19600f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f19601g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ String f19602h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C4294h f19603j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C8364g f19604k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C7017y f19605l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5830B0(InterfaceC25623t0 interfaceC25623t0, C6569n c6569n, InterfaceC21222a interfaceC21222a, boolean z10, InterfaceC21222a interfaceC21222a2, Integer num, String str, String str2, C4294h c4294h, C8364g c8364g, C7017y c7017y) {
        super(2);
        this.f19595a = interfaceC25623t0;
        this.f19596b = c6569n;
        this.f19597c = interfaceC21222a;
        this.f19598d = z10;
        this.f19599e = interfaceC21222a2;
        this.f19600f = num;
        this.f19601g = str;
        this.f19602h = str2;
        this.f19603j = c4294h;
        this.f19604k = c8364g;
        this.f19605l = c7017y;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) throws C7894g {
        AbstractC6565j.a aVar;
        float f10;
        C6562g c6562g;
        C6562g c6562g2;
        C4276e c4276e;
        C6562g c6562g3;
        int i10;
        AbstractC6565j.a aVar2;
        C6562g c6562g4;
        C6562g c6562g5;
        AbstractC6565j.a aVar3;
        InterfaceC4280i.a aVar4;
        AbstractC6565j.b bVar;
        String str;
        C6562g c6562g6;
        float f11;
        AbstractC6565j.a aVar5;
        C6569n c6569n;
        int i11;
        float f12;
        InterfaceC25604n.a.C26305a c26305a;
        C5830B0 c5830b0;
        InterfaceC25604n.a.C26305a c26305a2;
        float f13;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            this.f19595a.setValue(Unit.f64582a);
            C6569n c6569n2 = this.f19596b;
            int i12 = c6569n2.f22075b;
            c6569n2.m8872n();
            interfaceC25604n2.mo31810P(-35377828);
            float fM1665f = C0953M.m1665f(interfaceC25604n2, R.dimen.tooltip_content_inset);
            interfaceC25604n2.mo31810P(-693884047);
            boolean z10 = this.f19598d;
            float fM1665f2 = z10 ? fM1665f : C0953M.m1665f(interfaceC25604n2, R.dimen.tooltip_margin_horizontal);
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(-693877674);
            float fM1665f3 = z10 ? C5973V4.f20149b + fM1665f : C0953M.m1665f(interfaceC25604n2, R.dimen.tooltip_margin_vertical);
            interfaceC25604n2.mo31804J();
            float f14 = z10 ? C5973V4.f20150c : fM1665f2;
            AbstractC6565j.b bVarM8862f = c6569n2.m8862f(fM1665f2);
            AbstractC6565j.b bVarM8860d = c6569n2.m8860d(f14);
            AbstractC6565j.a aVarM8863g = c6569n2.m8863g(fM1665f3);
            AbstractC6565j.a aVarM8859c = c6569n2.m8859c(fM1665f3);
            if (!z10) {
                fM1665f = fM1665f3;
            }
            AbstractC6565j.a aVarM8863g2 = c6569n2.m8863g(fM1665f);
            C4292f c4292f = new C4292f(C5973V4.f20150c - ((C5973V4.f20155h - C5973V4.f20153f) / 2));
            float f15 = 0;
            C4292f c4292f2 = new C4292f(f15);
            if (c4292f.compareTo(c4292f2) < 0) {
                c4292f = c4292f2;
            }
            C6569n c6569n3 = C6569n.this;
            C6562g c6562gM8870l = c6569n3.m8870l();
            C6562g c6562gM8870l2 = c6569n3.m8870l();
            C6562g c6562gM8870l3 = c6569n3.m8870l();
            C6562g c6562gM8870l4 = c6569n3.m8870l();
            InterfaceC25604n.a.C26305a c26305a3 = InterfaceC25604n.a.f87992a;
            InterfaceC4280i.a aVar6 = InterfaceC4280i.a.f14547a;
            float f16 = f15;
            float f17 = c4292f.f14580a;
            if (z10) {
                interfaceC25604n2.mo31810P(-33386978);
                interfaceC25604n2.mo31810P(-693804875);
                boolean zMo31814d = interfaceC25604n2.mo31814d(f17);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31814d || objMo31795A == c26305a3) {
                    objMo31795A = new C6137s0(f17);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                c6562g = c6562gM8870l4;
                aVar = aVarM8863g2;
                c6562g2 = c6562gM8870l2;
                f10 = f17;
                c4276e = null;
                C5844D0.m8322b(this.f19599e, C6569n.m8869k(aVar6, c6562gM8870l, (InterfaceC21233l) objMo31795A), 0L, 0L, interfaceC25604n2, 0);
                interfaceC25604n2.mo31804J();
                c6562g3 = c6562gM8870l;
                i10 = 0;
            } else {
                aVar = aVarM8863g2;
                f10 = f17;
                c6562g = c6562gM8870l4;
                c6562g2 = c6562gM8870l2;
                c4276e = null;
                interfaceC25604n2.mo31810P(-32883352);
                InterfaceC4280i interfaceC4280iM8212w = C5589f1.m8212w(aVar6, null, 3);
                interfaceC25604n2.mo31810P(-693790840);
                InterfaceC21222a interfaceC21222a = this.f19599e;
                boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21222a);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31809O || objMo31795A2 == c26305a3) {
                    objMo31795A2 = new C6144t0(interfaceC21222a);
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                interfaceC25604n2.mo31804J();
                InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iM8212w, false, null, null, (InterfaceC21222a) objMo31795A2, 15);
                interfaceC25604n2.mo31810P(-693785219);
                Object objMo31795A3 = interfaceC25604n2.mo31795A();
                if (objMo31795A3 == c26305a3) {
                    objMo31795A3 = C6151u0.f20753a;
                    interfaceC25604n2.mo31830t(objMo31795A3);
                }
                interfaceC25604n2.mo31804J();
                c6562g3 = c6562gM8870l;
                InterfaceC4280i interfaceC4280iM8869k = C6569n.m8869k(interfaceC4280iM4801c, c6562g3, (InterfaceC21233l) objMo31795A3);
                i10 = 0;
                C13039v0.m16772a(interfaceC4280iM8869k, interfaceC25604n2, 0);
                interfaceC25604n2.mo31804J();
            }
            interfaceC25604n2.mo31810P(-693776097);
            Integer num2 = this.f19600f;
            if (num2 == null) {
                aVar2 = aVarM8859c;
                c6562g4 = c6562g2;
            } else {
                AbstractC8041c abstractC8041cM29691a = C23398c.m29691a(num2.intValue(), interfaceC25604n2, i10);
                C4294h c4294h = this.f19603j;
                InterfaceC4280i interfaceC4280iM8212w2 = C5589f1.m8212w(c4294h != null ? C5589f1.m8204o(c4294h.f14582a, aVar6) : aVar6, c4276e, 3);
                C8364g c8364g = this.f19604k;
                InterfaceC4280i interfaceC4280iMo6436d1 = interfaceC4280iM8212w2.mo6436d1(c8364g != null ? C3300f.m5179f(aVar6, c8364g) : aVar6);
                interfaceC25604n2.mo31810P(-1140928139);
                AbstractC6565j.a aVar7 = aVar;
                boolean zMo31809O2 = interfaceC25604n2.mo31809O(bVarM8862f) | interfaceC25604n2.mo31809O(aVar7) | interfaceC25604n2.mo31809O(aVarM8859c) | interfaceC25604n2.mo31813c(z10);
                Object objMo31795A4 = interfaceC25604n2.mo31795A();
                if (zMo31809O2 || objMo31795A4 == c26305a3) {
                    objMo31795A4 = new C6158v0(bVarM8862f, aVar7, aVarM8859c, z10);
                    interfaceC25604n2.mo31830t(objMo31795A4);
                }
                interfaceC25604n2.mo31804J();
                C6562g c6562g7 = c6562g2;
                InterfaceC4280i interfaceC4280iM8869k2 = C6569n.m8869k(interfaceC4280iMo6436d1, c6562g7, (InterfaceC21233l) objMo31795A4);
                C7017y c7017y = this.f19605l;
                aVar2 = aVarM8859c;
                c6562g4 = c6562g7;
                C2942A0.m4779a(abstractC8041cM29691a, null, interfaceC4280iM8869k2, null, InterfaceC20527k.a.f66631b, 0.0f, c7017y != null ? new C7010r(c7017y.f23614a, 5) : null, interfaceC25604n2, 24632, 40);
                interfaceC25604n2 = interfaceC25604n2;
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(-693712182);
            float fM1665f4 = z10 ? C5973V4.f20151d : C0953M.m1665f(interfaceC25604n2, R.dimen.tooltip_margin_text_horizontal);
            interfaceC25604n2.mo31804J();
            AbstractC6565j.b bVar2 = num2 != 0 ? c6562g4.f22072f : bVarM8862f;
            if (num2 == null) {
                fM1665f4 = f16;
            }
            String str2 = this.f19601g;
            if (str2 != null) {
                c6562g5 = c6562g;
                aVar3 = c6562g5.f22071e;
            } else {
                c6562g5 = c6562g;
                aVar3 = aVar2;
            }
            String str3 = this.f19602h;
            AbstractC6565j.a aVar8 = str3 != null ? c6562gM8870l3.f22073g : aVarM8863g;
            if (str3 != null) {
                f16 = z10 ? C5973V4.f20152e : C5973V4.f20148a;
            }
            interfaceC25604n2.mo31810P(-693656077);
            if (str3 != null) {
                C25665X c25665xM24823d = ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36260n.m24823d(interfaceC25604n2);
                long j10 = ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36216z;
                interfaceC25604n2.mo31810P(-693643097);
                boolean zMo31809O3 = interfaceC25604n2.mo31809O(bVar2) | interfaceC25604n2.mo31809O(c6562g3) | interfaceC25604n2.mo31814d(fM1665f4) | interfaceC25604n2.mo31813c(z10);
                float f18 = f10;
                boolean zMo31814d2 = zMo31809O3 | interfaceC25604n2.mo31814d(f18) | interfaceC25604n2.mo31809O(aVarM8863g) | interfaceC25604n2.mo31809O(aVar3);
                AbstractC6565j.b bVar3 = bVar2;
                Object objMo31795A5 = interfaceC25604n2.mo31795A();
                if (zMo31814d2) {
                    c26305a2 = c26305a3;
                } else {
                    c26305a2 = c26305a3;
                    if (objMo31795A5 != c26305a2) {
                        f13 = fM1665f4;
                    }
                    interfaceC25604n2.mo31804J();
                    InterfaceC25604n interfaceC25604n3 = interfaceC25604n2;
                    str = str2;
                    bVar = bVar3;
                    c26305a = c26305a2;
                    aVar4 = aVar6;
                    aVar5 = aVar8;
                    c6569n = c6569n2;
                    i11 = i12;
                    f12 = f16;
                    c6562g6 = c6562g5;
                    f11 = f13;
                    C23995S5.m30325b(this.f19602h, C6569n.m8869k(aVar6, c6562gM8870l3, (InterfaceC21233l) objMo31795A5), j10, 0L, null, null, null, 0L, null, new C3076h(5), 0L, 2, false, 0, 0, null, c25665xM24823d, interfaceC25604n3, 0, C13449BR.showDescription, 125944);
                    interfaceC25604n2 = interfaceC25604n3;
                }
                float f19 = fM1665f4;
                objMo31795A5 = new C6165w0(bVar3, c6562g3, f19, this.f19598d, f18, aVarM8863g, aVar3);
                f13 = f19;
                interfaceC25604n2.mo31830t(objMo31795A5);
                interfaceC25604n2.mo31804J();
                InterfaceC25604n interfaceC25604n4 = interfaceC25604n2;
                str = str2;
                bVar = bVar3;
                c26305a = c26305a2;
                aVar4 = aVar6;
                aVar5 = aVar8;
                c6569n = c6569n2;
                i11 = i12;
                f12 = f16;
                c6562g6 = c6562g5;
                f11 = f13;
                C23995S5.m30325b(this.f19602h, C6569n.m8869k(aVar6, c6562gM8870l3, (InterfaceC21233l) objMo31795A5), j10, 0L, null, null, null, 0L, null, new C3076h(5), 0L, 2, false, 0, 0, null, c25665xM24823d, interfaceC25604n4, 0, C13449BR.showDescription, 125944);
                interfaceC25604n2 = interfaceC25604n4;
            } else {
                aVar4 = aVar6;
                bVar = bVar2;
                str = str2;
                c6562g6 = c6562g5;
                f11 = fM1665f4;
                aVar5 = aVar8;
                c6569n = c6569n2;
                i11 = i12;
                f12 = f16;
                c26305a = c26305a3;
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(-693607468);
            if (str != null) {
                C25665X c25665xM24823d2 = ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36266t.m24823d(interfaceC25604n2);
                long j11 = ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36161A;
                interfaceC25604n2.mo31810P(-693597371);
                AbstractC6565j.a aVar9 = aVar2;
                float f20 = f12;
                AbstractC6565j.b bVar4 = bVar;
                float f21 = f11;
                boolean zMo31809O4 = interfaceC25604n2.mo31809O(aVar5) | interfaceC25604n2.mo31809O(aVar9) | interfaceC25604n2.mo31814d(f20) | interfaceC25604n2.mo31809O(bVar4) | interfaceC25604n2.mo31809O(bVarM8860d) | interfaceC25604n2.mo31814d(f21);
                Object objMo31795A6 = interfaceC25604n2.mo31795A();
                if (zMo31809O4 || objMo31795A6 == c26305a) {
                    C6172x0 c6172x0 = new C6172x0(aVar5, aVar9, f20, bVar4, bVarM8860d, f21);
                    interfaceC25604n2.mo31830t(c6172x0);
                    objMo31795A6 = c6172x0;
                }
                interfaceC25604n2.mo31804J();
                c5830b0 = this;
                InterfaceC25604n interfaceC25604n5 = interfaceC25604n2;
                C23995S5.m30325b(c5830b0.f19601g, C6569n.m8869k(aVar4, c6562g6, (InterfaceC21233l) objMo31795A6), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d2, interfaceC25604n5, 0, 0, 131064);
                interfaceC25604n2 = interfaceC25604n5;
            } else {
                c5830b0 = this;
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31804J();
            if (c6569n.f22075b != i11) {
                C25549S c25549s = C25555V.f87862a;
                interfaceC25604n2.mo31798D(c5830b0.f19597c);
            }
        }
        return Unit.f64582a;
    }
}
