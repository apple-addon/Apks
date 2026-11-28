package p375Ri;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p456Vi.C7237Q;
import p456Vi.C7245Z;
import p803oi.InterfaceC21233l;
import p918vj.AbstractC23843g;

/* JADX INFO: renamed from: Ri.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5468k implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18637a;

    /* JADX INFO: renamed from: b */
    public final Object f18638b;

    public /* synthetic */ C5468k(Object obj, int i10) {
        this.f18637a = i10;
        this.f18638b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f18637a) {
            case 0:
                AbstractC23843g it = (AbstractC23843g) obj;
                C19981l.m26525g(it, "it");
                C5471n c5471n = (C5471n) this.f18638b;
                return new C5479v(c5471n.f18656k, c5471n, c5471n.f18654h, c5471n.f18655j != null, c5471n.f18647Q);
            default:
                C7245Z.a.C26052a function = (C7245Z.a.C26052a) obj;
                C19981l.m26525g(function, "$this$function");
                function.m9708b((String) this.f18638b, C7237Q.f24588b);
                return Unit.f64582a;
        }
    }
}
