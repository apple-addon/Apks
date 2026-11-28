package com.apple.android.music.library3;

import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p089E1.C0953M;
import p212K.C2980U;
import p214K1.C3076h;
import p294O0.InterfaceC4280i;
import p343Q7.C4746e;
import p368Rb.C5068n;
import p377S.C5589f1;
import p420U1.AbstractC6565j;
import p420U1.C6562g;
import p420U1.C6569n;
import p424U5.C6663x;
import p477X.C7544g;
import p499Y1.C7894g;
import p568bc.C9916a;
import p568bc.C9922g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p888u1.C23396a;
import p920w0.C23995S5;
import p984z0.C25519E1;
import p984z0.C25549S;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import p985z1.C25665X;

/* JADX INFO: renamed from: com.apple.android.music.library3.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12987h0 extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC25623t0 f45861a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6569n f45862b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21222a f45863c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C4746e f45864d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C7544g f45865e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C6663x f45866f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12987h0(InterfaceC25623t0 interfaceC25623t0, C6569n c6569n, InterfaceC21222a interfaceC21222a, C4746e c4746e, C7544g c7544g, C6663x c6663x) {
        super(2);
        this.f45861a = interfaceC25623t0;
        this.f45862b = c6569n;
        this.f45863c = interfaceC21222a;
        this.f45864d = c4746e;
        this.f45865e = c7544g;
        this.f45866f = c6663x;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:31:0x0226  */
    /* JADX WARN: Code duplicated, block: B:34:0x022b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0254 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:39:0x0256  */
    /* JADX WARN: Code duplicated, block: B:42:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:45:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:49:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:52:0x030a  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) throws C7894g {
        InterfaceC25604n.a.C26305a c26305a;
        InterfaceC25604n.a.C26305a c26305a2;
        boolean zMo31809O;
        Object objMo31795A;
        InterfaceC25604n.a.C26305a c26305a3;
        C7544g c7544g;
        boolean zMo31809O2;
        Object objMo31795A2;
        InterfaceC25604n.a.C26305a c26305a4;
        boolean zMo31809O3;
        Object objMo31795A3;
        InterfaceC25604n.a.C26305a c26305a5;
        Object objMo31795A4;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            this.f45861a.setValue(Unit.f64582a);
            C6569n c6569n = this.f45862b;
            int i10 = c6569n.f22075b;
            c6569n.m8872n();
            interfaceC25604n2.mo31810P(9112794);
            AbstractC6565j.a aVarM8863g = c6569n.m8863g(C0953M.m1665f(interfaceC25604n2, R.dimen.smaller_margin_12));
            AbstractC6565j.a aVarM8859c = c6569n.m8859c(C0953M.m1665f(interfaceC25604n2, R.dimen.smaller_margin_12));
            AbstractC6565j.b bVarM8862f = c6569n.m8862f(C0953M.m1665f(interfaceC25604n2, R.dimen.completion_banner_text_margin_horizontal));
            AbstractC6565j.b bVarM8860d = c6569n.m8860d(C0953M.m1665f(interfaceC25604n2, R.dimen.completion_banner_text_margin_horizontal));
            C6569n c6569n2 = C6569n.this;
            C6562g c6562gM8870l = c6569n2.m8870l();
            C6562g c6562gM8870l2 = c6569n2.m8870l();
            C6562g c6562gM8870l3 = c6569n2.m8870l();
            C6562g c6562gM8870l4 = c6569n2.m8870l();
            C4746e c4746e = this.f45864d;
            String str = c4746e.f15895b;
            if (str == null) {
                str = "";
            }
            C25519E1 c25519e1 = C5068n.f17226e;
            C25665X c25665xM24823d = ((C9922g) interfaceC25604n2.mo31835y(c25519e1)).f36267u.m24823d(interfaceC25604n2);
            C25519E1 c25519e2 = C5068n.f17225d;
            long j10 = ((C9916a) interfaceC25604n2.mo31835y(c25519e2)).f36216z;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            interfaceC25604n2.mo31810P(321806);
            boolean zMo31809O4 = interfaceC25604n2.mo31809O(bVarM8862f) | interfaceC25604n2.mo31809O(bVarM8860d) | interfaceC25604n2.mo31809O(aVarM8863g) | interfaceC25604n2.mo31809O(c6562gM8870l2);
            Object objMo31795A5 = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a6 = InterfaceC25604n.a.f87992a;
            if (zMo31809O4 || objMo31795A5 == c26305a6) {
                objMo31795A5 = new C12961Y(c6562gM8870l2, aVarM8863g, bVarM8862f, bVarM8860d);
                interfaceC25604n2.mo31830t(objMo31795A5);
            }
            interfaceC25604n2.mo31804J();
            C23995S5.m30325b(str, C6569n.m8869k(aVar, c6562gM8870l, (InterfaceC21233l) objMo31795A5), j10, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, c25665xM24823d, interfaceC25604n2, 0, 0, 130040);
            String str2 = c4746e.f15897d;
            if (str2 == null) {
                str2 = "";
            }
            C25665X c25665xM24823d2 = ((C9922g) interfaceC25604n2.mo31835y(c25519e1)).f36266t.m24823d(interfaceC25604n2);
            long j11 = ((C9916a) interfaceC25604n2.mo31835y(c25519e2)).f36216z;
            interfaceC25604n2.mo31810P(341146);
            boolean zMo31809O5 = interfaceC25604n2.mo31809O(bVarM8862f) | interfaceC25604n2.mo31809O(bVarM8860d) | interfaceC25604n2.mo31809O(c6562gM8870l) | interfaceC25604n2.mo31809O(c6562gM8870l3);
            Object objMo31795A6 = interfaceC25604n2.mo31795A();
            if (zMo31809O5) {
                c26305a = c26305a6;
            } else {
                c26305a = c26305a6;
                if (objMo31795A6 == c26305a) {
                }
                interfaceC25604n2.mo31804J();
                c26305a2 = c26305a;
                C23995S5.m30325b(str2, C6569n.m8869k(aVar, c6562gM8870l2, (InterfaceC21233l) objMo31795A6), j11, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, c25665xM24823d2, interfaceC25604n2, 0, 0, 130040);
                String str3 = c4746e.f15898e;
                String str4 = str3 != null ? str3 : "";
                C25665X c25665xM24823d3 = ((C9922g) interfaceC25604n2.mo31835y(c25519e1)).f36267u.m24823d(interfaceC25604n2);
                long jM29690a = C23396a.m29690a(interfaceC25604n2, R.color.key_color);
                InterfaceC4280i interfaceC4280iM8213x = C5589f1.m8213x(aVar, 3);
                interfaceC25604n2.mo31810P(369880);
                zMo31809O = interfaceC25604n2.mo31809O(bVarM8862f) | interfaceC25604n2.mo31809O(bVarM8860d) | interfaceC25604n2.mo31809O(c6562gM8870l2) | interfaceC25604n2.mo31809O(aVarM8859c);
                objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O) {
                    c26305a3 = c26305a2;
                } else {
                    c26305a3 = c26305a2;
                    if (objMo31795A == c26305a3) {
                    }
                    interfaceC25604n2.mo31804J();
                    InterfaceC4280i interfaceC4280iM8869k = C6569n.m8869k(interfaceC4280iM8213x, c6562gM8870l3, (InterfaceC21233l) objMo31795A);
                    interfaceC25604n2.mo31810P(388626);
                    c7544g = this.f45865e;
                    zMo31809O2 = interfaceC25604n2.mo31809O(c7544g);
                    objMo31795A2 = interfaceC25604n2.mo31795A();
                    if (zMo31809O2 || objMo31795A2 == c26305a3) {
                        objMo31795A2 = new C12969b0(c7544g, 0);
                        interfaceC25604n2.mo31830t(objMo31795A2);
                    }
                    interfaceC25604n2.mo31804J();
                    c26305a4 = c26305a3;
                    C23995S5.m30325b(str4, C2980U.m4801c(interfaceC4280iM8869k, false, null, null, (InterfaceC21222a) objMo31795A2, 15), jM29690a, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, c25665xM24823d3, interfaceC25604n2, 0, 0, 130040);
                    InterfaceC4280i interfaceC4280iM8212w = C5589f1.m8212w(aVar, null, 3);
                    interfaceC25604n2.mo31810P(396514);
                    C6663x c6663x = this.f45866f;
                    zMo31809O3 = interfaceC25604n2.mo31809O(c6663x) | interfaceC25604n2.mo31797C(c4746e);
                    objMo31795A3 = interfaceC25604n2.mo31795A();
                    if (zMo31809O3) {
                        c26305a5 = c26305a4;
                    } else {
                        c26305a5 = c26305a4;
                        if (objMo31795A3 == c26305a5) {
                        }
                        interfaceC25604n2.mo31804J();
                        InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iM8212w, false, null, null, (InterfaceC21222a) objMo31795A3, 15);
                        interfaceC25604n2.mo31810P(400786);
                        objMo31795A4 = interfaceC25604n2.mo31795A();
                        if (objMo31795A4 == c26305a5) {
                            objMo31795A4 = C12975d0.f45814a;
                            interfaceC25604n2.mo31830t(objMo31795A4);
                        }
                        interfaceC25604n2.mo31804J();
                        C13039v0.m16772a(C6569n.m8869k(interfaceC4280iM4801c, c6562gM8870l4, (InterfaceC21233l) objMo31795A4), interfaceC25604n2, 0);
                        interfaceC25604n2.mo31804J();
                        if (c6569n.f22075b != i10) {
                            C25549S c25549s = C25555V.f87862a;
                            interfaceC25604n2.mo31798D(this.f45863c);
                        }
                    }
                    objMo31795A3 = new C12972c0(c6663x, c4746e);
                    interfaceC25604n2.mo31830t(objMo31795A3);
                    interfaceC25604n2.mo31804J();
                    InterfaceC4280i interfaceC4280iM4801c2 = C2980U.m4801c(interfaceC4280iM8212w, false, null, null, (InterfaceC21222a) objMo31795A3, 15);
                    interfaceC25604n2.mo31810P(400786);
                    objMo31795A4 = interfaceC25604n2.mo31795A();
                    if (objMo31795A4 == c26305a5) {
                        objMo31795A4 = C12975d0.f45814a;
                        interfaceC25604n2.mo31830t(objMo31795A4);
                    }
                    interfaceC25604n2.mo31804J();
                    C13039v0.m16772a(C6569n.m8869k(interfaceC4280iM4801c2, c6562gM8870l4, (InterfaceC21233l) objMo31795A4), interfaceC25604n2, 0);
                    interfaceC25604n2.mo31804J();
                    if (c6569n.f22075b != i10) {
                        C25549S c25549s2 = C25555V.f87862a;
                        interfaceC25604n2.mo31798D(this.f45863c);
                    }
                }
                objMo31795A = new C12966a0(c6562gM8870l2, aVarM8859c, bVarM8862f, bVarM8860d);
                interfaceC25604n2.mo31830t(objMo31795A);
                interfaceC25604n2.mo31804J();
                InterfaceC4280i interfaceC4280iM8869k2 = C6569n.m8869k(interfaceC4280iM8213x, c6562gM8870l3, (InterfaceC21233l) objMo31795A);
                interfaceC25604n2.mo31810P(388626);
                c7544g = this.f45865e;
                zMo31809O2 = interfaceC25604n2.mo31809O(c7544g);
                objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31809O2) {
                    objMo31795A2 = new C12969b0(c7544g, 0);
                    interfaceC25604n2.mo31830t(objMo31795A2);
                } else {
                    objMo31795A2 = new C12969b0(c7544g, 0);
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                interfaceC25604n2.mo31804J();
                c26305a4 = c26305a3;
                C23995S5.m30325b(str4, C2980U.m4801c(interfaceC4280iM8869k2, false, null, null, (InterfaceC21222a) objMo31795A2, 15), jM29690a, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, c25665xM24823d3, interfaceC25604n2, 0, 0, 130040);
                InterfaceC4280i interfaceC4280iM8212w2 = C5589f1.m8212w(aVar, null, 3);
                interfaceC25604n2.mo31810P(396514);
                C6663x c6663x2 = this.f45866f;
                zMo31809O3 = interfaceC25604n2.mo31809O(c6663x2) | interfaceC25604n2.mo31797C(c4746e);
                objMo31795A3 = interfaceC25604n2.mo31795A();
                if (zMo31809O3) {
                    c26305a5 = c26305a4;
                    if (objMo31795A3 == c26305a5) {
                    }
                    interfaceC25604n2.mo31804J();
                    InterfaceC4280i interfaceC4280iM4801c3 = C2980U.m4801c(interfaceC4280iM8212w2, false, null, null, (InterfaceC21222a) objMo31795A3, 15);
                    interfaceC25604n2.mo31810P(400786);
                    objMo31795A4 = interfaceC25604n2.mo31795A();
                    if (objMo31795A4 == c26305a5) {
                        objMo31795A4 = C12975d0.f45814a;
                        interfaceC25604n2.mo31830t(objMo31795A4);
                    }
                    interfaceC25604n2.mo31804J();
                    C13039v0.m16772a(C6569n.m8869k(interfaceC4280iM4801c3, c6562gM8870l4, (InterfaceC21233l) objMo31795A4), interfaceC25604n2, 0);
                    interfaceC25604n2.mo31804J();
                    if (c6569n.f22075b != i10) {
                        C25549S c25549s3 = C25555V.f87862a;
                        interfaceC25604n2.mo31798D(this.f45863c);
                    }
                } else {
                    c26305a5 = c26305a4;
                }
                objMo31795A3 = new C12972c0(c6663x2, c4746e);
                interfaceC25604n2.mo31830t(objMo31795A3);
                interfaceC25604n2.mo31804J();
                InterfaceC4280i interfaceC4280iM4801c4 = C2980U.m4801c(interfaceC4280iM8212w2, false, null, null, (InterfaceC21222a) objMo31795A3, 15);
                interfaceC25604n2.mo31810P(400786);
                objMo31795A4 = interfaceC25604n2.mo31795A();
                if (objMo31795A4 == c26305a5) {
                    objMo31795A4 = C12975d0.f45814a;
                    interfaceC25604n2.mo31830t(objMo31795A4);
                }
                interfaceC25604n2.mo31804J();
                C13039v0.m16772a(C6569n.m8869k(interfaceC4280iM4801c4, c6562gM8870l4, (InterfaceC21233l) objMo31795A4), interfaceC25604n2, 0);
                interfaceC25604n2.mo31804J();
                if (c6569n.f22075b != i10) {
                    C25549S c25549s4 = C25555V.f87862a;
                    interfaceC25604n2.mo31798D(this.f45863c);
                }
            }
            objMo31795A6 = new C12963Z(bVarM8862f, bVarM8860d, c6562gM8870l, c6562gM8870l3);
            interfaceC25604n2.mo31830t(objMo31795A6);
            interfaceC25604n2.mo31804J();
            c26305a2 = c26305a;
            C23995S5.m30325b(str2, C6569n.m8869k(aVar, c6562gM8870l2, (InterfaceC21233l) objMo31795A6), j11, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, c25665xM24823d2, interfaceC25604n2, 0, 0, 130040);
            String str5 = c4746e.f15898e;
            if (str5 != null) {
            }
            C25665X c25665xM24823d4 = ((C9922g) interfaceC25604n2.mo31835y(c25519e1)).f36267u.m24823d(interfaceC25604n2);
            long jM29690a2 = C23396a.m29690a(interfaceC25604n2, R.color.key_color);
            InterfaceC4280i interfaceC4280iM8213x2 = C5589f1.m8213x(aVar, 3);
            interfaceC25604n2.mo31810P(369880);
            zMo31809O = interfaceC25604n2.mo31809O(bVarM8862f) | interfaceC25604n2.mo31809O(bVarM8860d) | interfaceC25604n2.mo31809O(c6562gM8870l2) | interfaceC25604n2.mo31809O(aVarM8859c);
            objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O) {
                c26305a3 = c26305a2;
                if (objMo31795A == c26305a3) {
                }
                interfaceC25604n2.mo31804J();
                InterfaceC4280i interfaceC4280iM8869k3 = C6569n.m8869k(interfaceC4280iM8213x2, c6562gM8870l3, (InterfaceC21233l) objMo31795A);
                interfaceC25604n2.mo31810P(388626);
                c7544g = this.f45865e;
                zMo31809O2 = interfaceC25604n2.mo31809O(c7544g);
                objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31809O2) {
                    objMo31795A2 = new C12969b0(c7544g, 0);
                    interfaceC25604n2.mo31830t(objMo31795A2);
                } else {
                    objMo31795A2 = new C12969b0(c7544g, 0);
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                interfaceC25604n2.mo31804J();
                c26305a4 = c26305a3;
                C23995S5.m30325b(str4, C2980U.m4801c(interfaceC4280iM8869k3, false, null, null, (InterfaceC21222a) objMo31795A2, 15), jM29690a2, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, c25665xM24823d4, interfaceC25604n2, 0, 0, 130040);
                InterfaceC4280i interfaceC4280iM8212w3 = C5589f1.m8212w(aVar, null, 3);
                interfaceC25604n2.mo31810P(396514);
                C6663x c6663x3 = this.f45866f;
                zMo31809O3 = interfaceC25604n2.mo31809O(c6663x3) | interfaceC25604n2.mo31797C(c4746e);
                objMo31795A3 = interfaceC25604n2.mo31795A();
                if (zMo31809O3) {
                    c26305a5 = c26305a4;
                    if (objMo31795A3 == c26305a5) {
                    }
                    interfaceC25604n2.mo31804J();
                    InterfaceC4280i interfaceC4280iM4801c5 = C2980U.m4801c(interfaceC4280iM8212w3, false, null, null, (InterfaceC21222a) objMo31795A3, 15);
                    interfaceC25604n2.mo31810P(400786);
                    objMo31795A4 = interfaceC25604n2.mo31795A();
                    if (objMo31795A4 == c26305a5) {
                        objMo31795A4 = C12975d0.f45814a;
                        interfaceC25604n2.mo31830t(objMo31795A4);
                    }
                    interfaceC25604n2.mo31804J();
                    C13039v0.m16772a(C6569n.m8869k(interfaceC4280iM4801c5, c6562gM8870l4, (InterfaceC21233l) objMo31795A4), interfaceC25604n2, 0);
                    interfaceC25604n2.mo31804J();
                    if (c6569n.f22075b != i10) {
                        C25549S c25549s5 = C25555V.f87862a;
                        interfaceC25604n2.mo31798D(this.f45863c);
                    }
                } else {
                    c26305a5 = c26305a4;
                }
                objMo31795A3 = new C12972c0(c6663x3, c4746e);
                interfaceC25604n2.mo31830t(objMo31795A3);
                interfaceC25604n2.mo31804J();
                InterfaceC4280i interfaceC4280iM4801c6 = C2980U.m4801c(interfaceC4280iM8212w3, false, null, null, (InterfaceC21222a) objMo31795A3, 15);
                interfaceC25604n2.mo31810P(400786);
                objMo31795A4 = interfaceC25604n2.mo31795A();
                if (objMo31795A4 == c26305a5) {
                    objMo31795A4 = C12975d0.f45814a;
                    interfaceC25604n2.mo31830t(objMo31795A4);
                }
                interfaceC25604n2.mo31804J();
                C13039v0.m16772a(C6569n.m8869k(interfaceC4280iM4801c6, c6562gM8870l4, (InterfaceC21233l) objMo31795A4), interfaceC25604n2, 0);
                interfaceC25604n2.mo31804J();
                if (c6569n.f22075b != i10) {
                    C25549S c25549s6 = C25555V.f87862a;
                    interfaceC25604n2.mo31798D(this.f45863c);
                }
            } else {
                c26305a3 = c26305a2;
            }
            objMo31795A = new C12966a0(c6562gM8870l2, aVarM8859c, bVarM8862f, bVarM8860d);
            interfaceC25604n2.mo31830t(objMo31795A);
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM8869k4 = C6569n.m8869k(interfaceC4280iM8213x2, c6562gM8870l3, (InterfaceC21233l) objMo31795A);
            interfaceC25604n2.mo31810P(388626);
            c7544g = this.f45865e;
            zMo31809O2 = interfaceC25604n2.mo31809O(c7544g);
            objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31809O2) {
                objMo31795A2 = new C12969b0(c7544g, 0);
                interfaceC25604n2.mo31830t(objMo31795A2);
            } else {
                objMo31795A2 = new C12969b0(c7544g, 0);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            interfaceC25604n2.mo31804J();
            c26305a4 = c26305a3;
            C23995S5.m30325b(str4, C2980U.m4801c(interfaceC4280iM8869k4, false, null, null, (InterfaceC21222a) objMo31795A2, 15), jM29690a2, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, c25665xM24823d4, interfaceC25604n2, 0, 0, 130040);
            InterfaceC4280i interfaceC4280iM8212w4 = C5589f1.m8212w(aVar, null, 3);
            interfaceC25604n2.mo31810P(396514);
            C6663x c6663x4 = this.f45866f;
            zMo31809O3 = interfaceC25604n2.mo31809O(c6663x4) | interfaceC25604n2.mo31797C(c4746e);
            objMo31795A3 = interfaceC25604n2.mo31795A();
            if (zMo31809O3) {
                c26305a5 = c26305a4;
                if (objMo31795A3 == c26305a5) {
                }
                interfaceC25604n2.mo31804J();
                InterfaceC4280i interfaceC4280iM4801c7 = C2980U.m4801c(interfaceC4280iM8212w4, false, null, null, (InterfaceC21222a) objMo31795A3, 15);
                interfaceC25604n2.mo31810P(400786);
                objMo31795A4 = interfaceC25604n2.mo31795A();
                if (objMo31795A4 == c26305a5) {
                    objMo31795A4 = C12975d0.f45814a;
                    interfaceC25604n2.mo31830t(objMo31795A4);
                }
                interfaceC25604n2.mo31804J();
                C13039v0.m16772a(C6569n.m8869k(interfaceC4280iM4801c7, c6562gM8870l4, (InterfaceC21233l) objMo31795A4), interfaceC25604n2, 0);
                interfaceC25604n2.mo31804J();
                if (c6569n.f22075b != i10) {
                    C25549S c25549s7 = C25555V.f87862a;
                    interfaceC25604n2.mo31798D(this.f45863c);
                }
            } else {
                c26305a5 = c26305a4;
            }
            objMo31795A3 = new C12972c0(c6663x4, c4746e);
            interfaceC25604n2.mo31830t(objMo31795A3);
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM4801c8 = C2980U.m4801c(interfaceC4280iM8212w4, false, null, null, (InterfaceC21222a) objMo31795A3, 15);
            interfaceC25604n2.mo31810P(400786);
            objMo31795A4 = interfaceC25604n2.mo31795A();
            if (objMo31795A4 == c26305a5) {
                objMo31795A4 = C12975d0.f45814a;
                interfaceC25604n2.mo31830t(objMo31795A4);
            }
            interfaceC25604n2.mo31804J();
            C13039v0.m16772a(C6569n.m8869k(interfaceC4280iM4801c8, c6562gM8870l4, (InterfaceC21233l) objMo31795A4), interfaceC25604n2, 0);
            interfaceC25604n2.mo31804J();
            if (c6569n.f22075b != i10) {
                C25549S c25549s8 = C25555V.f87862a;
                interfaceC25604n2.mo31798D(this.f45863c);
            }
        }
        return Unit.f64582a;
    }
}
