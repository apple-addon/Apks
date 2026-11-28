package p233l0;

import Nj.C1727u0;
import kotlin.Unit;
import p213k0.a;
import p308oi.l;
import p507z1.W;

/* JADX INFO: renamed from: l0.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5295n0 implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C5284i.c f63339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f63340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f63341c;

    public /* synthetic */ C5295n0(int i10, int i11, C5284i.c cVar) {
        this.f63339a = cVar;
        this.f63340b = i10;
        this.f63341c = i11;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        a aVar = (a) obj;
        long jD = C1727u0.d(0, aVar.f61730b.length());
        C5284i.c cVar = this.f63339a;
        long jC = cVar.c(jD);
        int iG = W.g(jC);
        int iF = W.f(jC);
        int i10 = this.f63340b;
        if (i10 >= iG) {
            iG = i10;
        }
        if (iG <= iF) {
            iF = iG;
        }
        int iG2 = W.g(jC);
        int iF2 = W.f(jC);
        int i11 = this.f63341c;
        if (i11 >= iG2) {
            iG2 = i11;
        }
        if (iG2 <= iF2) {
            iF2 = iG2;
        }
        aVar.f(cVar.b(C1727u0.d(iF, iF2)));
        return Unit.f62964a;
    }
}
