package S1;

import kotlin.Unit;

/* JADX INFO: renamed from: S1.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2118m extends kotlin.jvm.internal.n implements p308oi.l<p506z0.S, p506z0.Q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ L f19059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f19060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ T f19061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f19062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ O1.n f19063e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2118m(L l, p308oi.a<Unit> aVar, T t9, String str, O1.n nVar) {
        super(1);
        this.f19059a = l;
        this.f19060b = aVar;
        this.f19061c = t9;
        this.f19062d = str;
        this.f19063e = nVar;
    }

    @Override // p308oi.l
    public final p506z0.Q invoke(p506z0.S s10) {
        L l = this.f19059a;
        l.f18999M.addView(l, l.f19000Q);
        l.l(this.f19060b, this.f19061c, this.f19062d, this.f19063e);
        return new C2117l(l);
    }
}
