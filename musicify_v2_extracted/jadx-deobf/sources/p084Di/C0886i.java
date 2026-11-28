package p084Di;

import p168Hi.C1990N;
import p803oi.InterfaceC21222a;
import p980yi.C25456Y;

/* JADX INFO: renamed from: Di.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0886i implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2933a;

    /* JADX INFO: renamed from: b */
    public final Object f2934b;

    public /* synthetic */ C0886i(Object obj, int i10) {
        this.f2933a = i10;
        this.f2934b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f2933a) {
            case 0:
                return new C0888k.b((C1990N) this.f2934b);
            default:
                return new C25456Y.a((C25456Y) this.f2934b);
        }
    }
}
