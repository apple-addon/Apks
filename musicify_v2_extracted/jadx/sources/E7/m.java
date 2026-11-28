package E7;

import java.util.List;
import p503yi.U;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class m implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3235b;

    public /* synthetic */ m(Object obj, int i10) {
        this.f3234a = i10;
        this.f3235b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f3234a) {
            case 0:
                return new D7.c((List) this.f3235b);
            default:
                return Ji.f.a.a(((U) this.f3235b).f85677b);
        }
    }
}
