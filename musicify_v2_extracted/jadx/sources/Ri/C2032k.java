package Ri;

import Vi.Z;
import kotlin.Unit;

/* JADX INFO: renamed from: Ri.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2032k implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f18399b;

    public /* synthetic */ C2032k(Object obj, int i10) {
        this.f18398a = i10;
        this.f18399b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f18398a) {
            case 0:
                vj.g it = (vj.g) obj;
                kotlin.jvm.internal.l.g(it, "it");
                C2035n c2035n = (C2035n) this.f18399b;
                return new C2042v(c2035n.f18417k, c2035n, c2035n.f18415h, c2035n.f18416j != null, c2035n.f18408Q);
            default:
                Z.a.C0253a function = (Z.a.C0253a) obj;
                kotlin.jvm.internal.l.g(function, "$this$function");
                function.b((String) this.f18399b, Vi.Q.f24269b);
                return Unit.f62964a;
        }
    }
}
