package p132g0;

import C4.f;
import E1.B;
import Nj.C1727u0;
import Nj.G;
import android.content.Context;
import kotlin.Unit;
import p024b0.C3008h0;
import p068d0.a;
import p090e0.c;
import p090e0.g;
import p172i0.h;
import p308oi.p;
import p311p0.C5642z;
import p311p0.p0;
import p331q0.C5795y0;
import p506z0.D1;
import p506z0.InterfaceC6988n;
import p507z1.C7015c;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f58428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f58429c;

    public /* synthetic */ n(Object obj, int i10, Object obj2) {
        this.f58427a = i10;
        this.f58428b = obj;
        this.f58429c = obj2;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        W w;
        switch (this.f58427a) {
            case 0:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    h hVar = (h) this.f58428b;
                    boolean zO = interfaceC6988n.O(hVar);
                    Object objA = interfaceC6988n.A();
                    if (zO || objA == InterfaceC6988n.a.f86081a) {
                        objA = f.f(new o.b(0, hVar, h.class, "data", "data()Landroidx/compose/foundation/text/contextmenu/data/TextContextMenuData;", 0));
                        interfaceC6988n.t(objA);
                    }
                    o.a((g) this.f58429c, (c) ((D1) objA).getValue(), interfaceC6988n, 0);
                } else {
                    interfaceC6988n.I();
                }
                break;
            case 1:
                a aVar = (a) obj;
                Context context = (Context) obj2;
                p0 p0Var = (p0) this.f58428b;
                boolean zJ = p0Var.j();
                C7015c c7015cM = p0Var.m();
                String str = c7015cM != null ? c7015cM.f86347b : null;
                W w10 = p0Var.f67679x;
                if (w10 != null) {
                    B b10 = p0Var.f67659b;
                    long j10 = w10.f86329a;
                    w = new W(C1727u0.d(b10.b((int) (j10 >> 32)), b10.b((int) (j10 & 4294967295L))));
                } else {
                    w = null;
                }
                C5642z.a(aVar, context, zJ, str, w, p0Var.f67667j, new C3008h0(p0Var, (G) this.f58429c, context, 1));
                break;
            default:
                InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (interfaceC6988n2.s(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ((H0.h) this.f58428b).invoke((C5795y0) this.f58429c, interfaceC6988n2, 6);
                } else {
                    interfaceC6988n2.I();
                }
                break;
        }
        return Unit.f62964a;
    }
}
