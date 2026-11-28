package p558b0;

import android.content.Context;
import android.content.res.Resources;
import kotlin.Unit;
import p089E1.C0944D;
import p089E1.C0952L;
import p089E1.InterfaceC0942B;
import p108F.C1181H;
import p116F7.C1329l;
import p116F7.C1330m;
import p292Nj.InterfaceC4052G;
import p298O4.C4388u;
import p377S.C5562V;
import p438V0.C6996i;
import p438V0.C7017y;
import p438V0.InterfaceC7016x;
import p478X0.InterfaceC7568e;
import p567b9.C9887h;
import p591d0.C18029a;
import p610e0.AbstractC18217b;
import p610e0.C18219d;
import p803oi.InterfaceC21233l;
import p807p0.C21353p0;
import p807p0.C21363u0;
import p807p0.C21365v0;
import p807p0.C21367w0;
import p985z1.C25659Q;
import p985z1.C25663V;
import p985z1.C25664W;

/* JADX INFO: renamed from: b0.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9684h0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f35050a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f35051b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f35052c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f35053d;

    public /* synthetic */ C9684h0(Object obj, Object obj2, Object obj3, int i10) {
        this.f35050a = i10;
        this.f35051b = obj;
        this.f35052c = obj2;
        this.f35053d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Throwable {
        switch (this.f35050a) {
            case 0:
                InterfaceC7568e interfaceC7568e = (InterfaceC7568e) obj;
                C9641U0 c9641u0 = (C9641U0) this.f35051b;
                C9625O1 c9625o1M14004d = c9641u0.m14004d();
                if (c9625o1M14004d != null) {
                    InterfaceC7016x interfaceC7016xM10019a = interfaceC7568e.mo10004E1().m10019a();
                    long j10 = ((C25664W) c9641u0.f34915A.getValue()).f88247a;
                    long j11 = ((C25664W) c9641u0.f34916B.getValue()).f88247a;
                    long j12 = c9641u0.f34942z;
                    boolean zM31988d = C25664W.m31988d(j10);
                    C25659Q c25659q = c9625o1M14004d.f34860a;
                    C6996i c6996i = c9641u0.f34941y;
                    InterfaceC0942B interfaceC0942B = (InterfaceC0942B) this.f35053d;
                    if (!zM31988d) {
                        c6996i.mo9375c(j12);
                        int iMo1645b = interfaceC0942B.mo1645b(C25664W.m31991g(j10));
                        int iMo1645b2 = interfaceC0942B.mo1645b(C25664W.m31990f(j10));
                        if (iMo1645b != iMo1645b2) {
                            interfaceC7016xM10019a.mo9420o(c25659q.m31979j(iMo1645b, iMo1645b2), c6996i);
                        }
                    } else if (C25664W.m31988d(j11)) {
                        C0952L c0952l = (C0952L) this.f35052c;
                        if (!C25664W.m31988d(c0952l.f3075b)) {
                            c6996i.mo9375c(j12);
                            long j13 = c0952l.f3075b;
                            int iMo1645b3 = interfaceC0942B.mo1645b(C25664W.m31991g(j13));
                            int iMo1645b4 = interfaceC0942B.mo1645b(C25664W.m31990f(j13));
                            if (iMo1645b3 != iMo1645b4) {
                                interfaceC7016xM10019a.mo9420o(c25659q.m31979j(iMo1645b3, iMo1645b4), c6996i);
                            }
                        }
                    } else {
                        long jM31996b = c25659q.f88231a.f88222b.m31996b();
                        C7017y c7017y = new C7017y(jM31996b);
                        if (jM31996b == 16) {
                            c7017y = null;
                        }
                        long j14 = c7017y != null ? c7017y.f23614a : C7017y.f23605b;
                        c6996i.mo9375c(C7017y.m9469b(j14, C7017y.m9471d(j14) * 0.2f));
                        int iMo1645b5 = interfaceC0942B.mo1645b(C25664W.m31991g(j11));
                        int iMo1645b6 = interfaceC0942B.mo1645b(C25664W.m31990f(j11));
                        if (iMo1645b5 != iMo1645b6) {
                            interfaceC7016xM10019a.mo9420o(c25659q.m31979j(iMo1645b5, iMo1645b6), c6996i);
                        }
                    }
                    C25663V.m31984a(interfaceC7016xM10019a, c25659q);
                }
                break;
            default:
                C18029a c18029a = (C18029a) obj;
                c18029a.m24017a();
                EnumC9691j1 enumC9691j1 = EnumC9691j1.Cut;
                C21353p0 c21353p0 = (C21353p0) this.f35051b;
                boolean z10 = (C25664W.m31988d(c21353p0.m28121n().f3075b) || !c21353p0.m28117j() || (c21353p0.f69344f instanceof C0944D) || c21353p0.f69346h == null) ? false : true;
                Object obj2 = null;
                C21363u0 c21363u0 = new C21363u0(c21353p0, null);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f35052c;
                C9887h c9887h = new C9887h(interfaceC4052G, c21363u0);
                Context context = (Context) this.f35053d;
                Resources resources = context.getResources();
                C5562V c5562v = new C5562V(c9887h, 3, obj2);
                C1181H<AbstractC18217b> c1181h = c18029a.f58005a;
                if (z10) {
                    c1181h.m2024g(new C18219d(enumC9691j1.m14026e(), resources.getString(enumC9691j1.m14027g()), enumC9691j1.m14025a(), c5562v));
                }
                EnumC9691j1 enumC9691j2 = EnumC9691j1.Copy;
                boolean z11 = (C25664W.m31988d(c21353p0.m28121n().f3075b) || (c21353p0.f69344f instanceof C0944D) || c21353p0.f69346h == null) ? false : true;
                C9887h c9887h2 = new C9887h(interfaceC4052G, new C21365v0(c21353p0, null));
                Resources resources2 = context.getResources();
                C5562V c5562v2 = new C5562V(c9887h2, 3, obj2);
                if (z11) {
                    c1181h.m2024g(new C18219d(enumC9691j2.m14026e(), resources2.getString(enumC9691j2.m14027g()), enumC9691j2.m14025a(), c5562v2));
                }
                EnumC9691j1 enumC9691j3 = EnumC9691j1.Paste;
                boolean z12 = c21353p0.m28117j() && ((Boolean) c21353p0.f69363y.getValue()).booleanValue() && c21353p0.f69346h != null;
                C9887h c9887h3 = new C9887h(interfaceC4052G, new C21367w0(c21353p0, null));
                Resources resources3 = context.getResources();
                C5562V c5562v3 = new C5562V(c9887h3, 3, obj2);
                if (z12) {
                    c1181h.m2024g(new C18219d(enumC9691j3.m14026e(), resources3.getString(enumC9691j3.m14027g()), enumC9691j3.m14025a(), c5562v3));
                }
                EnumC9691j1 enumC9691j4 = EnumC9691j1.SelectAll;
                boolean z13 = C25664W.m31989e(c21353p0.m28121n().f3075b) != c21353p0.m28121n().f3074a.f88265b.length();
                C4388u c4388u = new C4388u(c21353p0, 10);
                C1329l c1329l = new C1329l(c21353p0, 13);
                Resources resources4 = context.getResources();
                C5562V c5562v4 = new C5562V(c1329l, 3, c4388u);
                if (z13) {
                    c1181h.m2024g(new C18219d(enumC9691j4.m14026e(), resources4.getString(enumC9691j4.m14027g()), enumC9691j4.m14025a(), c5562v4));
                }
                EnumC9691j1 enumC9691j5 = EnumC9691j1.Autofill;
                boolean z14 = c21353p0.m28117j() && C25664W.m31988d(c21353p0.m28121n().f3075b);
                C1330m c1330m = new C1330m(c21353p0, 15);
                Resources resources5 = context.getResources();
                C5562V c5562v5 = new C5562V(c1330m, 3, obj2);
                if (z14) {
                    c1181h.m2024g(new C18219d(enumC9691j5.m14026e(), resources5.getString(enumC9691j5.m14027g()), enumC9691j5.m14025a(), c5562v5));
                }
                c18029a.m24017a();
                break;
        }
        return Unit.f64582a;
    }
}
