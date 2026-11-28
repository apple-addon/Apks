package S0;

import I.U0;
import kotlin.Unit;
import p291o1.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends kotlin.jvm.internal.n implements p308oi.l<X0.e, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U0 f18925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H f18926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f18927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ O1.n f18928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ O1.c f18929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ O1.n f18930f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(U0 u9, H h3, f fVar, O1.n nVar, O1.c cVar, O1.n nVar2) {
        super(1);
        this.f18925a = u9;
        this.f18926b = h3;
        this.f18927c = fVar;
        this.f18928d = nVar;
        this.f18929e = cVar;
        this.f18930f = nVar2;
    }

    @Override // p308oi.l
    public final Unit invoke(X0.e eVar) {
        X0.a.b bVarE1;
        X0.e eVar2 = eVar;
        O1.n nVar = this.f18930f;
        O1.c cVar = this.f18929e;
        X0.a.b bVarE2 = eVar2.E1();
        bVarE2.f(this.f18927c);
        bVarE2.g(this.f18928d);
        try {
            this.f18925a.invoke(this.f18926b);
            return Unit.f62964a;
        } finally {
            bVarE1 = eVar2.E1();
            bVarE1.f(cVar);
            bVarE1.g(nVar);
        }
    }
}
