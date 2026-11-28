package p024b0;

import E1.B;
import E1.D;
import E1.L;
import F.H;
import F7.m;
import Nj.G;
import O4.C1810u;
import V0.C2543i;
import V0.C2558y;
import V0.InterfaceC2557x;
import X0.e;
import android.content.Context;
import android.content.res.Resources;
import kotlin.Unit;
import p033b9.C3094h;
import p068d0.a;
import p090e0.b;
import p090e0.d;
import p308oi.l;
import p311p0.p0;
import p311p0.u0;
import p311p0.v0;
import p311p0.w0;
import p507z1.Q;
import p507z1.V;
import p507z1.W;

/* JADX INFO: renamed from: b0.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3008h0 implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f34522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f34523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f34524d;

    public /* synthetic */ C3008h0(Object obj, Object obj2, Object obj3, int i10) {
        this.f34521a = i10;
        this.f34522b = obj;
        this.f34523c = obj2;
        this.f34524d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) throws Throwable {
        switch (this.f34521a) {
            case 0:
                e eVar = (e) obj;
                U0 u9 = (U0) this.f34522b;
                O1 o1D = u9.d();
                if (o1D != null) {
                    InterfaceC2557x interfaceC2557xA = eVar.E1().a();
                    long j10 = ((W) u9.f34388A.getValue()).f86329a;
                    long j11 = ((W) u9.f34389B.getValue()).f86329a;
                    long j12 = u9.f34413z;
                    boolean zD = W.d(j10);
                    Q q2 = o1D.f34333a;
                    C2543i c2543i = u9.f34412y;
                    B b10 = (B) this.f34524d;
                    if (!zD) {
                        c2543i.c(j12);
                        int iB = b10.b(W.g(j10));
                        int iB2 = b10.b(W.f(j10));
                        if (iB != iB2) {
                            interfaceC2557xA.o(q2.j(iB, iB2), c2543i);
                        }
                    } else if (W.d(j11)) {
                        L l = (L) this.f34523c;
                        if (!W.d(l.f3072b)) {
                            c2543i.c(j12);
                            long j13 = l.f3072b;
                            int iB3 = b10.b(W.g(j13));
                            int iB4 = b10.b(W.f(j13));
                            if (iB3 != iB4) {
                                interfaceC2557xA.o(q2.j(iB3, iB4), c2543i);
                            }
                        }
                    } else {
                        long jB = q2.f86313a.f86304b.b();
                        C2558y c2558y = new C2558y(jB);
                        if (jB == 16) {
                            c2558y = null;
                        }
                        long j14 = c2558y != null ? c2558y.f23313a : C2558y.f23304b;
                        c2543i.c(C2558y.b(j14, C2558y.d(j14) * 0.2f));
                        int iB5 = b10.b(W.g(j11));
                        int iB6 = b10.b(W.f(j11));
                        if (iB5 != iB6) {
                            interfaceC2557xA.o(q2.j(iB5, iB6), c2543i);
                        }
                    }
                    V.a(interfaceC2557xA, q2);
                }
                break;
            default:
                a aVar = (a) obj;
                aVar.a();
                EnumC3015j1 enumC3015j1 = EnumC3015j1.Cut;
                p0 p0Var = (p0) this.f34522b;
                boolean z10 = (W.d(p0Var.n().f3072b) || !p0Var.j() || (p0Var.f67663f instanceof D) || p0Var.f67665h == null) ? false : true;
                Object obj2 = null;
                u0 u0Var = new u0(p0Var, null);
                G g10 = (G) this.f34523c;
                C3094h c3094h = new C3094h(g10, u0Var);
                Context context = (Context) this.f34524d;
                Resources resources = context.getResources();
                S.V v9 = new S.V(c3094h, 3, obj2);
                H<b> h3 = aVar.f56508a;
                if (z10) {
                    h3.g(new d(enumC3015j1.e(), resources.getString(enumC3015j1.g()), enumC3015j1.a(), v9));
                }
                EnumC3015j1 enumC3015j2 = EnumC3015j1.Copy;
                boolean z11 = (W.d(p0Var.n().f3072b) || (p0Var.f67663f instanceof D) || p0Var.f67665h == null) ? false : true;
                C3094h c3094h2 = new C3094h(g10, new v0(p0Var, null));
                Resources resources2 = context.getResources();
                S.V v10 = new S.V(c3094h2, 3, obj2);
                if (z11) {
                    h3.g(new d(enumC3015j2.e(), resources2.getString(enumC3015j2.g()), enumC3015j2.a(), v10));
                }
                EnumC3015j1 enumC3015j3 = EnumC3015j1.Paste;
                boolean z12 = p0Var.j() && ((Boolean) p0Var.f67680y.getValue()).booleanValue() && p0Var.f67665h != null;
                C3094h c3094h3 = new C3094h(g10, new w0(p0Var, null));
                Resources resources3 = context.getResources();
                S.V v11 = new S.V(c3094h3, 3, obj2);
                if (z12) {
                    h3.g(new d(enumC3015j3.e(), resources3.getString(enumC3015j3.g()), enumC3015j3.a(), v11));
                }
                EnumC3015j1 enumC3015j4 = EnumC3015j1.SelectAll;
                boolean z13 = W.e(p0Var.n().f3072b) != p0Var.n().f3071a.f86347b.length();
                C1810u c1810u = new C1810u(p0Var, 10);
                F7.l lVar = new F7.l(p0Var, 13);
                Resources resources4 = context.getResources();
                S.V v12 = new S.V(lVar, 3, c1810u);
                if (z13) {
                    h3.g(new d(enumC3015j4.e(), resources4.getString(enumC3015j4.g()), enumC3015j4.a(), v12));
                }
                EnumC3015j1 enumC3015j5 = EnumC3015j1.Autofill;
                boolean z14 = p0Var.j() && W.d(p0Var.n().f3072b);
                m mVar = new m(p0Var, 15);
                Resources resources5 = context.getResources();
                S.V v13 = new S.V(mVar, 3, obj2);
                if (z14) {
                    h3.g(new d(enumC3015j5.e(), resources5.getString(enumC3015j5.g()), enumC3015j5.a(), v13));
                }
                aVar.a();
                break;
        }
        return Unit.f62964a;
    }
}
