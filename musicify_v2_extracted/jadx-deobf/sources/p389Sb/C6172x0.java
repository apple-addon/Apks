package p389Sb;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p420U1.AbstractC6565j;
import p420U1.C6561f;
import p420U1.C6578w;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Sb.x0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6172x0 implements InterfaceC21233l<C6561f, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC6565j.a f20811a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC6565j.a f20812b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f20813c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC6565j.b f20814d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC6565j.b f20815e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ float f20816f;

    public C6172x0(AbstractC6565j.a aVar, AbstractC6565j.a aVar2, float f10, AbstractC6565j.b bVar, AbstractC6565j.b bVar2, float f11) {
        this.f20811a = aVar;
        this.f20812b = aVar2;
        this.f20813c = f10;
        this.f20814d = bVar;
        this.f20815e = bVar2;
        this.f20816f = f11;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(C6561f c6561f) {
        C6561f constrainAs = c6561f;
        C19981l.m26525g(constrainAs, "$this$constrainAs");
        C6561f.m8853b(constrainAs, this.f20811a, this.f20812b, this.f20813c, 0.0f, 0.0f, 120);
        C6561f.m8854c(constrainAs, this.f20814d, this.f20815e, this.f20816f, 0.0f, 120);
        constrainAs.m8855d(new C6578w("spread"));
        return Unit.f64582a;
    }
}
