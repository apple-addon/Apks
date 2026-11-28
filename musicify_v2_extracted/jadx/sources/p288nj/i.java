package p288nj;

import p308oi.a;
import p503yi.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f66129b;

    public /* synthetic */ i(int i10, a aVar) {
        this.f66128a = i10;
        this.f66129b = aVar;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f66128a) {
            case 0:
                l lVar = (l) this.f66129b.invoke();
                return lVar instanceof a ? ((a) lVar).h() : lVar;
            default:
                return new X.a((X) this.f66129b);
        }
    }
}
