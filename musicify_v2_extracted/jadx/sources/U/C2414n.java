package U;

import Vb.X;
import W.C2641g;
import W.y0;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: U.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2414n implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f21673c;

    public /* synthetic */ C2414n(int i10, int i11, Object obj) {
        this.f21671a = i11;
        this.f21673c = obj;
        this.f21672b = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        Integer num = (Integer) obj2;
        switch (this.f21671a) {
            case 0:
                int iIntValue = num.intValue();
                if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    C2416p c2416p = (C2416p) this.f21673c;
                    y0<C2408h> y0Var = c2416p.f21678b.f21669a;
                    int i10 = this.f21672b;
                    C2641g<C2408h> c2641gB = y0Var.b(i10);
                    ((C2408h) c2641gB.f24505c).f21665c.invoke(c2416p.f21679c, Integer.valueOf(i10 - c2641gB.f24503a), interfaceC6988n, 0);
                } else {
                    interfaceC6988n.I();
                }
                break;
            default:
                num.intValue();
                X.c((String) this.f21673c, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(this.f21672b | 1));
                break;
        }
        return Unit.f62964a;
    }
}
