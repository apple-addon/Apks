package p375Ri;

import dj.C18167f;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p271Mi.EnumC3767c;
import p456Vi.C7237Q;
import p456Vi.C7245Z;
import p782nj.InterfaceC20897l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Ri.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5451O implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18593a;

    /* JADX INFO: renamed from: b */
    public final Comparable f18594b;

    public /* synthetic */ C5451O(Comparable comparable, int i10) {
        this.f18593a = i10;
        this.f18594b = comparable;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f18593a) {
            case 0:
                InterfaceC20897l it = (InterfaceC20897l) obj;
                C19981l.m26525g(it, "it");
                return it.mo3365b((C18167f) this.f18594b, EnumC3767c.WHEN_GET_SUPER_MEMBERS);
            default:
                C7245Z.a.C26052a function = (C7245Z.a.C26052a) obj;
                C19981l.m26525g(function, "$this$function");
                function.m9707a((String) this.f18594b, C7237Q.f24588b);
                return Unit.f64582a;
        }
    }
}
