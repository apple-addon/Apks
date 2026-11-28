package X2;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25494a;

    public /* synthetic */ A(int i10) {
        this.f25494a = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f25494a) {
            case 0:
                ((n) obj).f25526d = (Float) obj2;
                return Unit.f62964a;
            default:
                L0.w wVar = (L0.w) obj;
                K1.f fVar = (K1.f) obj2;
                return p042bi.o.p(p507z1.H.a(new K1.f.a(fVar.f9865a), p507z1.H.f86244D, wVar), p507z1.H.a(new K1.f.c(fVar.f9866b), p507z1.H.f86245E, wVar), p507z1.H.a(new K1.f.b(fVar.f9867c), p507z1.H.f86246F, wVar));
        }
    }
}
