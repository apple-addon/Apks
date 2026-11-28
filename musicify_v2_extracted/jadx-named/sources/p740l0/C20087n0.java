package p740l0;

import kotlin.Unit;
import p292Nj.C4130u0;
import p723k0.C19631a;
import p803oi.InterfaceC21233l;
import p985z1.C25664W;

/* JADX INFO: renamed from: l0.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C20087n0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20071i.c f64962a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f64963b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f64964c;

    public /* synthetic */ C20087n0(int i10, int i11, C20071i.c cVar) {
        this.f64962a = cVar;
        this.f64963b = i10;
        this.f64964c = i11;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        C19631a c19631a = (C19631a) obj;
        long jM6260d = C4130u0.m6260d(0, c19631a.f63332b.length());
        C20071i.c cVar = this.f64962a;
        long jM26592c = cVar.m26592c(jM6260d);
        int iM31991g = C25664W.m31991g(jM26592c);
        int iM31990f = C25664W.m31990f(jM26592c);
        int i10 = this.f64963b;
        if (i10 >= iM31991g) {
            iM31991g = i10;
        }
        if (iM31991g <= iM31990f) {
            iM31990f = iM31991g;
        }
        int iM31991g2 = C25664W.m31991g(jM26592c);
        int iM31990f2 = C25664W.m31990f(jM26592c);
        int i11 = this.f64964c;
        if (i11 >= iM31991g2) {
            iM31991g2 = i11;
        }
        if (iM31991g2 <= iM31990f2) {
            iM31990f2 = iM31991g2;
        }
        c19631a.m26200f(cVar.m26591b(C4130u0.m6260d(iM31990f, iM31990f2)));
        return Unit.f64582a;
    }
}
