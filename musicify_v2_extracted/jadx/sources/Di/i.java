package Di;

import Hi.N;
import p503yi.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2931b;

    public /* synthetic */ i(Object obj, int i10) {
        this.f2930a = i10;
        this.f2931b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f2930a) {
            case 0:
                return new k.b((N) this.f2931b);
            default:
                return new Y.a((Y) this.f2931b);
        }
    }
}
