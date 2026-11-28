package p786o1;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: o1.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20999f0 extends AbstractC19983n implements InterfaceC21222a<Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC20995d0 f68431a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4280i.c f68432b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC20995d0.e f68433c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f68434d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C21028u f68435e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f68436f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ boolean f68437g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ float f68438h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20999f0(AbstractC20995d0 abstractC20995d0, InterfaceC4280i.c cVar, AbstractC20995d0.e eVar, long j10, C21028u c21028u, int i10, boolean z10, float f10) {
        super(0);
        this.f68431a = abstractC20995d0;
        this.f68432b = cVar;
        this.f68433c = eVar;
        this.f68434d = j10;
        this.f68435e = c21028u;
        this.f68436f = i10;
        this.f68437g = z10;
        this.f68438h = f10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        InterfaceC4280i.c cVarM27755a = C21001g0.m27755a(this.f68432b, this.f68433c.mo27750a());
        this.f68431a.m27724P1(cVarM27755a, this.f68433c, this.f68434d, this.f68435e, this.f68436f, this.f68437g, this.f68438h, false);
        return Unit.f64582a;
    }
}
