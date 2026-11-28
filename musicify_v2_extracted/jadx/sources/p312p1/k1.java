package p312p1;

import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k1 extends n implements a<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC5643a f67944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l1 f67945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j1 f67946c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(AbstractC5643a abstractC5643a, l1 l1Var, j1 j1Var) {
        super(0);
        this.f67944a = abstractC5643a;
        this.f67945b = l1Var;
        this.f67946c = j1Var;
    }

    @Override // p308oi.a
    public final Unit invoke() {
        AbstractC5643a abstractC5643a = this.f67944a;
        abstractC5643a.removeOnAttachStateChangeListener(this.f67945b);
        F2.a.h(abstractC5643a).f3703a.remove(this.f67946c);
        return Unit.f62964a;
    }
}
