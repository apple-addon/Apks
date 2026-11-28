package p456Vi;

import dj.C18163b;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1133b0;
import p803oi.InterfaceC21233l;
import p838qj.AbstractC22860p;

/* JADX INFO: renamed from: Vi.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7268s implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24650a;

    /* JADX INFO: renamed from: b */
    public final Object f24651b;

    public /* synthetic */ C7268s(Object obj, int i10) {
        this.f24650a = i10;
        this.f24651b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f24650a) {
            case 0:
                C7245Z.a.C26052a function = (C7245Z.a.C26052a) obj;
                C19981l.m26525g(function, "$this$function");
                function.m9708b((String) this.f24651b, C7237Q.f24588b);
                return Unit.f64582a;
            default:
                C18163b it = (C18163b) obj;
                C19981l.m26525g(it, "it");
                ((AbstractC22860p) this.f24651b).getClass();
                return InterfaceC1133b0.f3439a;
        }
    }
}
