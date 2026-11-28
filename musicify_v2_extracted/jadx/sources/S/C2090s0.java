package S;

import kotlin.Unit;

/* JADX INFO: renamed from: S.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2090s0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p252m1.y0 f18850b;

    public /* synthetic */ C2090s0(int i10, p252m1.y0 y0Var) {
        this.f18849a = i10;
        this.f18850b = y0Var;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        m1.y0.a aVar = (m1.y0.a) obj;
        switch (this.f18849a) {
            case 0:
                O1.n nVarF = aVar.f();
                O1.n nVar = O1.n.Ltr;
                p252m1.y0 y0Var = this.f18850b;
                if (nVarF == nVar || aVar.g() == 0) {
                    m1.y0.a.b(aVar, y0Var);
                    y0Var.X(O1.j.d(0L, y0Var.f65023e), 0.0f, null);
                } else {
                    int i10 = (int) 0;
                    long jG = ((long) ((aVar.g() - y0Var.f65019a) - i10)) << 32;
                    m1.y0.a.b(aVar, y0Var);
                    y0Var.X(O1.j.d((((long) i10) & 4294967295L) | jG, y0Var.f65023e), 0.0f, null);
                }
                break;
            default:
                aVar.h(this.f18850b, 0, 0, 0.0f);
                break;
        }
        return Unit.f62964a;
    }
}
