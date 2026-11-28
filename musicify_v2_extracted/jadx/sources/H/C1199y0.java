package H;

import kotlin.Unit;

/* JADX INFO: renamed from: H.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1199y0 extends kotlin.jvm.internal.n implements p308oi.l<V0.M, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f5907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Boolean> f5908b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1199y0(p308oi.a aVar, boolean z10) {
        super(1);
        this.f5907a = z10;
        this.f5908b = aVar;
    }

    @Override // p308oi.l
    public final Unit invoke(V0.M m10) {
        m10.v0(!this.f5907a && this.f5908b.invoke().booleanValue());
        return Unit.f62964a;
    }
}
