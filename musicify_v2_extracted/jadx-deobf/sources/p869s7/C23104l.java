package p869s7;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p096E8.C1030a;
import p151H0.C1852h;
import p151H0.C1853i;
import p228Kf.C3300f;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p377S.C5621q0;
import p377S.EnumC5624r0;
import p378S0.C5662l;
import p438V0.AbstractC7014v;
import p438V0.C6997i0;
import p539a0.C8365h;
import p558b0.C9608J;
import p558b0.C9635S0;
import p558b0.C9638T0;
import p558b0.InterfaceC9632R0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p808p1.InterfaceC21430a1;
import p920w0.C24206u5;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: s7.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23104l implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4280i f77120a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f77121b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f77122c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21233l<String, Unit> f77123d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C25665X f77124e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C24206u5 f77125f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC21233l<String, Unit> f77126g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ int f77127h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ AbstractC7014v f77128j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC4709k f77129k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C1852h f77130l;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ int f77131x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ long f77132y;

    public C23104l(InterfaceC4280i interfaceC4280i, boolean z10, String str, InterfaceC21233l interfaceC21233l, C25665X c25665x, C24206u5 c24206u5, InterfaceC21233l interfaceC21233l2, int i10, AbstractC7014v abstractC7014v, InterfaceC4709k interfaceC4709k, C1852h c1852h, int i11, long j10) {
        this.f77120a = interfaceC4280i;
        this.f77121b = z10;
        this.f77122c = str;
        this.f77123d = interfaceC21233l;
        this.f77124e = c25665x;
        this.f77125f = c24206u5;
        this.f77126g = interfaceC21233l2;
        this.f77127h = i10;
        this.f77128j = abstractC7014v;
        this.f77129k = interfaceC4709k;
        this.f77130l = c1852h;
        this.f77131x = i11;
        this.f77132y = j10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            final InterfaceC21430a1 interfaceC21430a1 = (InterfaceC21430a1) interfaceC25604n2.mo31835y(C21471o0.f69659p);
            InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(this.f77120a, C8365h.m10884a(C23106n.f77135c));
            boolean z10 = this.f77121b;
            InterfaceC4280i interfaceC4280iM8230a = InterfaceC4280i.a.f14547a;
            if (z10) {
                interfaceC4280iM8230a = C5621q0.m8230a(interfaceC4280iM8230a, EnumC5624r0.Min);
            }
            InterfaceC4280i interfaceC4280iMo6436d1 = interfaceC4280iM5179f.mo6436d1(interfaceC4280iM8230a);
            interfaceC25604n2.mo31810P(308664759);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C1030a(this.f77128j, 7);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM8256a = C5662l.m8256a(interfaceC4280iMo6436d1, (InterfaceC21233l) objMo31795A);
            C9638T0 c9638t0 = new C9638T0(0, 1, 7, 113);
            interfaceC25604n2.mo31810P(308678758);
            final String str = this.f77122c;
            boolean zMo31809O = interfaceC25604n2.mo31809O(str);
            final InterfaceC21233l<String, Unit> interfaceC21233l = this.f77123d;
            boolean zMo31809O2 = zMo31809O | interfaceC25604n2.mo31809O(interfaceC21233l) | interfaceC25604n2.mo31809O(interfaceC21430a1);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31809O2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new InterfaceC21233l() { // from class: s7.h
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC9632R0 KeyboardActions = (InterfaceC9632R0) obj;
                        C19981l.m26525g(KeyboardActions, "$this$KeyboardActions");
                        String str2 = str;
                        if (str2.length() > 0) {
                            interfaceC21233l.invoke(str2);
                        }
                        InterfaceC21430a1 interfaceC21430a2 = interfaceC21430a1;
                        if (interfaceC21430a2 != null) {
                            interfaceC21430a2.mo28178b();
                        }
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            interfaceC25604n2.mo31804J();
            C9635S0 c9635s0 = new C9635S0((InterfaceC21233l) objMo31795A2, null, null, null, null, 62);
            C24206u5 c24206u5 = this.f77125f;
            C25665X c25665xM31994a = C25665X.m31994a(this.f77124e, c24206u5.f81652a, 0L, null, null, 0L, null, 0, 0L, null, null, 0, 16777214);
            C6997i0 c6997i0 = new C6997i0(c24206u5.f81660i);
            C1852h c1852h = this.f77130l;
            String str2 = this.f77122c;
            boolean z11 = this.f77121b;
            InterfaceC4709k interfaceC4709k = this.f77129k;
            int i10 = this.f77131x;
            long j10 = this.f77132y;
            InterfaceC21233l<String, Unit> interfaceC21233l2 = this.f77126g;
            C9608J.m13972b(str2, interfaceC21233l2, interfaceC4280iM8256a, false, c25665xM31994a, c9638t0, c9635s0, z11, this.f77127h, 0, null, null, null, c6997i0, C1853i.m3073c(1275288579, true, new C23103k(str2, z11, interfaceC4709k, c1852h, c24206u5, i10, j10, interfaceC21233l2), interfaceC25604n2), interfaceC25604n2, 0, 196608, 15384);
        }
        return Unit.f64582a;
    }
}
